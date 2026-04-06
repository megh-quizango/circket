package androidx.compose.foundation.text;

import androidx.compose.foundation.text.input.internal.CursorAnimationState;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.TextFieldValue;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TextFieldCursorKt$cursor$1$2$1 extends t implements c {
    final /* synthetic */ CursorAnimationState $cursorAnimation;
    final /* synthetic */ Brush $cursorBrush;
    final /* synthetic */ OffsetMapping $offsetMapping;
    final /* synthetic */ LegacyTextFieldState $state;
    final /* synthetic */ TextFieldValue $value;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFieldCursorKt$cursor$1$2$1(CursorAnimationState cursorAnimationState, OffsetMapping offsetMapping, TextFieldValue textFieldValue, LegacyTextFieldState legacyTextFieldState, Brush brush) {
        super(1);
        this.$cursorAnimation = cursorAnimationState;
        this.$offsetMapping = offsetMapping;
        this.$value = textFieldValue;
        this.$state = legacyTextFieldState;
        this.$cursorBrush = brush;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((ContentDrawScope) obj);
        return r0.f1833a;
    }

    public final void invoke(ContentDrawScope contentDrawScope) {
        Rect rect;
        TextLayoutResult value;
        contentDrawScope.drawContent();
        float cursorAlpha = this.$cursorAnimation.getCursorAlpha();
        if (cursorAlpha == 0.0f) {
            return;
        }
        int iOriginalToTransformed = this.$offsetMapping.originalToTransformed(TextRange.m6306getStartimpl(this.$value.m6554getSelectiond9O1mEE()));
        TextLayoutResultProxy layoutResult = this.$state.getLayoutResult();
        if (layoutResult == null || (value = layoutResult.getValue()) == null || (rect = value.getCursorRect(iOriginalToTransformed)) == null) {
            rect = new Rect(0.0f, 0.0f, 0.0f, 0.0f);
        }
        float fMo374toPx0680j_4 = contentDrawScope.mo374toPx0680j_4(TextFieldCursorKt.getDefaultCursorThickness());
        float f = fMo374toPx0680j_4 / 2;
        float left = rect.getLeft() + f;
        float fM3957getWidthimpl = Size.m3957getWidthimpl(contentDrawScope.mo4700getSizeNHjbRc()) - f;
        if (left > fM3957getWidthimpl) {
            left = fM3957getWidthimpl;
        }
        if (left >= f) {
            f = left;
        }
        DrawScope.m4685drawLine1RTmtNc$default(contentDrawScope, this.$cursorBrush, OffsetKt.Offset(f, rect.getTop()), OffsetKt.Offset(f, rect.getBottom()), fMo374toPx0680j_4, 0, null, cursorAlpha, null, 0, 432, null);
    }
}
