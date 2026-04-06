package androidx.compose.ui.graphics.layer.view;

import android.graphics.Rect;
import android.view.HardwareCanvas;
import android.view.RenderNode;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class PlaceholderHardwareCanvas extends HardwareCanvas {
    public int drawRenderNode(RenderNode renderNode, Rect rect, int i10) {
        return 0;
    }

    public boolean isHardwareAccelerated() {
        return true;
    }
}
