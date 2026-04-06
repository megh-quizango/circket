package s2;

import android.view.View;
import androidx.core.view.WindowInsetsCompat;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class k0 implements m0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f3220j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ c2.c m;

    public k0(boolean z10, boolean z11, boolean z12, c2.c cVar) {
        this.f3220j = z10;
        this.k = z11;
        this.l = z12;
        this.m = cVar;
    }

    @Override // s2.m0
    public final WindowInsetsCompat b(View view, WindowInsetsCompat windowInsetsCompat, n0 n0Var) {
        if (this.f3220j) {
            n0Var.d = windowInsetsCompat.getSystemWindowInsetBottom() + n0Var.d;
        }
        boolean z10 = view.getLayoutDirection() == 1;
        if (this.k) {
            if (z10) {
                n0Var.c = windowInsetsCompat.getSystemWindowInsetLeft() + n0Var.c;
            } else {
                n0Var.f3222a = windowInsetsCompat.getSystemWindowInsetLeft() + n0Var.f3222a;
            }
        }
        if (this.l) {
            if (z10) {
                n0Var.f3222a = windowInsetsCompat.getSystemWindowInsetRight() + n0Var.f3222a;
            } else {
                n0Var.c = windowInsetsCompat.getSystemWindowInsetRight() + n0Var.c;
            }
        }
        view.setPaddingRelative(n0Var.f3222a, n0Var.b, n0Var.c, n0Var.d);
        this.m.b(view, windowInsetsCompat, n0Var);
        return windowInsetsCompat;
    }
}
