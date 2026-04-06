package ia;

import ja.z;
import kotlin.jvm.internal.p0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i9.e[] f2343a = new i9.e[0];

    public static /* synthetic */ ha.j a(o oVar, fa.d dVar, int i10, ga.a aVar, int i11) {
        i9.j jVar = dVar;
        if ((i11 & 1) != 0) {
            jVar = i9.k.f2339j;
        }
        if ((i11 & 2) != 0) {
            i10 = -3;
        }
        if ((i11 & 4) != 0) {
            aVar = ga.a.f2184j;
        }
        return oVar.b(jVar, i10, aVar);
    }

    public static final Object b(i9.j jVar, Object obj, Object obj2, s9.e eVar, i9.e frame) {
        Object objInvoke;
        Object objC = z.c(jVar, obj2);
        try {
            w wVar = new w(frame, jVar);
            if (eVar == null) {
                objInvoke = j9.f.c(wVar, eVar, obj);
            } else {
                p0.d(2, eVar);
                objInvoke = eVar.invoke(obj, wVar);
            }
            z.a(jVar, objC);
            if (objInvoke == j9.a.f2417j) {
                kotlin.jvm.internal.s.g(frame, "frame");
            }
            return objInvoke;
        } catch (Throwable th) {
            z.a(jVar, objC);
            throw th;
        }
    }
}
