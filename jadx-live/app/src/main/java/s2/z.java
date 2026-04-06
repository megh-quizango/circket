package s2;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.util.ObjectsCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class z implements OnApplyWindowInsetsListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f3242j;
    public final /* synthetic */ ViewGroup k;

    public /* synthetic */ z(ViewGroup viewGroup, int i10) {
        this.f3242j = i10;
        this.k = viewGroup;
    }

    @Override // androidx.core.view.OnApplyWindowInsetsListener
    public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        switch (this.f3242j) {
            case 0:
                a0 a0Var = (a0) this.k;
                if (a0Var.k == null) {
                    a0Var.k = new Rect();
                }
                a0Var.k.set(windowInsetsCompat.getSystemWindowInsetLeft(), windowInsetsCompat.getSystemWindowInsetTop(), windowInsetsCompat.getSystemWindowInsetRight(), windowInsetsCompat.getSystemWindowInsetBottom());
                a0Var.e(windowInsetsCompat);
                a0Var.setWillNotDraw(!windowInsetsCompat.hasSystemWindowInsets() || a0Var.f3172j == null);
                a0Var.postInvalidateOnAnimation();
                return windowInsetsCompat.consumeSystemWindowInsets();
            case 1:
                AppBarLayout appBarLayout = (AppBarLayout) this.k;
                WindowInsetsCompat windowInsetsCompat2 = appBarLayout.getFitsSystemWindows() ? windowInsetsCompat : null;
                if (!ObjectsCompat.equals(appBarLayout.p, windowInsetsCompat2)) {
                    appBarLayout.p = windowInsetsCompat2;
                    appBarLayout.setWillNotDraw(!(appBarLayout.G != null && appBarLayout.getTopInset() > 0));
                    appBarLayout.requestLayout();
                }
                return windowInsetsCompat;
            default:
                CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) this.k;
                WindowInsetsCompat windowInsetsCompat3 = collapsingToolbarLayout.getFitsSystemWindows() ? windowInsetsCompat : null;
                if (!ObjectsCompat.equals(collapsingToolbarLayout.N, windowInsetsCompat3)) {
                    collapsingToolbarLayout.N = windowInsetsCompat3;
                    collapsingToolbarLayout.requestLayout();
                }
                return windowInsetsCompat.consumeSystemWindowInsets();
        }
    }
}
