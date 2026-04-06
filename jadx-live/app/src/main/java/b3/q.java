package b3;

import android.graphics.Canvas;
import android.graphics.Matrix;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class q extends s {
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ Matrix d;

    public q(ArrayList arrayList, Matrix matrix) {
        this.c = arrayList;
        this.d = matrix;
    }

    @Override // b3.s
    public final void a(Matrix matrix, a3.a aVar, int i10, Canvas canvas) {
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            ((s) obj).a(this.d, aVar, i10, canvas);
        }
    }
}
