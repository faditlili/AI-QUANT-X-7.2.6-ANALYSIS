"use strict";
(function () {
  var need = ["i18n", "core", "charts", "overview", "markets", "trades", "signals", "tools", "more"];
  var have = window.__mods || [];
  var miss = need.filter(function (m) { return have.indexOf(m) < 0; });
  var list = miss.map(function (m) { return "pro_" + m + ".js"; });
  var cssOk = getComputedStyle(document.documentElement).getPropertyValue("--end").trim() === "1";
  if (!cssOk) list.push("pro.css");
  if (list.length || !window.Q) {
    var b = document.getElementById("boot");
    b.style.display = "block";
    b.textContent = "Missing or incomplete files: " + list.join(", ");
    return;
  }
  window.Q.start();
})();
