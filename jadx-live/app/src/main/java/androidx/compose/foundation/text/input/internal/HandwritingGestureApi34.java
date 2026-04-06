package androidx.compose.foundation.text.input.internal;

import android.os.CancellationSignal;
import android.view.inputmethod.DeleteGesture;
import android.view.inputmethod.DeleteRangeGesture;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InsertGesture;
import android.view.inputmethod.JoinOrSplitGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import android.view.inputmethod.RemoveSpaceGesture;
import android.view.inputmethod.SelectGesture;
import android.view.inputmethod.SelectRangeGesture;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.TextLayoutResultProxy;
import androidx.compose.foundation.text.input.InputTransformation;
import androidx.compose.foundation.text.input.TextFieldState;
import androidx.compose.foundation.text.input.TextHighlightType;
import androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.RectHelper_androidKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextGranularity;
import androidx.compose.ui.text.TextInclusionStrategy;
import androidx.compose.ui.text.TextLayoutInput;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.input.CommitTextCommand;
import androidx.compose.ui.text.input.DeleteSurroundingTextCommand;
import androidx.compose.ui.text.input.SetSelectionCommand;
import ba.o;
import kotlin.jvm.internal.j0;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 1)
@RequiresApi(34)
public final class HandwritingGestureApi34 {
    public static final int $stable = 0;
    public static final HandwritingGestureApi34 INSTANCE = new HandwritingGestureApi34();

    private HandwritingGestureApi34() {
    }

    @DoNotInline
    private final int fallback(TransformedTextFieldState transformedTextFieldState, HandwritingGesture handwritingGesture) {
        TextFieldState textFieldState = transformedTextFieldState.textFieldState;
        InputTransformation inputTransformation = transformedTextFieldState.inputTransformation;
        TextFieldEditUndoBehavior textFieldEditUndoBehavior = TextFieldEditUndoBehavior.MergeIfPossible;
        textFieldState.getMainBuffer$foundation_release().getChangeTracker().clearChanges();
        textFieldState.getMainBuffer$foundation_release().clearHighlight();
        textFieldState.commitEditAsUser(inputTransformation, true, textFieldEditUndoBehavior);
        String fallbackText = handwritingGesture.getFallbackText();
        if (fallbackText == null) {
            return 3;
        }
        TransformedTextFieldState.replaceSelectedText$default(transformedTextFieldState, fallbackText, true, null, 4, null);
        return 5;
    }

    @DoNotInline
    private final int fallbackOnLegacyTextField(HandwritingGesture handwritingGesture, s9.c cVar) {
        String fallbackText = handwritingGesture.getFallbackText();
        if (fallbackText == null) {
            return 3;
        }
        cVar.invoke(new CommitTextCommand(fallbackText, 1));
        return 5;
    }

    /* JADX INFO: renamed from: highlightRange-XJREzCE, reason: not valid java name */
    private final void m1171highlightRangeXJREzCE(TransformedTextFieldState transformedTextFieldState, long j10, int i10) {
        if (!TextRange.m6300getCollapsedimpl(j10)) {
            transformedTextFieldState.m1255highlightCharsIn7RAjNK8(i10, j10);
            return;
        }
        TextFieldState textFieldState = transformedTextFieldState.textFieldState;
        InputTransformation inputTransformation = transformedTextFieldState.inputTransformation;
        TextFieldEditUndoBehavior textFieldEditUndoBehavior = TextFieldEditUndoBehavior.MergeIfPossible;
        textFieldState.getMainBuffer$foundation_release().getChangeTracker().clearChanges();
        textFieldState.getMainBuffer$foundation_release().clearHighlight();
        textFieldState.commitEditAsUser(inputTransformation, true, textFieldEditUndoBehavior);
    }

    @DoNotInline
    private final int performDeleteGesture(TransformedTextFieldState transformedTextFieldState, DeleteGesture deleteGesture, TextLayoutState textLayoutState) {
        int iM1175toTextGranularityNUwxegE = m1175toTextGranularityNUwxegE(deleteGesture.getGranularity());
        long jM1193getRangeForScreenRectOH9lIzo = HandwritingGesture_androidKt.m1193getRangeForScreenRectOH9lIzo(textLayoutState, RectHelper_androidKt.toComposeRect(deleteGesture.getDeletionArea()), iM1175toTextGranularityNUwxegE, TextInclusionStrategy.Companion.getContainsCenter());
        if (TextRange.m6300getCollapsedimpl(jM1193getRangeForScreenRectOH9lIzo)) {
            return INSTANCE.fallback(transformedTextFieldState, e.n(deleteGesture));
        }
        m1172performDeletionSbBc2M(transformedTextFieldState, jM1193getRangeForScreenRectOH9lIzo, TextGranularity.m6264equalsimpl0(iM1175toTextGranularityNUwxegE, TextGranularity.Companion.m6269getWordDRrd7Zo()));
        return 1;
    }

    @DoNotInline
    private final int performDeleteRangeGesture(TransformedTextFieldState transformedTextFieldState, DeleteRangeGesture deleteRangeGesture, TextLayoutState textLayoutState) {
        int iM1175toTextGranularityNUwxegE = m1175toTextGranularityNUwxegE(deleteRangeGesture.getGranularity());
        long jM1195getRangeForScreenRectsO048IG0 = HandwritingGesture_androidKt.m1195getRangeForScreenRectsO048IG0(textLayoutState, RectHelper_androidKt.toComposeRect(deleteRangeGesture.getDeletionStartArea()), RectHelper_androidKt.toComposeRect(deleteRangeGesture.getDeletionEndArea()), iM1175toTextGranularityNUwxegE, TextInclusionStrategy.Companion.getContainsCenter());
        if (TextRange.m6300getCollapsedimpl(jM1195getRangeForScreenRectsO048IG0)) {
            return INSTANCE.fallback(transformedTextFieldState, e.n(deleteRangeGesture));
        }
        m1172performDeletionSbBc2M(transformedTextFieldState, jM1195getRangeForScreenRectsO048IG0, TextGranularity.m6264equalsimpl0(iM1175toTextGranularityNUwxegE, TextGranularity.Companion.m6269getWordDRrd7Zo()));
        return 1;
    }

    @DoNotInline
    /* JADX INFO: renamed from: performDeletion-Sb-Bc2M, reason: not valid java name */
    private final void m1172performDeletionSbBc2M(TransformedTextFieldState transformedTextFieldState, long j10, boolean z10) {
        if (z10) {
            j10 = HandwritingGesture_androidKt.m1184adjustHandwritingDeleteGestureRange72CqOWE(j10, transformedTextFieldState.getVisualText());
        }
        TransformedTextFieldState.m1254replaceTextM8tDOmk$default(transformedTextFieldState, "", j10, null, false, 12, null);
    }

    @DoNotInline
    /* JADX INFO: renamed from: performDeletionOnLegacyTextField-vJH6DeI, reason: not valid java name */
    private final void m1173performDeletionOnLegacyTextFieldvJH6DeI(long j10, AnnotatedString annotatedString, boolean z10, s9.c cVar) {
        if (z10) {
            j10 = HandwritingGesture_androidKt.m1184adjustHandwritingDeleteGestureRange72CqOWE(j10, annotatedString);
        }
        cVar.invoke(HandwritingGesture_androidKt.compoundEditCommand(new SetSelectionCommand(TextRange.m6301getEndimpl(j10), TextRange.m6301getEndimpl(j10)), new DeleteSurroundingTextCommand(TextRange.m6302getLengthimpl(j10), 0)));
    }

    @DoNotInline
    private final int performInsertGesture(TransformedTextFieldState transformedTextFieldState, InsertGesture insertGesture, TextLayoutState textLayoutState, ViewConfiguration viewConfiguration) {
        int iM1188getOffsetForHandwritingGestured4ec7I = HandwritingGesture_androidKt.m1188getOffsetForHandwritingGestured4ec7I(textLayoutState, HandwritingGesture_androidKt.toOffset(insertGesture.getInsertionPoint()), viewConfiguration);
        if (iM1188getOffsetForHandwritingGestured4ec7I == -1) {
            return fallback(transformedTextFieldState, e.n(insertGesture));
        }
        TransformedTextFieldState.m1254replaceTextM8tDOmk$default(transformedTextFieldState, insertGesture.getTextToInsert(), TextRangeKt.TextRange(iM1188getOffsetForHandwritingGestured4ec7I), null, false, 12, null);
        return 1;
    }

    @DoNotInline
    private final void performInsertionOnLegacyTextField(int i10, String str, s9.c cVar) {
        cVar.invoke(HandwritingGesture_androidKt.compoundEditCommand(new SetSelectionCommand(i10, i10), new CommitTextCommand(str, 1)));
    }

    @DoNotInline
    private final int performJoinOrSplitGesture(TransformedTextFieldState transformedTextFieldState, JoinOrSplitGesture joinOrSplitGesture, TextLayoutState textLayoutState, ViewConfiguration viewConfiguration) {
        TextLayoutResult layoutResult;
        if (transformedTextFieldState.getOutputText() != transformedTextFieldState.getUntransformedText()) {
            return 3;
        }
        int iM1188getOffsetForHandwritingGestured4ec7I = HandwritingGesture_androidKt.m1188getOffsetForHandwritingGestured4ec7I(textLayoutState, HandwritingGesture_androidKt.toOffset(joinOrSplitGesture.getJoinOrSplitPoint()), viewConfiguration);
        if (iM1188getOffsetForHandwritingGestured4ec7I == -1 || ((layoutResult = textLayoutState.getLayoutResult()) != null && HandwritingGesture_androidKt.isBiDiBoundary(layoutResult, iM1188getOffsetForHandwritingGestured4ec7I))) {
            return fallback(transformedTextFieldState, e.n(joinOrSplitGesture));
        }
        long jRangeOfWhitespaces = HandwritingGesture_androidKt.rangeOfWhitespaces(transformedTextFieldState.getVisualText(), iM1188getOffsetForHandwritingGestured4ec7I);
        if (TextRange.m6300getCollapsedimpl(jRangeOfWhitespaces)) {
            TransformedTextFieldState.m1254replaceTextM8tDOmk$default(transformedTextFieldState, " ", jRangeOfWhitespaces, null, false, 12, null);
            return 1;
        }
        m1172performDeletionSbBc2M(transformedTextFieldState, jRangeOfWhitespaces, false);
        return 1;
    }

    @DoNotInline
    private final int performRemoveSpaceGesture(TransformedTextFieldState transformedTextFieldState, RemoveSpaceGesture removeSpaceGesture, TextLayoutState textLayoutState, ViewConfiguration viewConfiguration) {
        long jM1190getRangeForRemoveSpaceGesture5iVPX68 = HandwritingGesture_androidKt.m1190getRangeForRemoveSpaceGesture5iVPX68(textLayoutState.getLayoutResult(), HandwritingGesture_androidKt.toOffset(removeSpaceGesture.getStartPoint()), HandwritingGesture_androidKt.toOffset(removeSpaceGesture.getEndPoint()), textLayoutState.getTextLayoutNodeCoordinates(), viewConfiguration);
        if (TextRange.m6300getCollapsedimpl(jM1190getRangeForRemoveSpaceGesture5iVPX68)) {
            return INSTANCE.fallback(transformedTextFieldState, e.n(removeSpaceGesture));
        }
        j0 j0Var = new j0();
        j0Var.f2477j = -1;
        j0 j0Var2 = new j0();
        j0Var2.f2477j = -1;
        String strE = new o("\\s+").e(TextRangeKt.m6313substringFDrldGo(transformedTextFieldState.getVisualText(), jM1190getRangeForRemoveSpaceGesture5iVPX68), new HandwritingGestureApi34$performRemoveSpaceGesture$newText$1(j0Var, j0Var2));
        if (j0Var.f2477j == -1 || j0Var2.f2477j == -1) {
            return fallback(transformedTextFieldState, e.n(removeSpaceGesture));
        }
        long jTextRange = TextRangeKt.TextRange(TextRange.m6306getStartimpl(jM1190getRangeForRemoveSpaceGesture5iVPX68) + j0Var.f2477j, TextRange.m6306getStartimpl(jM1190getRangeForRemoveSpaceGesture5iVPX68) + j0Var2.f2477j);
        String strSubstring = strE.substring(j0Var.f2477j, strE.length() - (TextRange.m6302getLengthimpl(jM1190getRangeForRemoveSpaceGesture5iVPX68) - j0Var2.f2477j));
        s.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        TransformedTextFieldState.m1254replaceTextM8tDOmk$default(transformedTextFieldState, strSubstring, jTextRange, null, false, 12, null);
        return 1;
    }

    @DoNotInline
    private final int performSelectGesture(TransformedTextFieldState transformedTextFieldState, SelectGesture selectGesture, TextLayoutState textLayoutState) {
        long jM1193getRangeForScreenRectOH9lIzo = HandwritingGesture_androidKt.m1193getRangeForScreenRectOH9lIzo(textLayoutState, RectHelper_androidKt.toComposeRect(selectGesture.getSelectionArea()), m1175toTextGranularityNUwxegE(selectGesture.getGranularity()), TextInclusionStrategy.Companion.getContainsCenter());
        if (TextRange.m6300getCollapsedimpl(jM1193getRangeForScreenRectOH9lIzo)) {
            return INSTANCE.fallback(transformedTextFieldState, e.n(selectGesture));
        }
        transformedTextFieldState.m1261selectCharsIn5zctL8(jM1193getRangeForScreenRectOH9lIzo);
        return 1;
    }

    @DoNotInline
    private final int performSelectRangeGesture(TransformedTextFieldState transformedTextFieldState, SelectRangeGesture selectRangeGesture, TextLayoutState textLayoutState) {
        long jM1195getRangeForScreenRectsO048IG0 = HandwritingGesture_androidKt.m1195getRangeForScreenRectsO048IG0(textLayoutState, RectHelper_androidKt.toComposeRect(selectRangeGesture.getSelectionStartArea()), RectHelper_androidKt.toComposeRect(selectRangeGesture.getSelectionEndArea()), m1175toTextGranularityNUwxegE(selectRangeGesture.getGranularity()), TextInclusionStrategy.Companion.getContainsCenter());
        if (TextRange.m6300getCollapsedimpl(jM1195getRangeForScreenRectsO048IG0)) {
            return INSTANCE.fallback(transformedTextFieldState, e.n(selectRangeGesture));
        }
        transformedTextFieldState.m1261selectCharsIn5zctL8(jM1195getRangeForScreenRectsO048IG0);
        return 1;
    }

    @DoNotInline
    /* JADX INFO: renamed from: performSelectionOnLegacyTextField-8ffj60Q, reason: not valid java name */
    private final void m1174performSelectionOnLegacyTextField8ffj60Q(long j10, TextFieldSelectionManager textFieldSelectionManager, s9.c cVar) {
        cVar.invoke(new SetSelectionCommand(TextRange.m6306getStartimpl(j10), TextRange.m6301getEndimpl(j10)));
        if (textFieldSelectionManager != null) {
            textFieldSelectionManager.enterSelectionMode$foundation_release(true);
        }
    }

    @DoNotInline
    private final void previewDeleteGesture(TransformedTextFieldState transformedTextFieldState, DeleteGesture deleteGesture, TextLayoutState textLayoutState) {
        m1171highlightRangeXJREzCE(transformedTextFieldState, HandwritingGesture_androidKt.m1193getRangeForScreenRectOH9lIzo(textLayoutState, RectHelper_androidKt.toComposeRect(deleteGesture.getDeletionArea()), m1175toTextGranularityNUwxegE(deleteGesture.getGranularity()), TextInclusionStrategy.Companion.getContainsCenter()), TextHighlightType.Companion.m1147getHandwritingDeletePreviewsxJuwY());
    }

    @DoNotInline
    private final void previewDeleteRangeGesture(TransformedTextFieldState transformedTextFieldState, DeleteRangeGesture deleteRangeGesture, TextLayoutState textLayoutState) {
        m1171highlightRangeXJREzCE(transformedTextFieldState, HandwritingGesture_androidKt.m1195getRangeForScreenRectsO048IG0(textLayoutState, RectHelper_androidKt.toComposeRect(deleteRangeGesture.getDeletionStartArea()), RectHelper_androidKt.toComposeRect(deleteRangeGesture.getDeletionEndArea()), m1175toTextGranularityNUwxegE(deleteRangeGesture.getGranularity()), TextInclusionStrategy.Companion.getContainsCenter()), TextHighlightType.Companion.m1147getHandwritingDeletePreviewsxJuwY());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void previewHandwritingGesture$lambda$1(TransformedTextFieldState transformedTextFieldState) {
        TextFieldState textFieldState = transformedTextFieldState.textFieldState;
        InputTransformation inputTransformation = transformedTextFieldState.inputTransformation;
        TextFieldEditUndoBehavior textFieldEditUndoBehavior = TextFieldEditUndoBehavior.MergeIfPossible;
        textFieldState.getMainBuffer$foundation_release().getChangeTracker().clearChanges();
        textFieldState.getMainBuffer$foundation_release().clearHighlight();
        textFieldState.commitEditAsUser(inputTransformation, true, textFieldEditUndoBehavior);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void previewHandwritingGesture$lambda$9(TextFieldSelectionManager textFieldSelectionManager) {
        if (textFieldSelectionManager != null) {
            textFieldSelectionManager.clearPreviewHighlight$foundation_release();
        }
    }

    @DoNotInline
    private final void previewSelectGesture(TransformedTextFieldState transformedTextFieldState, SelectGesture selectGesture, TextLayoutState textLayoutState) {
        m1171highlightRangeXJREzCE(transformedTextFieldState, HandwritingGesture_androidKt.m1193getRangeForScreenRectOH9lIzo(textLayoutState, RectHelper_androidKt.toComposeRect(selectGesture.getSelectionArea()), m1175toTextGranularityNUwxegE(selectGesture.getGranularity()), TextInclusionStrategy.Companion.getContainsCenter()), TextHighlightType.Companion.m1148getHandwritingSelectPreviewsxJuwY());
    }

    @DoNotInline
    private final void previewSelectRangeGesture(TransformedTextFieldState transformedTextFieldState, SelectRangeGesture selectRangeGesture, TextLayoutState textLayoutState) {
        m1171highlightRangeXJREzCE(transformedTextFieldState, HandwritingGesture_androidKt.m1195getRangeForScreenRectsO048IG0(textLayoutState, RectHelper_androidKt.toComposeRect(selectRangeGesture.getSelectionStartArea()), RectHelper_androidKt.toComposeRect(selectRangeGesture.getSelectionEndArea()), m1175toTextGranularityNUwxegE(selectRangeGesture.getGranularity()), TextInclusionStrategy.Companion.getContainsCenter()), TextHighlightType.Companion.m1148getHandwritingSelectPreviewsxJuwY());
    }

    @DoNotInline
    /* JADX INFO: renamed from: toTextGranularity-NUwxegE, reason: not valid java name */
    private final int m1175toTextGranularityNUwxegE(int i10) {
        return i10 != 1 ? i10 != 2 ? TextGranularity.Companion.m6268getCharacterDRrd7Zo() : TextGranularity.Companion.m6268getCharacterDRrd7Zo() : TextGranularity.Companion.m6269getWordDRrd7Zo();
    }

    @DoNotInline
    public final int performHandwritingGesture$foundation_release(TransformedTextFieldState transformedTextFieldState, HandwritingGesture handwritingGesture, TextLayoutState textLayoutState, ViewConfiguration viewConfiguration) {
        if (e.D(handwritingGesture)) {
            return performSelectGesture(transformedTextFieldState, e.q(handwritingGesture), textLayoutState);
        }
        if (androidx.activity.a.q(handwritingGesture)) {
            return performDeleteGesture(transformedTextFieldState, androidx.activity.a.f(handwritingGesture), textLayoutState);
        }
        if (androidx.activity.a.v(handwritingGesture)) {
            return performSelectRangeGesture(transformedTextFieldState, androidx.activity.a.i(handwritingGesture), textLayoutState);
        }
        if (androidx.activity.a.y(handwritingGesture)) {
            return performDeleteRangeGesture(transformedTextFieldState, androidx.activity.a.g(handwritingGesture), textLayoutState);
        }
        if (e.C(handwritingGesture)) {
            return performJoinOrSplitGesture(transformedTextFieldState, e.o(handwritingGesture), textLayoutState, viewConfiguration);
        }
        if (androidx.activity.a.A(handwritingGesture)) {
            return performInsertGesture(transformedTextFieldState, androidx.activity.a.h(handwritingGesture), textLayoutState, viewConfiguration);
        }
        if (e.w(handwritingGesture)) {
            return performRemoveSpaceGesture(transformedTextFieldState, e.p(handwritingGesture), textLayoutState, viewConfiguration);
        }
        return 2;
    }

    @DoNotInline
    public final boolean previewHandwritingGesture$foundation_release(TransformedTextFieldState transformedTextFieldState, PreviewableHandwritingGesture previewableHandwritingGesture, TextLayoutState textLayoutState, CancellationSignal cancellationSignal) {
        if (e.D(previewableHandwritingGesture)) {
            previewSelectGesture(transformedTextFieldState, e.q(previewableHandwritingGesture), textLayoutState);
        } else if (androidx.activity.a.q(previewableHandwritingGesture)) {
            previewDeleteGesture(transformedTextFieldState, androidx.activity.a.f(previewableHandwritingGesture), textLayoutState);
        } else if (androidx.activity.a.v(previewableHandwritingGesture)) {
            previewSelectRangeGesture(transformedTextFieldState, androidx.activity.a.i(previewableHandwritingGesture), textLayoutState);
        } else {
            if (!androidx.activity.a.y(previewableHandwritingGesture)) {
                return false;
            }
            previewDeleteRangeGesture(transformedTextFieldState, androidx.activity.a.g(previewableHandwritingGesture), textLayoutState);
        }
        if (cancellationSignal == null) {
            return true;
        }
        cancellationSignal.setOnCancelListener(new f(transformedTextFieldState, 1));
        return true;
    }

    @DoNotInline
    private final int performInsertGesture(LegacyTextFieldState legacyTextFieldState, InsertGesture insertGesture, ViewConfiguration viewConfiguration, s9.c cVar) {
        TextLayoutResultProxy layoutResult;
        TextLayoutResult value;
        if (viewConfiguration != null) {
            int iM1187getOffsetForHandwritingGestured4ec7I = HandwritingGesture_androidKt.m1187getOffsetForHandwritingGestured4ec7I(legacyTextFieldState, HandwritingGesture_androidKt.toOffset(insertGesture.getInsertionPoint()), viewConfiguration);
            if (iM1187getOffsetForHandwritingGestured4ec7I != -1 && ((layoutResult = legacyTextFieldState.getLayoutResult()) == null || (value = layoutResult.getValue()) == null || !HandwritingGesture_androidKt.isBiDiBoundary(value, iM1187getOffsetForHandwritingGestured4ec7I))) {
                performInsertionOnLegacyTextField(iM1187getOffsetForHandwritingGestured4ec7I, insertGesture.getTextToInsert(), cVar);
                return 1;
            }
            return fallbackOnLegacyTextField(e.n(insertGesture), cVar);
        }
        return fallbackOnLegacyTextField(e.n(insertGesture), cVar);
    }

    @DoNotInline
    public final boolean previewHandwritingGesture$foundation_release(LegacyTextFieldState legacyTextFieldState, PreviewableHandwritingGesture previewableHandwritingGesture, TextFieldSelectionManager textFieldSelectionManager, CancellationSignal cancellationSignal) {
        TextLayoutResult value;
        TextLayoutInput layoutInput;
        AnnotatedString untransformedText = legacyTextFieldState.getUntransformedText();
        if (untransformedText == null) {
            return false;
        }
        TextLayoutResultProxy layoutResult = legacyTextFieldState.getLayoutResult();
        if (!untransformedText.equals((layoutResult == null || (value = layoutResult.getValue()) == null || (layoutInput = value.getLayoutInput()) == null) ? null : layoutInput.getText())) {
            return false;
        }
        if (e.D(previewableHandwritingGesture)) {
            previewSelectGesture(legacyTextFieldState, e.q(previewableHandwritingGesture), textFieldSelectionManager);
        } else if (androidx.activity.a.q(previewableHandwritingGesture)) {
            previewDeleteGesture(legacyTextFieldState, androidx.activity.a.f(previewableHandwritingGesture), textFieldSelectionManager);
        } else if (androidx.activity.a.v(previewableHandwritingGesture)) {
            previewSelectRangeGesture(legacyTextFieldState, androidx.activity.a.i(previewableHandwritingGesture), textFieldSelectionManager);
        } else {
            if (!androidx.activity.a.y(previewableHandwritingGesture)) {
                return false;
            }
            previewDeleteRangeGesture(legacyTextFieldState, androidx.activity.a.g(previewableHandwritingGesture), textFieldSelectionManager);
        }
        if (cancellationSignal == null) {
            return true;
        }
        cancellationSignal.setOnCancelListener(new f(textFieldSelectionManager, 0));
        return true;
    }

    @DoNotInline
    private final int performSelectGesture(LegacyTextFieldState legacyTextFieldState, SelectGesture selectGesture, TextFieldSelectionManager textFieldSelectionManager, s9.c cVar) {
        long jM1192getRangeForScreenRectOH9lIzo = HandwritingGesture_androidKt.m1192getRangeForScreenRectOH9lIzo(legacyTextFieldState, RectHelper_androidKt.toComposeRect(selectGesture.getSelectionArea()), m1175toTextGranularityNUwxegE(selectGesture.getGranularity()), TextInclusionStrategy.Companion.getContainsCenter());
        if (TextRange.m6300getCollapsedimpl(jM1192getRangeForScreenRectOH9lIzo)) {
            return INSTANCE.fallbackOnLegacyTextField(e.n(selectGesture), cVar);
        }
        m1174performSelectionOnLegacyTextField8ffj60Q(jM1192getRangeForScreenRectOH9lIzo, textFieldSelectionManager, cVar);
        return 1;
    }

    @DoNotInline
    private final void previewDeleteGesture(LegacyTextFieldState legacyTextFieldState, DeleteGesture deleteGesture, TextFieldSelectionManager textFieldSelectionManager) {
        if (textFieldSelectionManager != null) {
            textFieldSelectionManager.m1450setDeletionPreviewHighlight5zctL8$foundation_release(HandwritingGesture_androidKt.m1192getRangeForScreenRectOH9lIzo(legacyTextFieldState, RectHelper_androidKt.toComposeRect(deleteGesture.getDeletionArea()), m1175toTextGranularityNUwxegE(deleteGesture.getGranularity()), TextInclusionStrategy.Companion.getContainsCenter()));
        }
    }

    @DoNotInline
    private final void previewSelectGesture(LegacyTextFieldState legacyTextFieldState, SelectGesture selectGesture, TextFieldSelectionManager textFieldSelectionManager) {
        if (textFieldSelectionManager != null) {
            textFieldSelectionManager.m1451setSelectionPreviewHighlight5zctL8$foundation_release(HandwritingGesture_androidKt.m1192getRangeForScreenRectOH9lIzo(legacyTextFieldState, RectHelper_androidKt.toComposeRect(selectGesture.getSelectionArea()), m1175toTextGranularityNUwxegE(selectGesture.getGranularity()), TextInclusionStrategy.Companion.getContainsCenter()));
        }
    }

    @DoNotInline
    private final int performDeleteGesture(LegacyTextFieldState legacyTextFieldState, DeleteGesture deleteGesture, AnnotatedString annotatedString, s9.c cVar) {
        int iM1175toTextGranularityNUwxegE = m1175toTextGranularityNUwxegE(deleteGesture.getGranularity());
        long jM1192getRangeForScreenRectOH9lIzo = HandwritingGesture_androidKt.m1192getRangeForScreenRectOH9lIzo(legacyTextFieldState, RectHelper_androidKt.toComposeRect(deleteGesture.getDeletionArea()), iM1175toTextGranularityNUwxegE, TextInclusionStrategy.Companion.getContainsCenter());
        if (TextRange.m6300getCollapsedimpl(jM1192getRangeForScreenRectOH9lIzo)) {
            return INSTANCE.fallbackOnLegacyTextField(e.n(deleteGesture), cVar);
        }
        m1173performDeletionOnLegacyTextFieldvJH6DeI(jM1192getRangeForScreenRectOH9lIzo, annotatedString, TextGranularity.m6264equalsimpl0(iM1175toTextGranularityNUwxegE, TextGranularity.Companion.m6269getWordDRrd7Zo()), cVar);
        return 1;
    }

    @DoNotInline
    private final int performSelectRangeGesture(LegacyTextFieldState legacyTextFieldState, SelectRangeGesture selectRangeGesture, TextFieldSelectionManager textFieldSelectionManager, s9.c cVar) {
        long jM1194getRangeForScreenRectsO048IG0 = HandwritingGesture_androidKt.m1194getRangeForScreenRectsO048IG0(legacyTextFieldState, RectHelper_androidKt.toComposeRect(selectRangeGesture.getSelectionStartArea()), RectHelper_androidKt.toComposeRect(selectRangeGesture.getSelectionEndArea()), m1175toTextGranularityNUwxegE(selectRangeGesture.getGranularity()), TextInclusionStrategy.Companion.getContainsCenter());
        if (TextRange.m6300getCollapsedimpl(jM1194getRangeForScreenRectsO048IG0)) {
            return INSTANCE.fallbackOnLegacyTextField(e.n(selectRangeGesture), cVar);
        }
        m1174performSelectionOnLegacyTextField8ffj60Q(jM1194getRangeForScreenRectsO048IG0, textFieldSelectionManager, cVar);
        return 1;
    }

    @DoNotInline
    private final void previewDeleteRangeGesture(LegacyTextFieldState legacyTextFieldState, DeleteRangeGesture deleteRangeGesture, TextFieldSelectionManager textFieldSelectionManager) {
        if (textFieldSelectionManager != null) {
            textFieldSelectionManager.m1450setDeletionPreviewHighlight5zctL8$foundation_release(HandwritingGesture_androidKt.m1194getRangeForScreenRectsO048IG0(legacyTextFieldState, RectHelper_androidKt.toComposeRect(deleteRangeGesture.getDeletionStartArea()), RectHelper_androidKt.toComposeRect(deleteRangeGesture.getDeletionEndArea()), m1175toTextGranularityNUwxegE(deleteRangeGesture.getGranularity()), TextInclusionStrategy.Companion.getContainsCenter()));
        }
    }

    @DoNotInline
    private final void previewSelectRangeGesture(LegacyTextFieldState legacyTextFieldState, SelectRangeGesture selectRangeGesture, TextFieldSelectionManager textFieldSelectionManager) {
        if (textFieldSelectionManager != null) {
            textFieldSelectionManager.m1451setSelectionPreviewHighlight5zctL8$foundation_release(HandwritingGesture_androidKt.m1194getRangeForScreenRectsO048IG0(legacyTextFieldState, RectHelper_androidKt.toComposeRect(selectRangeGesture.getSelectionStartArea()), RectHelper_androidKt.toComposeRect(selectRangeGesture.getSelectionEndArea()), m1175toTextGranularityNUwxegE(selectRangeGesture.getGranularity()), TextInclusionStrategy.Companion.getContainsCenter()));
        }
    }

    @DoNotInline
    private final int performDeleteRangeGesture(LegacyTextFieldState legacyTextFieldState, DeleteRangeGesture deleteRangeGesture, AnnotatedString annotatedString, s9.c cVar) {
        int iM1175toTextGranularityNUwxegE = m1175toTextGranularityNUwxegE(deleteRangeGesture.getGranularity());
        long jM1194getRangeForScreenRectsO048IG0 = HandwritingGesture_androidKt.m1194getRangeForScreenRectsO048IG0(legacyTextFieldState, RectHelper_androidKt.toComposeRect(deleteRangeGesture.getDeletionStartArea()), RectHelper_androidKt.toComposeRect(deleteRangeGesture.getDeletionEndArea()), iM1175toTextGranularityNUwxegE, TextInclusionStrategy.Companion.getContainsCenter());
        if (TextRange.m6300getCollapsedimpl(jM1194getRangeForScreenRectsO048IG0)) {
            return INSTANCE.fallbackOnLegacyTextField(e.n(deleteRangeGesture), cVar);
        }
        m1173performDeletionOnLegacyTextFieldvJH6DeI(jM1194getRangeForScreenRectsO048IG0, annotatedString, TextGranularity.m6264equalsimpl0(iM1175toTextGranularityNUwxegE, TextGranularity.Companion.m6269getWordDRrd7Zo()), cVar);
        return 1;
    }

    @DoNotInline
    private final int performJoinOrSplitGesture(LegacyTextFieldState legacyTextFieldState, JoinOrSplitGesture joinOrSplitGesture, AnnotatedString annotatedString, ViewConfiguration viewConfiguration, s9.c cVar) {
        TextLayoutResultProxy layoutResult;
        TextLayoutResult value;
        if (viewConfiguration != null) {
            int iM1187getOffsetForHandwritingGestured4ec7I = HandwritingGesture_androidKt.m1187getOffsetForHandwritingGestured4ec7I(legacyTextFieldState, HandwritingGesture_androidKt.toOffset(joinOrSplitGesture.getJoinOrSplitPoint()), viewConfiguration);
            if (iM1187getOffsetForHandwritingGestured4ec7I != -1 && ((layoutResult = legacyTextFieldState.getLayoutResult()) == null || (value = layoutResult.getValue()) == null || !HandwritingGesture_androidKt.isBiDiBoundary(value, iM1187getOffsetForHandwritingGestured4ec7I))) {
                long jRangeOfWhitespaces = HandwritingGesture_androidKt.rangeOfWhitespaces(annotatedString, iM1187getOffsetForHandwritingGestured4ec7I);
                if (TextRange.m6300getCollapsedimpl(jRangeOfWhitespaces)) {
                    performInsertionOnLegacyTextField(TextRange.m6306getStartimpl(jRangeOfWhitespaces), " ", cVar);
                    return 1;
                }
                m1173performDeletionOnLegacyTextFieldvJH6DeI(jRangeOfWhitespaces, annotatedString, false, cVar);
                return 1;
            }
            return fallbackOnLegacyTextField(e.n(joinOrSplitGesture), cVar);
        }
        return fallbackOnLegacyTextField(e.n(joinOrSplitGesture), cVar);
    }

    @DoNotInline
    public final int performHandwritingGesture$foundation_release(LegacyTextFieldState legacyTextFieldState, HandwritingGesture handwritingGesture, TextFieldSelectionManager textFieldSelectionManager, ViewConfiguration viewConfiguration, s9.c cVar) {
        TextLayoutResult value;
        TextLayoutInput layoutInput;
        AnnotatedString untransformedText = legacyTextFieldState.getUntransformedText();
        if (untransformedText == null) {
            return 3;
        }
        TextLayoutResultProxy layoutResult = legacyTextFieldState.getLayoutResult();
        if (!untransformedText.equals((layoutResult == null || (value = layoutResult.getValue()) == null || (layoutInput = value.getLayoutInput()) == null) ? null : layoutInput.getText())) {
            return 3;
        }
        if (e.D(handwritingGesture)) {
            return performSelectGesture(legacyTextFieldState, e.q(handwritingGesture), textFieldSelectionManager, cVar);
        }
        if (androidx.activity.a.q(handwritingGesture)) {
            return performDeleteGesture(legacyTextFieldState, androidx.activity.a.f(handwritingGesture), untransformedText, cVar);
        }
        if (androidx.activity.a.v(handwritingGesture)) {
            return performSelectRangeGesture(legacyTextFieldState, androidx.activity.a.i(handwritingGesture), textFieldSelectionManager, cVar);
        }
        if (androidx.activity.a.y(handwritingGesture)) {
            return performDeleteRangeGesture(legacyTextFieldState, androidx.activity.a.g(handwritingGesture), untransformedText, cVar);
        }
        if (e.C(handwritingGesture)) {
            return performJoinOrSplitGesture(legacyTextFieldState, e.o(handwritingGesture), untransformedText, viewConfiguration, cVar);
        }
        if (androidx.activity.a.A(handwritingGesture)) {
            return performInsertGesture(legacyTextFieldState, androidx.activity.a.h(handwritingGesture), viewConfiguration, cVar);
        }
        if (e.w(handwritingGesture)) {
            return performRemoveSpaceGesture(legacyTextFieldState, e.p(handwritingGesture), untransformedText, viewConfiguration, cVar);
        }
        return 2;
    }

    @DoNotInline
    private final int performRemoveSpaceGesture(LegacyTextFieldState legacyTextFieldState, RemoveSpaceGesture removeSpaceGesture, AnnotatedString annotatedString, ViewConfiguration viewConfiguration, s9.c cVar) {
        TextLayoutResultProxy layoutResult = legacyTextFieldState.getLayoutResult();
        long jM1190getRangeForRemoveSpaceGesture5iVPX68 = HandwritingGesture_androidKt.m1190getRangeForRemoveSpaceGesture5iVPX68(layoutResult != null ? layoutResult.getValue() : null, HandwritingGesture_androidKt.toOffset(removeSpaceGesture.getStartPoint()), HandwritingGesture_androidKt.toOffset(removeSpaceGesture.getEndPoint()), legacyTextFieldState.getLayoutCoordinates(), viewConfiguration);
        if (TextRange.m6300getCollapsedimpl(jM1190getRangeForRemoveSpaceGesture5iVPX68)) {
            return INSTANCE.fallbackOnLegacyTextField(e.n(removeSpaceGesture), cVar);
        }
        j0 j0Var = new j0();
        j0Var.f2477j = -1;
        j0 j0Var2 = new j0();
        j0Var2.f2477j = -1;
        String strE = new o("\\s+").e(TextRangeKt.m6313substringFDrldGo(annotatedString, jM1190getRangeForRemoveSpaceGesture5iVPX68), new HandwritingGestureApi34$performRemoveSpaceGesture$newText$2(j0Var, j0Var2));
        if (j0Var.f2477j != -1 && j0Var2.f2477j != -1) {
            int iM6306getStartimpl = TextRange.m6306getStartimpl(jM1190getRangeForRemoveSpaceGesture5iVPX68) + j0Var.f2477j;
            int iM6306getStartimpl2 = TextRange.m6306getStartimpl(jM1190getRangeForRemoveSpaceGesture5iVPX68) + j0Var2.f2477j;
            String strSubstring = strE.substring(j0Var.f2477j, strE.length() - (TextRange.m6302getLengthimpl(jM1190getRangeForRemoveSpaceGesture5iVPX68) - j0Var2.f2477j));
            s.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            cVar.invoke(HandwritingGesture_androidKt.compoundEditCommand(new SetSelectionCommand(iM6306getStartimpl, iM6306getStartimpl2), new CommitTextCommand(strSubstring, 1)));
            return 1;
        }
        return fallbackOnLegacyTextField(e.n(removeSpaceGesture), cVar);
    }
}
