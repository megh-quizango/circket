package ja;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f2420a = new x("CLOSED");

    public static final Object a(v vVar, long j10, s9.e eVar) {
        while (true) {
            if (vVar.l >= j10 && !vVar.d()) {
                return vVar;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b.f2422j;
            Object obj = atomicReferenceFieldUpdater.get(vVar);
            x xVar = f2420a;
            if (obj == xVar) {
                return xVar;
            }
            v vVar2 = (v) ((b) obj);
            if (vVar2 == null) {
                vVar2 = (v) eVar.invoke(Long.valueOf(vVar.l + 1), vVar);
                while (!atomicReferenceFieldUpdater.compareAndSet(vVar, null, vVar2)) {
                    if (atomicReferenceFieldUpdater.get(vVar) != null) {
                        break;
                    }
                }
                if (vVar.d()) {
                    vVar.e();
                }
            }
            vVar = vVar2;
        }
    }
}
