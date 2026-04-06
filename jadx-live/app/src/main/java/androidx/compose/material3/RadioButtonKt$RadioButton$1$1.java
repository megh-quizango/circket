package androidx.compose.material3;

import androidx.compose.material3.tokens.RadioButtonTokens;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.unit.Dp;
import d9.r0;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class RadioButtonKt$RadioButton$1$1 extends t implements s9.c {
    final /* synthetic */ State<Dp> $dotRadius;
    final /* synthetic */ State<Color> $radioColor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RadioButtonKt$RadioButton$1$1(State<Color> state, State<Dp> state2) {
        super(1);
        this.$radioColor = state;
        this.$dotRadius = state2;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((DrawScope) obj);
        return r0.f1833a;
    }

    public final void invoke(DrawScope drawScope) {
        float fMo374toPx0680j_4 = drawScope.mo374toPx0680j_4(RadioButtonKt.RadioStrokeWidth);
        float f = 2;
        float f8 = fMo374toPx0680j_4 / f;
        DrawScope.m4681drawCircleVaOC9Bg$default(drawScope, this.$radioColor.getValue().m4142unboximpl(), drawScope.mo374toPx0680j_4(Dp.m6839constructorimpl(RadioButtonTokens.INSTANCE.m3239getIconSizeD9Ej5fM() / f)) - f8, 0L, 0.0f, new Stroke(fMo374toPx0680j_4, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
        if (Dp.m6838compareTo0680j_4(this.$dotRadius.getValue().m6853unboximpl(), Dp.m6839constructorimpl(0)) > 0) {
            DrawScope.m4681drawCircleVaOC9Bg$default(drawScope, this.$radioColor.getValue().m4142unboximpl(), drawScope.mo374toPx0680j_4(this.$dotRadius.getValue().m6853unboximpl()) - f8, 0L, 0.0f, Fill.INSTANCE, null, 0, 108, null);
        }
    }
}
