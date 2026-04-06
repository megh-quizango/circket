package androidx.compose.material3;

import androidx.compose.runtime.State;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class NavigationRailKt$NavigationRailItem$1$2$1 extends t implements s9.a {
    final /* synthetic */ State<Float> $animationProgress;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigationRailKt$NavigationRailItem$1$2$1(State<Float> state) {
        super(0);
        this.$animationProgress = state;
    }

    @Override // s9.a
    public final Float invoke() {
        return this.$animationProgress.getValue();
    }
}
