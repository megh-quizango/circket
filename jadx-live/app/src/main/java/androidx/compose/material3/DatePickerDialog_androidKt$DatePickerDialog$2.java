package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.window.DialogProperties;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.e;
import s9.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class DatePickerDialog_androidKt$DatePickerDialog$2 extends t implements e {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ DatePickerColors $colors;
    final /* synthetic */ e $confirmButton;
    final /* synthetic */ f $content;
    final /* synthetic */ e $dismissButton;
    final /* synthetic */ Modifier $modifier;
    final /* synthetic */ s9.a $onDismissRequest;
    final /* synthetic */ DialogProperties $properties;
    final /* synthetic */ Shape $shape;
    final /* synthetic */ float $tonalElevation;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DatePickerDialog_androidKt$DatePickerDialog$2(s9.a aVar, e eVar, Modifier modifier, e eVar2, Shape shape, float f, DatePickerColors datePickerColors, DialogProperties dialogProperties, f fVar, int i10, int i11) {
        super(2);
        this.$onDismissRequest = aVar;
        this.$confirmButton = eVar;
        this.$modifier = modifier;
        this.$dismissButton = eVar2;
        this.$shape = shape;
        this.$tonalElevation = f;
        this.$colors = datePickerColors;
        this.$properties = dialogProperties;
        this.$content = fVar;
        this.$$changed = i10;
        this.$$default = i11;
    }

    @Override // s9.e
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((Composer) obj, ((Number) obj2).intValue());
        return r0.f1833a;
    }

    public final void invoke(Composer composer, int i10) {
        DatePickerDialog_androidKt.m1763DatePickerDialogGmEhDVc(this.$onDismissRequest, this.$confirmButton, this.$modifier, this.$dismissButton, this.$shape, this.$tonalElevation, this.$colors, this.$properties, this.$content, composer, RecomposeScopeImplKt.updateChangedFlags(this.$$changed | 1), this.$$default);
    }
}
