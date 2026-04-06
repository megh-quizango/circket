package androidx.compose.foundation.text.selection;

import androidx.compose.ui.geometry.OffsetKt;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class AndroidSelectionHandles_androidKt$SelectionHandle$1$1$1$1$1 extends t implements s9.a {
    final /* synthetic */ OffsetProvider $offsetProvider;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidSelectionHandles_androidKt$SelectionHandle$1$1$1$1$1(OffsetProvider offsetProvider) {
        super(0);
        this.$offsetProvider = offsetProvider;
    }

    @Override // s9.a
    public final Boolean invoke() {
        return Boolean.valueOf(OffsetKt.m3907isSpecifiedk4lQ0M(this.$offsetProvider.mo988provideF1C5BW0()));
    }
}
