package androidx.compose.ui.platform;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.snapshots.Snapshot;
import d9.r0;
import ea.c0;
import ea.f0;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class GlobalSnapshotManager {
    public static final GlobalSnapshotManager INSTANCE = new GlobalSnapshotManager();
    private static final AtomicBoolean started = new AtomicBoolean(false);
    private static final AtomicBoolean sent = new AtomicBoolean(false);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: androidx.compose.ui.platform.GlobalSnapshotManager$ensureStarted$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @k9.e(c = "androidx.compose.ui.platform.GlobalSnapshotManager$ensureStarted$1", f = "GlobalSnapshotManager.android.kt", l = {67}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends k9.j implements s9.e {
        final /* synthetic */ ga.h $channel;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ga.h hVar, i9.e<? super AnonymousClass1> eVar) {
            super(2, eVar);
            this.$channel = hVar;
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            return new AnonymousClass1(this.$channel, eVar);
        }

        @Override // s9.e
        public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
            return ((AnonymousClass1) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x0038 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0041 A[Catch: all -> 0x0016, TRY_LEAVE, TryCatch #0 {all -> 0x0016, blocks: (B:6:0x0012, B:17:0x0039, B:19:0x0041, B:14:0x0029, B:13:0x0025), top: B:32:0x0006 }] */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0058  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0036 -> B:17:0x0039). Please report as a decompilation issue!!! */
        @Override // k9.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                j9.a r0 = j9.a.f2417j
                int r1 = r6.label
                r2 = 0
                r3 = 1
                if (r1 == 0) goto L20
                if (r1 != r3) goto L18
                java.lang.Object r1 = r6.L$1
                ga.j r1 = (ga.j) r1
                java.lang.Object r4 = r6.L$0
                ga.y r4 = (ga.y) r4
                com.bumptech.glide.d.p0(r7)     // Catch: java.lang.Throwable -> L16
                goto L39
            L16:
                r7 = move-exception
                goto L5e
            L18:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L20:
                com.bumptech.glide.d.p0(r7)
                ga.h r4 = r6.$channel
                ga.j r7 = r4.iterator()     // Catch: java.lang.Throwable -> L16
            L29:
                r6.L$0 = r4     // Catch: java.lang.Throwable -> L16
                r6.L$1 = r7     // Catch: java.lang.Throwable -> L16
                r6.label = r3     // Catch: java.lang.Throwable -> L16
                r1 = r7
                ga.c$a r1 = (ga.c.a) r1     // Catch: java.lang.Throwable -> L16
                java.lang.Object r7 = r1.a(r6)     // Catch: java.lang.Throwable -> L16
                if (r7 != r0) goto L39
                return r0
            L39:
                java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Throwable -> L16
                boolean r7 = r7.booleanValue()     // Catch: java.lang.Throwable -> L16
                if (r7 == 0) goto L58
                r7 = r1
                ga.c$a r7 = (ga.c.a) r7     // Catch: java.lang.Throwable -> L16
                java.lang.Object r1 = r7.c()     // Catch: java.lang.Throwable -> L16
                d9.r0 r1 = (d9.r0) r1     // Catch: java.lang.Throwable -> L16
                java.util.concurrent.atomic.AtomicBoolean r1 = androidx.compose.ui.platform.GlobalSnapshotManager.access$getSent$p()     // Catch: java.lang.Throwable -> L16
                r5 = 0
                r1.set(r5)     // Catch: java.lang.Throwable -> L16
                androidx.compose.runtime.snapshots.Snapshot$Companion r1 = androidx.compose.runtime.snapshots.Snapshot.Companion     // Catch: java.lang.Throwable -> L16
                r1.sendApplyNotifications()     // Catch: java.lang.Throwable -> L16
                goto L29
            L58:
                r4.cancel(r2)
                d9.r0 r7 = d9.r0.f1833a
                return r7
            L5e:
                throw r7     // Catch: java.lang.Throwable -> L5f
            L5f:
                r0 = move-exception
                boolean r1 = r7 instanceof java.util.concurrent.CancellationException
                if (r1 == 0) goto L67
                r2 = r7
                java.util.concurrent.CancellationException r2 = (java.util.concurrent.CancellationException) r2
            L67:
                if (r2 != 0) goto L6f
                java.lang.String r1 = "Channel was consumed, consumer had failed"
                java.util.concurrent.CancellationException r2 = ea.f0.a(r1, r7)
            L6f:
                r4.cancel(r2)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.GlobalSnapshotManager.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.GlobalSnapshotManager$ensureStarted$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass2 extends t implements s9.c {
        final /* synthetic */ ga.h $channel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ga.h hVar) {
            super(1);
            this.$channel = hVar;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m6009invoke(obj);
            return r0.f1833a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m6009invoke(Object obj) {
            if (GlobalSnapshotManager.sent.compareAndSet(false, true)) {
                this.$channel.h(r0.f1833a);
            }
        }
    }

    private GlobalSnapshotManager() {
    }

    public final void ensureStarted() {
        if (started.compareAndSet(false, true)) {
            ga.c cVarA = com.bumptech.glide.d.a(1, 6, null);
            f0.J(com.bumptech.glide.d.b(AndroidUiDispatcher.Companion.getMain()), null, new AnonymousClass1(cVarA, null), 3);
            Snapshot.Companion.registerGlobalWriteObserver(new AnonymousClass2(cVarA));
        }
    }
}
