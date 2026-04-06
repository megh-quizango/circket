package ea;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class j implements s9.f {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1948j;
    public final /* synthetic */ Object k;

    public /* synthetic */ j(Object obj, int i10) {
        this.f1948j = i10;
        this.k = obj;
    }

    @Override // s9.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i10 = this.f1948j;
        d9.r0 r0Var = d9.r0.f1833a;
        Object obj4 = this.k;
        switch (i10) {
            case 0:
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = k.o;
                ((s9.c) obj4).invoke((Throwable) obj);
                break;
            default:
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = na.f.c;
                ((na.f) obj4).b();
                break;
        }
        return r0Var;
    }
}
