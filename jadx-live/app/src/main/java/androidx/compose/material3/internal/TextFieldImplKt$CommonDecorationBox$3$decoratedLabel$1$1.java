package androidx.compose.material3.internal;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.TextStyleKt;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TextFieldImplKt$CommonDecorationBox$3$decoratedLabel$1$1 extends t implements e {
    final /* synthetic */ TextStyle $bodyLarge;
    final /* synthetic */ TextStyle $bodySmall;
    final /* synthetic */ e $it;
    final /* synthetic */ State<Color> $labelContentColor;
    final /* synthetic */ float $labelProgressValue;
    final /* synthetic */ State<Color> $labelTextStyleColor;
    final /* synthetic */ boolean $overrideLabelTextStyleColor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFieldImplKt$CommonDecorationBox$3$decoratedLabel$1$1(TextStyle textStyle, TextStyle textStyle2, float f, State<Color> state, e eVar, boolean z10, State<Color> state2) {
        super(2);
        this.$bodyLarge = textStyle;
        this.$bodySmall = textStyle2;
        this.$labelProgressValue = f;
        this.$labelContentColor = state;
        this.$it = eVar;
        this.$overrideLabelTextStyleColor = z10;
        this.$labelTextStyleColor = state2;
    }

    @Override // s9.e
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((Composer) obj, ((Number) obj2).intValue());
        return r0.f1833a;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void invoke(Composer composer, int i10) {
        if ((i10 & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1236585568, i10, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:139)");
        }
        TextStyle textStyleLerp = TextStyleKt.lerp(this.$bodyLarge, this.$bodySmall, this.$labelProgressValue);
        boolean z10 = this.$overrideLabelTextStyleColor;
        State<Color> state = this.$labelTextStyleColor;
        if (z10) {
            textStyleLerp = TextStyle.m6319copyp1EtxEg$default(textStyleLerp, state.getValue().m4142unboximpl(), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null);
        }
        TextFieldImplKt.m2747Decoration3JVO9M(this.$labelContentColor.getValue().m4142unboximpl(), textStyleLerp, this.$it, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
