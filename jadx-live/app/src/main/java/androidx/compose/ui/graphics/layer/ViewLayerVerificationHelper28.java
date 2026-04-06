package androidx.compose.ui.graphics.layer;

import android.view.View;
import androidx.annotation.RequiresApi;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi(28)
final class ViewLayerVerificationHelper28 {
    public static final ViewLayerVerificationHelper28 INSTANCE = new ViewLayerVerificationHelper28();

    private ViewLayerVerificationHelper28() {
    }

    public final void resetPivot(View view) {
        view.resetPivot();
    }

    public final void setOutlineAmbientShadowColor(View view, int i10) {
        view.setOutlineAmbientShadowColor(i10);
    }

    public final void setOutlineSpotShadowColor(View view, int i10) {
        view.setOutlineSpotShadowColor(i10);
    }
}
