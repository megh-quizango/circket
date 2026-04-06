package androidx.core.os;

import android.content.Context;
import android.os.ProfilingManager;
import android.os.ProfilingResult;
import androidx.annotation.RequiresApi;
import androidx.core.os.Profiling;
import com.bumptech.glide.d;
import d9.r0;
import ga.i;
import ga.w;
import ha.m;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import k9.e;
import k9.j;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class Profiling {
    private static final String KEY_BUFFER_FILL_POLICY = "KEY_BUFFER_FILL_POLICY";
    private static final String KEY_DURATION_MS = "KEY_DURATION_MS";
    private static final String KEY_FREQUENCY_HZ = "KEY_FREQUENCY_HZ";
    private static final String KEY_SAMPLING_INTERVAL_BYTES = "KEY_SAMPLING_INTERVAL_BYTES";
    private static final String KEY_SIZE_KB = "KEY_SIZE_KB";
    private static final String KEY_TRACK_JAVA_ALLOCATIONS = "KEY_TRACK_JAVA_ALLOCATIONS";
    private static final int VALUE_BUFFER_FILL_POLICY_DISCARD = 1;
    private static final int VALUE_BUFFER_FILL_POLICY_RING_BUFFER = 2;

    /* JADX INFO: renamed from: androidx.core.os.Profiling$registerForAllProfilingResults$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @e(c = "androidx.core.os.Profiling$registerForAllProfilingResults$1", f = "Profiling.kt", l = {79}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends j implements s9.e {
        final /* synthetic */ Context $context;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: androidx.core.os.Profiling$registerForAllProfilingResults$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        public static final class AnonymousClass2 extends t implements s9.a {
            final /* synthetic */ Consumer<ProfilingResult> $listener;
            final /* synthetic */ ProfilingManager $service;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(ProfilingManager profilingManager, Consumer<ProfilingResult> consumer) {
                super(0);
                this.$service = profilingManager;
                this.$listener = consumer;
            }

            @Override // s9.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m7114invoke();
                return r0.f1833a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m7114invoke() {
                this.$service.unregisterForAllProfilingResults(this.$listener);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Context context, i9.e<? super AnonymousClass1> eVar) {
            super(2, eVar);
            this.$context = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public static final void invokeSuspend$lambda$0(w wVar, ProfilingResult result) {
            s.f(result, "result");
            ((i) wVar).h(result);
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$context, eVar);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // s9.e
        public final Object invoke(w wVar, i9.e<? super r0> eVar) {
            return ((AnonymousClass1) create(wVar, eVar)).invokeSuspend(r0.f1833a);
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [androidx.core.os.a, java.util.function.Consumer] */
        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            j9.a aVar = j9.a.f2417j;
            int i10 = this.label;
            if (i10 == 0) {
                d.p0(obj);
                final w wVar = (w) this.L$0;
                ?? r1 = new Consumer() { // from class: androidx.core.os.a
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj2) {
                        Profiling.AnonymousClass1.invokeSuspend$lambda$0(wVar, (ProfilingResult) obj2);
                    }
                };
                ProfilingManager profilingManagerL = androidx.compose.ui.platform.i.l(this.$context.getSystemService(androidx.compose.ui.platform.i.m()));
                profilingManagerL.registerForAllProfilingResults(new b(), r1);
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(profilingManagerL, r1);
                this.label = 1;
                if (d.f(wVar, anonymousClass2, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                d.p0(obj);
            }
            return r0.f1833a;
        }
    }

    @RequiresApi(api = 35)
    public static final ha.j registerForAllProfilingResults(Context context) {
        s.g(context, "context");
        return m.d(new AnonymousClass1(context, null));
    }

    @RequiresApi(api = 35)
    public static final void requestProfiling(Context context, ProfilingRequest profilingRequest, Executor executor, Consumer<ProfilingResult> consumer) {
        s.g(context, "context");
        s.g(profilingRequest, "profilingRequest");
        androidx.compose.ui.platform.i.l(context.getSystemService(androidx.compose.ui.platform.i.m())).requestProfiling(profilingRequest.getProfilingType(), profilingRequest.getParams(), profilingRequest.getTag(), profilingRequest.getCancellationSignal(), executor, consumer);
    }

    @RequiresApi(api = 35)
    public static final void unregisterForAllProfilingResults(Context context, Consumer<ProfilingResult> listener) {
        s.g(context, "context");
        s.g(listener, "listener");
        androidx.compose.ui.platform.i.l(context.getSystemService(androidx.compose.ui.platform.i.m())).unregisterForAllProfilingResults(listener);
    }

    @RequiresApi(api = 35)
    public static final void registerForAllProfilingResults(Context context, Executor executor, Consumer<ProfilingResult> listener) {
        s.g(context, "context");
        s.g(executor, "executor");
        s.g(listener, "listener");
        androidx.compose.ui.platform.i.l(context.getSystemService(androidx.compose.ui.platform.i.m())).registerForAllProfilingResults(executor, listener);
    }
}
