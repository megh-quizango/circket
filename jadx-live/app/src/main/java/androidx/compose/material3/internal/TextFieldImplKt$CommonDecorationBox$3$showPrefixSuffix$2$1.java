package androidx.compose.material3.internal;

import androidx.compose.runtime.State;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TextFieldImplKt$CommonDecorationBox$3$showPrefixSuffix$2$1 extends t implements s9.a {
    final /* synthetic */ State<Float> $prefixSuffixAlpha;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFieldImplKt$CommonDecorationBox$3$showPrefixSuffix$2$1(State<Float> state) {
        super(0);
        this.$prefixSuffixAlpha = state;
    }

    @Override // s9.a
    public final Boolean invoke() {
        return Boolean.valueOf(this.$prefixSuffixAlpha.getValue().floatValue() > 0.0f);
    }
}
