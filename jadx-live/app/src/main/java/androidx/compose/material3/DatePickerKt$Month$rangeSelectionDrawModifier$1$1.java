package androidx.compose.material3;

import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import d9.r0;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class DatePickerKt$Month$rangeSelectionDrawModifier$1$1 extends t implements s9.c {
    final /* synthetic */ DatePickerColors $colors;
    final /* synthetic */ SelectedRangeInfo $rangeSelectionInfo;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DatePickerKt$Month$rangeSelectionDrawModifier$1$1(SelectedRangeInfo selectedRangeInfo, DatePickerColors datePickerColors) {
        super(1);
        this.$rangeSelectionInfo = selectedRangeInfo;
        this.$colors = datePickerColors;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((ContentDrawScope) obj);
        return r0.f1833a;
    }

    public final void invoke(ContentDrawScope contentDrawScope) {
        DateRangePickerKt.m1792drawRangeBackgroundmxwnekA(contentDrawScope, this.$rangeSelectionInfo, this.$colors.m1738getDayInSelectionRangeContainerColor0d7_KjU());
        contentDrawScope.drawContent();
    }
}
