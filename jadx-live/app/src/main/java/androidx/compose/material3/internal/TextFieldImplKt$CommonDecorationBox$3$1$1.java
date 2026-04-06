package androidx.compose.material3.internal;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TextFieldImplKt$CommonDecorationBox$3$1$1 extends t implements c {
    final /* synthetic */ float $labelProgressValue;
    final /* synthetic */ MutableState<Size> $labelSize;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFieldImplKt$CommonDecorationBox$3$1$1(float f, MutableState<Size> mutableState) {
        super(1);
        this.$labelProgressValue = f;
        this.$labelSize = mutableState;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m2753invokeuvyYCjk(((Size) obj).m3962unboximpl());
        return r0.f1833a;
    }

    /* JADX INFO: renamed from: invoke-uvyYCjk, reason: not valid java name */
    public final void m2753invokeuvyYCjk(long j10) {
        float fM3957getWidthimpl = Size.m3957getWidthimpl(j10) * this.$labelProgressValue;
        float fM3954getHeightimpl = Size.m3954getHeightimpl(j10) * this.$labelProgressValue;
        if (Size.m3957getWidthimpl(this.$labelSize.getValue().m3962unboximpl()) == fM3957getWidthimpl && Size.m3954getHeightimpl(this.$labelSize.getValue().m3962unboximpl()) == fM3954getHeightimpl) {
            return;
        }
        this.$labelSize.setValue(Size.m3945boximpl(SizeKt.Size(fM3957getWidthimpl, fM3954getHeightimpl)));
    }
}
