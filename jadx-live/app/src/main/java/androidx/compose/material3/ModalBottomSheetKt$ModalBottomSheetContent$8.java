package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import d9.r0;
import ea.c0;
import kotlin.jvm.internal.t;
import s9.e;
import s9.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ModalBottomSheetKt$ModalBottomSheetContent$8 extends t implements e {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$changed1;
    final /* synthetic */ int $$default;
    final /* synthetic */ s9.a $animateToDismiss;
    final /* synthetic */ long $containerColor;
    final /* synthetic */ f $content;
    final /* synthetic */ long $contentColor;
    final /* synthetic */ e $contentWindowInsets;
    final /* synthetic */ e $dragHandle;
    final /* synthetic */ Modifier $modifier;
    final /* synthetic */ Animatable<Float, AnimationVector1D> $predictiveBackProgress;
    final /* synthetic */ c0 $scope;
    final /* synthetic */ s9.c $settleToDismiss;
    final /* synthetic */ Shape $shape;
    final /* synthetic */ float $sheetMaxWidth;
    final /* synthetic */ SheetState $sheetState;
    final /* synthetic */ BoxScope $this_ModalBottomSheetContent;
    final /* synthetic */ float $tonalElevation;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ModalBottomSheetKt$ModalBottomSheetContent$8(BoxScope boxScope, Animatable<Float, AnimationVector1D> animatable, c0 c0Var, s9.a aVar, s9.c cVar, Modifier modifier, SheetState sheetState, float f, Shape shape, long j10, long j11, float f8, e eVar, e eVar2, f fVar, int i10, int i11, int i12) {
        super(2);
        this.$this_ModalBottomSheetContent = boxScope;
        this.$predictiveBackProgress = animatable;
        this.$scope = c0Var;
        this.$animateToDismiss = aVar;
        this.$settleToDismiss = cVar;
        this.$modifier = modifier;
        this.$sheetState = sheetState;
        this.$sheetMaxWidth = f;
        this.$shape = shape;
        this.$containerColor = j10;
        this.$contentColor = j11;
        this.$tonalElevation = f8;
        this.$dragHandle = eVar;
        this.$contentWindowInsets = eVar2;
        this.$content = fVar;
        this.$$changed = i10;
        this.$$changed1 = i11;
        this.$$default = i12;
    }

    @Override // s9.e
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((Composer) obj, ((Number) obj2).intValue());
        return r0.f1833a;
    }

    public final void invoke(Composer composer, int i10) {
        ModalBottomSheetKt.m1995ModalBottomSheetContentIQkwcL4(this.$this_ModalBottomSheetContent, this.$predictiveBackProgress, this.$scope, this.$animateToDismiss, this.$settleToDismiss, this.$modifier, this.$sheetState, this.$sheetMaxWidth, this.$shape, this.$containerColor, this.$contentColor, this.$tonalElevation, this.$dragHandle, this.$contentWindowInsets, this.$content, composer, RecomposeScopeImplKt.updateChangedFlags(this.$$changed | 1), RecomposeScopeImplKt.updateChangedFlags(this.$$changed1), this.$$default);
    }
}
