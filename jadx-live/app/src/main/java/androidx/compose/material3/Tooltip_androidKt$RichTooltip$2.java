package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class Tooltip_androidKt$RichTooltip$2 extends t implements e {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ e $action;
    final /* synthetic */ long $caretSize;
    final /* synthetic */ RichTooltipColors $colors;
    final /* synthetic */ Modifier $modifier;
    final /* synthetic */ float $shadowElevation;
    final /* synthetic */ Shape $shape;
    final /* synthetic */ e $text;
    final /* synthetic */ TooltipScope $this_RichTooltip;
    final /* synthetic */ e $title;
    final /* synthetic */ float $tonalElevation;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Tooltip_androidKt$RichTooltip$2(TooltipScope tooltipScope, Modifier modifier, e eVar, e eVar2, long j10, Shape shape, RichTooltipColors richTooltipColors, float f, float f8, e eVar3, int i10, int i11) {
        super(2);
        this.$this_RichTooltip = tooltipScope;
        this.$modifier = modifier;
        this.$title = eVar;
        this.$action = eVar2;
        this.$caretSize = j10;
        this.$shape = shape;
        this.$colors = richTooltipColors;
        this.$tonalElevation = f;
        this.$shadowElevation = f8;
        this.$text = eVar3;
        this.$$changed = i10;
        this.$$default = i11;
    }

    @Override // s9.e
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((Composer) obj, ((Number) obj2).intValue());
        return r0.f1833a;
    }

    public final void invoke(Composer composer, int i10) {
        Tooltip_androidKt.m2612RichTooltipyDvdmqw(this.$this_RichTooltip, this.$modifier, this.$title, this.$action, this.$caretSize, this.$shape, this.$colors, this.$tonalElevation, this.$shadowElevation, this.$text, composer, RecomposeScopeImplKt.updateChangedFlags(this.$$changed | 1), this.$$default);
    }
}
