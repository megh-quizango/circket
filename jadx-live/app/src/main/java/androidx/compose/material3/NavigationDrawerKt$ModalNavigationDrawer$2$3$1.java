package androidx.compose.material3;

import androidx.compose.runtime.MutableFloatState;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class NavigationDrawerKt$ModalNavigationDrawer$2$3$1 extends t implements s9.a {
    final /* synthetic */ DrawerState $drawerState;
    final /* synthetic */ float $maxValue;
    final /* synthetic */ MutableFloatState $minValue$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigationDrawerKt$ModalNavigationDrawer$2$3$1(float f, DrawerState drawerState, MutableFloatState mutableFloatState) {
        super(0);
        this.$maxValue = f;
        this.$drawerState = drawerState;
        this.$minValue$delegate = mutableFloatState;
    }

    @Override // s9.a
    public final Float invoke() {
        return Float.valueOf(NavigationDrawerKt.calculateFraction(this.$minValue$delegate.getFloatValue(), this.$maxValue, this.$drawerState.requireOffset$material3_release()));
    }
}
