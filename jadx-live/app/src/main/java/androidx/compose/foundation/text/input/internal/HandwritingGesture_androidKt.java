package androidx.compose.foundation.text.input.internal;

import android.graphics.PointF;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.TextLayoutResultProxy;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.text.MultiParagraph;
import androidx.compose.ui.text.TextGranularity;
import androidx.compose.ui.text.TextInclusionStrategy;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.input.EditCommand;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class HandwritingGesture_androidKt {
    private static final int LINE_FEED_CODE_POINT = 10;
    private static final int NBSP_CODE_POINT = 160;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: adjustHandwritingDeleteGestureRange-72CqOWE, reason: not valid java name */
    public static final long m1184adjustHandwritingDeleteGestureRange72CqOWE(long j10, CharSequence charSequence) {
        int iM6306getStartimpl = TextRange.m6306getStartimpl(j10);
        int iM6301getEndimpl = TextRange.m6301getEndimpl(j10);
        int iCodePointBefore = iM6306getStartimpl > 0 ? Character.codePointBefore(charSequence, iM6306getStartimpl) : 10;
        int iCodePointAt = iM6301getEndimpl < charSequence.length() ? Character.codePointAt(charSequence, iM6301getEndimpl) : 10;
        if (isWhitespaceExceptNewline(iCodePointBefore) && (isWhitespace(iCodePointAt) || isPunctuation(iCodePointAt))) {
            do {
                iM6306getStartimpl -= Character.charCount(iCodePointBefore);
                if (iM6306getStartimpl == 0) {
                    break;
                }
                iCodePointBefore = Character.codePointBefore(charSequence, iM6306getStartimpl);
            } while (isWhitespaceExceptNewline(iCodePointBefore));
            return TextRangeKt.TextRange(iM6306getStartimpl, iM6301getEndimpl);
        }
        if (!isWhitespaceExceptNewline(iCodePointAt)) {
            return j10;
        }
        if (!isWhitespace(iCodePointBefore) && !isPunctuation(iCodePointBefore)) {
            return j10;
        }
        do {
            iM6301getEndimpl += Character.charCount(iCodePointAt);
            if (iM6301getEndimpl == charSequence.length()) {
                break;
            }
            iCodePointAt = Character.codePointAt(charSequence, iM6301getEndimpl);
        } while (isWhitespaceExceptNewline(iCodePointAt));
        return TextRangeKt.TextRange(iM6306getStartimpl, iM6301getEndimpl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EditCommand compoundEditCommand(final EditCommand... editCommandArr) {
        return new EditCommand() { // from class: androidx.compose.foundation.text.input.internal.HandwritingGesture_androidKt.compoundEditCommand.1
            @Override // androidx.compose.ui.text.input.EditCommand
            public void applyTo(androidx.compose.ui.text.input.EditingBuffer editingBuffer) {
                for (EditCommand editCommand : editCommandArr) {
                    editCommand.applyTo(editingBuffer);
                }
            }
        };
    }

    /* JADX INFO: renamed from: enclosure-pWDy79M, reason: not valid java name */
    private static final long m1185enclosurepWDy79M(long j10, long j11) {
        return TextRangeKt.TextRange(Math.min(TextRange.m6306getStartimpl(j10), TextRange.m6306getStartimpl(j10)), Math.max(TextRange.m6301getEndimpl(j11), TextRange.m6301getEndimpl(j11)));
    }

    /* JADX INFO: renamed from: getLineForHandwritingGesture-d-4ec7I, reason: not valid java name */
    private static final int m1186getLineForHandwritingGestured4ec7I(MultiParagraph multiParagraph, long j10, ViewConfiguration viewConfiguration) {
        float handwritingGestureLineMargin = viewConfiguration != null ? viewConfiguration.getHandwritingGestureLineMargin() : 0.0f;
        int lineForVerticalPosition = multiParagraph.getLineForVerticalPosition(Offset.m3889getYimpl(j10));
        if (Offset.m3889getYimpl(j10) < multiParagraph.getLineTop(lineForVerticalPosition) - handwritingGestureLineMargin || Offset.m3889getYimpl(j10) > multiParagraph.getLineBottom(lineForVerticalPosition) + handwritingGestureLineMargin || Offset.m3888getXimpl(j10) < (-handwritingGestureLineMargin) || Offset.m3888getXimpl(j10) > multiParagraph.getWidth() + handwritingGestureLineMargin) {
            return -1;
        }
        return lineForVerticalPosition;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getOffsetForHandwritingGesture-d-4ec7I, reason: not valid java name */
    public static final int m1188getOffsetForHandwritingGestured4ec7I(TextLayoutState textLayoutState, long j10, ViewConfiguration viewConfiguration) {
        MultiParagraph multiParagraph;
        TextLayoutResult layoutResult = textLayoutState.getLayoutResult();
        if (layoutResult == null || (multiParagraph = layoutResult.getMultiParagraph()) == null) {
            return -1;
        }
        return m1189getOffsetForHandwritingGestureubNVwUQ(multiParagraph, j10, textLayoutState.getTextLayoutNodeCoordinates(), viewConfiguration);
    }

    /* JADX INFO: renamed from: getOffsetForHandwritingGesture-ubNVwUQ, reason: not valid java name */
    private static final int m1189getOffsetForHandwritingGestureubNVwUQ(MultiParagraph multiParagraph, long j10, LayoutCoordinates layoutCoordinates, ViewConfiguration viewConfiguration) {
        long jMo5557screenToLocalMKHz9U;
        int iM1186getLineForHandwritingGestured4ec7I;
        if (layoutCoordinates == null || (iM1186getLineForHandwritingGestured4ec7I = m1186getLineForHandwritingGestured4ec7I(multiParagraph, (jMo5557screenToLocalMKHz9U = layoutCoordinates.mo5557screenToLocalMKHz9U(j10)), viewConfiguration)) == -1) {
            return -1;
        }
        return multiParagraph.m6167getOffsetForPositionk4lQ0M(Offset.m3882copydBAh8RU$default(jMo5557screenToLocalMKHz9U, 0.0f, (multiParagraph.getLineBottom(iM1186getLineForHandwritingGestured4ec7I) + multiParagraph.getLineTop(iM1186getLineForHandwritingGestured4ec7I)) / 2.0f, 1, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getRangeForRemoveSpaceGesture-5iVPX68, reason: not valid java name */
    public static final long m1190getRangeForRemoveSpaceGesture5iVPX68(TextLayoutResult textLayoutResult, long j10, long j11, LayoutCoordinates layoutCoordinates, ViewConfiguration viewConfiguration) {
        if (textLayoutResult == null || layoutCoordinates == null) {
            return TextRange.Companion.m6311getZerod9O1mEE();
        }
        long jMo5557screenToLocalMKHz9U = layoutCoordinates.mo5557screenToLocalMKHz9U(j10);
        long jMo5557screenToLocalMKHz9U2 = layoutCoordinates.mo5557screenToLocalMKHz9U(j11);
        int iM1186getLineForHandwritingGestured4ec7I = m1186getLineForHandwritingGestured4ec7I(textLayoutResult.getMultiParagraph(), jMo5557screenToLocalMKHz9U, viewConfiguration);
        int iM1186getLineForHandwritingGestured4ec7I2 = m1186getLineForHandwritingGestured4ec7I(textLayoutResult.getMultiParagraph(), jMo5557screenToLocalMKHz9U2, viewConfiguration);
        if (iM1186getLineForHandwritingGestured4ec7I != -1) {
            if (iM1186getLineForHandwritingGestured4ec7I2 != -1) {
                iM1186getLineForHandwritingGestured4ec7I = Math.min(iM1186getLineForHandwritingGestured4ec7I, iM1186getLineForHandwritingGestured4ec7I2);
            }
            iM1186getLineForHandwritingGestured4ec7I2 = iM1186getLineForHandwritingGestured4ec7I;
        } else if (iM1186getLineForHandwritingGestured4ec7I2 == -1) {
            return TextRange.Companion.m6311getZerod9O1mEE();
        }
        float lineBottom = (textLayoutResult.getLineBottom(iM1186getLineForHandwritingGestured4ec7I2) + textLayoutResult.getLineTop(iM1186getLineForHandwritingGestured4ec7I2)) / 2;
        return textLayoutResult.getMultiParagraph().m6168getRangeForRect86BmAI(new Rect(Math.min(Offset.m3888getXimpl(jMo5557screenToLocalMKHz9U), Offset.m3888getXimpl(jMo5557screenToLocalMKHz9U2)), lineBottom - 0.1f, Math.max(Offset.m3888getXimpl(jMo5557screenToLocalMKHz9U), Offset.m3888getXimpl(jMo5557screenToLocalMKHz9U2)), lineBottom + 0.1f), TextGranularity.Companion.m6268getCharacterDRrd7Zo(), TextInclusionStrategy.Companion.getAnyOverlap());
    }

    /* JADX INFO: renamed from: getRangeForScreenRect-O048IG0, reason: not valid java name */
    private static final long m1191getRangeForScreenRectO048IG0(MultiParagraph multiParagraph, Rect rect, LayoutCoordinates layoutCoordinates, int i10, TextInclusionStrategy textInclusionStrategy) {
        return (multiParagraph == null || layoutCoordinates == null) ? TextRange.Companion.m6311getZerod9O1mEE() : multiParagraph.m6168getRangeForRect86BmAI(rect.m3925translatek4lQ0M(layoutCoordinates.mo5557screenToLocalMKHz9U(Offset.Companion.m3904getZeroF1C5BW0())), i10, textInclusionStrategy);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getRangeForScreenRect-OH9lIzo, reason: not valid java name */
    public static final long m1193getRangeForScreenRectOH9lIzo(TextLayoutState textLayoutState, Rect rect, int i10, TextInclusionStrategy textInclusionStrategy) {
        TextLayoutResult layoutResult = textLayoutState.getLayoutResult();
        return m1191getRangeForScreenRectO048IG0(layoutResult != null ? layoutResult.getMultiParagraph() : null, rect, textLayoutState.getTextLayoutNodeCoordinates(), i10, textInclusionStrategy);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getRangeForScreenRects-O048IG0, reason: not valid java name */
    public static final long m1195getRangeForScreenRectsO048IG0(TextLayoutState textLayoutState, Rect rect, Rect rect2, int i10, TextInclusionStrategy textInclusionStrategy) {
        long jM1193getRangeForScreenRectOH9lIzo = m1193getRangeForScreenRectOH9lIzo(textLayoutState, rect, i10, textInclusionStrategy);
        if (TextRange.m6300getCollapsedimpl(jM1193getRangeForScreenRectOH9lIzo)) {
            return TextRange.Companion.m6311getZerod9O1mEE();
        }
        long jM1193getRangeForScreenRectOH9lIzo2 = m1193getRangeForScreenRectOH9lIzo(textLayoutState, rect2, i10, textInclusionStrategy);
        return TextRange.m6300getCollapsedimpl(jM1193getRangeForScreenRectOH9lIzo2) ? TextRange.Companion.m6311getZerod9O1mEE() : m1185enclosurepWDy79M(jM1193getRangeForScreenRectOH9lIzo, jM1193getRangeForScreenRectOH9lIzo2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isBiDiBoundary(TextLayoutResult textLayoutResult, int i10) {
        int lineForOffset = textLayoutResult.getLineForOffset(i10);
        return (i10 == textLayoutResult.getLineStart(lineForOffset) || i10 == TextLayoutResult.getLineEnd$default(textLayoutResult, lineForOffset, false, 2, null)) ? textLayoutResult.getParagraphDirection(i10) != textLayoutResult.getBidiRunDirection(i10) : textLayoutResult.getBidiRunDirection(i10) != textLayoutResult.getBidiRunDirection(i10 - 1);
    }

    private static final boolean isNewline(int i10) {
        int type = Character.getType(i10);
        return type == 14 || type == 13 || i10 == 10;
    }

    private static final boolean isPunctuation(int i10) {
        int type = Character.getType(i10);
        return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
    }

    private static final boolean isWhitespace(int i10) {
        return Character.isWhitespace(i10) || i10 == NBSP_CODE_POINT;
    }

    private static final boolean isWhitespaceExceptNewline(int i10) {
        return isWhitespace(i10) && !isNewline(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long rangeOfWhitespaces(CharSequence charSequence, int i10) {
        int iCharCount = i10;
        while (iCharCount > 0) {
            int iCodePointBefore = CodepointHelpers_jvmKt.codePointBefore(charSequence, iCharCount);
            if (!isWhitespace(iCodePointBefore)) {
                break;
            }
            iCharCount -= Character.charCount(iCodePointBefore);
        }
        while (i10 < charSequence.length()) {
            int iCodePointAt = CodepointHelpers_jvmKt.codePointAt(charSequence, i10);
            if (!isWhitespace(iCodePointAt)) {
                break;
            }
            i10 += CodepointHelpers_jvmKt.charCount(iCodePointAt);
        }
        return TextRangeKt.TextRange(iCharCount, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long toOffset(PointF pointF) {
        return OffsetKt.Offset(pointF.x, pointF.y);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getOffsetForHandwritingGesture-d-4ec7I, reason: not valid java name */
    public static final int m1187getOffsetForHandwritingGestured4ec7I(LegacyTextFieldState legacyTextFieldState, long j10, ViewConfiguration viewConfiguration) {
        TextLayoutResult value;
        MultiParagraph multiParagraph;
        TextLayoutResultProxy layoutResult = legacyTextFieldState.getLayoutResult();
        if (layoutResult == null || (value = layoutResult.getValue()) == null || (multiParagraph = value.getMultiParagraph()) == null) {
            return -1;
        }
        return m1189getOffsetForHandwritingGestureubNVwUQ(multiParagraph, j10, legacyTextFieldState.getLayoutCoordinates(), viewConfiguration);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getRangeForScreenRect-OH9lIzo, reason: not valid java name */
    public static final long m1192getRangeForScreenRectOH9lIzo(LegacyTextFieldState legacyTextFieldState, Rect rect, int i10, TextInclusionStrategy textInclusionStrategy) {
        TextLayoutResult value;
        TextLayoutResultProxy layoutResult = legacyTextFieldState.getLayoutResult();
        return m1191getRangeForScreenRectO048IG0((layoutResult == null || (value = layoutResult.getValue()) == null) ? null : value.getMultiParagraph(), rect, legacyTextFieldState.getLayoutCoordinates(), i10, textInclusionStrategy);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getRangeForScreenRects-O048IG0, reason: not valid java name */
    public static final long m1194getRangeForScreenRectsO048IG0(LegacyTextFieldState legacyTextFieldState, Rect rect, Rect rect2, int i10, TextInclusionStrategy textInclusionStrategy) {
        long jM1192getRangeForScreenRectOH9lIzo = m1192getRangeForScreenRectOH9lIzo(legacyTextFieldState, rect, i10, textInclusionStrategy);
        if (TextRange.m6300getCollapsedimpl(jM1192getRangeForScreenRectOH9lIzo)) {
            return TextRange.Companion.m6311getZerod9O1mEE();
        }
        long jM1192getRangeForScreenRectOH9lIzo2 = m1192getRangeForScreenRectOH9lIzo(legacyTextFieldState, rect2, i10, textInclusionStrategy);
        return TextRange.m6300getCollapsedimpl(jM1192getRangeForScreenRectOH9lIzo2) ? TextRange.Companion.m6311getZerod9O1mEE() : m1185enclosurepWDy79M(jM1192getRangeForScreenRectOH9lIzo, jM1192getRangeForScreenRectOH9lIzo2);
    }
}
