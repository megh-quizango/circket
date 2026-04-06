package c2;

import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class e extends FloatingActionButton.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f957a;
    public final /* synthetic */ BottomAppBar b;

    public e(BottomAppBar bottomAppBar, int i10) {
        this.b = bottomAppBar;
        this.f957a = i10;
    }

    @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.a
    public final void a(FloatingActionButton floatingActionButton) {
        int i10 = BottomAppBar.G;
        floatingActionButton.setTranslationX(this.b.h(this.f957a));
        floatingActionButton.l(new d(), true);
    }
}
