package androidx.compose.runtime;

import d9.r0;
import d9.u;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
final class ProduceFrameSignal {
    private Object pendingFrameContinuation;

    public final Object awaitFrameRequest(Object obj, i9.e<? super r0> eVar) {
        ea.k kVar;
        synchronized (obj) {
            if (this.pendingFrameContinuation == RecomposerKt.ProduceAnotherFrame) {
                this.pendingFrameContinuation = RecomposerKt.FramePending;
                return r0.f1833a;
            }
            ea.k kVar2 = new ea.k(j9.f.b(eVar), 1);
            kVar2.u();
            synchronized (obj) {
                try {
                    if (this.pendingFrameContinuation == RecomposerKt.ProduceAnotherFrame) {
                        this.pendingFrameContinuation = RecomposerKt.FramePending;
                        kVar = kVar2;
                    } else {
                        this.pendingFrameContinuation = kVar2;
                        kVar = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (kVar != null) {
                int i10 = u.f1836j;
                kVar.resumeWith(r0.f1833a);
            }
            Object objT = kVar2.t();
            return objT == j9.a.f2417j ? objT : r0.f1833a;
        }
    }

    public final i9.e<r0> requestFrameLocked() {
        Object obj = this.pendingFrameContinuation;
        if (obj instanceof i9.e) {
            this.pendingFrameContinuation = RecomposerKt.FramePending;
            return (i9.e) obj;
        }
        if (s.b(obj, RecomposerKt.ProduceAnotherFrame) || s.b(obj, RecomposerKt.FramePending)) {
            return null;
        }
        if (obj == null) {
            this.pendingFrameContinuation = RecomposerKt.ProduceAnotherFrame;
            return null;
        }
        throw new IllegalStateException(("invalid pendingFrameContinuation " + obj).toString());
    }

    public final void takeFrameRequestLocked() {
        if (!(this.pendingFrameContinuation == RecomposerKt.FramePending)) {
            PreconditionsKt.throwIllegalStateException("frame not pending");
        }
        this.pendingFrameContinuation = null;
    }
}
