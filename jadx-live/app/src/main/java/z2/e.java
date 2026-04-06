package z2;

import android.view.View;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.search.SearchView;
import s2.m0;
import s2.n0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class e implements m0, OnApplyWindowInsetsListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ SearchView f4078j;

    public /* synthetic */ e(SearchView searchView) {
        this.f4078j = searchView;
    }

    @Override // s2.m0
    public WindowInsetsCompat b(View view, WindowInsetsCompat windowInsetsCompat, n0 n0Var) {
        MaterialToolbar materialToolbar = this.f4078j.p;
        boolean z10 = materialToolbar.getLayoutDirection() == 1;
        int i10 = z10 ? n0Var.c : n0Var.f3222a;
        int i11 = z10 ? n0Var.f3222a : n0Var.c;
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        materialToolbar.setPadding(i10 + insets.left, n0Var.b, i11 + insets.right, n0Var.d);
        return windowInsetsCompat;
    }

    @Override // androidx.core.view.OnApplyWindowInsetsListener
    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        SearchView.e(this.f4078j, windowInsetsCompat);
        return windowInsetsCompat;
    }
}
