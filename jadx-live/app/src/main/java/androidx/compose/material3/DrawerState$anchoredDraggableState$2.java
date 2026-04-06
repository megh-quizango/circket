package androidx.compose.material3;

import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class DrawerState$anchoredDraggableState$2 extends t implements s9.a {
    final /* synthetic */ DrawerState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DrawerState$anchoredDraggableState$2(DrawerState drawerState) {
        super(0);
        this.this$0 = drawerState;
    }

    @Override // s9.a
    public final Float invoke() {
        return Float.valueOf(this.this$0.requireDensity().mo374toPx0680j_4(NavigationDrawerKt.DrawerVelocityThreshold));
    }
}
