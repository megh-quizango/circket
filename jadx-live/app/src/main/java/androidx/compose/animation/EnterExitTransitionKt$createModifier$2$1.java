package androidx.compose.animation;

import androidx.compose.ui.graphics.GraphicsLayerScope;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class EnterExitTransitionKt$createModifier$2$1 extends t implements c {
    final /* synthetic */ boolean $disableClip;
    final /* synthetic */ s9.a $isEnabled;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterExitTransitionKt$createModifier$2$1(boolean z10, s9.a aVar) {
        super(1);
        this.$disableClip = z10;
        this.$isEnabled = aVar;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((GraphicsLayerScope) obj);
        return r0.f1833a;
    }

    public final void invoke(GraphicsLayerScope graphicsLayerScope) {
        graphicsLayerScope.setClip(!this.$disableClip && ((Boolean) this.$isEnabled.invoke()).booleanValue());
    }
}
