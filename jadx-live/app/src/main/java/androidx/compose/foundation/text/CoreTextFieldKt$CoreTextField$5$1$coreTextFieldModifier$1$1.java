package androidx.compose.foundation.text;

import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class CoreTextFieldKt$CoreTextField$5$1$coreTextFieldModifier$1$1 extends t implements s9.a {
    final /* synthetic */ LegacyTextFieldState $state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoreTextFieldKt$CoreTextField$5$1$coreTextFieldModifier$1$1(LegacyTextFieldState legacyTextFieldState) {
        super(0);
        this.$state = legacyTextFieldState;
    }

    @Override // s9.a
    public final TextLayoutResultProxy invoke() {
        return this.$state.getLayoutResult();
    }
}
