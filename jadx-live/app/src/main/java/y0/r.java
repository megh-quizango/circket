package y0;

import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class r implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f4014a;

    public r(u uVar) {
        this.f4014a = uVar;
    }

    @Override // y0.a
    public final void a(boolean z10) {
        ArrayList arrayList;
        f1.q.a();
        synchronized (this.f4014a) {
            arrayList = new ArrayList((HashSet) this.f4014a.l);
        }
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            ((a) obj).a(z10);
        }
    }
}
