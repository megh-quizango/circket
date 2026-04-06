package androidx.compose.ui.graphics.vector;

import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.vector.PathNode;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import d9.o;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class PathParserKt {
    private static final float[] EmptyArray = new float[0];

    private static final void arcToBezier(Path path, double d, double d10, double d11, double d12, double d13, double d14, double d15, double d16, double d17) {
        double d18 = 4;
        int iCeil = (int) Math.ceil(Math.abs((d17 * d18) / 3.141592653589793d));
        double dCos = Math.cos(d15);
        double dSin = Math.sin(d15);
        double dCos2 = Math.cos(d16);
        double dSin2 = Math.sin(d16);
        double d19 = -d11;
        double d20 = d19 * dCos;
        double d21 = d12 * dSin;
        double d22 = (d20 * dSin2) - (d21 * dCos2);
        double d23 = d19 * dSin;
        double d24 = d12 * dCos;
        double d25 = (dCos2 * d24) + (dSin2 * d23);
        double d26 = d17 / ((double) iCeil);
        double d27 = d25;
        double d28 = d22;
        int i10 = 0;
        double d29 = d13;
        double d30 = d14;
        double d31 = d16;
        while (i10 < iCeil) {
            double d32 = d31 + d26;
            double dSin3 = Math.sin(d32);
            double dCos3 = Math.cos(d32);
            int i11 = i10;
            double d33 = (((d11 * dCos) * dCos3) + d) - (d21 * dSin3);
            double d34 = d18;
            double d35 = (d24 * dSin3) + (d11 * dSin * dCos3) + d10;
            double d36 = (d20 * dSin3) - (d21 * dCos3);
            double d37 = (dCos3 * d24) + (dSin3 * d23);
            double d38 = d32 - d31;
            int i12 = iCeil;
            double dTan = Math.tan(d38 / ((double) 2));
            double dSqrt = ((Math.sqrt(((3.0d * dTan) * dTan) + d34) - ((double) 1)) * Math.sin(d38)) / ((double) 3);
            path.cubicTo((float) ((d28 * dSqrt) + d29), (float) ((d27 * dSqrt) + d30), (float) (d33 - (dSqrt * d36)), (float) (d35 - (dSqrt * d37)), (float) d33, (float) d35);
            dSin = dSin;
            d26 = d26;
            d29 = d33;
            d30 = d35;
            i10 = i11 + 1;
            d31 = d32;
            d27 = d37;
            iCeil = i12;
            d28 = d36;
            dCos = dCos;
            d18 = d34;
        }
    }

    private static final void drawArc(Path path, double d, double d10, double d11, double d12, double d13, double d14, double d15, boolean z10, boolean z11) {
        double d16;
        double d17;
        double d18 = (d15 / ((double) 180)) * 3.141592653589793d;
        double dCos = Math.cos(d18);
        double dSin = Math.sin(d18);
        double d19 = ((d10 * dSin) + (d * dCos)) / d13;
        double d20 = ((d10 * dCos) + ((-d) * dSin)) / d14;
        double d21 = ((d12 * dSin) + (d11 * dCos)) / d13;
        double d22 = ((d12 * dCos) + ((-d11) * dSin)) / d14;
        double d23 = d19 - d21;
        double d24 = d20 - d22;
        double d25 = 2;
        double d26 = (d19 + d21) / d25;
        double d27 = (d20 + d22) / d25;
        double d28 = (d24 * d24) + (d23 * d23);
        if (d28 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            return;
        }
        double d29 = (1.0d / d28) - 0.25d;
        if (d29 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            double dSqrt = (float) (Math.sqrt(d28) / 1.99999d);
            drawArc(path, d, d10, d11, d12, d13 * dSqrt, d14 * dSqrt, d15, z10, z11);
            return;
        }
        double dSqrt2 = Math.sqrt(d29);
        double d30 = d23 * dSqrt2;
        double d31 = dSqrt2 * d24;
        if (z10 == z11) {
            d16 = d26 - d31;
            d17 = d27 + d30;
        } else {
            d16 = d26 + d31;
            d17 = d27 - d30;
        }
        double dAtan2 = Math.atan2(d20 - d17, d19 - d16);
        double dAtan22 = Math.atan2(d22 - d17, d21 - d16) - dAtan2;
        if (z11 != (dAtan22 >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)) {
            dAtan22 = dAtan22 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? dAtan22 - 6.283185307179586d : dAtan22 + 6.283185307179586d;
        }
        double d32 = d16 * d13;
        double d33 = d17 * d14;
        arcToBezier(path, (d32 * dCos) - (d33 * dSin), (d33 * dCos) + (d32 * dSin), d13, d14, d, d10, d18, dAtan2, dAtan22);
    }

    public static final float[] getEmptyArray() {
        return EmptyArray;
    }

    public static final Path toPath(List<? extends PathNode> list, Path path) {
        int i10;
        float f;
        int i11;
        PathNode pathNode;
        float f8;
        float f10;
        float x12;
        float y12;
        float x22;
        float y22;
        float dy2;
        float f11;
        float f12;
        float dx1;
        float dy1;
        float dx2;
        float dy22;
        float y3;
        float y10;
        float x3;
        float x10;
        float y11;
        List<? extends PathNode> list2 = list;
        Path path2 = path;
        int iMo4021getFillTypeRgk1Os = path2.mo4021getFillTypeRgk1Os();
        path2.rewind();
        path2.mo4023setFillTypeoQ8Xj4U(iMo4021getFillTypeRgk1Os);
        PathNode pathNode2 = list2.isEmpty() ? PathNode.Close.INSTANCE : list2.get(0);
        int size = list2.size();
        float f13 = 0.0f;
        int i12 = 0;
        float arcStartX = 0.0f;
        float arcStartY = 0.0f;
        float x11 = 0.0f;
        float y13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        while (i12 < size) {
            PathNode pathNode3 = list2.get(i12);
            if (pathNode3 instanceof PathNode.Close) {
                path2.close();
                i10 = size;
                f = f13;
                i11 = i12;
                pathNode = pathNode3;
                arcStartX = f14;
                x11 = arcStartX;
                arcStartY = f15;
            } else {
                if (pathNode3 instanceof PathNode.RelativeMoveTo) {
                    PathNode.RelativeMoveTo relativeMoveTo = (PathNode.RelativeMoveTo) pathNode3;
                    x10 = relativeMoveTo.getDx() + x11;
                    y11 = relativeMoveTo.getDy() + y13;
                    path2.relativeMoveTo(relativeMoveTo.getDx(), relativeMoveTo.getDy());
                } else if (pathNode3 instanceof PathNode.MoveTo) {
                    PathNode.MoveTo moveTo = (PathNode.MoveTo) pathNode3;
                    x10 = moveTo.getX();
                    y11 = moveTo.getY();
                    path2.moveTo(moveTo.getX(), moveTo.getY());
                } else {
                    if (pathNode3 instanceof PathNode.RelativeLineTo) {
                        PathNode.RelativeLineTo relativeLineTo = (PathNode.RelativeLineTo) pathNode3;
                        path2.relativeLineTo(relativeLineTo.getDx(), relativeLineTo.getDy());
                        x22 = relativeLineTo.getDx() + x11;
                        dy2 = relativeLineTo.getDy();
                    } else {
                        if (pathNode3 instanceof PathNode.LineTo) {
                            PathNode.LineTo lineTo = (PathNode.LineTo) pathNode3;
                            path2.lineTo(lineTo.getX(), lineTo.getY());
                            x22 = lineTo.getX();
                            y22 = lineTo.getY();
                        } else {
                            if (pathNode3 instanceof PathNode.RelativeHorizontalTo) {
                                PathNode.RelativeHorizontalTo relativeHorizontalTo = (PathNode.RelativeHorizontalTo) pathNode3;
                                path2.relativeLineTo(relativeHorizontalTo.getDx(), f13);
                                x3 = relativeHorizontalTo.getDx() + x11;
                            } else if (pathNode3 instanceof PathNode.HorizontalTo) {
                                PathNode.HorizontalTo horizontalTo = (PathNode.HorizontalTo) pathNode3;
                                path2.lineTo(horizontalTo.getX(), y13);
                                x3 = horizontalTo.getX();
                            } else {
                                if (pathNode3 instanceof PathNode.RelativeVerticalTo) {
                                    PathNode.RelativeVerticalTo relativeVerticalTo = (PathNode.RelativeVerticalTo) pathNode3;
                                    path2.relativeLineTo(f13, relativeVerticalTo.getDy());
                                    y10 = relativeVerticalTo.getDy() + y13;
                                } else if (pathNode3 instanceof PathNode.VerticalTo) {
                                    PathNode.VerticalTo verticalTo = (PathNode.VerticalTo) pathNode3;
                                    path2.lineTo(x11, verticalTo.getY());
                                    y10 = verticalTo.getY();
                                } else {
                                    if (pathNode3 instanceof PathNode.RelativeCurveTo) {
                                        PathNode.RelativeCurveTo relativeCurveTo = (PathNode.RelativeCurveTo) pathNode3;
                                        path2.relativeCubicTo(relativeCurveTo.getDx1(), relativeCurveTo.getDy1(), relativeCurveTo.getDx2(), relativeCurveTo.getDy2(), relativeCurveTo.getDx3(), relativeCurveTo.getDy3());
                                        dx1 = relativeCurveTo.getDx2() + x11;
                                        dy1 = relativeCurveTo.getDy2() + y13;
                                        dx2 = relativeCurveTo.getDx3() + x11;
                                        dy22 = relativeCurveTo.getDy3();
                                    } else if (pathNode3 instanceof PathNode.CurveTo) {
                                        PathNode.CurveTo curveTo = (PathNode.CurveTo) pathNode3;
                                        path.cubicTo(curveTo.getX1(), curveTo.getY1(), curveTo.getX2(), curveTo.getY2(), curveTo.getX3(), curveTo.getY3());
                                        dx1 = curveTo.getX2();
                                        dy1 = curveTo.getY2();
                                        dx2 = curveTo.getX3();
                                        y3 = curveTo.getY3();
                                        x11 = dx2;
                                        y13 = y3;
                                        i10 = size;
                                        f = f13;
                                        i11 = i12;
                                        pathNode = pathNode3;
                                        arcStartX = dx1;
                                        arcStartY = dy1;
                                        i12 = i11 + 1;
                                        path2 = path;
                                        pathNode2 = pathNode;
                                        size = i10;
                                        f13 = f;
                                        list2 = list;
                                    } else if (pathNode3 instanceof PathNode.RelativeReflectiveCurveTo) {
                                        if (pathNode2.isCurve()) {
                                            float f16 = x11 - arcStartX;
                                            f12 = y13 - arcStartY;
                                            f11 = f16;
                                        } else {
                                            f11 = f13;
                                            f12 = f11;
                                        }
                                        PathNode.RelativeReflectiveCurveTo relativeReflectiveCurveTo = (PathNode.RelativeReflectiveCurveTo) pathNode3;
                                        path.relativeCubicTo(f11, f12, relativeReflectiveCurveTo.getDx1(), relativeReflectiveCurveTo.getDy1(), relativeReflectiveCurveTo.getDx2(), relativeReflectiveCurveTo.getDy2());
                                        dx1 = relativeReflectiveCurveTo.getDx1() + x11;
                                        dy1 = relativeReflectiveCurveTo.getDy1() + y13;
                                        dx2 = relativeReflectiveCurveTo.getDx2() + x11;
                                        dy22 = relativeReflectiveCurveTo.getDy2();
                                    } else {
                                        if (pathNode3 instanceof PathNode.ReflectiveCurveTo) {
                                            if (pathNode2.isCurve()) {
                                                float f17 = 2;
                                                x11 = (x11 * f17) - arcStartX;
                                                y13 = (f17 * y13) - arcStartY;
                                            }
                                            PathNode.ReflectiveCurveTo reflectiveCurveTo = (PathNode.ReflectiveCurveTo) pathNode3;
                                            path.cubicTo(x11, y13, reflectiveCurveTo.getX1(), reflectiveCurveTo.getY1(), reflectiveCurveTo.getX2(), reflectiveCurveTo.getY2());
                                            x12 = reflectiveCurveTo.getX1();
                                            y12 = reflectiveCurveTo.getY1();
                                            float x23 = reflectiveCurveTo.getX2();
                                            float y23 = reflectiveCurveTo.getY2();
                                            x11 = x23;
                                            y13 = y23;
                                        } else if (pathNode3 instanceof PathNode.RelativeQuadTo) {
                                            PathNode.RelativeQuadTo relativeQuadTo = (PathNode.RelativeQuadTo) pathNode3;
                                            path.relativeQuadraticTo(relativeQuadTo.getDx1(), relativeQuadTo.getDy1(), relativeQuadTo.getDx2(), relativeQuadTo.getDy2());
                                            arcStartX = relativeQuadTo.getDx1() + x11;
                                            arcStartY = relativeQuadTo.getDy1() + y13;
                                            x22 = relativeQuadTo.getDx2() + x11;
                                            dy2 = relativeQuadTo.getDy2();
                                        } else if (pathNode3 instanceof PathNode.QuadTo) {
                                            PathNode.QuadTo quadTo = (PathNode.QuadTo) pathNode3;
                                            path.quadraticTo(quadTo.getX1(), quadTo.getY1(), quadTo.getX2(), quadTo.getY2());
                                            arcStartX = quadTo.getX1();
                                            arcStartY = quadTo.getY1();
                                            x22 = quadTo.getX2();
                                            y22 = quadTo.getY2();
                                        } else if (pathNode3 instanceof PathNode.RelativeReflectiveQuadTo) {
                                            if (pathNode2.isQuad()) {
                                                f8 = x11 - arcStartX;
                                                f10 = y13 - arcStartY;
                                            } else {
                                                f8 = f13;
                                                f10 = f8;
                                            }
                                            PathNode.RelativeReflectiveQuadTo relativeReflectiveQuadTo = (PathNode.RelativeReflectiveQuadTo) pathNode3;
                                            path.relativeQuadraticTo(f8, f10, relativeReflectiveQuadTo.getDx(), relativeReflectiveQuadTo.getDy());
                                            x12 = f8 + x11;
                                            y12 = f10 + y13;
                                            float dx = relativeReflectiveQuadTo.getDx() + x11;
                                            y13 = relativeReflectiveQuadTo.getDy() + y13;
                                            x11 = dx;
                                        } else if (pathNode3 instanceof PathNode.ReflectiveQuadTo) {
                                            if (pathNode2.isQuad()) {
                                                float f18 = 2;
                                                x11 = (x11 * f18) - arcStartX;
                                                y13 = (f18 * y13) - arcStartY;
                                            }
                                            PathNode.ReflectiveQuadTo reflectiveQuadTo = (PathNode.ReflectiveQuadTo) pathNode3;
                                            path.quadraticTo(x11, y13, reflectiveQuadTo.getX(), reflectiveQuadTo.getY());
                                            float f19 = x11;
                                            x11 = reflectiveQuadTo.getX();
                                            arcStartX = f19;
                                            i10 = size;
                                            f = f13;
                                            i11 = i12;
                                            arcStartY = y13;
                                            pathNode = pathNode3;
                                            y13 = reflectiveQuadTo.getY();
                                            i12 = i11 + 1;
                                            path2 = path;
                                            pathNode2 = pathNode;
                                            size = i10;
                                            f13 = f;
                                            list2 = list;
                                        } else if (pathNode3 instanceof PathNode.RelativeArcTo) {
                                            PathNode.RelativeArcTo relativeArcTo = (PathNode.RelativeArcTo) pathNode3;
                                            float arcStartDx = relativeArcTo.getArcStartDx() + x11;
                                            float arcStartDy = relativeArcTo.getArcStartDy() + y13;
                                            f = f13;
                                            pathNode = pathNode3;
                                            i10 = size;
                                            i11 = i12;
                                            drawArc(path, x11, y13, arcStartDx, arcStartDy, relativeArcTo.getHorizontalEllipseRadius(), relativeArcTo.getVerticalEllipseRadius(), relativeArcTo.getTheta(), relativeArcTo.isMoreThanHalf(), relativeArcTo.isPositiveArc());
                                            arcStartX = arcStartDx;
                                            x11 = arcStartX;
                                            arcStartY = arcStartDy;
                                        } else {
                                            i10 = size;
                                            f = f13;
                                            i11 = i12;
                                            pathNode = pathNode3;
                                            if (!(pathNode instanceof PathNode.ArcTo)) {
                                                throw new o();
                                            }
                                            PathNode.ArcTo arcTo = (PathNode.ArcTo) pathNode;
                                            drawArc(path, x11, y13, arcTo.getArcStartX(), arcTo.getArcStartY(), arcTo.getHorizontalEllipseRadius(), arcTo.getVerticalEllipseRadius(), arcTo.getTheta(), arcTo.isMoreThanHalf(), arcTo.isPositiveArc());
                                            arcStartX = arcTo.getArcStartX();
                                            x11 = arcStartX;
                                            arcStartY = arcTo.getArcStartY();
                                        }
                                        i10 = size;
                                        f = f13;
                                        i11 = i12;
                                        pathNode = pathNode3;
                                        arcStartY = y12;
                                        arcStartX = x12;
                                        i12 = i11 + 1;
                                        path2 = path;
                                        pathNode2 = pathNode;
                                        size = i10;
                                        f13 = f;
                                        list2 = list;
                                    }
                                    y3 = dy22 + y13;
                                    x11 = dx2;
                                    y13 = y3;
                                    i10 = size;
                                    f = f13;
                                    i11 = i12;
                                    pathNode = pathNode3;
                                    arcStartX = dx1;
                                    arcStartY = dy1;
                                    i12 = i11 + 1;
                                    path2 = path;
                                    pathNode2 = pathNode;
                                    size = i10;
                                    f13 = f;
                                    list2 = list;
                                }
                                y13 = y10;
                                i10 = size;
                                f = f13;
                                i11 = i12;
                                pathNode = pathNode3;
                                i12 = i11 + 1;
                                path2 = path;
                                pathNode2 = pathNode;
                                size = i10;
                                f13 = f;
                                list2 = list;
                            }
                            x11 = x3;
                            i10 = size;
                            f = f13;
                            i11 = i12;
                            pathNode = pathNode3;
                            i12 = i11 + 1;
                            path2 = path;
                            pathNode2 = pathNode;
                            size = i10;
                            f13 = f;
                            list2 = list;
                        }
                        y13 = y22;
                        x11 = x22;
                        i10 = size;
                        f = f13;
                        i11 = i12;
                        pathNode = pathNode3;
                        i12 = i11 + 1;
                        path2 = path;
                        pathNode2 = pathNode;
                        size = i10;
                        f13 = f;
                        list2 = list;
                    }
                    y22 = dy2 + y13;
                    y13 = y22;
                    x11 = x22;
                    i10 = size;
                    f = f13;
                    i11 = i12;
                    pathNode = pathNode3;
                    i12 = i11 + 1;
                    path2 = path;
                    pathNode2 = pathNode;
                    size = i10;
                    f13 = f;
                    list2 = list;
                }
                x11 = x10;
                f14 = x11;
                y13 = y11;
                f15 = y13;
                i10 = size;
                f = f13;
                i11 = i12;
                pathNode = pathNode3;
                i12 = i11 + 1;
                path2 = path;
                pathNode2 = pathNode;
                size = i10;
                f13 = f;
                list2 = list;
            }
            y13 = arcStartY;
            i12 = i11 + 1;
            path2 = path;
            pathNode2 = pathNode;
            size = i10;
            f13 = f;
            list2 = list;
        }
        return path;
    }

    public static /* synthetic */ Path toPath$default(List list, Path path, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            path = AndroidPath_androidKt.Path();
        }
        return toPath(list, path);
    }

    private static final double toRadians(double d) {
        return (d / ((double) 180)) * 3.141592653589793d;
    }
}
