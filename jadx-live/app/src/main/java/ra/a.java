package ra;

import e9.p0;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3114a;
    public List b;
    public final ArrayList c;
    public final HashSet d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList g;

    public a(String serialName) {
        kotlin.jvm.internal.s.g(serialName, "serialName");
        this.f3114a = serialName;
        this.b = p0.f1915j;
        this.c = new ArrayList();
        this.d = new HashSet();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = new ArrayList();
    }

    public static void a(a aVar, String elementName, p descriptor) {
        aVar.getClass();
        kotlin.jvm.internal.s.g(elementName, "elementName");
        kotlin.jvm.internal.s.g(descriptor, "descriptor");
        if (!aVar.d.add(elementName)) {
            StringBuilder sbU = a5.a.u("Element with name '", elementName, "' is already registered in ");
            sbU.append(aVar.f3114a);
            throw new IllegalArgumentException(sbU.toString().toString());
        }
        aVar.c.add(elementName);
        aVar.e.add(descriptor);
        aVar.f.add(p0.f1915j);
        aVar.g.add(false);
    }
}
