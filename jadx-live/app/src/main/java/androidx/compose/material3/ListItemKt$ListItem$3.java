package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ListItemKt$ListItem$3 extends t implements e {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ ListItemColors $colors;
    final /* synthetic */ e $headlineContent;
    final /* synthetic */ e $leadingContent;
    final /* synthetic */ Modifier $modifier;
    final /* synthetic */ e $overlineContent;
    final /* synthetic */ float $shadowElevation;
    final /* synthetic */ e $supportingContent;
    final /* synthetic */ float $tonalElevation;
    final /* synthetic */ e $trailingContent;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListItemKt$ListItem$3(e eVar, Modifier modifier, e eVar2, e eVar3, e eVar4, e eVar5, ListItemColors listItemColors, float f, float f8, int i10, int i11) {
        super(2);
        this.$headlineContent = eVar;
        this.$modifier = modifier;
        this.$overlineContent = eVar2;
        this.$supportingContent = eVar3;
        this.$leadingContent = eVar4;
        this.$trailingContent = eVar5;
        this.$colors = listItemColors;
        this.$tonalElevation = f;
        this.$shadowElevation = f8;
        this.$$changed = i10;
        this.$$default = i11;
    }

    @Override // s9.e
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((Composer) obj, ((Number) obj2).intValue());
        return r0.f1833a;
    }

    public final void invoke(Composer composer, int i10) {
        ListItemKt.m1947ListItemHXNGIdc(this.$headlineContent, this.$modifier, this.$overlineContent, this.$supportingContent, this.$leadingContent, this.$trailingContent, this.$colors, this.$tonalElevation, this.$shadowElevation, composer, RecomposeScopeImplKt.updateChangedFlags(this.$$changed | 1), this.$$default);
    }
}
