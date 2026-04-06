package i9;

import ea.c2;
import ja.c0;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c implements s9.e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2336j;

    public /* synthetic */ c(int i10) {
        this.f2336j = i10;
    }

    @Override // s9.e
    public final Object invoke(Object obj, Object obj2) {
        d dVar;
        switch (this.f2336j) {
            case 0:
                String acc = (String) obj;
                h element = (h) obj2;
                s.g(acc, "acc");
                s.g(element, "element");
                if (acc.length() == 0) {
                    return element.toString();
                }
                return acc + ", " + element;
            case 1:
                j acc2 = (j) obj;
                h element2 = (h) obj2;
                s.g(acc2, "acc");
                s.g(element2, "element");
                j jVarMinusKey = acc2.minusKey(element2.getKey());
                k kVar = k.f2339j;
                if (jVarMinusKey == kVar) {
                    return element2;
                }
                f fVar = f.f2338j;
                g gVar = (g) jVarMinusKey.get(fVar);
                if (gVar == null) {
                    dVar = new d(jVarMinusKey, element2);
                } else {
                    j jVarMinusKey2 = jVarMinusKey.minusKey(fVar);
                    if (jVarMinusKey2 == kVar) {
                        return new d(element2, gVar);
                    }
                    dVar = new d(new d(jVarMinusKey2, element2), gVar);
                }
                return dVar;
            case 2:
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 3:
                h hVar = (h) obj2;
                if (!(hVar instanceof c2)) {
                    return obj;
                }
                Integer num = obj instanceof Integer ? (Integer) obj : null;
                int iIntValue = num != null ? num.intValue() : 1;
                return iIntValue == 0 ? hVar : Integer.valueOf(iIntValue + 1);
            case 4:
                c2 c2Var = (c2) obj;
                h hVar2 = (h) obj2;
                if (c2Var != null) {
                    return c2Var;
                }
                if (hVar2 instanceof c2) {
                    return (c2) hVar2;
                }
                return null;
            default:
                c0 c0Var = (c0) obj;
                h hVar3 = (h) obj2;
                if (hVar3 instanceof c2) {
                    c2 c2Var2 = (c2) hVar3;
                    Object objUpdateThreadContext = c2Var2.updateThreadContext(c0Var.f2424a);
                    Object[] objArr = c0Var.b;
                    int i10 = c0Var.d;
                    objArr[i10] = objUpdateThreadContext;
                    c2[] c2VarArr = c0Var.c;
                    c0Var.d = i10 + 1;
                    c2VarArr[i10] = c2Var2;
                }
                return c0Var;
        }
    }
}
