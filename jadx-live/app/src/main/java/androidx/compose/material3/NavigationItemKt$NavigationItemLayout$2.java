package androidx.compose.material3;

import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.graphics.Shape;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class NavigationItemKt$NavigationItemLayout$2 extends t implements e {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$changed1;
    final /* synthetic */ s9.a $animationProgress;
    final /* synthetic */ e $icon;
    final /* synthetic */ int $iconPosition;
    final /* synthetic */ long $indicatorColor;
    final /* synthetic */ float $indicatorHorizontalPadding;
    final /* synthetic */ Shape $indicatorShape;
    final /* synthetic */ float $indicatorToLabelVerticalPadding;
    final /* synthetic */ float $indicatorVerticalPadding;
    final /* synthetic */ InteractionSource $interactionSource;
    final /* synthetic */ e $label;
    final /* synthetic */ float $startIconToLabelHorizontalPadding;
    final /* synthetic */ float $topIconItemVerticalPadding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigationItemKt$NavigationItemLayout$2(InteractionSource interactionSource, long j10, Shape shape, e eVar, int i10, e eVar2, s9.a aVar, float f, float f8, float f10, float f11, float f12, int i11, int i12) {
        super(2);
        this.$interactionSource = interactionSource;
        this.$indicatorColor = j10;
        this.$indicatorShape = shape;
        this.$icon = eVar;
        this.$iconPosition = i10;
        this.$label = eVar2;
        this.$animationProgress = aVar;
        this.$indicatorHorizontalPadding = f;
        this.$indicatorVerticalPadding = f8;
        this.$indicatorToLabelVerticalPadding = f10;
        this.$startIconToLabelHorizontalPadding = f11;
        this.$topIconItemVerticalPadding = f12;
        this.$$changed = i11;
        this.$$changed1 = i12;
    }

    @Override // s9.e
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((Composer) obj, ((Number) obj2).intValue());
        return r0.f1833a;
    }

    public final void invoke(Composer composer, int i10) {
        NavigationItemKt.m2070NavigationItemLayoutKmRXDg(this.$interactionSource, this.$indicatorColor, this.$indicatorShape, this.$icon, this.$iconPosition, this.$label, this.$animationProgress, this.$indicatorHorizontalPadding, this.$indicatorVerticalPadding, this.$indicatorToLabelVerticalPadding, this.$startIconToLabelHorizontalPadding, this.$topIconItemVerticalPadding, composer, RecomposeScopeImplKt.updateChangedFlags(this.$$changed | 1), RecomposeScopeImplKt.updateChangedFlags(this.$$changed1));
    }
}
