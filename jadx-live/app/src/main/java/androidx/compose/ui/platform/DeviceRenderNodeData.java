package androidx.compose.ui.platform;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.CompositingStrategy;
import androidx.compose.ui.graphics.RenderEffect;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class DeviceRenderNodeData {
    public static final int $stable = 8;
    private float alpha;
    private int ambientShadowColor;
    private int blendMode;
    private final int bottom;
    private float cameraDistance;
    private boolean clipToBounds;
    private boolean clipToOutline;
    private ColorFilter colorFilter;
    private int compositingStrategy;
    private float elevation;
    private final int height;
    private final int left;
    private float pivotX;
    private float pivotY;
    private RenderEffect renderEffect;
    private final int right;
    private float rotationX;
    private float rotationY;
    private float rotationZ;
    private float scaleX;
    private float scaleY;
    private int spotShadowColor;
    private final int top;
    private float translationX;
    private float translationY;
    private final long uniqueId;
    private final int width;

    public /* synthetic */ DeviceRenderNodeData(long j10, int i10, int i11, int i12, int i13, int i14, int i15, float f, float f8, float f10, float f11, float f12, int i16, int i17, float f13, float f14, float f15, float f16, float f17, float f18, boolean z10, boolean z11, float f19, RenderEffect renderEffect, int i18, ColorFilter colorFilter, int i19, kotlin.jvm.internal.k kVar) {
        this(j10, i10, i11, i12, i13, i14, i15, f, f8, f10, f11, f12, i16, i17, f13, f14, f15, f16, f17, f18, z10, z11, f19, renderEffect, i18, colorFilter, i19);
    }

    /* JADX INFO: renamed from: copy-qCc9W8c$default, reason: not valid java name */
    public static /* synthetic */ DeviceRenderNodeData m5994copyqCc9W8c$default(DeviceRenderNodeData deviceRenderNodeData, long j10, int i10, int i11, int i12, int i13, int i14, int i15, float f, float f8, float f10, float f11, float f12, int i16, int i17, float f13, float f14, float f15, float f16, float f17, float f18, boolean z10, boolean z11, float f19, RenderEffect renderEffect, int i18, ColorFilter colorFilter, int i19, int i20, Object obj) {
        int i21;
        ColorFilter colorFilter2;
        long j11 = (i20 & 1) != 0 ? deviceRenderNodeData.uniqueId : j10;
        int i22 = (i20 & 2) != 0 ? deviceRenderNodeData.left : i10;
        int i23 = (i20 & 4) != 0 ? deviceRenderNodeData.top : i11;
        int i24 = (i20 & 8) != 0 ? deviceRenderNodeData.right : i12;
        int i25 = (i20 & 16) != 0 ? deviceRenderNodeData.bottom : i13;
        int i26 = (i20 & 32) != 0 ? deviceRenderNodeData.width : i14;
        int i27 = (i20 & 64) != 0 ? deviceRenderNodeData.height : i15;
        float f20 = (i20 & 128) != 0 ? deviceRenderNodeData.scaleX : f;
        float f21 = (i20 & 256) != 0 ? deviceRenderNodeData.scaleY : f8;
        float f22 = (i20 & 512) != 0 ? deviceRenderNodeData.translationX : f10;
        float f23 = (i20 & 1024) != 0 ? deviceRenderNodeData.translationY : f11;
        float f24 = (i20 & 2048) != 0 ? deviceRenderNodeData.elevation : f12;
        int i28 = (i20 & 4096) != 0 ? deviceRenderNodeData.ambientShadowColor : i16;
        long j12 = j11;
        int i29 = (i20 & 8192) != 0 ? deviceRenderNodeData.spotShadowColor : i17;
        float f25 = (i20 & 16384) != 0 ? deviceRenderNodeData.rotationZ : f13;
        float f26 = (i20 & 32768) != 0 ? deviceRenderNodeData.rotationX : f14;
        float f27 = (i20 & 65536) != 0 ? deviceRenderNodeData.rotationY : f15;
        float f28 = (i20 & 131072) != 0 ? deviceRenderNodeData.cameraDistance : f16;
        float f29 = (i20 & 262144) != 0 ? deviceRenderNodeData.pivotX : f17;
        float f30 = (i20 & 524288) != 0 ? deviceRenderNodeData.pivotY : f18;
        boolean z12 = (i20 & 1048576) != 0 ? deviceRenderNodeData.clipToOutline : z10;
        boolean z13 = (i20 & 2097152) != 0 ? deviceRenderNodeData.clipToBounds : z11;
        float f31 = (i20 & 4194304) != 0 ? deviceRenderNodeData.alpha : f19;
        RenderEffect renderEffect2 = (i20 & 8388608) != 0 ? deviceRenderNodeData.renderEffect : renderEffect;
        int i30 = (i20 & 16777216) != 0 ? deviceRenderNodeData.blendMode : i18;
        ColorFilter colorFilter3 = (i20 & 33554432) != 0 ? deviceRenderNodeData.colorFilter : colorFilter;
        if ((i20 & 67108864) != 0) {
            colorFilter2 = colorFilter3;
            i21 = deviceRenderNodeData.compositingStrategy;
        } else {
            i21 = i19;
            colorFilter2 = colorFilter3;
        }
        return deviceRenderNodeData.m5997copyqCc9W8c(j12, i22, i23, i24, i25, i26, i27, f20, f21, f22, f23, f24, i28, i29, f25, f26, f27, f28, f29, f30, z12, z13, f31, renderEffect2, i30, colorFilter2, i21);
    }

    public final long component1() {
        return this.uniqueId;
    }

    public final float component10() {
        return this.translationX;
    }

    public final float component11() {
        return this.translationY;
    }

    public final float component12() {
        return this.elevation;
    }

    public final int component13() {
        return this.ambientShadowColor;
    }

    public final int component14() {
        return this.spotShadowColor;
    }

    public final float component15() {
        return this.rotationZ;
    }

    public final float component16() {
        return this.rotationX;
    }

    public final float component17() {
        return this.rotationY;
    }

    public final float component18() {
        return this.cameraDistance;
    }

    public final float component19() {
        return this.pivotX;
    }

    public final int component2() {
        return this.left;
    }

    public final float component20() {
        return this.pivotY;
    }

    public final boolean component21() {
        return this.clipToOutline;
    }

    public final boolean component22() {
        return this.clipToBounds;
    }

    public final float component23() {
        return this.alpha;
    }

    public final RenderEffect component24() {
        return this.renderEffect;
    }

    /* JADX INFO: renamed from: component25-0nO6VwU, reason: not valid java name */
    public final int m5995component250nO6VwU() {
        return this.blendMode;
    }

    public final ColorFilter component26() {
        return this.colorFilter;
    }

    /* JADX INFO: renamed from: component27--NrFUSI, reason: not valid java name */
    public final int m5996component27NrFUSI() {
        return this.compositingStrategy;
    }

    public final int component3() {
        return this.top;
    }

    public final int component4() {
        return this.right;
    }

    public final int component5() {
        return this.bottom;
    }

    public final int component6() {
        return this.width;
    }

    public final int component7() {
        return this.height;
    }

    public final float component8() {
        return this.scaleX;
    }

    public final float component9() {
        return this.scaleY;
    }

    /* JADX INFO: renamed from: copy-qCc9W8c, reason: not valid java name */
    public final DeviceRenderNodeData m5997copyqCc9W8c(long j10, int i10, int i11, int i12, int i13, int i14, int i15, float f, float f8, float f10, float f11, float f12, int i16, int i17, float f13, float f14, float f15, float f16, float f17, float f18, boolean z10, boolean z11, float f19, RenderEffect renderEffect, int i18, ColorFilter colorFilter, int i19) {
        return new DeviceRenderNodeData(j10, i10, i11, i12, i13, i14, i15, f, f8, f10, f11, f12, i16, i17, f13, f14, f15, f16, f17, f18, z10, z11, f19, renderEffect, i18, colorFilter, i19, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceRenderNodeData)) {
            return false;
        }
        DeviceRenderNodeData deviceRenderNodeData = (DeviceRenderNodeData) obj;
        return this.uniqueId == deviceRenderNodeData.uniqueId && this.left == deviceRenderNodeData.left && this.top == deviceRenderNodeData.top && this.right == deviceRenderNodeData.right && this.bottom == deviceRenderNodeData.bottom && this.width == deviceRenderNodeData.width && this.height == deviceRenderNodeData.height && Float.compare(this.scaleX, deviceRenderNodeData.scaleX) == 0 && Float.compare(this.scaleY, deviceRenderNodeData.scaleY) == 0 && Float.compare(this.translationX, deviceRenderNodeData.translationX) == 0 && Float.compare(this.translationY, deviceRenderNodeData.translationY) == 0 && Float.compare(this.elevation, deviceRenderNodeData.elevation) == 0 && this.ambientShadowColor == deviceRenderNodeData.ambientShadowColor && this.spotShadowColor == deviceRenderNodeData.spotShadowColor && Float.compare(this.rotationZ, deviceRenderNodeData.rotationZ) == 0 && Float.compare(this.rotationX, deviceRenderNodeData.rotationX) == 0 && Float.compare(this.rotationY, deviceRenderNodeData.rotationY) == 0 && Float.compare(this.cameraDistance, deviceRenderNodeData.cameraDistance) == 0 && Float.compare(this.pivotX, deviceRenderNodeData.pivotX) == 0 && Float.compare(this.pivotY, deviceRenderNodeData.pivotY) == 0 && this.clipToOutline == deviceRenderNodeData.clipToOutline && this.clipToBounds == deviceRenderNodeData.clipToBounds && Float.compare(this.alpha, deviceRenderNodeData.alpha) == 0 && s.b(this.renderEffect, deviceRenderNodeData.renderEffect) && BlendMode.m4042equalsimpl0(this.blendMode, deviceRenderNodeData.blendMode) && s.b(this.colorFilter, deviceRenderNodeData.colorFilter) && CompositingStrategy.m4217equalsimpl0(this.compositingStrategy, deviceRenderNodeData.compositingStrategy);
    }

    public final float getAlpha() {
        return this.alpha;
    }

    public final int getAmbientShadowColor() {
        return this.ambientShadowColor;
    }

    /* JADX INFO: renamed from: getBlendMode-0nO6VwU, reason: not valid java name */
    public final int m5998getBlendMode0nO6VwU() {
        return this.blendMode;
    }

    public final int getBottom() {
        return this.bottom;
    }

    public final float getCameraDistance() {
        return this.cameraDistance;
    }

    public final boolean getClipToBounds() {
        return this.clipToBounds;
    }

    public final boolean getClipToOutline() {
        return this.clipToOutline;
    }

    public final ColorFilter getColorFilter() {
        return this.colorFilter;
    }

    /* JADX INFO: renamed from: getCompositingStrategy--NrFUSI, reason: not valid java name */
    public final int m5999getCompositingStrategyNrFUSI() {
        return this.compositingStrategy;
    }

    public final float getElevation() {
        return this.elevation;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getLeft() {
        return this.left;
    }

    public final float getPivotX() {
        return this.pivotX;
    }

    public final float getPivotY() {
        return this.pivotY;
    }

    public final RenderEffect getRenderEffect() {
        return this.renderEffect;
    }

    public final int getRight() {
        return this.right;
    }

    public final float getRotationX() {
        return this.rotationX;
    }

    public final float getRotationY() {
        return this.rotationY;
    }

    public final float getRotationZ() {
        return this.rotationZ;
    }

    public final float getScaleX() {
        return this.scaleX;
    }

    public final float getScaleY() {
        return this.scaleY;
    }

    public final int getSpotShadowColor() {
        return this.spotShadowColor;
    }

    public final int getTop() {
        return this.top;
    }

    public final float getTranslationX() {
        return this.translationX;
    }

    public final float getTranslationY() {
        return this.translationY;
    }

    public final long getUniqueId() {
        return this.uniqueId;
    }

    public final int getWidth() {
        return this.width;
    }

    public int hashCode() {
        int iB = a5.a.b(this.alpha, a5.a.d(a5.a.d(a5.a.b(this.pivotY, a5.a.b(this.pivotX, a5.a.b(this.cameraDistance, a5.a.b(this.rotationY, a5.a.b(this.rotationX, a5.a.b(this.rotationZ, androidx.compose.foundation.b.c(this.spotShadowColor, androidx.compose.foundation.b.c(this.ambientShadowColor, a5.a.b(this.elevation, a5.a.b(this.translationY, a5.a.b(this.translationX, a5.a.b(this.scaleY, a5.a.b(this.scaleX, androidx.compose.foundation.b.c(this.height, androidx.compose.foundation.b.c(this.width, androidx.compose.foundation.b.c(this.bottom, androidx.compose.foundation.b.c(this.right, androidx.compose.foundation.b.c(this.top, androidx.compose.foundation.b.c(this.left, Long.hashCode(this.uniqueId) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31, this.clipToOutline), 31, this.clipToBounds), 31);
        RenderEffect renderEffect = this.renderEffect;
        int iM4043hashCodeimpl = (BlendMode.m4043hashCodeimpl(this.blendMode) + ((iB + (renderEffect == null ? 0 : renderEffect.hashCode())) * 31)) * 31;
        ColorFilter colorFilter = this.colorFilter;
        return CompositingStrategy.m4218hashCodeimpl(this.compositingStrategy) + ((iM4043hashCodeimpl + (colorFilter != null ? colorFilter.hashCode() : 0)) * 31);
    }

    public final void setAlpha(float f) {
        this.alpha = f;
    }

    public final void setAmbientShadowColor(int i10) {
        this.ambientShadowColor = i10;
    }

    /* JADX INFO: renamed from: setBlendMode-s9anfk8, reason: not valid java name */
    public final void m6000setBlendModes9anfk8(int i10) {
        this.blendMode = i10;
    }

    public final void setCameraDistance(float f) {
        this.cameraDistance = f;
    }

    public final void setClipToBounds(boolean z10) {
        this.clipToBounds = z10;
    }

    public final void setClipToOutline(boolean z10) {
        this.clipToOutline = z10;
    }

    public final void setColorFilter(ColorFilter colorFilter) {
        this.colorFilter = colorFilter;
    }

    /* JADX INFO: renamed from: setCompositingStrategy-aDBOjCE, reason: not valid java name */
    public final void m6001setCompositingStrategyaDBOjCE(int i10) {
        this.compositingStrategy = i10;
    }

    public final void setElevation(float f) {
        this.elevation = f;
    }

    public final void setPivotX(float f) {
        this.pivotX = f;
    }

    public final void setPivotY(float f) {
        this.pivotY = f;
    }

    public final void setRenderEffect(RenderEffect renderEffect) {
        this.renderEffect = renderEffect;
    }

    public final void setRotationX(float f) {
        this.rotationX = f;
    }

    public final void setRotationY(float f) {
        this.rotationY = f;
    }

    public final void setRotationZ(float f) {
        this.rotationZ = f;
    }

    public final void setScaleX(float f) {
        this.scaleX = f;
    }

    public final void setScaleY(float f) {
        this.scaleY = f;
    }

    public final void setSpotShadowColor(int i10) {
        this.spotShadowColor = i10;
    }

    public final void setTranslationX(float f) {
        this.translationX = f;
    }

    public final void setTranslationY(float f) {
        this.translationY = f;
    }

    public String toString() {
        return "DeviceRenderNodeData(uniqueId=" + this.uniqueId + ", left=" + this.left + ", top=" + this.top + ", right=" + this.right + ", bottom=" + this.bottom + ", width=" + this.width + ", height=" + this.height + ", scaleX=" + this.scaleX + ", scaleY=" + this.scaleY + ", translationX=" + this.translationX + ", translationY=" + this.translationY + ", elevation=" + this.elevation + ", ambientShadowColor=" + this.ambientShadowColor + ", spotShadowColor=" + this.spotShadowColor + ", rotationZ=" + this.rotationZ + ", rotationX=" + this.rotationX + ", rotationY=" + this.rotationY + ", cameraDistance=" + this.cameraDistance + ", pivotX=" + this.pivotX + ", pivotY=" + this.pivotY + ", clipToOutline=" + this.clipToOutline + ", clipToBounds=" + this.clipToBounds + ", alpha=" + this.alpha + ", renderEffect=" + this.renderEffect + ", blendMode=" + ((Object) BlendMode.m4044toStringimpl(this.blendMode)) + ", colorFilter=" + this.colorFilter + ", compositingStrategy=" + ((Object) CompositingStrategy.m4219toStringimpl(this.compositingStrategy)) + ')';
    }

    private DeviceRenderNodeData(long j10, int i10, int i11, int i12, int i13, int i14, int i15, float f, float f8, float f10, float f11, float f12, int i16, int i17, float f13, float f14, float f15, float f16, float f17, float f18, boolean z10, boolean z11, float f19, RenderEffect renderEffect, int i18, ColorFilter colorFilter, int i19) {
        this.uniqueId = j10;
        this.left = i10;
        this.top = i11;
        this.right = i12;
        this.bottom = i13;
        this.width = i14;
        this.height = i15;
        this.scaleX = f;
        this.scaleY = f8;
        this.translationX = f10;
        this.translationY = f11;
        this.elevation = f12;
        this.ambientShadowColor = i16;
        this.spotShadowColor = i17;
        this.rotationZ = f13;
        this.rotationX = f14;
        this.rotationY = f15;
        this.cameraDistance = f16;
        this.pivotX = f17;
        this.pivotY = f18;
        this.clipToOutline = z10;
        this.clipToBounds = z11;
        this.alpha = f19;
        this.renderEffect = renderEffect;
        this.blendMode = i18;
        this.colorFilter = colorFilter;
        this.compositingStrategy = i19;
    }
}
