package y0;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class v implements j {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Set f4018j = Collections.newSetFromMap(new WeakHashMap());

    @Override // y0.j
    public final void onDestroy() {
        ArrayList arrayListE = f1.q.e(this.f4018j);
        int size = arrayListE.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayListE.get(i10);
            i10++;
            ((c1.h) obj).onDestroy();
        }
    }

    @Override // y0.j
    public final void onStart() {
        ArrayList arrayListE = f1.q.e(this.f4018j);
        int size = arrayListE.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayListE.get(i10);
            i10++;
            ((c1.h) obj).onStart();
        }
    }

    @Override // y0.j
    public final void onStop() {
        ArrayList arrayListE = f1.q.e(this.f4018j);
        int size = arrayListE.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayListE.get(i10);
            i10++;
            ((c1.h) obj).onStop();
        }
    }
}
