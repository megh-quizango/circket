package androidx.compose.material3;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ExpressiveNavigationBarKt$ExpressiveNavigationBarItem$1 extends t implements e {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ e $badge;
    final /* synthetic */ NavigationItemColors $colors;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ e $icon;
    final /* synthetic */ int $iconPosition;
    final /* synthetic */ MutableInteractionSource $interactionSource;
    final /* synthetic */ e $label;
    final /* synthetic */ Modifier $modifier;
    final /* synthetic */ s9.a $onClick;
    final /* synthetic */ boolean $selected;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExpressiveNavigationBarKt$ExpressiveNavigationBarItem$1(boolean z10, s9.a aVar, e eVar, Modifier modifier, boolean z11, e eVar2, e eVar3, int i10, NavigationItemColors navigationItemColors, MutableInteractionSource mutableInteractionSource, int i11, int i12) {
        super(2);
        this.$selected = z10;
        this.$onClick = aVar;
        this.$icon = eVar;
        this.$modifier = modifier;
        this.$enabled = z11;
        this.$label = eVar2;
        this.$badge = eVar3;
        this.$iconPosition = i10;
        this.$colors = navigationItemColors;
        this.$interactionSource = mutableInteractionSource;
        this.$$changed = i11;
        this.$$default = i12;
    }

    @Override // s9.e
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((Composer) obj, ((Number) obj2).intValue());
        return r0.f1833a;
    }

    public final void invoke(Composer composer, int i10) {
        ExpressiveNavigationBarKt.m1848ExpressiveNavigationBarItemplit6k(this.$selected, this.$onClick, this.$icon, this.$modifier, this.$enabled, this.$label, this.$badge, this.$iconPosition, this.$colors, this.$interactionSource, composer, RecomposeScopeImplKt.updateChangedFlags(this.$$changed | 1), this.$$default);
    }
}
