package v2;

import android.view.View;
import androidx.drawerlayout.widget.DrawerLayout;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class t extends DrawerLayout.SimpleDrawerListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f3880a;

    public t(y yVar) {
        this.f3880a = yVar;
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.SimpleDrawerListener, androidx.drawerlayout.widget.DrawerLayout.DrawerListener
    public final void onDrawerClosed(View view) {
        y yVar = this.f3880a;
        if (view == yVar) {
            yVar.G.b();
            if (!yVar.C || yVar.B == 0) {
                return;
            }
            yVar.B = 0;
            yVar.h(yVar.getWidth(), yVar.getHeight());
        }
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.SimpleDrawerListener, androidx.drawerlayout.widget.DrawerLayout.DrawerListener
    public final void onDrawerOpened(View view) {
        y yVar = this.f3880a;
        if (view == yVar) {
            u2.f fVar = yVar.G;
            Objects.requireNonNull(fVar);
            view.post(new q.a(fVar, 4));
        }
    }
}
