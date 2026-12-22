package com.aiquantx.network;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: NetworkMonitor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nR\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/aiquantx/network/NetworkMonitor;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "manager", "Landroid/net/ConnectivityManager;", "kotlin.jvm.PlatformType", "observe", "Lkotlinx/coroutines/flow/Flow;", "Lcom/aiquantx/network/NetworkState;", "network"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class NetworkMonitor {
    private final ConnectivityManager manager;

    public NetworkMonitor(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.manager = (ConnectivityManager) context.getSystemService(ConnectivityManager.class);
    }

    /* JADX INFO: renamed from: com.aiquantx.network.NetworkMonitor$observe$1, reason: invalid class name */
    /* JADX INFO: compiled from: NetworkMonitor.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lcom/aiquantx/network/NetworkState;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.aiquantx.network.NetworkMonitor$observe$1", f = "NetworkMonitor.kt", i = {0, 0}, l = {30}, m = "invokeSuspend", n = {"$this$callbackFlow", "callback"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<ProducerScope<? super NetworkState>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = NetworkMonitor.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ProducerScope<? super NetworkState> producerScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [com.aiquantx.network.NetworkMonitor$observe$1$callback$1, java.lang.Object] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            final ProducerScope $this$callbackFlow = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    final NetworkMonitor networkMonitor = NetworkMonitor.this;
                    final ?? r2 = new ConnectivityManager.NetworkCallback() { // from class: com.aiquantx.network.NetworkMonitor$observe$1$callback$1
                        @Override // android.net.ConnectivityManager.NetworkCallback
                        public void onAvailable(Network network) {
                            Intrinsics.checkNotNullParameter(network, "network");
                            NetworkMonitor.AnonymousClass1.invokeSuspend$snapshot(networkMonitor, $this$callbackFlow);
                        }

                        @Override // android.net.ConnectivityManager.NetworkCallback
                        public void onLost(Network network) {
                            Intrinsics.checkNotNullParameter(network, "network");
                            NetworkMonitor.AnonymousClass1.invokeSuspend$snapshot(networkMonitor, $this$callbackFlow);
                        }

                        @Override // android.net.ConnectivityManager.NetworkCallback
                        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
                            Intrinsics.checkNotNullParameter(network, "network");
                            Intrinsics.checkNotNullParameter(networkCapabilities, "networkCapabilities");
                            NetworkMonitor.AnonymousClass1.invokeSuspend$snapshot(networkMonitor, $this$callbackFlow);
                        }
                    };
                    NetworkMonitor.this.manager.registerDefaultNetworkCallback((ConnectivityManager.NetworkCallback) r2);
                    invokeSuspend$snapshot(NetworkMonitor.this, $this$callbackFlow);
                    final NetworkMonitor networkMonitor2 = NetworkMonitor.this;
                    this.L$0 = SpillingKt.nullOutSpilledVariable($this$callbackFlow);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(r2);
                    this.label = 1;
                    if (ProduceKt.awaitClose($this$callbackFlow, new Function0() { // from class: com.aiquantx.network.NetworkMonitor$observe$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NetworkMonitor.AnonymousClass1.invokeSuspend$lambda$1(networkMonitor2, r2);
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$snapshot(NetworkMonitor this$0, ProducerScope<? super NetworkState> producerScope) {
            Network network = this$0.manager.getActiveNetwork();
            NetworkCapabilities caps = network != null ? this$0.manager.getNetworkCapabilities(network) : null;
            Set $this$invokeSuspend_u24snapshot_u24lambda_u240 = SetsKt.createSetBuilder();
            if (caps != null && caps.hasTransport(1)) {
                $this$invokeSuspend_u24snapshot_u24lambda_u240.add("Wi-Fi");
            }
            if (caps != null && caps.hasTransport(0)) {
                $this$invokeSuspend_u24snapshot_u24lambda_u240.add("Mobile data");
            }
            if (caps != null && caps.hasTransport(3)) {
                $this$invokeSuspend_u24snapshot_u24lambda_u240.add("Ethernet");
            }
            Set transports = SetsKt.build($this$invokeSuspend_u24snapshot_u24lambda_u240);
            producerScope.mo9880trySendJP2dKIU(new NetworkState(caps != null && caps.hasCapability(12), transports));
        }

        static final Unit invokeSuspend$lambda$1(NetworkMonitor this$0, NetworkMonitor$observe$1$callback$1 $callback) {
            this$0.manager.unregisterNetworkCallback($callback);
            return Unit.INSTANCE;
        }
    }

    public final Flow<NetworkState> observe() {
        return FlowKt.callbackFlow(new AnonymousClass1(null));
    }
}
