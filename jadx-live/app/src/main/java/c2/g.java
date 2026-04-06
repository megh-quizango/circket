package c2;

import androidx.appcompat.widget.ActionMenuView;
import com.google.android.material.bottomappbar.BottomAppBar;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class g implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ ActionMenuView f959j;
    public final /* synthetic */ int k;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ BottomAppBar m;

    public g(BottomAppBar bottomAppBar, ActionMenuView actionMenuView, int i10, boolean z10) {
        this.m = bottomAppBar;
        this.f959j = actionMenuView;
        this.k = i10;
        this.l = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.k;
        boolean z10 = this.l;
        BottomAppBar bottomAppBar = this.m;
        this.f959j.setTranslationX(bottomAppBar.g(r3, i10, z10));
    }
}
