package ta;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class n0 extends j1 {
    public String p(String str, String str2) {
        if (str.length() == 0) {
            return str2;
        }
        return str + '.' + str2;
    }

    public String q(ra.p descriptor, int i10) {
        kotlin.jvm.internal.s.g(descriptor, "descriptor");
        return descriptor.e(i10);
    }

    @Override // ta.j1
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public final String n(ra.p pVar, int i10) {
        kotlin.jvm.internal.s.g(pVar, "<this>");
        String nestedName = q(pVar, i10);
        kotlin.jvm.internal.s.g(nestedName, "nestedName");
        String str = (String) e9.m0.I(this.f3680a);
        if (str == null) {
            str = "";
        }
        return p(str, nestedName);
    }

    public final String s() {
        ArrayList arrayList = this.f3680a;
        return arrayList.isEmpty() ? "$" : e9.m0.G(arrayList, ".", "$.", null, null, 60);
    }
}
