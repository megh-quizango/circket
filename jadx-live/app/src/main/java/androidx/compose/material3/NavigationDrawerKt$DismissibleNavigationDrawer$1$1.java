package androidx.compose.material3;

import androidx.compose.ui.unit.Density;
import d9.r0;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class NavigationDrawerKt$DismissibleNavigationDrawer$1$1 extends t implements s9.a {
    final /* synthetic */ Density $density;
    final /* synthetic */ DrawerState $drawerState;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigationDrawerKt$DismissibleNavigationDrawer$1$1(DrawerState drawerState, Density density) {
        super(0);
        this.$drawerState = drawerState;
        this.$density = density;
    }

    @Override // s9.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m2044invoke();
        return r0.f1833a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m2044invoke() {
        this.$drawerState.setDensity$material3_release(this.$density);
    }
}
