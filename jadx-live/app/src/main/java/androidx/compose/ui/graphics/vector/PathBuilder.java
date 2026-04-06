package androidx.compose.ui.graphics.vector;

import androidx.compose.ui.graphics.vector.PathNode;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class PathBuilder {
    private final ArrayList<PathNode> _nodes = new ArrayList<>(32);

    public final PathBuilder arcTo(float f, float f8, float f10, boolean z10, boolean z11, float f11, float f12) {
        this._nodes.add(new PathNode.ArcTo(f, f8, f10, z10, z11, f11, f12));
        return this;
    }

    public final PathBuilder arcToRelative(float f, float f8, float f10, boolean z10, boolean z11, float f11, float f12) {
        this._nodes.add(new PathNode.RelativeArcTo(f, f8, f10, z10, z11, f11, f12));
        return this;
    }

    public final PathBuilder close() {
        this._nodes.add(PathNode.Close.INSTANCE);
        return this;
    }

    public final PathBuilder curveTo(float f, float f8, float f10, float f11, float f12, float f13) {
        this._nodes.add(new PathNode.CurveTo(f, f8, f10, f11, f12, f13));
        return this;
    }

    public final PathBuilder curveToRelative(float f, float f8, float f10, float f11, float f12, float f13) {
        this._nodes.add(new PathNode.RelativeCurveTo(f, f8, f10, f11, f12, f13));
        return this;
    }

    public final List<PathNode> getNodes() {
        return this._nodes;
    }

    public final PathBuilder horizontalLineTo(float f) {
        this._nodes.add(new PathNode.HorizontalTo(f));
        return this;
    }

    public final PathBuilder horizontalLineToRelative(float f) {
        this._nodes.add(new PathNode.RelativeHorizontalTo(f));
        return this;
    }

    public final PathBuilder lineTo(float f, float f8) {
        this._nodes.add(new PathNode.LineTo(f, f8));
        return this;
    }

    public final PathBuilder lineToRelative(float f, float f8) {
        this._nodes.add(new PathNode.RelativeLineTo(f, f8));
        return this;
    }

    public final PathBuilder moveTo(float f, float f8) {
        this._nodes.add(new PathNode.MoveTo(f, f8));
        return this;
    }

    public final PathBuilder moveToRelative(float f, float f8) {
        this._nodes.add(new PathNode.RelativeMoveTo(f, f8));
        return this;
    }

    public final PathBuilder quadTo(float f, float f8, float f10, float f11) {
        this._nodes.add(new PathNode.QuadTo(f, f8, f10, f11));
        return this;
    }

    public final PathBuilder quadToRelative(float f, float f8, float f10, float f11) {
        this._nodes.add(new PathNode.RelativeQuadTo(f, f8, f10, f11));
        return this;
    }

    public final PathBuilder reflectiveCurveTo(float f, float f8, float f10, float f11) {
        this._nodes.add(new PathNode.ReflectiveCurveTo(f, f8, f10, f11));
        return this;
    }

    public final PathBuilder reflectiveCurveToRelative(float f, float f8, float f10, float f11) {
        this._nodes.add(new PathNode.RelativeReflectiveCurveTo(f, f8, f10, f11));
        return this;
    }

    public final PathBuilder reflectiveQuadTo(float f, float f8) {
        this._nodes.add(new PathNode.ReflectiveQuadTo(f, f8));
        return this;
    }

    public final PathBuilder reflectiveQuadToRelative(float f, float f8) {
        this._nodes.add(new PathNode.RelativeReflectiveQuadTo(f, f8));
        return this;
    }

    public final PathBuilder verticalLineTo(float f) {
        this._nodes.add(new PathNode.VerticalTo(f));
        return this;
    }

    public final PathBuilder verticalLineToRelative(float f) {
        this._nodes.add(new PathNode.RelativeVerticalTo(f));
        return this;
    }
}
