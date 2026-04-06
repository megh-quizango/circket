package c2;

import android.animation.AnimatorSet;
import android.view.View;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.bottomappbar.BottomAppBar;
import s2.m0;
import s2.n0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements m0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ BottomAppBar f956j;

    @Override // s2.m0
    public WindowInsetsCompat b(View view, WindowInsetsCompat windowInsetsCompat, n0 n0Var) {
        boolean z10;
        BottomAppBar bottomAppBar = this.f956j;
        if (bottomAppBar.f1133v) {
            bottomAppBar.B = windowInsetsCompat.getSystemWindowInsetBottom();
        }
        boolean z11 = false;
        if (bottomAppBar.f1134w) {
            z10 = bottomAppBar.D != windowInsetsCompat.getSystemWindowInsetLeft();
            bottomAppBar.D = windowInsetsCompat.getSystemWindowInsetLeft();
        } else {
            z10 = false;
        }
        if (bottomAppBar.f1135x) {
            boolean z12 = bottomAppBar.C != windowInsetsCompat.getSystemWindowInsetRight();
            bottomAppBar.C = windowInsetsCompat.getSystemWindowInsetRight();
            z11 = z12;
        }
        if (!z10 && !z11) {
            return windowInsetsCompat;
        }
        AnimatorSet animatorSet = bottomAppBar.m;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = bottomAppBar.l;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        bottomAppBar.l();
        bottomAppBar.k();
        return windowInsetsCompat;
    }
}
