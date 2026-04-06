package ta;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ra.p[] f3703a = new ra.p[0];
    public static final pa.b[] b = new pa.b[0];

    public static final a0 a(String str, pa.b bVar) {
        return new a0(str, new b0(bVar));
    }

    public static final Set b(ra.p pVar) {
        kotlin.jvm.internal.s.g(pVar, "<this>");
        if (pVar instanceof l) {
            return ((l) pVar).a();
        }
        HashSet hashSet = new HashSet(pVar.d());
        int iD = pVar.d();
        for (int i10 = 0; i10 < iD; i10++) {
            hashSet.add(pVar.e(i10));
        }
        return hashSet;
    }

    public static final ra.p[] c(List list) {
        ra.p[] pVarArr;
        if (list == null || list.isEmpty()) {
            list = null;
        }
        return (list == null || (pVarArr = (ra.p[]) list.toArray(new ra.p[0])) == null) ? f3703a : pVarArr;
    }

    public static final int d(ra.p pVar, ra.p[] typeParams) {
        kotlin.jvm.internal.s.g(typeParams, "typeParams");
        int iHashCode = (pVar.h().hashCode() * 31) + Arrays.hashCode(typeParams);
        ra.r rVar = new ra.r(pVar);
        Iterator it = rVar.iterator();
        int iHashCode2 = 1;
        int i10 = 1;
        while (true) {
            aa.b bVar = (aa.b) it;
            int iHashCode3 = 0;
            if (!bVar.hasNext()) {
                break;
            }
            int i11 = i10 * 31;
            String strH = ((ra.p) bVar.next()).h();
            if (strH != null) {
                iHashCode3 = strH.hashCode();
            }
            i10 = i11 + iHashCode3;
        }
        Iterator it2 = rVar.iterator();
        while (true) {
            aa.b bVar2 = (aa.b) it2;
            if (!bVar2.hasNext()) {
                return (((iHashCode * 31) + i10) * 31) + iHashCode2;
            }
            int i12 = iHashCode2 * 31;
            ra.u kind = ((ra.p) bVar2.next()).getKind();
            iHashCode2 = i12 + (kind != null ? kind.hashCode() : 0);
        }
    }

    public static final void e(ra.p descriptor, int i10, int i11) {
        kotlin.jvm.internal.s.g(descriptor, "descriptor");
        ArrayList arrayList = new ArrayList();
        int i12 = (~i10) & i11;
        for (int i13 = 0; i13 < 32; i13++) {
            if ((i12 & 1) != 0) {
                arrayList.add(descriptor.e(i13));
            }
            i12 >>>= 1;
        }
        throw new pa.c(arrayList, descriptor.h());
    }

    public static final void f(String str, z9.c baseClass) {
        String string;
        kotlin.jvm.internal.s.g(baseClass, "baseClass");
        StringBuilder sb = new StringBuilder("in the polymorphic scope of '");
        kotlin.jvm.internal.j jVar = (kotlin.jvm.internal.j) baseClass;
        sb.append(jVar.c());
        sb.append('\'');
        String string2 = sb.toString();
        if (str == null) {
            string = androidx.compose.ui.graphics.vector.a.h('.', "Class discriminator was missing and no default serializers were registered ", string2);
        } else {
            StringBuilder sbP = androidx.compose.ui.graphics.vector.a.p("Serializer for subclass '", str, "' is not found ", string2, ".\nCheck if class with serial name '");
            androidx.compose.ui.graphics.vector.a.A(sbP, str, "' exists and serializer is registered in a corresponding SerializersModule.\nTo be registered automatically, class '", str, "' has to be '@Serializable', and the base class '");
            sbP.append(jVar.c());
            sbP.append("' has to be sealed and '@Serializable'.");
            string = sbP.toString();
        }
        throw new pa.h(string);
    }
}
