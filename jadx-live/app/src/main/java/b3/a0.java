package b3;

import android.util.StateSet;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f842a;
    public n b;
    public int[][] c;
    public n[] d;
    public z e;
    public z f;
    public z g;
    public z h;

    public a0(@NonNull b0 b0Var) {
        int i10 = b0Var.f844a;
        this.f842a = i10;
        this.b = b0Var.b;
        int[][] iArr = b0Var.c;
        int[][] iArr2 = new int[iArr.length][];
        this.c = iArr2;
        n[] nVarArr = b0Var.d;
        this.d = new n[nVarArr.length];
        System.arraycopy(iArr, 0, iArr2, 0, i10);
        System.arraycopy(nVarArr, 0, this.d, 0, this.f842a);
        this.e = b0Var.e;
        this.f = b0Var.f;
        this.g = b0Var.g;
        this.h = b0Var.h;
    }

    public final void a(int[] iArr, n nVar) {
        int i10 = this.f842a;
        if (i10 == 0 || iArr.length == 0) {
            this.b = nVar;
        }
        int[][] iArr2 = this.c;
        if (i10 >= iArr2.length) {
            int i11 = i10 + 10;
            int[][] iArr3 = new int[i11][];
            System.arraycopy(iArr2, 0, iArr3, 0, i10);
            this.c = iArr3;
            n[] nVarArr = new n[i11];
            System.arraycopy(this.d, 0, nVarArr, 0, i10);
            this.d = nVarArr;
        }
        int[][] iArr4 = this.c;
        int i12 = this.f842a;
        iArr4[i12] = iArr;
        this.d[i12] = nVar;
        this.f842a = i12 + 1;
    }

    public final void b() {
        this.b = new n();
        this.c = new int[10][];
        this.d = new n[10];
    }

    public a0(@NonNull n nVar) {
        b();
        a(StateSet.WILD_CARD, nVar);
    }
}
