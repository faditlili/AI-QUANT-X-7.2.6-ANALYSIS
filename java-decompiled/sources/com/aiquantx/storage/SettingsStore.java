package com.aiquantx.storage;

import android.content.Context;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.Preferences;
import androidx.datastore.preferences.core.PreferencesKeys;
import androidx.datastore.preferences.core.PreferencesKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: SettingsStore.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001eB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010\u0011J\u0016\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0086@¢\u0006\u0002\u0010\u0015J\u0016\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0018H\u0086@¢\u0006\u0002\u0010\u0019J\u0016\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0018H\u0086@¢\u0006\u0002\u0010\u0019J\u0016\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\bH\u0086@¢\u0006\u0002\u0010\u001dR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001f"}, d2 = {"Lcom/aiquantx/storage/SettingsStore;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "settings", "Lkotlinx/coroutines/flow/Flow;", "Lcom/aiquantx/storage/AppSettings;", "getSettings", "()Lkotlinx/coroutines/flow/Flow;", "contextTokenFlow", "", "getContextTokenFlow", "setContextTokens", "", "value", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setSelectedModel", "modelId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setKeepScreenOnDuringInference", "enabled", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setDiagnosticsEnabled", "restore", "snapshot", "(Lcom/aiquantx/storage/AppSettings;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Keys", "storage"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class SettingsStore {
    private final Context context;
    private final Flow<Integer> contextTokenFlow;
    private final Flow<AppSettings> settings;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: SettingsStore.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/aiquantx/storage/SettingsStore$Keys;", "", "<init>", "()V", "contextTokens", "Landroidx/datastore/preferences/core/Preferences$Key;", "", "getContextTokens", "()Landroidx/datastore/preferences/core/Preferences$Key;", "selectedModel", "", "getSelectedModel", "keepScreenOn", "", "getKeepScreenOn", "diagnostics", "getDiagnostics", "storage"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    static final class Keys {
        public static final Keys INSTANCE = new Keys();
        private static final Preferences.Key<Integer> contextTokens = PreferencesKeys.intKey("context_tokens");
        private static final Preferences.Key<String> selectedModel = PreferencesKeys.stringKey("selected_model_id");
        private static final Preferences.Key<Boolean> keepScreenOn = PreferencesKeys.booleanKey("keep_screen_on_during_inference");
        private static final Preferences.Key<Boolean> diagnostics = PreferencesKeys.booleanKey("diagnostics_enabled");

        private Keys() {
        }

        public final Preferences.Key<Integer> getContextTokens() {
            return contextTokens;
        }

        public final Preferences.Key<String> getSelectedModel() {
            return selectedModel;
        }

        public final Preferences.Key<Boolean> getKeepScreenOn() {
            return keepScreenOn;
        }

        public final Preferences.Key<Boolean> getDiagnostics() {
            return diagnostics;
        }
    }

    public SettingsStore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        final Flow $this$map$iv = SettingsStoreKt.getDataStore(this.context).getData();
        this.settings = new Flow<AppSettings>() { // from class: com.aiquantx.storage.SettingsStore$special$$inlined$map$1

            /* JADX INFO: renamed from: com.aiquantx.storage.SettingsStore$special$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.aiquantx.storage.SettingsStore$special$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
                @DebugMetadata(c = "com.aiquantx.storage.SettingsStore$special$$inlined$map$1$2", f = "SettingsStore.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0018  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object value, Continuation $completion) {
                    AnonymousClass1 anonymousClass1;
                    if ($completion instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) $completion;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1($completion);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1($completion);
                    }
                    Object $result = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (anonymousClass1.label) {
                        case 0:
                            ResultKt.throwOnFailure($result);
                            FlowCollector $this$map_u24lambda_u245 = this.$this_unsafeFlow;
                            Continuation $completion2 = anonymousClass1;
                            Preferences prefs = (Preferences) value;
                            Integer num = (Integer) prefs.get(SettingsStore.Keys.INSTANCE.getContextTokens());
                            int iCoerceIn = RangesKt.coerceIn(num != null ? num.intValue() : 2048, 512, 2048);
                            Boolean bool = (Boolean) prefs.get(SettingsStore.Keys.INSTANCE.getKeepScreenOn());
                            boolean zBooleanValue = bool != null ? bool.booleanValue() : true;
                            Boolean bool2 = (Boolean) prefs.get(SettingsStore.Keys.INSTANCE.getDiagnostics());
                            AppSettings appSettings = new AppSettings(iCoerceIn, "QWEN_3_5_2B", zBooleanValue, bool2 != null ? bool2.booleanValue() : true);
                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(value);
                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable($completion2);
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(value);
                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable($this$map_u24lambda_u245);
                            anonymousClass1.I$0 = 0;
                            anonymousClass1.label = 1;
                            if ($this$map_u24lambda_u245.emit(appSettings, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            break;
                        case 1:
                            int i = anonymousClass1.I$0;
                            Object obj = anonymousClass1.L$2;
                            Object obj2 = anonymousClass1.L$0;
                            ResultKt.throwOnFailure($result);
                            break;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super AppSettings> flowCollector, Continuation $completion) {
                Object objCollect = $this$map$iv.collect(new AnonymousClass2(flowCollector), $completion);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
        final Flow<AppSettings> flow = this.settings;
        this.contextTokenFlow = new Flow<Integer>() { // from class: com.aiquantx.storage.SettingsStore$special$$inlined$map$2

            /* JADX INFO: renamed from: com.aiquantx.storage.SettingsStore$special$$inlined$map$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.aiquantx.storage.SettingsStore$special$$inlined$map$2$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
                @DebugMetadata(c = "com.aiquantx.storage.SettingsStore$special$$inlined$map$2$2", f = "SettingsStore.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object value, Continuation $completion) {
                    AnonymousClass1 $completion2;
                    if ($completion instanceof AnonymousClass1) {
                        $completion2 = (AnonymousClass1) $completion;
                        if (($completion2.label & Integer.MIN_VALUE) != 0) {
                            $completion2.label -= Integer.MIN_VALUE;
                        } else {
                            $completion2 = new AnonymousClass1($completion);
                        }
                    } else {
                        $completion2 = new AnonymousClass1($completion);
                    }
                    Object $result = $completion2.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch ($completion2.label) {
                        case 0:
                            ResultKt.throwOnFailure($result);
                            FlowCollector $this$map_u24lambda_u245 = this.$this_unsafeFlow;
                            AppSettings it = (AppSettings) value;
                            Integer numBoxInt = Boxing.boxInt(it.getContextTokens());
                            $completion2.L$0 = SpillingKt.nullOutSpilledVariable(value);
                            $completion2.L$1 = SpillingKt.nullOutSpilledVariable($completion2);
                            $completion2.L$2 = SpillingKt.nullOutSpilledVariable(value);
                            $completion2.L$3 = SpillingKt.nullOutSpilledVariable($this$map_u24lambda_u245);
                            $completion2.I$0 = 0;
                            $completion2.label = 1;
                            if ($this$map_u24lambda_u245.emit(numBoxInt, $completion2) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            break;
                        case 1:
                            int i = $completion2.I$0;
                            Object obj = $completion2.L$2;
                            Object value2 = $completion2.L$0;
                            ResultKt.throwOnFailure($result);
                            break;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Integer> flowCollector, Continuation $completion) {
                Object objCollect = flow.collect(new AnonymousClass2(flowCollector), $completion);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
    }

    public final Flow<AppSettings> getSettings() {
        return this.settings;
    }

    public final Flow<Integer> getContextTokenFlow() {
        return this.contextTokenFlow;
    }

    /* JADX INFO: renamed from: com.aiquantx.storage.SettingsStore$setContextTokens$3, reason: invalid class name */
    /* JADX INFO: compiled from: SettingsStore.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.aiquantx.storage.SettingsStore$setContextTokens$3", f = "SettingsStore.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $value;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(int i, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$value = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$value, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            MutablePreferences it = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    it.set(Keys.INSTANCE.getContextTokens(), Boxing.boxInt(this.$value));
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object setContextTokens(int value, Continuation<? super Unit> continuation) {
        boolean z = false;
        if (512 <= value && value < 2049) {
            z = true;
        }
        if (!z) {
            throw new IllegalArgumentException("Context must be between 512 and 2048 tokens".toString());
        }
        Object objEdit = PreferencesKt.edit(SettingsStoreKt.getDataStore(this.context), new AnonymousClass3(value, null), continuation);
        return objEdit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEdit : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.aiquantx.storage.SettingsStore$setSelectedModel$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SettingsStore.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.aiquantx.storage.SettingsStore$setSelectedModel$3", f = "SettingsStore.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C04373 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $modelId;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04373(String str, Continuation<? super C04373> continuation) {
            super(2, continuation);
            this.$modelId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04373 c04373 = new C04373(this.$modelId, continuation);
            c04373.L$0 = obj;
            return c04373;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super Unit> continuation) {
            return ((C04373) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            MutablePreferences it = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    it.set(Keys.INSTANCE.getSelectedModel(), this.$modelId);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object setSelectedModel(String modelId, Continuation<? super Unit> continuation) {
        if (!Intrinsics.areEqual(modelId, "QWEN_3_5_2B")) {
            throw new IllegalArgumentException("Only Qwen3.5-2B is supported".toString());
        }
        Object objEdit = PreferencesKt.edit(SettingsStoreKt.getDataStore(this.context), new C04373(modelId, null), continuation);
        return objEdit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEdit : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.aiquantx.storage.SettingsStore$setKeepScreenOnDuringInference$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SettingsStore.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.aiquantx.storage.SettingsStore$setKeepScreenOnDuringInference$2", f = "SettingsStore.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C04362 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $enabled;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04362(boolean z, Continuation<? super C04362> continuation) {
            super(2, continuation);
            this.$enabled = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04362 c04362 = new C04362(this.$enabled, continuation);
            c04362.L$0 = obj;
            return c04362;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super Unit> continuation) {
            return ((C04362) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            MutablePreferences it = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    it.set(Keys.INSTANCE.getKeepScreenOn(), Boxing.boxBoolean(this.$enabled));
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object setKeepScreenOnDuringInference(boolean enabled, Continuation<? super Unit> continuation) {
        Object objEdit = PreferencesKt.edit(SettingsStoreKt.getDataStore(this.context), new C04362(enabled, null), continuation);
        return objEdit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEdit : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.aiquantx.storage.SettingsStore$setDiagnosticsEnabled$2, reason: invalid class name */
    /* JADX INFO: compiled from: SettingsStore.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.aiquantx.storage.SettingsStore$setDiagnosticsEnabled$2", f = "SettingsStore.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $enabled;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(boolean z, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$enabled = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$enabled, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            MutablePreferences it = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    it.set(Keys.INSTANCE.getDiagnostics(), Boxing.boxBoolean(this.$enabled));
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object setDiagnosticsEnabled(boolean enabled, Continuation<? super Unit> continuation) {
        Object objEdit = PreferencesKt.edit(SettingsStoreKt.getDataStore(this.context), new AnonymousClass2(enabled, null), continuation);
        return objEdit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEdit : Unit.INSTANCE;
    }

    public final Object restore(AppSettings snapshot, Continuation<? super Unit> continuation) {
        int contextTokens = snapshot.getContextTokens();
        boolean z = false;
        if (512 <= contextTokens && contextTokens < 2049) {
            z = true;
        }
        if (!z) {
            throw new IllegalArgumentException("Context must be between 512 and 2048 tokens".toString());
        }
        if (!Intrinsics.areEqual(snapshot.getSelectedModelId(), "QWEN_3_5_2B")) {
            throw new IllegalArgumentException("Only Qwen3.5-2B is supported".toString());
        }
        Object objEdit = PreferencesKt.edit(SettingsStoreKt.getDataStore(this.context), new AnonymousClass4(snapshot, null), continuation);
        return objEdit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEdit : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.aiquantx.storage.SettingsStore$restore$4, reason: invalid class name */
    /* JADX INFO: compiled from: SettingsStore.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "prefs", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.aiquantx.storage.SettingsStore$restore$4", f = "SettingsStore.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        final /* synthetic */ AppSettings $snapshot;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(AppSettings appSettings, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$snapshot = appSettings;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.$snapshot, continuation);
            anonymousClass4.L$0 = obj;
            return anonymousClass4;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            MutablePreferences prefs = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    prefs.set(Keys.INSTANCE.getContextTokens(), Boxing.boxInt(this.$snapshot.getContextTokens()));
                    prefs.set(Keys.INSTANCE.getSelectedModel(), this.$snapshot.getSelectedModelId());
                    prefs.set(Keys.INSTANCE.getKeepScreenOn(), Boxing.boxBoolean(this.$snapshot.getKeepScreenOnDuringInference()));
                    prefs.set(Keys.INSTANCE.getDiagnostics(), Boxing.boxBoolean(this.$snapshot.getDiagnosticsEnabled()));
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }
}
