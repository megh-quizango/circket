package a1;

import j0.m;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f104a = new ArrayList();

    public final synchronized m a(Class cls) {
        int size = this.f104a.size();
        for (int i10 = 0; i10 < size; i10++) {
            g gVar = (g) this.f104a.get(i10);
            if (gVar.f103a.isAssignableFrom(cls)) {
                return gVar.b;
            }
        }
        return null;
    }
}
