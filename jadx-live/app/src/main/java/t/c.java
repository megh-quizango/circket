package t;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f3595a = new ArrayList();

    public final void a(Path path) {
        ArrayList arrayList = this.f3595a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            u uVar = (u) arrayList.get(size);
            Matrix matrix = e0.l.f1881a;
            if (uVar != null && !uVar.f3639a) {
                e0.l.a(path, uVar.d.m() / 100.0f, uVar.e.m() / 100.0f, uVar.f.m() / 360.0f);
            }
        }
    }
}
