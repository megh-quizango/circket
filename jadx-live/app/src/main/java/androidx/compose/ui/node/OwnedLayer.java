package androidx.compose.ui.node;

import androidx.compose.ui.geometry.MutableRect;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public interface OwnedLayer {
    void destroy();

    void drawLayer(Canvas canvas, GraphicsLayer graphicsLayer);

    float getFrameRate();

    /* JADX INFO: renamed from: getUnderlyingMatrix-sQKQjiQ, reason: not valid java name */
    float[] mo5909getUnderlyingMatrixsQKQjiQ();

    void invalidate();

    /* JADX INFO: renamed from: inverseTransform-58bKbWc, reason: not valid java name */
    void mo5910inverseTransform58bKbWc(float[] fArr);

    boolean isFrameRateFromParent();

    /* JADX INFO: renamed from: isInLayer-k-4lQ0M, reason: not valid java name */
    boolean mo5911isInLayerk4lQ0M(long j10);

    void mapBounds(MutableRect mutableRect, boolean z10);

    /* JADX INFO: renamed from: mapOffset-8S9VItk, reason: not valid java name */
    long mo5912mapOffset8S9VItk(long j10, boolean z10);

    /* JADX INFO: renamed from: move--gyyYBs, reason: not valid java name */
    void mo5913movegyyYBs(long j10);

    /* JADX INFO: renamed from: resize-ozmzZPI, reason: not valid java name */
    void mo5914resizeozmzZPI(long j10);

    void reuseLayer(e eVar, s9.a aVar);

    void setFrameRate(float f);

    void setFrameRateFromParent(boolean z10);

    /* JADX INFO: renamed from: transform-58bKbWc, reason: not valid java name */
    void mo5915transform58bKbWc(float[] fArr);

    void updateDisplayList();

    void updateLayerProperties(ReusableGraphicsLayerScope reusableGraphicsLayerScope);
}
