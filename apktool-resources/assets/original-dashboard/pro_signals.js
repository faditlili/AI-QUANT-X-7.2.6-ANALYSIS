"use strict";
(function () {
  var Q = window.Q, C = Q.charts, COL = C.COL, V = Q.views;
  var NODATA = /unavailable|insufficient|stale|missing|no data|not enough|failed|timeout|incomplete/i;
  var SEGS = [["all", "sg_all"], ["signals", "sg_signals"], ["model", "sg_model"], ["alerts", "sg_alerts"]];

  function kind(d) {
    if (d.action === "HOLD") return NODATA.test(d.reason || "") ? "nodata" : "hold";
    return /SELL|SHORT/.test(d.action) ? "sell" : "buy";
  }
  function blockers(list) {
    var count = {};
    list.forEach(function (d) {
      if (d.action !== "HOLD") return;
      var txt = String(d.reason || "").replace(/^\[[^\]]*\]\s*/, "").replace(/^Blocked:\s*/i, "");
      txt.split(/ \| |; /).forEach(function (part) {
        var k = part.replace(/\([^)]*\)/g, "").replace(/\d+(\.\d+)?/g, "#").replace(/\s+/g, " ").trim();
        if (k) count[k] = (count[k] || 0) + 1;
      });
    });
    return Object.keys(count).map(function (k) { return [k, count[k]]; }).sort(function (a, b) { return b[1] - a[1]; }).slice(0, 6);
  }
  function match(d) {                                     // link a decision to the position it opened (same symbol/source, opened within 3 min)
    var i, p, t, pos = (Q.S.ov && Q.S.ov.positions) || [], hist = Q.S.hist || [];
    for (i = 0; i < pos.length; i++) { p = pos[i]; if (p.symbol === d.symbol && p.source === d.source && Math.abs(p.opened - d.t) <= 180) return { open: p }; }
    for (i = 0; i < hist.length; i++) { t = hist[i]; if (t.symbol === d.symbol && t.source === d.source && Math.abs(t.opened - d.t) <= 180) return { closed: t }; }
    return {};
  }
  function kvr(k, v, cls) { return "<div><span>" + k + '</span><b class="num ' + (cls || "") + '">' + v + "</b></div>"; }
  function card(d) {
    var k = kind(d), m = match(d), key = "sg:" + d.t + d.symbol, open = !!Q.S.open[key], sym = Q.esc(d.symbol.replace("USDT", "")), p = m.open, c = m.closed;
    var status = p ? '<span class="tag long">' + Q.t("st_open") + "</span>" : c ? '<span class="tag ' + (c.pnl >= 0 ? "long" : "short") + '">' + Q.t("st_closed") + "</span>" : '<span class="tag hold">' + Q.t("st_nopos") + "</span>";
    var levels = "";
    if (p) {
      var risk = p.initial_stop ? Math.abs(p.entry - p.initial_stop) : 0, rr = risk ? Math.abs(p.target - p.entry) / risk : null;
      levels = '<div class="kv">' + kvr(Q.t("entry"), Q.price(p.entry)) + kvr(Q.t("now"), Q.price(p.price), Q.cls(p.pnl)) + kvr(Q.t("stop"), Q.price(p.stop), "down") + kvr(Q.t("target"), Q.price(p.target), "up") +
        kvr(Q.t("rr"), rr == null ? Q.t("na") : "1 : " + rr.toFixed(2)) + kvr(Q.t("pnl"), Q.sg(p.pnl), Q.cls(p.pnl)) + "</div>";
    } else if (c) {
      levels = '<div class="kv">' + kvr(Q.t("entry"), Q.price(c.entry)) + kvr(Q.t("exit"), Q.price(c.exit)) + kvr(Q.t("net"), Q.sg(c.pnl), Q.cls(c.pnl)) + kvr("R", Q.sg(c.r, 2), Q.cls(c.r)) + "</div>";
    } else {
      levels = '<div class="mu" style="font-size:12px;margin-top:8px">' + Q.esc(Q.t("levels_note")) + "</div>";
    }
    return '<div class="sg' + (open ? " open" : "") + '"><button class="sg-top" data-act="sgx" data-v="' + Q.esc(key) + '" aria-expanded="' + open + '"><span class="coin ico">' + sym.slice(0, 3) + '</span><span class="m" style="flex:1;min-width:0"><b>' + sym +
      ' <span class="tag ' + k + '">' + Q.esc(d.action) + '</span></b><small class="mu">' + Q.esc(d.source) + " &middot; " + Q.ago(d.t) + '</small></span><span class="e num" style="text-align:end"><b>' + Q.n(d.score, 0) +
      '</b><small class="mu" style="display:block">' + Q.t("score") + "</small></span>" + '<span class="chev">' + Q.icon("chev") + "</span></button>" +
      '<div style="margin-top:8px">' + status + "</div>" + levels +
      '<div class="sg-d"><b>' + Q.t("why") + "</b><br>" + Q.esc(d.reason || "-") + (p ? "<br><b>" + Q.t("strategy") + ":</b> " + Q.esc(p.strategy || "-") + (p.regime ? " &middot; <b>" + Q.t("regime") + ":</b> " + Q.esc(p.regime) : "") : "") + "</div></div>";
  }
  function readQwenClient(sys) {
    var qwen = (sys && sys.status && sys.status.qwen) || {};
    var client = {}, source = qwen.client || {}, native = window.AIQXNative;
    Object.keys(source).forEach(function (key) { client[key] = source[key]; });
    if (native) {
      try { client.model_state = native.getQwenModelState() || client.model_state; } catch (_) {}
      try { client.loaded = !!native.isQwenModelLoaded(); } catch (_) {}
      try { client.reviewer_state = native.getQwenReviewerState() || client.reviewer_state; } catch (_) {}
      client.transport = client.transport || "Android JNI";
      client.native_bridge = true;
    }
    return { qwen: qwen, client: client };
  }
  function modelState(raw, loaded, reviewer, ar) {
    var value = String(raw || "UNKNOWN"), key = value.toUpperCase();
    if (reviewer) {
      if (key === "IDLE") return { text: ar ? "لا توجد مراجعة جارية" : "No review running", cls: "mu", pulse: false, raw: value };
      if (key === "WAITING" || key === "QUEUED") return { text: ar ? "بانتظار المراجعة" : "Waiting for review", cls: "off", pulse: true, raw: value };
      if (key === "LOADING" || key === "INITIALIZING") return { text: ar ? "جارٍ تحميل المراجع" : "Loading reviewer", cls: "off", pulse: true, raw: value };
      if (key === "REVIEWING" || key === "GENERATING") return { text: ar ? "يراجع الآن" : "Reviewing now", cls: "on", pulse: true, raw: value };
      if (key === "COMPLETE" || key === "COMPLETED") return { text: ar ? "اكتملت المراجعة" : "Review complete", cls: "on", pulse: false, raw: value };
      if (key === "DEFERRED") return { text: ar ? "مؤجل لحماية الذاكرة" : "Deferred (memory)", cls: "off", pulse: false, raw: value };
      if (key === "UNAVAILABLE" || key === "NOT_INSTALLED") return { text: ar ? "غير متاح" : "Unavailable", cls: "bad", pulse: false, raw: value };
      if (key === "ERROR" || key === "FAILED") return { text: ar ? "خطأ في المراجع" : "Reviewer error", cls: "bad", pulse: false, raw: value };
      return { text: value === "UNKNOWN" ? (ar ? "الحالة غير معروفة" : "Status unknown") : value, cls: "mu", pulse: false, raw: value };
    }
    if (/^(GENERATING|INFERENCE)$/.test(key)) return { text: ar ? "يولّد الآن" : "Generating", cls: "on", pulse: true, raw: value };
    if (key === "READY") return { text: ar ? "جاهز" : "Ready", cls: "on", pulse: false, raw: value };
    if (key === "RUNNING") return { text: ar ? "يعمل الآن" : "Running", cls: "on", pulse: true, raw: value };
    if (/STOPPING|CANCELLING|CANCELING/.test(key)) return { text: ar ? "جارٍ الإيقاف" : "Stopping", cls: "off", pulse: true, raw: value };
    if (/LOADING|INITIALIZ|PREPAR|VERIFYING|DOWNLOADING|IMPORTING/.test(key)) return { text: ar ? "جارٍ التحميل والتهيئة" : "Loading / preparing", cls: "off", pulse: true, raw: value };
    if (/NOT[_ -]?LOADED|UNLOADED|NOT[_ -]?READY|MISSING|NOT_INSTALLED/.test(key)) return { text: ar ? "غير محمّل" : "Not loaded", cls: "off", pulse: false, raw: value };
    if (/ERROR|FAIL|NOT_FOUND|UNAVAILABLE/.test(key)) return { text: ar ? "غير متاح" : "Unavailable", cls: "bad", pulse: false, raw: value };
    if (loaded) return { text: ar ? "محمّل — الحالة غير مؤكدة" : "Loaded · state unconfirmed", cls: "off", pulse: false, raw: value };
    return { text: value === "UNKNOWN" ? (ar ? "غير معروف" : "Unknown") : value, cls: "mu", pulse: false, raw: value };
  }
  function row(dot, title, sub, val, cls) {
    return '<div class="hl"><i class="st ' + dot + '"></i><div class="m"><b>' + title + "</b><small>" + sub + '</small></div><b class="num ' + (cls || "") + '">' + val + "</b></div>";
  }

  V.signals = {
    mount: function (root) {
      root.innerHTML =
        '<div class="seg" id="sg-seg" role="tablist"></div>' +
        '<div id="sg-p-all"></div><div id="sg-p-signals" style="display:none"><div class="sec"><div id="sg-hc"></div><div class="card" id="sg-cards"></div></div>' +
        '<div class="sec"><div id="sg-hf"></div><div class="card"><div id="sg-fl"></div><div class="field"><input id="sg-q" type="search" autocomplete="off" aria-label="' + Q.esc(Q.t("search")) + '" placeholder="' + Q.esc(Q.t("search")) + '" value="' + Q.esc(Q.S.sq) + '"></div><div id="sg-list" class="list"></div></div></div></div>' +
        '<div id="sg-p-model" style="display:none"></div><div id="sg-p-alerts" style="display:none"></div>';
      root.onclick = function (e) {
        var b = e.target.closest ? e.target.closest("[data-act]") : null;
        if (!b) return;
        var a = b.getAttribute("data-act"), v = b.getAttribute("data-v");
        if (a === "sgseg") { Q.S.sg = v; V.signals.update(); }
        if (a === "sf") { Q.S.sf = v; V.signals.update(); }
        if (a === "sgx") { Q.S.open[v] = !Q.S.open[v]; V.signals.update(); }
      };
      root.oninput = function (e) { if (e.target && e.target.id === "sg-q") { Q.S.sq = e.target.value || ""; V.signals.paintList(); } };
    },
    load: async function () {
      await Promise.all([
        Q.every("sig", 10000, async function () { Q.S.sig = await Q.api("/api/pro/signals"); }),
        Q.every("hist", 20000, async function () { Q.S.hist = await Q.api("/api/pro/history"); })
      ]);
    },
    update: function () {
      var s = Q.S.sig, ov = Q.S.ov, sys = Q.S.sys, seg = Q.S.sg;
      Q.paint("sg-seg", SEGS.map(function (x) {
        return '<button role="tab" aria-selected="' + (seg === x[0]) + '" class="' + (seg === x[0] ? "on" : "") + '" data-act="sgseg" data-v="' + x[0] + '">' + Q.t(x[1]) + "</button>";
      }).join(""));
      SEGS.forEach(function (x) { var el = Q.$("sg-p-" + x[0]); if (el) el.style.display = seg === x[0] ? "block" : "none"; });
      if (!s || !ov) { Q.paint(seg === "signals" ? "sg-cards" : "sg-p-" + seg, Q.wait()); return; }   // never overwrite the static search/filter markup
      if (seg === "all") V.signals.paintAll(s, ov, sys);
      if (seg === "signals") V.signals.paintSignals(s);
      if (seg === "model") V.signals.paintModel(ov, sys);
      if (seg === "alerts") V.signals.paintAlerts();
    },
    paintAll: function (s, ov, sys) {
      var st = ov.status || {}, ml = (sys && sys.ml) || {}, entries = s.filter(function (d) { return d.action !== "HOLD"; });
      var buy = 0, sell = 0, hold = 0, nod = 0;
      s.forEach(function (d) { var k = kind(d); if (k === "buy") buy++; else if (k === "sell") sell++; else { hold++; if (k === "nodata") nod++; } });
      var n = s.length || 1, comp = st.compass || {}, b = blockers(s), mx = b.length ? b[0][1] : 1;
      var mlState = !sys ? ["", Q.t("loading"), "..."] :
        !ml.available ? ["off", Q.t("ml_unavailable"), Q.t("na")] :
        !ml.present ? ["off", Q.t("ml_none"), Q.t("na")] :
        !ml.enabled ? ["off", Q.t("ml_disabled") + " · " + Q.t("ml_accuracy"), (ml.accuracy * 100).toFixed(1) + "%"] :
        !ml.valid ? ["off", Q.t("ml_off") + " · " + Q.t("ml_accuracy"), (ml.accuracy * 100).toFixed(1) + "%"] :
        ["on", (ml.retrain_due ? Q.t("ml_on") + " · " + Q.t("ml_retrain_due") : Q.t("ml_on")) + " · " + Q.t("ml_accuracy"), (ml.accuracy * 100).toFixed(1) + "%"];
      var nativeStatus = readQwenClient(sys), qwen = nativeStatus.qwen, client = nativeStatus.client, ar = Q.S.lang === "ar";
      var pModel = modelState(client.model_state, !!client.loaded, false, ar);
      var rModel = modelState(client.reviewer_state, false, true, ar);
      var pState = pModel.text, rState = rModel.text;
      var modelQuick = '<div class="sec"><div class="h"><b>' + (ar ? "\u0646\u0645\u0627\u0630\u062c \u0627\u0644\u062a\u062d\u0644\u064a\u0644 \u0627\u0644\u0645\u062d\u0644\u064a\u0629" : "Local analysis models") + '</b><span class="mu" style="font-size:11px">' + (qwen.enabled === false ? (ar ? "\u0645\u062a\u0648\u0642\u0641" : "Disabled") : qwen.enabled === true ? (ar ? "\u0645\u0641\u0639\u0651\u0644" : "Enabled") : client.native_bridge ? (ar ? "\u062c\u0633\u0631 \u0623\u0646\u062f\u0631\u0648\u064a\u062f \u0645\u062a\u0635\u0644" : "Android bridge connected") : (ar ? "\u0627\u0644\u062d\u0627\u0644\u0629 \u063a\u064a\u0631 \u0645\u062a\u0627\u062d\u0629" : "Status unavailable")) + '</span></div><div class="card model-stack">' +
        '<div class="model-card"><div class="model-mark gguf">' + Q.icon("cpu") + '</div><div class="model-meta"><b>Qwen3.5-2B</b><small>GGUF / Primary analysis</small></div><span class="sc ' + pModel.cls + (pModel.pulse ? ' live' : '') + '" role="status" aria-live="polite" title="' + Q.esc(pModel.raw) + '"><i class="dot"></i>' + Q.esc(pState) + '</span></div>' +
        '<div class="model-card"><div class="model-mark mlc">' + Q.icon("scan") + '</div><div class="model-meta"><b>Qwen3-0.6B</b><small>MLC / Internal review</small></div><span class="sc ' + rModel.cls + (rModel.pulse ? ' live' : '') + '" role="status" aria-live="polite" title="' + Q.esc(rModel.raw) + '"><i class="dot"></i>' + Q.esc(rState) + '</span></div></div></div>';
      var html = modelQuick +
        '<div class="sec">' + Q.head("cpu", Q.t("ai_status"), null) + '<div class="card">' +
        row(!Q.S.online ? "bad" : st.paused ? "off" : st.running ? "on" : "bad", Q.t("analysis"), Q.esc(st.paused ? Q.t("al_paused_x") : Q.t("analysis_x")), st.paused ? Q.t("paused") : st.running ? Q.t("running") : Q.t("offline")) +
        row(mlState[0], Q.t("ml"), Q.esc(mlState[1]), mlState[2]) +
        row("", Q.t("consensus"), Q.esc(Q.t("consensus_x")), Q.t("na"), "mu") +
        row(st.data_ok === false ? "bad" : "on", Q.t("data_q"), Q.esc(st.data_ok === false ? (st.data_reason || "") : Q.t("data_ok_x")), st.data_ok === false ? Q.t("al_data") : Q.t("ok"), st.data_ok === false ? "down" : "up") +
        "</div></div>" +
        '<div class="sec">' + Q.head("signals", Q.t("decision_mix"), "signals") + '<div class="card">' +
        (s.length ? C.arcs([{ pct: buy / n * 100, color: "#d6ff1f" }, { pct: sell / n * 100, color: "#ff6b6b" }, { pct: hold / n * 100, color: "#9a9a9a" }], Q.t("decision_mix")) +
          '<div class="legend"><span><i style="background:#d6ff1f"></i>BUY ' + buy + '</span><span><i style="background:#ff6b6b"></i>SELL ' + sell + '</span><span><i style="background:#9a9a9a"></i>HOLD ' + hold + "</span></div>" +
          '<div class="kv">' + kvr(Q.t("decisions"), s.length) + kvr(Q.t("entry_rate"), (entries.length / n * 100).toFixed(1) + "%") + kvr(Q.t("hold_nodata"), nod, nod ? "wa" : "") + kvr(Q.t("hold_rules"), hold - nod) + "</div>"
          : Q.empty("signals", Q.t("no_signals"))) + "</div></div>" +
        '<div class="sec">' + Q.head("scan", Q.t("conditions"), "markets") + '<div class="card"><div class="chips">' + ["spot", "futures"].map(function (x) {
          var c = comp[x] || "", k = c === "BULLISH" ? "up" : c === "BEARISH" ? "down" : "flat";
          return '<span class="chip ' + k + '">' + x + " &middot; " + Q.esc(c ? Q.t(c.toLowerCase()) : Q.t("na")) + "</span>";
        }).join("") + "</div>" + (ov.breadth == null ? "" : '<div class="meter"><div class="row"><span>' + Q.t("breadth") + '</span><span class="num mu">' + Q.n(ov.breadth, 0) + "%</span></div>" + C.bar(ov.breadth, ov.breadth > 60 ? COL.lime : ov.breadth < 40 ? COL.dn : COL.wa) + "</div>") +
        '<div class="mu" style="font-size:12px;margin:10px 0 4px">' + Q.t("top_blockers") + "</div>" +
        (b.length ? b.map(function (x) { return '<div class="brow"><span class="n" title="' + Q.esc(x[0]) + '">' + Q.esc(x[0]) + "</span>" + C.bar(x[1] / mx * 100, "#ffffff") + '<span class="c num">' + x[1] + "</span></div>"; }).join("") : '<div class="mu" style="padding:8px 0">' + Q.t("all_clear") + "</div>") +
        "</div></div>" +
        '<div class="sec">' + Q.head("signals", Q.t("latest_signals"), "signals") + '<div class="card">' + (entries.length ? entries.slice(0, 3).map(card).join("") : Q.empty("signals", Q.t("no_entries"))) + "</div></div>";
      Q.paint("sg-p-all", html);
    },
    paintSignals: function (s) {
      var entries = s.filter(function (d) { return d.action !== "HOLD"; });
      Q.paint("sg-hc", Q.head("signals", Q.t("trading_signals") + " (" + entries.length + ")", null));
      Q.paint("sg-cards", entries.length ? entries.slice(0, 30).map(card).join("") : Q.empty("signals", Q.t("no_entries")));
      Q.paint("sg-hf", Q.head("history", Q.t("feed"), null));
      Q.paint("sg-fl", '<div class="chips" style="margin-bottom:8px">' + [["all", "f_all"], ["entries", "f_entries"], ["blocked", "f_blocked"], ["nodata", "f_nodata"]].map(function (f) {
        return '<button class="chip' + (Q.S.sf === f[0] ? " on" : "") + '" data-act="sf" data-v="' + f[0] + '">' + Q.t(f[1]) + "</button>";
      }).join("") + "</div>");
      V.signals.paintList();
    },
    paintList: function () {
      var s = Q.S.sig || [], q = Q.S.sq.trim().toUpperCase();
      var rows = s.filter(function (d) {
        var k = kind(d);
        if (Q.S.sf === "entries" && d.action === "HOLD") return false;
        if (Q.S.sf === "blocked" && k !== "hold") return false;
        if (Q.S.sf === "nodata" && k !== "nodata") return false;
        return !q || String(d.symbol).toUpperCase().indexOf(q) >= 0;
      }).slice(0, 80);
      Q.paint("sg-list", rows.length ? rows.map(function (d) {
        var k = kind(d);
        return '<div class="it"><div class="m"><b>' + Q.esc(String(d.symbol).replace("USDT", "")) + ' <span class="tag ' + k + '">' + (k === "nodata" ? Q.t("nodata_tag") : Q.esc(d.action)) + '</span> <span class="tag src">' + Q.esc(d.source) +
          "</span></b><small>" + Q.esc(d.reason) + '</small></div><div class="e num mu">' + Q.n(d.score, 0) + "<small>" + Q.ago(d.t) + "</small></div></div>";
      }).join("") : Q.empty("search", Q.t("no_signals")));
    },
    paintModel: function (ov, sys) {
      if (!sys) { Q.paint("sg-p-model", Q.wait()); return; }
      var ml = sys.ml || {}, names = Object.keys(sys.strategies || {}), edge = ml.present ? (ml.accuracy - ml.baseline) * 100 : 0;
      var nativeStatus = readQwenClient(sys), qwen = nativeStatus.qwen, client = nativeStatus.client;
      var ar = Q.S.lang === "ar";
      function modelCard(mark, title, kind, state, detail, review) {
        return '<div class="model-card"><div class="model-mark ' + kind + '">' + mark + '</div><div class="model-meta"><b>' + title + '</b><small>' + detail + '</small>' +
          (review ? '<small>' + (ar ? "آخر مراجعة: " : "Last review: ") + Q.esc(review) + '</small>' : '') +
          '</div><span class="sc ' + state.cls + (state.pulse ? ' live' : '') + '" role="status" aria-live="polite" title="' + Q.esc(state.raw || state.text) + '"><i class="dot"></i>' + Q.esc(state.text) + '</span></div>';
      }
      var primaryState = modelState(client.model_state, !!client.loaded, false, ar);
      var reviewerState = modelState(client.reviewer_state, false, true, ar);
      var modelCards = '<div class="sec"><div class="h"><b>' + (ar ? "محركات النماذج المحلية" : "Local model engines") + '</b><span class="mu" style="font-size:11px">' +
        (qwen.enabled === true ? (ar ? "مفعّل" : "Enabled") : qwen.enabled === false ? (ar ? "متوقف" : "Disabled") : client.native_bridge ? (ar ? "جسر أندرويد متصل" : "Android bridge connected") : (ar ? "الحالة غير متاحة" : "Status unavailable")) + '</span></div><div class="card model-stack">' +
        modelCard(Q.icon("cpu"), "Qwen3.5-2B", "gguf", primaryState, "GGUF / " + (client.transport || "Android JNI"), "") +
        modelCard(Q.icon("scan"), "Qwen3-0.6B", "mlc", reviewerState, "MLC / " + (client.reviewer_state || (ar ? "بانتظار الحالة" : "Waiting for status")), client.reviewer_status && client.reviewer_status !== "NOT_RUN" ? client.reviewer_status : "") +
        (client.last_error ? '<small class="model-error">' + Q.esc(client.last_error) + '</small>' : '') +
        '</div></div>';
      var mlLabel = !ml.available ? Q.t("ml_unavailable") : !ml.present ? Q.t("ml_none") :
        !ml.enabled ? Q.t("ml_disabled") : !ml.valid ? Q.t("ml_off") :
        ml.retrain_due ? Q.t("ml_on") + " · " + Q.t("ml_retrain_due") : Q.t("ml_on");
      Q.paint("sg-p-model", modelCards +
        '<div class="sec">' + Q.head("cpu", Q.t("ml"), null) + '<div class="card"><div class="h"><span class="mu" style="font-size:12.5px">' + Q.esc(mlLabel) + "</span>" +
        '<span class="sc ' + (ml.active ? "on" : "off") + '"><i class="dot"></i>' + (ml.active ? "ON" : "OFF") + "</span></div>" +
        (ml.present ? '<div class="kv">' + kvr(Q.t("ml_accuracy"), (ml.accuracy * 100).toFixed(1) + "%") + kvr(Q.t("baseline"), (ml.baseline * 100).toFixed(1) + "%") + kvr(Q.t("edge"), Q.sg(edge, 1) + " pp", Q.cls(edge)) +
          kvr(Q.t("ml_test_samples"), ml.test_rows) + kvr(Q.t("samples"), ml.rows) +
          kvr(Q.t("ml_z"), ml.z_score == null ? "-" : Q.n(ml.z_score, 2)) +
          kvr(Q.t("age"), ml.age_hours == null ? "-" : ml.age_hours.toFixed(1) + Q.t("hours")) +
          kvr(Q.t("ml_validation"), Q.esc(ml.validation_method || "-")) +
          kvr(Q.t("ml_retrain_due"), ml.retrain_due ? Q.t("due") : Q.t("not_due")) + "</div>" +
          '<div class="mu" style="font-size:11px;margin-top:8px">' + Q.esc(Q.t("ml_caveat")) + "</div>" : "") + "</div></div>" +
        '<div class="sec">' + Q.head("positions", Q.t("strategies"), null) + '<div class="card"><div class="chips">' + names.map(function (n) {
          return '<span class="chip ' + (sys.strategies[n] ? "up" : "down") + '">' + Q.esc(n) + " &middot; " + (sys.strategies[n] ? Q.t("healthy") : Q.t("paused_s")) + "</span>";
        }).join("") + "</div>" + '<div class="kv">' + kvr(Q.t("auto_active"), sys.auto && sys.auto.strategy ? Q.esc(sys.auto.strategy) + " " + Q.esc(sys.auto.rsi) + "/" + Q.esc(sys.auto.ema) : "-") + kvr(Q.t("symbols"), sys.symbols) + kvr(Q.t("scan_every"), sys.scan_every + Q.t("sec")) + "</div></div></div>");
    },
    paintAlerts: function () {
      var a = Q.alerts();
      Q.paint("sg-p-alerts", '<div class="sec">' + Q.head("bell", Q.t("notifications"), null) + '<div class="card">' + (a.length ? a.map(function (x) {
        return '<div class="al"><span class="st ' + (x.k === "bad" ? "bad" : x.k === "warn" ? "off" : "") + '" style="margin-top:5px"></span><div><b>' + Q.esc(x.t) + "</b><small>" + Q.esc(x.x) + "</small></div></div>";
      }).join("") : Q.empty("check", Q.t("all_clear_n"))) + "</div></div>");
    }
  };
  (window.__mods = window.__mods || []).push("signals");
})();
