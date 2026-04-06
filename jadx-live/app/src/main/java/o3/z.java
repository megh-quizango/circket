package o3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f2749a;
    public final y b;
    public final int c;

    public z(y yVar) {
        c cVar = c.o;
        this.b = yVar;
        this.f2749a = cVar;
        this.c = Integer.MAX_VALUE;
    }

    public static z a(String str) {
        com.bumptech.glide.d.n(str.length() != 0, "The separator may not be the empty string.");
        return str.length() == 1 ? new z(new x(new f(str.charAt(0), 0), 0)) : new z(new n0.f(str));
    }

    public final List b(CharSequence charSequence) {
        charSequence.getClass();
        Iterator itC = this.b.c(this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (true) {
            w wVar = (w) itC;
            if (!wVar.hasNext()) {
                return Collections.unmodifiableList(arrayList);
            }
            arrayList.add((String) wVar.next());
        }
    }
}
