package androidx.compose.ui.graphics.shadow;

import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.InlineClassHelperKt;
import androidx.compose.ui.geometry.RoundRectKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.unit.LayoutDirection;
import d9.o;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ShadowRenderer {
    private final Outline outline;
    private Path path;
    private ColorFilter shadowTint;
    private long shadowTintColor = Color.Companion.m4168getUnspecified0d7_KjU();
    private long cornerRadius = CornerRadius.Companion.m3860getZerokKHJgLs();
    private long generatedSize = Size.Companion.m3965getUnspecifiedNHjbRc();
    private LayoutDirection generatedLayoutDirection = LayoutDirection.Ltr;
    private float generatedDensity = 1.0f;

    public ShadowRenderer(Outline outline) {
        this.outline = outline;
    }

    /* JADX INFO: renamed from: obtainTint-8_81llA, reason: not valid java name */
    private final ColorFilter m4848obtainTint8_81llA(long j10) {
        ColorFilter colorFilter = this.shadowTint;
        if (colorFilter != null && Color.m4133equalsimpl0(this.shadowTintColor, j10)) {
            return colorFilter;
        }
        ColorFilter colorFilterM4173tintxETnrds$default = ColorFilter.Companion.m4173tintxETnrds$default(ColorFilter.Companion, j10, 0, 2, null);
        this.shadowTintColor = j10;
        this.shadowTint = colorFilterM4173tintxETnrds$default;
        return colorFilterM4173tintxETnrds$default;
    }

    private final void updateParamsFromOutline(Outline outline) {
        if (outline instanceof Outline.Generic) {
            this.path = ((Outline.Generic) outline).getPath();
            this.cornerRadius = CornerRadius.Companion.m3860getZerokKHJgLs();
            return;
        }
        if (!(outline instanceof Outline.Rounded)) {
            if (!(outline instanceof Outline.Rectangle)) {
                throw new o();
            }
            this.path = null;
            this.cornerRadius = CornerRadius.Companion.m3860getZerokKHJgLs();
            return;
        }
        Outline.Rounded rounded = (Outline.Rounded) outline;
        if (RoundRectKt.isSimple(rounded.getRoundRect())) {
            this.path = null;
            this.cornerRadius = rounded.getRoundRect().m3938getTopLeftCornerRadiuskKHJgLs();
        } else {
            this.path = rounded.getRoundRectPath$ui_graphics_release();
            this.cornerRadius = CornerRadius.Companion.m3860getZerokKHJgLs();
        }
    }

    /* JADX INFO: renamed from: buildShadow-_SMYjrA */
    public abstract void mo4838buildShadow_SMYjrA(DrawScope drawScope, long j10, long j11, Path path);

    /* JADX INFO: renamed from: drawShadow-erFMhIw, reason: not valid java name */
    public final void m4849drawShadowerFMhIw(DrawScope drawScope, ColorFilter colorFilter, long j10, long j11, Brush brush, float f, int i10) {
        updateParamsFromOutline(this.outline);
        if (colorFilter == null) {
            colorFilter = (brush != null || j11 == 16) ? null : m4848obtainTint8_81llA(j11);
        }
        ColorFilter colorFilter2 = colorFilter;
        long j12 = this.generatedSize;
        if (j12 == InlineClassHelperKt.UnspecifiedPackedFloats || !Size.m3953equalsimpl0(j12, j10) || this.generatedLayoutDirection != drawScope.getLayoutDirection() || this.generatedDensity != drawScope.getDensity()) {
            mo4838buildShadow_SMYjrA(drawScope, j10, this.cornerRadius, this.path);
            this.generatedSize = j10;
            this.generatedLayoutDirection = drawScope.getLayoutDirection();
            this.generatedDensity = drawScope.getDensity();
        }
        mo4839onDrawShadowMLmccfk(drawScope, j10, this.cornerRadius, this.path, f, colorFilter2, brush, i10);
    }

    public final Outline getOutline() {
        return this.outline;
    }

    public void invalidateShadow() {
        this.generatedSize = Size.Companion.m3965getUnspecifiedNHjbRc();
        this.generatedLayoutDirection = LayoutDirection.Ltr;
        this.generatedDensity = 1.0f;
    }

    /* JADX INFO: renamed from: onDrawShadow-MLmccfk */
    public abstract void mo4839onDrawShadowMLmccfk(DrawScope drawScope, long j10, long j11, Path path, float f, ColorFilter colorFilter, Brush brush, int i10);
}
