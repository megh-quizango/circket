package androidx.compose.material3;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.Color;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@Immutable
@ExperimentalMaterial3Api
public final class DatePickerColors {
    public static final int $stable = 0;
    private final long containerColor;
    private final long currentYearContentColor;
    private final TextFieldColors dateTextFieldColors;
    private final long dayContentColor;
    private final long dayInSelectionRangeContainerColor;
    private final long dayInSelectionRangeContentColor;
    private final long disabledDayContentColor;
    private final long disabledSelectedDayContainerColor;
    private final long disabledSelectedDayContentColor;
    private final long disabledSelectedYearContainerColor;
    private final long disabledSelectedYearContentColor;
    private final long disabledYearContentColor;
    private final long dividerColor;
    private final long headlineContentColor;
    private final long navigationContentColor;
    private final long selectedDayContainerColor;
    private final long selectedDayContentColor;
    private final long selectedYearContainerColor;
    private final long selectedYearContentColor;
    private final long subheadContentColor;
    private final long titleContentColor;
    private final long todayContentColor;
    private final long todayDateBorderColor;
    private final long weekdayContentColor;
    private final long yearContentColor;

    public /* synthetic */ DatePickerColors(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, TextFieldColors textFieldColors, k kVar) {
        this(j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22, j23, j24, j25, j26, j27, j28, j29, j30, j31, j32, j33, textFieldColors);
    }

    /* JADX INFO: renamed from: copy-tNwlRmA, reason: not valid java name */
    public final DatePickerColors m1734copytNwlRmA(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, TextFieldColors textFieldColors) {
        return new DatePickerColors(j10 != 16 ? j10 : this.containerColor, j11 != 16 ? j11 : this.titleContentColor, j12 != 16 ? j12 : this.headlineContentColor, j13 != 16 ? j13 : this.weekdayContentColor, j14 != 16 ? j14 : this.subheadContentColor, j15 != 16 ? j15 : this.navigationContentColor, j16 != 16 ? j16 : this.yearContentColor, j17 != 16 ? j17 : this.disabledYearContentColor, j18 != 16 ? j18 : this.currentYearContentColor, j19 != 16 ? j19 : this.selectedYearContentColor, j20 != 16 ? j20 : this.disabledSelectedYearContentColor, j21 != 16 ? j21 : this.selectedYearContainerColor, j22 != 16 ? j22 : this.disabledSelectedYearContainerColor, j23 != 16 ? j23 : this.dayContentColor, j24 != 16 ? j24 : this.disabledDayContentColor, j25 != 16 ? j25 : this.selectedDayContentColor, j26 != 16 ? j26 : this.disabledSelectedDayContentColor, j27 != 16 ? j27 : this.selectedDayContainerColor, j28 != 16 ? j28 : this.disabledSelectedDayContainerColor, j29 != 16 ? j29 : this.todayContentColor, j30 != 16 ? j30 : this.todayDateBorderColor, j31 != 16 ? j31 : this.dayInSelectionRangeContainerColor, j32 != 16 ? j32 : this.dayInSelectionRangeContentColor, j33 != 16 ? j33 : this.dividerColor, takeOrElse$material3_release(textFieldColors, new DatePickerColors$copy$25(this)), null);
    }

    @Composable
    public final State<Color> dayContainerColor$material3_release(boolean z10, boolean z11, boolean z12, Composer composer, int i10) {
        State<Color> stateRememberUpdatedState;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1240482658, i10, -1, "androidx.compose.material3.DatePickerColors.dayContainerColor (DatePicker.kt:929)");
        }
        long jM4167getTransparent0d7_KjU = z10 ? z11 ? this.selectedDayContainerColor : this.disabledSelectedDayContainerColor : Color.Companion.m4167getTransparent0d7_KjU();
        if (z12) {
            composer.startReplaceGroup(-217548653);
            stateRememberUpdatedState = SingleValueAnimationKt.m106animateColorAsStateeuL9pac(jM4167getTransparent0d7_KjU, AnimationSpecKt.tween$default(100, 0, null, 6, null), null, null, composer, 0, 12);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(-217433457);
            stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(Color.m4122boximpl(jM4167getTransparent0d7_KjU), composer, 0);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return stateRememberUpdatedState;
    }

    @Composable
    public final State<Color> dayContentColor$material3_release(boolean z10, boolean z11, boolean z12, boolean z13, Composer composer, int i10) {
        State<Color> stateM106animateColorAsStateeuL9pac;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1233694918, i10, -1, "androidx.compose.material3.DatePickerColors.dayContentColor (DatePicker.kt:897)");
        }
        long j10 = (z11 && z13) ? this.selectedDayContentColor : (!z11 || z13) ? (z12 && z13) ? this.dayInSelectionRangeContentColor : (!z12 || z13) ? z10 ? this.todayContentColor : z13 ? this.dayContentColor : this.disabledDayContentColor : this.disabledDayContentColor : this.disabledSelectedDayContentColor;
        if (z12) {
            composer.startReplaceGroup(-828488761);
            stateM106animateColorAsStateeuL9pac = SnapshotStateKt.rememberUpdatedState(Color.m4122boximpl(j10), composer, 0);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(-828426947);
            stateM106animateColorAsStateeuL9pac = SingleValueAnimationKt.m106animateColorAsStateeuL9pac(j10, AnimationSpecKt.tween$default(100, 0, null, 6, null), null, null, composer, 0, 12);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return stateM106animateColorAsStateeuL9pac;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DatePickerColors)) {
            return false;
        }
        DatePickerColors datePickerColors = (DatePickerColors) obj;
        return Color.m4133equalsimpl0(this.containerColor, datePickerColors.containerColor) && Color.m4133equalsimpl0(this.titleContentColor, datePickerColors.titleContentColor) && Color.m4133equalsimpl0(this.headlineContentColor, datePickerColors.headlineContentColor) && Color.m4133equalsimpl0(this.weekdayContentColor, datePickerColors.weekdayContentColor) && Color.m4133equalsimpl0(this.subheadContentColor, datePickerColors.subheadContentColor) && Color.m4133equalsimpl0(this.yearContentColor, datePickerColors.yearContentColor) && Color.m4133equalsimpl0(this.disabledYearContentColor, datePickerColors.disabledYearContentColor) && Color.m4133equalsimpl0(this.currentYearContentColor, datePickerColors.currentYearContentColor) && Color.m4133equalsimpl0(this.selectedYearContentColor, datePickerColors.selectedYearContentColor) && Color.m4133equalsimpl0(this.disabledSelectedYearContentColor, datePickerColors.disabledSelectedYearContentColor) && Color.m4133equalsimpl0(this.selectedYearContainerColor, datePickerColors.selectedYearContainerColor) && Color.m4133equalsimpl0(this.disabledSelectedYearContainerColor, datePickerColors.disabledSelectedYearContainerColor) && Color.m4133equalsimpl0(this.dayContentColor, datePickerColors.dayContentColor) && Color.m4133equalsimpl0(this.disabledDayContentColor, datePickerColors.disabledDayContentColor) && Color.m4133equalsimpl0(this.selectedDayContentColor, datePickerColors.selectedDayContentColor) && Color.m4133equalsimpl0(this.disabledSelectedDayContentColor, datePickerColors.disabledSelectedDayContentColor) && Color.m4133equalsimpl0(this.selectedDayContainerColor, datePickerColors.selectedDayContainerColor) && Color.m4133equalsimpl0(this.disabledSelectedDayContainerColor, datePickerColors.disabledSelectedDayContainerColor) && Color.m4133equalsimpl0(this.todayContentColor, datePickerColors.todayContentColor) && Color.m4133equalsimpl0(this.todayDateBorderColor, datePickerColors.todayDateBorderColor) && Color.m4133equalsimpl0(this.dayInSelectionRangeContainerColor, datePickerColors.dayInSelectionRangeContainerColor) && Color.m4133equalsimpl0(this.dayInSelectionRangeContentColor, datePickerColors.dayInSelectionRangeContentColor);
    }

    /* JADX INFO: renamed from: getContainerColor-0d7_KjU, reason: not valid java name */
    public final long m1735getContainerColor0d7_KjU() {
        return this.containerColor;
    }

    /* JADX INFO: renamed from: getCurrentYearContentColor-0d7_KjU, reason: not valid java name */
    public final long m1736getCurrentYearContentColor0d7_KjU() {
        return this.currentYearContentColor;
    }

    public final TextFieldColors getDateTextFieldColors() {
        return this.dateTextFieldColors;
    }

    /* JADX INFO: renamed from: getDayContentColor-0d7_KjU, reason: not valid java name */
    public final long m1737getDayContentColor0d7_KjU() {
        return this.dayContentColor;
    }

    /* JADX INFO: renamed from: getDayInSelectionRangeContainerColor-0d7_KjU, reason: not valid java name */
    public final long m1738getDayInSelectionRangeContainerColor0d7_KjU() {
        return this.dayInSelectionRangeContainerColor;
    }

    /* JADX INFO: renamed from: getDayInSelectionRangeContentColor-0d7_KjU, reason: not valid java name */
    public final long m1739getDayInSelectionRangeContentColor0d7_KjU() {
        return this.dayInSelectionRangeContentColor;
    }

    /* JADX INFO: renamed from: getDisabledDayContentColor-0d7_KjU, reason: not valid java name */
    public final long m1740getDisabledDayContentColor0d7_KjU() {
        return this.disabledDayContentColor;
    }

    /* JADX INFO: renamed from: getDisabledSelectedDayContainerColor-0d7_KjU, reason: not valid java name */
    public final long m1741getDisabledSelectedDayContainerColor0d7_KjU() {
        return this.disabledSelectedDayContainerColor;
    }

    /* JADX INFO: renamed from: getDisabledSelectedDayContentColor-0d7_KjU, reason: not valid java name */
    public final long m1742getDisabledSelectedDayContentColor0d7_KjU() {
        return this.disabledSelectedDayContentColor;
    }

    /* JADX INFO: renamed from: getDisabledSelectedYearContainerColor-0d7_KjU, reason: not valid java name */
    public final long m1743getDisabledSelectedYearContainerColor0d7_KjU() {
        return this.disabledSelectedYearContainerColor;
    }

    /* JADX INFO: renamed from: getDisabledSelectedYearContentColor-0d7_KjU, reason: not valid java name */
    public final long m1744getDisabledSelectedYearContentColor0d7_KjU() {
        return this.disabledSelectedYearContentColor;
    }

    /* JADX INFO: renamed from: getDisabledYearContentColor-0d7_KjU, reason: not valid java name */
    public final long m1745getDisabledYearContentColor0d7_KjU() {
        return this.disabledYearContentColor;
    }

    /* JADX INFO: renamed from: getDividerColor-0d7_KjU, reason: not valid java name */
    public final long m1746getDividerColor0d7_KjU() {
        return this.dividerColor;
    }

    /* JADX INFO: renamed from: getHeadlineContentColor-0d7_KjU, reason: not valid java name */
    public final long m1747getHeadlineContentColor0d7_KjU() {
        return this.headlineContentColor;
    }

    /* JADX INFO: renamed from: getNavigationContentColor-0d7_KjU, reason: not valid java name */
    public final long m1748getNavigationContentColor0d7_KjU() {
        return this.navigationContentColor;
    }

    /* JADX INFO: renamed from: getSelectedDayContainerColor-0d7_KjU, reason: not valid java name */
    public final long m1749getSelectedDayContainerColor0d7_KjU() {
        return this.selectedDayContainerColor;
    }

    /* JADX INFO: renamed from: getSelectedDayContentColor-0d7_KjU, reason: not valid java name */
    public final long m1750getSelectedDayContentColor0d7_KjU() {
        return this.selectedDayContentColor;
    }

    /* JADX INFO: renamed from: getSelectedYearContainerColor-0d7_KjU, reason: not valid java name */
    public final long m1751getSelectedYearContainerColor0d7_KjU() {
        return this.selectedYearContainerColor;
    }

    /* JADX INFO: renamed from: getSelectedYearContentColor-0d7_KjU, reason: not valid java name */
    public final long m1752getSelectedYearContentColor0d7_KjU() {
        return this.selectedYearContentColor;
    }

    /* JADX INFO: renamed from: getSubheadContentColor-0d7_KjU, reason: not valid java name */
    public final long m1753getSubheadContentColor0d7_KjU() {
        return this.subheadContentColor;
    }

    /* JADX INFO: renamed from: getTitleContentColor-0d7_KjU, reason: not valid java name */
    public final long m1754getTitleContentColor0d7_KjU() {
        return this.titleContentColor;
    }

    /* JADX INFO: renamed from: getTodayContentColor-0d7_KjU, reason: not valid java name */
    public final long m1755getTodayContentColor0d7_KjU() {
        return this.todayContentColor;
    }

    /* JADX INFO: renamed from: getTodayDateBorderColor-0d7_KjU, reason: not valid java name */
    public final long m1756getTodayDateBorderColor0d7_KjU() {
        return this.todayDateBorderColor;
    }

    /* JADX INFO: renamed from: getWeekdayContentColor-0d7_KjU, reason: not valid java name */
    public final long m1757getWeekdayContentColor0d7_KjU() {
        return this.weekdayContentColor;
    }

    /* JADX INFO: renamed from: getYearContentColor-0d7_KjU, reason: not valid java name */
    public final long m1758getYearContentColor0d7_KjU() {
        return this.yearContentColor;
    }

    public int hashCode() {
        return Color.m4139hashCodeimpl(this.dayInSelectionRangeContentColor) + androidx.compose.foundation.b.e(this.dayInSelectionRangeContainerColor, androidx.compose.foundation.b.e(this.todayDateBorderColor, androidx.compose.foundation.b.e(this.todayContentColor, androidx.compose.foundation.b.e(this.disabledSelectedDayContainerColor, androidx.compose.foundation.b.e(this.selectedDayContainerColor, androidx.compose.foundation.b.e(this.disabledSelectedDayContentColor, androidx.compose.foundation.b.e(this.selectedDayContentColor, androidx.compose.foundation.b.e(this.disabledDayContentColor, androidx.compose.foundation.b.e(this.dayContentColor, androidx.compose.foundation.b.e(this.disabledSelectedYearContainerColor, androidx.compose.foundation.b.e(this.selectedYearContainerColor, androidx.compose.foundation.b.e(this.disabledSelectedYearContentColor, androidx.compose.foundation.b.e(this.selectedYearContentColor, androidx.compose.foundation.b.e(this.currentYearContentColor, androidx.compose.foundation.b.e(this.disabledYearContentColor, androidx.compose.foundation.b.e(this.yearContentColor, androidx.compose.foundation.b.e(this.subheadContentColor, androidx.compose.foundation.b.e(this.weekdayContentColor, androidx.compose.foundation.b.e(this.headlineContentColor, androidx.compose.foundation.b.e(this.titleContentColor, Color.m4139hashCodeimpl(this.containerColor) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final TextFieldColors takeOrElse$material3_release(TextFieldColors textFieldColors, s9.a aVar) {
        return textFieldColors == null ? (TextFieldColors) aVar.invoke() : textFieldColors;
    }

    @Composable
    public final State<Color> yearContainerColor$material3_release(boolean z10, boolean z11, Composer composer, int i10) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1306331107, i10, -1, "androidx.compose.material3.DatePickerColors.yearContainerColor (DatePicker.kt:978)");
        }
        State<Color> stateM106animateColorAsStateeuL9pac = SingleValueAnimationKt.m106animateColorAsStateeuL9pac(z10 ? z11 ? this.selectedYearContainerColor : this.disabledSelectedYearContainerColor : Color.Companion.m4167getTransparent0d7_KjU(), AnimationSpecKt.tween$default(100, 0, null, 6, null), null, null, composer, 0, 12);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return stateM106animateColorAsStateeuL9pac;
    }

    @Composable
    public final State<Color> yearContentColor$material3_release(boolean z10, boolean z11, boolean z12, Composer composer, int i10) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(874111097, i10, -1, "androidx.compose.material3.DatePickerColors.yearContentColor (DatePicker.kt:955)");
        }
        State<Color> stateM106animateColorAsStateeuL9pac = SingleValueAnimationKt.m106animateColorAsStateeuL9pac((z11 && z12) ? this.selectedYearContentColor : (!z11 || z12) ? z10 ? this.currentYearContentColor : z12 ? this.yearContentColor : this.disabledYearContentColor : this.disabledSelectedYearContentColor, AnimationSpecKt.tween$default(100, 0, null, 6, null), null, null, composer, 0, 12);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return stateM106animateColorAsStateeuL9pac;
    }

    private DatePickerColors(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, TextFieldColors textFieldColors) {
        this.containerColor = j10;
        this.titleContentColor = j11;
        this.headlineContentColor = j12;
        this.weekdayContentColor = j13;
        this.subheadContentColor = j14;
        this.navigationContentColor = j15;
        this.yearContentColor = j16;
        this.disabledYearContentColor = j17;
        this.currentYearContentColor = j18;
        this.selectedYearContentColor = j19;
        this.disabledSelectedYearContentColor = j20;
        this.selectedYearContainerColor = j21;
        this.disabledSelectedYearContainerColor = j22;
        this.dayContentColor = j23;
        this.disabledDayContentColor = j24;
        this.selectedDayContentColor = j25;
        this.disabledSelectedDayContentColor = j26;
        this.selectedDayContainerColor = j27;
        this.disabledSelectedDayContainerColor = j28;
        this.todayContentColor = j29;
        this.todayDateBorderColor = j30;
        this.dayInSelectionRangeContainerColor = j31;
        this.dayInSelectionRangeContentColor = j32;
        this.dividerColor = j33;
        this.dateTextFieldColors = textFieldColors;
    }
}
