package androidx.compose.material3;

import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.Stable;
import androidx.compose.ui.graphics.Color;
import androidx.media3.common.C;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@Immutable
public final class TextFieldColors {
    public static final int $stable = 0;
    private final long cursorColor;
    private final long disabledContainerColor;
    private final long disabledIndicatorColor;
    private final long disabledLabelColor;
    private final long disabledLeadingIconColor;
    private final long disabledPlaceholderColor;
    private final long disabledPrefixColor;
    private final long disabledSuffixColor;
    private final long disabledSupportingTextColor;
    private final long disabledTextColor;
    private final long disabledTrailingIconColor;
    private final long errorContainerColor;
    private final long errorCursorColor;
    private final long errorIndicatorColor;
    private final long errorLabelColor;
    private final long errorLeadingIconColor;
    private final long errorPlaceholderColor;
    private final long errorPrefixColor;
    private final long errorSuffixColor;
    private final long errorSupportingTextColor;
    private final long errorTextColor;
    private final long errorTrailingIconColor;
    private final long focusedContainerColor;
    private final long focusedIndicatorColor;
    private final long focusedLabelColor;
    private final long focusedLeadingIconColor;
    private final long focusedPlaceholderColor;
    private final long focusedPrefixColor;
    private final long focusedSuffixColor;
    private final long focusedSupportingTextColor;
    private final long focusedTextColor;
    private final long focusedTrailingIconColor;
    private final TextSelectionColors textSelectionColors;
    private final long unfocusedContainerColor;
    private final long unfocusedIndicatorColor;
    private final long unfocusedLabelColor;
    private final long unfocusedLeadingIconColor;
    private final long unfocusedPlaceholderColor;
    private final long unfocusedPrefixColor;
    private final long unfocusedSuffixColor;
    private final long unfocusedSupportingTextColor;
    private final long unfocusedTextColor;
    private final long unfocusedTrailingIconColor;

    public /* synthetic */ TextFieldColors(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, TextSelectionColors textSelectionColors, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, long j45, long j46, long j47, long j48, long j49, long j50, long j51, k kVar) {
        this(j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, textSelectionColors, j20, j21, j22, j23, j24, j25, j26, j27, j28, j29, j30, j31, j32, j33, j34, j35, j36, j37, j38, j39, j40, j41, j42, j43, j44, j45, j46, j47, j48, j49, j50, j51);
    }

    /* JADX INFO: renamed from: copy-ejIjP34$default, reason: not valid java name */
    public static /* synthetic */ TextFieldColors m2373copyejIjP34$default(TextFieldColors textFieldColors, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, TextSelectionColors textSelectionColors, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, long j45, long j46, long j47, long j48, long j49, long j50, long j51, int i10, int i11, Object obj) {
        long j52;
        long j53;
        long j54 = (i10 & 1) != 0 ? textFieldColors.focusedTextColor : j10;
        long j55 = (i10 & 2) != 0 ? textFieldColors.unfocusedTextColor : j11;
        long j56 = (i10 & 4) != 0 ? textFieldColors.disabledTextColor : j12;
        long j57 = (i10 & 8) != 0 ? textFieldColors.errorTextColor : j13;
        long j58 = (i10 & 16) != 0 ? textFieldColors.focusedContainerColor : j14;
        long j59 = (i10 & 32) != 0 ? textFieldColors.unfocusedContainerColor : j15;
        if ((i10 & 64) != 0) {
            j52 = j54;
            j53 = textFieldColors.disabledContainerColor;
        } else {
            j52 = j54;
            j53 = j16;
        }
        return textFieldColors.m2375copyejIjP34(j52, j55, j56, j57, j58, j59, j53, (i10 & 128) != 0 ? textFieldColors.errorContainerColor : j17, (i10 & 256) != 0 ? textFieldColors.cursorColor : j18, (i10 & 512) != 0 ? textFieldColors.errorCursorColor : j19, (i10 & 1024) != 0 ? textFieldColors.textSelectionColors : textSelectionColors, (i10 & 2048) != 0 ? textFieldColors.focusedIndicatorColor : j20, (i10 & 4096) != 0 ? textFieldColors.unfocusedIndicatorColor : j21, (i10 & 8192) != 0 ? textFieldColors.disabledIndicatorColor : j22, (i10 & 16384) != 0 ? textFieldColors.errorIndicatorColor : j23, (i10 & 32768) != 0 ? textFieldColors.focusedLeadingIconColor : j24, (i10 & 65536) != 0 ? textFieldColors.unfocusedLeadingIconColor : j25, (i10 & 131072) != 0 ? textFieldColors.disabledLeadingIconColor : j26, (i10 & 262144) != 0 ? textFieldColors.errorLeadingIconColor : j27, (i10 & 524288) != 0 ? textFieldColors.focusedTrailingIconColor : j28, (i10 & 1048576) != 0 ? textFieldColors.unfocusedTrailingIconColor : j29, (i10 & 2097152) != 0 ? textFieldColors.disabledTrailingIconColor : j30, (i10 & 4194304) != 0 ? textFieldColors.errorTrailingIconColor : j31, (i10 & 8388608) != 0 ? textFieldColors.focusedLabelColor : j32, (i10 & 16777216) != 0 ? textFieldColors.unfocusedLabelColor : j33, (i10 & 33554432) != 0 ? textFieldColors.disabledLabelColor : j34, (i10 & 67108864) != 0 ? textFieldColors.errorLabelColor : j35, (i10 & C.BUFFER_FLAG_FIRST_SAMPLE) != 0 ? textFieldColors.focusedPlaceholderColor : j36, (i10 & 268435456) != 0 ? textFieldColors.unfocusedPlaceholderColor : j37, (i10 & C.BUFFER_FLAG_LAST_SAMPLE) != 0 ? textFieldColors.disabledPlaceholderColor : j38, (i10 & 1073741824) != 0 ? textFieldColors.errorPlaceholderColor : j39, (i10 & Integer.MIN_VALUE) != 0 ? textFieldColors.focusedSupportingTextColor : j40, (i11 & 1) != 0 ? textFieldColors.unfocusedSupportingTextColor : j41, (i11 & 2) != 0 ? textFieldColors.disabledSupportingTextColor : j42, (i11 & 4) != 0 ? textFieldColors.errorSupportingTextColor : j43, (i11 & 8) != 0 ? textFieldColors.focusedPrefixColor : j44, (i11 & 16) != 0 ? textFieldColors.unfocusedPrefixColor : j45, (i11 & 32) != 0 ? textFieldColors.disabledPrefixColor : j46, (i11 & 64) != 0 ? textFieldColors.errorPrefixColor : j47, (i11 & 128) != 0 ? textFieldColors.focusedSuffixColor : j48, (i11 & 256) != 0 ? textFieldColors.unfocusedSuffixColor : j49, (i11 & 512) != 0 ? textFieldColors.disabledSuffixColor : j50, (i11 & 1024) != 0 ? textFieldColors.errorSuffixColor : j51);
    }

    @Stable
    /* JADX INFO: renamed from: containerColor-XeAY9LY$material3_release, reason: not valid java name */
    public final long m2374containerColorXeAY9LY$material3_release(boolean z10, boolean z11, boolean z12) {
        return !z10 ? this.disabledContainerColor : z11 ? this.errorContainerColor : z12 ? this.focusedContainerColor : this.unfocusedContainerColor;
    }

    /* JADX INFO: renamed from: copy-ejIjP34, reason: not valid java name */
    public final TextFieldColors m2375copyejIjP34(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, TextSelectionColors textSelectionColors, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, long j45, long j46, long j47, long j48, long j49, long j50, long j51) {
        return new TextFieldColors(j10 != 16 ? j10 : this.focusedTextColor, j11 != 16 ? j11 : this.unfocusedTextColor, j12 != 16 ? j12 : this.disabledTextColor, j13 != 16 ? j13 : this.errorTextColor, j14 != 16 ? j14 : this.focusedContainerColor, j15 != 16 ? j15 : this.unfocusedContainerColor, j16 != 16 ? j16 : this.disabledContainerColor, j17 != 16 ? j17 : this.errorContainerColor, j18 != 16 ? j18 : this.cursorColor, j19 != 16 ? j19 : this.errorCursorColor, takeOrElse$material3_release(textSelectionColors, new TextFieldColors$copy$11(this)), j20 != 16 ? j20 : this.focusedIndicatorColor, j21 != 16 ? j21 : this.unfocusedIndicatorColor, j22 != 16 ? j22 : this.disabledIndicatorColor, j23 != 16 ? j23 : this.errorIndicatorColor, j24 != 16 ? j24 : this.focusedLeadingIconColor, j25 != 16 ? j25 : this.unfocusedLeadingIconColor, j26 != 16 ? j26 : this.disabledLeadingIconColor, j27 != 16 ? j27 : this.errorLeadingIconColor, j28 != 16 ? j28 : this.focusedTrailingIconColor, j29 != 16 ? j29 : this.unfocusedTrailingIconColor, j30 != 16 ? j30 : this.disabledTrailingIconColor, j31 != 16 ? j31 : this.errorTrailingIconColor, j32 != 16 ? j32 : this.focusedLabelColor, j33 != 16 ? j33 : this.unfocusedLabelColor, j34 != 16 ? j34 : this.disabledLabelColor, j35 != 16 ? j35 : this.errorLabelColor, j36 != 16 ? j36 : this.focusedPlaceholderColor, j37 != 16 ? j37 : this.unfocusedPlaceholderColor, j38 != 16 ? j38 : this.disabledPlaceholderColor, j39 != 16 ? j39 : this.errorPlaceholderColor, j40 != 16 ? j40 : this.focusedSupportingTextColor, j41 != 16 ? j41 : this.unfocusedSupportingTextColor, j42 != 16 ? j42 : this.disabledSupportingTextColor, j43 != 16 ? j43 : this.errorSupportingTextColor, j44 != 16 ? j44 : this.focusedPrefixColor, j45 != 16 ? j45 : this.unfocusedPrefixColor, j46 != 16 ? j46 : this.disabledPrefixColor, j47 != 16 ? j47 : this.errorPrefixColor, j48 != 16 ? j48 : this.focusedSuffixColor, j49 != 16 ? j49 : this.unfocusedSuffixColor, j50 != 16 ? j50 : this.disabledSuffixColor, j51 != 16 ? j51 : this.errorSuffixColor, null);
    }

    @Stable
    /* JADX INFO: renamed from: cursorColor-vNxB06k$material3_release, reason: not valid java name */
    public final long m2376cursorColorvNxB06k$material3_release(boolean z10) {
        return z10 ? this.errorCursorColor : this.cursorColor;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof TextFieldColors)) {
            return false;
        }
        TextFieldColors textFieldColors = (TextFieldColors) obj;
        return Color.m4133equalsimpl0(this.focusedTextColor, textFieldColors.focusedTextColor) && Color.m4133equalsimpl0(this.unfocusedTextColor, textFieldColors.unfocusedTextColor) && Color.m4133equalsimpl0(this.disabledTextColor, textFieldColors.disabledTextColor) && Color.m4133equalsimpl0(this.errorTextColor, textFieldColors.errorTextColor) && Color.m4133equalsimpl0(this.focusedContainerColor, textFieldColors.focusedContainerColor) && Color.m4133equalsimpl0(this.unfocusedContainerColor, textFieldColors.unfocusedContainerColor) && Color.m4133equalsimpl0(this.disabledContainerColor, textFieldColors.disabledContainerColor) && Color.m4133equalsimpl0(this.errorContainerColor, textFieldColors.errorContainerColor) && Color.m4133equalsimpl0(this.cursorColor, textFieldColors.cursorColor) && Color.m4133equalsimpl0(this.errorCursorColor, textFieldColors.errorCursorColor) && s.b(this.textSelectionColors, textFieldColors.textSelectionColors) && Color.m4133equalsimpl0(this.focusedIndicatorColor, textFieldColors.focusedIndicatorColor) && Color.m4133equalsimpl0(this.unfocusedIndicatorColor, textFieldColors.unfocusedIndicatorColor) && Color.m4133equalsimpl0(this.disabledIndicatorColor, textFieldColors.disabledIndicatorColor) && Color.m4133equalsimpl0(this.errorIndicatorColor, textFieldColors.errorIndicatorColor) && Color.m4133equalsimpl0(this.focusedLeadingIconColor, textFieldColors.focusedLeadingIconColor) && Color.m4133equalsimpl0(this.unfocusedLeadingIconColor, textFieldColors.unfocusedLeadingIconColor) && Color.m4133equalsimpl0(this.disabledLeadingIconColor, textFieldColors.disabledLeadingIconColor) && Color.m4133equalsimpl0(this.errorLeadingIconColor, textFieldColors.errorLeadingIconColor) && Color.m4133equalsimpl0(this.focusedTrailingIconColor, textFieldColors.focusedTrailingIconColor) && Color.m4133equalsimpl0(this.unfocusedTrailingIconColor, textFieldColors.unfocusedTrailingIconColor) && Color.m4133equalsimpl0(this.disabledTrailingIconColor, textFieldColors.disabledTrailingIconColor) && Color.m4133equalsimpl0(this.errorTrailingIconColor, textFieldColors.errorTrailingIconColor) && Color.m4133equalsimpl0(this.focusedLabelColor, textFieldColors.focusedLabelColor) && Color.m4133equalsimpl0(this.unfocusedLabelColor, textFieldColors.unfocusedLabelColor) && Color.m4133equalsimpl0(this.disabledLabelColor, textFieldColors.disabledLabelColor) && Color.m4133equalsimpl0(this.errorLabelColor, textFieldColors.errorLabelColor) && Color.m4133equalsimpl0(this.focusedPlaceholderColor, textFieldColors.focusedPlaceholderColor) && Color.m4133equalsimpl0(this.unfocusedPlaceholderColor, textFieldColors.unfocusedPlaceholderColor) && Color.m4133equalsimpl0(this.disabledPlaceholderColor, textFieldColors.disabledPlaceholderColor) && Color.m4133equalsimpl0(this.errorPlaceholderColor, textFieldColors.errorPlaceholderColor) && Color.m4133equalsimpl0(this.focusedSupportingTextColor, textFieldColors.focusedSupportingTextColor) && Color.m4133equalsimpl0(this.unfocusedSupportingTextColor, textFieldColors.unfocusedSupportingTextColor) && Color.m4133equalsimpl0(this.disabledSupportingTextColor, textFieldColors.disabledSupportingTextColor) && Color.m4133equalsimpl0(this.errorSupportingTextColor, textFieldColors.errorSupportingTextColor) && Color.m4133equalsimpl0(this.focusedPrefixColor, textFieldColors.focusedPrefixColor) && Color.m4133equalsimpl0(this.unfocusedPrefixColor, textFieldColors.unfocusedPrefixColor) && Color.m4133equalsimpl0(this.disabledPrefixColor, textFieldColors.disabledPrefixColor) && Color.m4133equalsimpl0(this.errorPrefixColor, textFieldColors.errorPrefixColor) && Color.m4133equalsimpl0(this.focusedSuffixColor, textFieldColors.focusedSuffixColor) && Color.m4133equalsimpl0(this.unfocusedSuffixColor, textFieldColors.unfocusedSuffixColor) && Color.m4133equalsimpl0(this.disabledSuffixColor, textFieldColors.disabledSuffixColor) && Color.m4133equalsimpl0(this.errorSuffixColor, textFieldColors.errorSuffixColor);
    }

    /* JADX INFO: renamed from: getCursorColor-0d7_KjU, reason: not valid java name */
    public final long m2377getCursorColor0d7_KjU() {
        return this.cursorColor;
    }

    /* JADX INFO: renamed from: getDisabledContainerColor-0d7_KjU, reason: not valid java name */
    public final long m2378getDisabledContainerColor0d7_KjU() {
        return this.disabledContainerColor;
    }

    /* JADX INFO: renamed from: getDisabledIndicatorColor-0d7_KjU, reason: not valid java name */
    public final long m2379getDisabledIndicatorColor0d7_KjU() {
        return this.disabledIndicatorColor;
    }

    /* JADX INFO: renamed from: getDisabledLabelColor-0d7_KjU, reason: not valid java name */
    public final long m2380getDisabledLabelColor0d7_KjU() {
        return this.disabledLabelColor;
    }

    /* JADX INFO: renamed from: getDisabledLeadingIconColor-0d7_KjU, reason: not valid java name */
    public final long m2381getDisabledLeadingIconColor0d7_KjU() {
        return this.disabledLeadingIconColor;
    }

    /* JADX INFO: renamed from: getDisabledPlaceholderColor-0d7_KjU, reason: not valid java name */
    public final long m2382getDisabledPlaceholderColor0d7_KjU() {
        return this.disabledPlaceholderColor;
    }

    /* JADX INFO: renamed from: getDisabledPrefixColor-0d7_KjU, reason: not valid java name */
    public final long m2383getDisabledPrefixColor0d7_KjU() {
        return this.disabledPrefixColor;
    }

    /* JADX INFO: renamed from: getDisabledSuffixColor-0d7_KjU, reason: not valid java name */
    public final long m2384getDisabledSuffixColor0d7_KjU() {
        return this.disabledSuffixColor;
    }

    /* JADX INFO: renamed from: getDisabledSupportingTextColor-0d7_KjU, reason: not valid java name */
    public final long m2385getDisabledSupportingTextColor0d7_KjU() {
        return this.disabledSupportingTextColor;
    }

    /* JADX INFO: renamed from: getDisabledTextColor-0d7_KjU, reason: not valid java name */
    public final long m2386getDisabledTextColor0d7_KjU() {
        return this.disabledTextColor;
    }

    /* JADX INFO: renamed from: getDisabledTrailingIconColor-0d7_KjU, reason: not valid java name */
    public final long m2387getDisabledTrailingIconColor0d7_KjU() {
        return this.disabledTrailingIconColor;
    }

    /* JADX INFO: renamed from: getErrorContainerColor-0d7_KjU, reason: not valid java name */
    public final long m2388getErrorContainerColor0d7_KjU() {
        return this.errorContainerColor;
    }

    /* JADX INFO: renamed from: getErrorCursorColor-0d7_KjU, reason: not valid java name */
    public final long m2389getErrorCursorColor0d7_KjU() {
        return this.errorCursorColor;
    }

    /* JADX INFO: renamed from: getErrorIndicatorColor-0d7_KjU, reason: not valid java name */
    public final long m2390getErrorIndicatorColor0d7_KjU() {
        return this.errorIndicatorColor;
    }

    /* JADX INFO: renamed from: getErrorLabelColor-0d7_KjU, reason: not valid java name */
    public final long m2391getErrorLabelColor0d7_KjU() {
        return this.errorLabelColor;
    }

    /* JADX INFO: renamed from: getErrorLeadingIconColor-0d7_KjU, reason: not valid java name */
    public final long m2392getErrorLeadingIconColor0d7_KjU() {
        return this.errorLeadingIconColor;
    }

    /* JADX INFO: renamed from: getErrorPlaceholderColor-0d7_KjU, reason: not valid java name */
    public final long m2393getErrorPlaceholderColor0d7_KjU() {
        return this.errorPlaceholderColor;
    }

    /* JADX INFO: renamed from: getErrorPrefixColor-0d7_KjU, reason: not valid java name */
    public final long m2394getErrorPrefixColor0d7_KjU() {
        return this.errorPrefixColor;
    }

    /* JADX INFO: renamed from: getErrorSuffixColor-0d7_KjU, reason: not valid java name */
    public final long m2395getErrorSuffixColor0d7_KjU() {
        return this.errorSuffixColor;
    }

    /* JADX INFO: renamed from: getErrorSupportingTextColor-0d7_KjU, reason: not valid java name */
    public final long m2396getErrorSupportingTextColor0d7_KjU() {
        return this.errorSupportingTextColor;
    }

    /* JADX INFO: renamed from: getErrorTextColor-0d7_KjU, reason: not valid java name */
    public final long m2397getErrorTextColor0d7_KjU() {
        return this.errorTextColor;
    }

    /* JADX INFO: renamed from: getErrorTrailingIconColor-0d7_KjU, reason: not valid java name */
    public final long m2398getErrorTrailingIconColor0d7_KjU() {
        return this.errorTrailingIconColor;
    }

    /* JADX INFO: renamed from: getFocusedContainerColor-0d7_KjU, reason: not valid java name */
    public final long m2399getFocusedContainerColor0d7_KjU() {
        return this.focusedContainerColor;
    }

    /* JADX INFO: renamed from: getFocusedIndicatorColor-0d7_KjU, reason: not valid java name */
    public final long m2400getFocusedIndicatorColor0d7_KjU() {
        return this.focusedIndicatorColor;
    }

    /* JADX INFO: renamed from: getFocusedLabelColor-0d7_KjU, reason: not valid java name */
    public final long m2401getFocusedLabelColor0d7_KjU() {
        return this.focusedLabelColor;
    }

    /* JADX INFO: renamed from: getFocusedLeadingIconColor-0d7_KjU, reason: not valid java name */
    public final long m2402getFocusedLeadingIconColor0d7_KjU() {
        return this.focusedLeadingIconColor;
    }

    /* JADX INFO: renamed from: getFocusedPlaceholderColor-0d7_KjU, reason: not valid java name */
    public final long m2403getFocusedPlaceholderColor0d7_KjU() {
        return this.focusedPlaceholderColor;
    }

    /* JADX INFO: renamed from: getFocusedPrefixColor-0d7_KjU, reason: not valid java name */
    public final long m2404getFocusedPrefixColor0d7_KjU() {
        return this.focusedPrefixColor;
    }

    /* JADX INFO: renamed from: getFocusedSuffixColor-0d7_KjU, reason: not valid java name */
    public final long m2405getFocusedSuffixColor0d7_KjU() {
        return this.focusedSuffixColor;
    }

    /* JADX INFO: renamed from: getFocusedSupportingTextColor-0d7_KjU, reason: not valid java name */
    public final long m2406getFocusedSupportingTextColor0d7_KjU() {
        return this.focusedSupportingTextColor;
    }

    /* JADX INFO: renamed from: getFocusedTextColor-0d7_KjU, reason: not valid java name */
    public final long m2407getFocusedTextColor0d7_KjU() {
        return this.focusedTextColor;
    }

    /* JADX INFO: renamed from: getFocusedTrailingIconColor-0d7_KjU, reason: not valid java name */
    public final long m2408getFocusedTrailingIconColor0d7_KjU() {
        return this.focusedTrailingIconColor;
    }

    public final TextSelectionColors getTextSelectionColors() {
        return this.textSelectionColors;
    }

    /* JADX INFO: renamed from: getUnfocusedContainerColor-0d7_KjU, reason: not valid java name */
    public final long m2409getUnfocusedContainerColor0d7_KjU() {
        return this.unfocusedContainerColor;
    }

    /* JADX INFO: renamed from: getUnfocusedIndicatorColor-0d7_KjU, reason: not valid java name */
    public final long m2410getUnfocusedIndicatorColor0d7_KjU() {
        return this.unfocusedIndicatorColor;
    }

    /* JADX INFO: renamed from: getUnfocusedLabelColor-0d7_KjU, reason: not valid java name */
    public final long m2411getUnfocusedLabelColor0d7_KjU() {
        return this.unfocusedLabelColor;
    }

    /* JADX INFO: renamed from: getUnfocusedLeadingIconColor-0d7_KjU, reason: not valid java name */
    public final long m2412getUnfocusedLeadingIconColor0d7_KjU() {
        return this.unfocusedLeadingIconColor;
    }

    /* JADX INFO: renamed from: getUnfocusedPlaceholderColor-0d7_KjU, reason: not valid java name */
    public final long m2413getUnfocusedPlaceholderColor0d7_KjU() {
        return this.unfocusedPlaceholderColor;
    }

    /* JADX INFO: renamed from: getUnfocusedPrefixColor-0d7_KjU, reason: not valid java name */
    public final long m2414getUnfocusedPrefixColor0d7_KjU() {
        return this.unfocusedPrefixColor;
    }

    /* JADX INFO: renamed from: getUnfocusedSuffixColor-0d7_KjU, reason: not valid java name */
    public final long m2415getUnfocusedSuffixColor0d7_KjU() {
        return this.unfocusedSuffixColor;
    }

    /* JADX INFO: renamed from: getUnfocusedSupportingTextColor-0d7_KjU, reason: not valid java name */
    public final long m2416getUnfocusedSupportingTextColor0d7_KjU() {
        return this.unfocusedSupportingTextColor;
    }

    /* JADX INFO: renamed from: getUnfocusedTextColor-0d7_KjU, reason: not valid java name */
    public final long m2417getUnfocusedTextColor0d7_KjU() {
        return this.unfocusedTextColor;
    }

    /* JADX INFO: renamed from: getUnfocusedTrailingIconColor-0d7_KjU, reason: not valid java name */
    public final long m2418getUnfocusedTrailingIconColor0d7_KjU() {
        return this.unfocusedTrailingIconColor;
    }

    public int hashCode() {
        return Color.m4139hashCodeimpl(this.errorSuffixColor) + androidx.compose.foundation.b.e(this.disabledSuffixColor, androidx.compose.foundation.b.e(this.unfocusedSuffixColor, androidx.compose.foundation.b.e(this.focusedSuffixColor, androidx.compose.foundation.b.e(this.errorPrefixColor, androidx.compose.foundation.b.e(this.disabledPrefixColor, androidx.compose.foundation.b.e(this.unfocusedPrefixColor, androidx.compose.foundation.b.e(this.focusedPrefixColor, androidx.compose.foundation.b.e(this.errorSupportingTextColor, androidx.compose.foundation.b.e(this.disabledSupportingTextColor, androidx.compose.foundation.b.e(this.unfocusedSupportingTextColor, androidx.compose.foundation.b.e(this.focusedSupportingTextColor, androidx.compose.foundation.b.e(this.errorPlaceholderColor, androidx.compose.foundation.b.e(this.disabledPlaceholderColor, androidx.compose.foundation.b.e(this.unfocusedPlaceholderColor, androidx.compose.foundation.b.e(this.focusedPlaceholderColor, androidx.compose.foundation.b.e(this.errorLabelColor, androidx.compose.foundation.b.e(this.disabledLabelColor, androidx.compose.foundation.b.e(this.unfocusedLabelColor, androidx.compose.foundation.b.e(this.focusedLabelColor, androidx.compose.foundation.b.e(this.errorTrailingIconColor, androidx.compose.foundation.b.e(this.disabledTrailingIconColor, androidx.compose.foundation.b.e(this.unfocusedTrailingIconColor, androidx.compose.foundation.b.e(this.focusedTrailingIconColor, androidx.compose.foundation.b.e(this.errorLeadingIconColor, androidx.compose.foundation.b.e(this.disabledLeadingIconColor, androidx.compose.foundation.b.e(this.unfocusedLeadingIconColor, androidx.compose.foundation.b.e(this.focusedLeadingIconColor, androidx.compose.foundation.b.e(this.errorIndicatorColor, androidx.compose.foundation.b.e(this.disabledIndicatorColor, androidx.compose.foundation.b.e(this.unfocusedIndicatorColor, androidx.compose.foundation.b.e(this.focusedIndicatorColor, (this.textSelectionColors.hashCode() + androidx.compose.foundation.b.e(this.errorCursorColor, androidx.compose.foundation.b.e(this.cursorColor, androidx.compose.foundation.b.e(this.errorContainerColor, androidx.compose.foundation.b.e(this.disabledContainerColor, androidx.compose.foundation.b.e(this.unfocusedContainerColor, androidx.compose.foundation.b.e(this.focusedContainerColor, androidx.compose.foundation.b.e(this.errorTextColor, androidx.compose.foundation.b.e(this.disabledTextColor, androidx.compose.foundation.b.e(this.unfocusedTextColor, Color.m4139hashCodeimpl(this.focusedTextColor) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31)) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    @Stable
    /* JADX INFO: renamed from: indicatorColor-XeAY9LY$material3_release, reason: not valid java name */
    public final long m2419indicatorColorXeAY9LY$material3_release(boolean z10, boolean z11, boolean z12) {
        return !z10 ? this.disabledIndicatorColor : z11 ? this.errorIndicatorColor : z12 ? this.focusedIndicatorColor : this.unfocusedIndicatorColor;
    }

    @Stable
    /* JADX INFO: renamed from: labelColor-XeAY9LY$material3_release, reason: not valid java name */
    public final long m2420labelColorXeAY9LY$material3_release(boolean z10, boolean z11, boolean z12) {
        return !z10 ? this.disabledLabelColor : z11 ? this.errorLabelColor : z12 ? this.focusedLabelColor : this.unfocusedLabelColor;
    }

    @Stable
    /* JADX INFO: renamed from: leadingIconColor-XeAY9LY$material3_release, reason: not valid java name */
    public final long m2421leadingIconColorXeAY9LY$material3_release(boolean z10, boolean z11, boolean z12) {
        return !z10 ? this.disabledLeadingIconColor : z11 ? this.errorLeadingIconColor : z12 ? this.focusedLeadingIconColor : this.unfocusedLeadingIconColor;
    }

    @Stable
    /* JADX INFO: renamed from: placeholderColor-XeAY9LY$material3_release, reason: not valid java name */
    public final long m2422placeholderColorXeAY9LY$material3_release(boolean z10, boolean z11, boolean z12) {
        return !z10 ? this.disabledPlaceholderColor : z11 ? this.errorPlaceholderColor : z12 ? this.focusedPlaceholderColor : this.unfocusedPlaceholderColor;
    }

    @Stable
    /* JADX INFO: renamed from: prefixColor-XeAY9LY$material3_release, reason: not valid java name */
    public final long m2423prefixColorXeAY9LY$material3_release(boolean z10, boolean z11, boolean z12) {
        return !z10 ? this.disabledPrefixColor : z11 ? this.errorPrefixColor : z12 ? this.focusedPrefixColor : this.unfocusedPrefixColor;
    }

    @Stable
    /* JADX INFO: renamed from: suffixColor-XeAY9LY$material3_release, reason: not valid java name */
    public final long m2424suffixColorXeAY9LY$material3_release(boolean z10, boolean z11, boolean z12) {
        return !z10 ? this.disabledSuffixColor : z11 ? this.errorSuffixColor : z12 ? this.focusedSuffixColor : this.unfocusedSuffixColor;
    }

    @Stable
    /* JADX INFO: renamed from: supportingTextColor-XeAY9LY$material3_release, reason: not valid java name */
    public final long m2425supportingTextColorXeAY9LY$material3_release(boolean z10, boolean z11, boolean z12) {
        return !z10 ? this.disabledSupportingTextColor : z11 ? this.errorSupportingTextColor : z12 ? this.focusedSupportingTextColor : this.unfocusedSupportingTextColor;
    }

    public final TextSelectionColors takeOrElse$material3_release(TextSelectionColors textSelectionColors, s9.a aVar) {
        return textSelectionColors == null ? (TextSelectionColors) aVar.invoke() : textSelectionColors;
    }

    @Stable
    /* JADX INFO: renamed from: textColor-XeAY9LY$material3_release, reason: not valid java name */
    public final long m2426textColorXeAY9LY$material3_release(boolean z10, boolean z11, boolean z12) {
        return !z10 ? this.disabledTextColor : z11 ? this.errorTextColor : z12 ? this.focusedTextColor : this.unfocusedTextColor;
    }

    @Stable
    /* JADX INFO: renamed from: trailingIconColor-XeAY9LY$material3_release, reason: not valid java name */
    public final long m2427trailingIconColorXeAY9LY$material3_release(boolean z10, boolean z11, boolean z12) {
        return !z10 ? this.disabledTrailingIconColor : z11 ? this.errorTrailingIconColor : z12 ? this.focusedTrailingIconColor : this.unfocusedTrailingIconColor;
    }

    private TextFieldColors(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, TextSelectionColors textSelectionColors, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, long j45, long j46, long j47, long j48, long j49, long j50, long j51) {
        this.focusedTextColor = j10;
        this.unfocusedTextColor = j11;
        this.disabledTextColor = j12;
        this.errorTextColor = j13;
        this.focusedContainerColor = j14;
        this.unfocusedContainerColor = j15;
        this.disabledContainerColor = j16;
        this.errorContainerColor = j17;
        this.cursorColor = j18;
        this.errorCursorColor = j19;
        this.textSelectionColors = textSelectionColors;
        this.focusedIndicatorColor = j20;
        this.unfocusedIndicatorColor = j21;
        this.disabledIndicatorColor = j22;
        this.errorIndicatorColor = j23;
        this.focusedLeadingIconColor = j24;
        this.unfocusedLeadingIconColor = j25;
        this.disabledLeadingIconColor = j26;
        this.errorLeadingIconColor = j27;
        this.focusedTrailingIconColor = j28;
        this.unfocusedTrailingIconColor = j29;
        this.disabledTrailingIconColor = j30;
        this.errorTrailingIconColor = j31;
        this.focusedLabelColor = j32;
        this.unfocusedLabelColor = j33;
        this.disabledLabelColor = j34;
        this.errorLabelColor = j35;
        this.focusedPlaceholderColor = j36;
        this.unfocusedPlaceholderColor = j37;
        this.disabledPlaceholderColor = j38;
        this.errorPlaceholderColor = j39;
        this.focusedSupportingTextColor = j40;
        this.unfocusedSupportingTextColor = j41;
        this.disabledSupportingTextColor = j42;
        this.errorSupportingTextColor = j43;
        this.focusedPrefixColor = j44;
        this.unfocusedPrefixColor = j45;
        this.disabledPrefixColor = j46;
        this.errorPrefixColor = j47;
        this.focusedSuffixColor = j48;
        this.unfocusedSuffixColor = j49;
        this.disabledSuffixColor = j50;
        this.errorSuffixColor = j51;
    }
}
