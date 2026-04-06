package androidx.compose.ui.graphics.vector;

import androidx.compose.runtime.Immutable;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@Immutable
public abstract class PathNode {
    private final boolean isCurve;
    private final boolean isQuad;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @Immutable
    public static final class ArcTo extends PathNode {
        private final float arcStartX;
        private final float arcStartY;
        private final float horizontalEllipseRadius;
        private final boolean isMoreThanHalf;
        private final boolean isPositiveArc;
        private final float theta;
        private final float verticalEllipseRadius;

        /* JADX WARN: Illegal instructions before constructor call */
        public ArcTo(float f, float f8, float f10, boolean z10, boolean z11, float f11, float f12) {
            boolean z12 = false;
            super(z12, z12, 3, null);
            this.horizontalEllipseRadius = f;
            this.verticalEllipseRadius = f8;
            this.theta = f10;
            this.isMoreThanHalf = z10;
            this.isPositiveArc = z11;
            this.arcStartX = f11;
            this.arcStartY = f12;
        }

        public static /* synthetic */ ArcTo copy$default(ArcTo arcTo, float f, float f8, float f10, boolean z10, boolean z11, float f11, float f12, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f = arcTo.horizontalEllipseRadius;
            }
            if ((i10 & 2) != 0) {
                f8 = arcTo.verticalEllipseRadius;
            }
            if ((i10 & 4) != 0) {
                f10 = arcTo.theta;
            }
            if ((i10 & 8) != 0) {
                z10 = arcTo.isMoreThanHalf;
            }
            if ((i10 & 16) != 0) {
                z11 = arcTo.isPositiveArc;
            }
            if ((i10 & 32) != 0) {
                f11 = arcTo.arcStartX;
            }
            if ((i10 & 64) != 0) {
                f12 = arcTo.arcStartY;
            }
            float f13 = f11;
            float f14 = f12;
            boolean z12 = z11;
            float f15 = f10;
            return arcTo.copy(f, f8, f15, z10, z12, f13, f14);
        }

        public final float component1() {
            return this.horizontalEllipseRadius;
        }

        public final float component2() {
            return this.verticalEllipseRadius;
        }

        public final float component3() {
            return this.theta;
        }

        public final boolean component4() {
            return this.isMoreThanHalf;
        }

        public final boolean component5() {
            return this.isPositiveArc;
        }

        public final float component6() {
            return this.arcStartX;
        }

        public final float component7() {
            return this.arcStartY;
        }

        public final ArcTo copy(float f, float f8, float f10, boolean z10, boolean z11, float f11, float f12) {
            return new ArcTo(f, f8, f10, z10, z11, f11, f12);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ArcTo)) {
                return false;
            }
            ArcTo arcTo = (ArcTo) obj;
            return Float.compare(this.horizontalEllipseRadius, arcTo.horizontalEllipseRadius) == 0 && Float.compare(this.verticalEllipseRadius, arcTo.verticalEllipseRadius) == 0 && Float.compare(this.theta, arcTo.theta) == 0 && this.isMoreThanHalf == arcTo.isMoreThanHalf && this.isPositiveArc == arcTo.isPositiveArc && Float.compare(this.arcStartX, arcTo.arcStartX) == 0 && Float.compare(this.arcStartY, arcTo.arcStartY) == 0;
        }

        public final float getArcStartX() {
            return this.arcStartX;
        }

        public final float getArcStartY() {
            return this.arcStartY;
        }

        public final float getHorizontalEllipseRadius() {
            return this.horizontalEllipseRadius;
        }

        public final float getTheta() {
            return this.theta;
        }

        public final float getVerticalEllipseRadius() {
            return this.verticalEllipseRadius;
        }

        public int hashCode() {
            return Float.hashCode(this.arcStartY) + a5.a.b(this.arcStartX, a5.a.d(a5.a.d(a5.a.b(this.theta, a5.a.b(this.verticalEllipseRadius, Float.hashCode(this.horizontalEllipseRadius) * 31, 31), 31), 31, this.isMoreThanHalf), 31, this.isPositiveArc), 31);
        }

        public final boolean isMoreThanHalf() {
            return this.isMoreThanHalf;
        }

        public final boolean isPositiveArc() {
            return this.isPositiveArc;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("ArcTo(horizontalEllipseRadius=");
            sb.append(this.horizontalEllipseRadius);
            sb.append(", verticalEllipseRadius=");
            sb.append(this.verticalEllipseRadius);
            sb.append(", theta=");
            sb.append(this.theta);
            sb.append(", isMoreThanHalf=");
            sb.append(this.isMoreThanHalf);
            sb.append(", isPositiveArc=");
            sb.append(this.isPositiveArc);
            sb.append(", arcStartX=");
            sb.append(this.arcStartX);
            sb.append(", arcStartY=");
            return a5.a.l(sb, this.arcStartY, ')');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @Immutable
    public static final class Close extends PathNode {
        public static final Close INSTANCE = new Close();

        /* JADX WARN: Illegal instructions before constructor call */
        private Close() {
            boolean z10 = false;
            super(z10, z10, 3, null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @Immutable
    public static final class CurveTo extends PathNode {

        /* JADX INFO: renamed from: x1, reason: collision with root package name */
        private final float f402x1;

        /* JADX INFO: renamed from: x2, reason: collision with root package name */
        private final float f403x2;
        private final float x3;

        /* JADX INFO: renamed from: y1, reason: collision with root package name */
        private final float f404y1;

        /* JADX INFO: renamed from: y2, reason: collision with root package name */
        private final float f405y2;
        private final float y3;

        public CurveTo(float f, float f8, float f10, float f11, float f12, float f13) {
            super(true, false, 2, null);
            this.f402x1 = f;
            this.f404y1 = f8;
            this.f403x2 = f10;
            this.f405y2 = f11;
            this.x3 = f12;
            this.y3 = f13;
        }

        public static /* synthetic */ CurveTo copy$default(CurveTo curveTo, float f, float f8, float f10, float f11, float f12, float f13, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f = curveTo.f402x1;
            }
            if ((i10 & 2) != 0) {
                f8 = curveTo.f404y1;
            }
            if ((i10 & 4) != 0) {
                f10 = curveTo.f403x2;
            }
            if ((i10 & 8) != 0) {
                f11 = curveTo.f405y2;
            }
            if ((i10 & 16) != 0) {
                f12 = curveTo.x3;
            }
            if ((i10 & 32) != 0) {
                f13 = curveTo.y3;
            }
            float f14 = f12;
            float f15 = f13;
            return curveTo.copy(f, f8, f10, f11, f14, f15);
        }

        public final float component1() {
            return this.f402x1;
        }

        public final float component2() {
            return this.f404y1;
        }

        public final float component3() {
            return this.f403x2;
        }

        public final float component4() {
            return this.f405y2;
        }

        public final float component5() {
            return this.x3;
        }

        public final float component6() {
            return this.y3;
        }

        public final CurveTo copy(float f, float f8, float f10, float f11, float f12, float f13) {
            return new CurveTo(f, f8, f10, f11, f12, f13);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CurveTo)) {
                return false;
            }
            CurveTo curveTo = (CurveTo) obj;
            return Float.compare(this.f402x1, curveTo.f402x1) == 0 && Float.compare(this.f404y1, curveTo.f404y1) == 0 && Float.compare(this.f403x2, curveTo.f403x2) == 0 && Float.compare(this.f405y2, curveTo.f405y2) == 0 && Float.compare(this.x3, curveTo.x3) == 0 && Float.compare(this.y3, curveTo.y3) == 0;
        }

        public final float getX1() {
            return this.f402x1;
        }

        public final float getX2() {
            return this.f403x2;
        }

        public final float getX3() {
            return this.x3;
        }

        public final float getY1() {
            return this.f404y1;
        }

        public final float getY2() {
            return this.f405y2;
        }

        public final float getY3() {
            return this.y3;
        }

        public int hashCode() {
            return Float.hashCode(this.y3) + a5.a.b(this.x3, a5.a.b(this.f405y2, a5.a.b(this.f403x2, a5.a.b(this.f404y1, Float.hashCode(this.f402x1) * 31, 31), 31), 31), 31);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("CurveTo(x1=");
            sb.append(this.f402x1);
            sb.append(", y1=");
            sb.append(this.f404y1);
            sb.append(", x2=");
            sb.append(this.f403x2);
            sb.append(", y2=");
            sb.append(this.f405y2);
            sb.append(", x3=");
            sb.append(this.x3);
            sb.append(", y3=");
            return a5.a.l(sb, this.y3, ')');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @Immutable
    public static final class HorizontalTo extends PathNode {

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final float f406x;

        /* JADX WARN: Illegal instructions before constructor call */
        public HorizontalTo(float f) {
            boolean z10 = false;
            super(z10, z10, 3, null);
            this.f406x = f;
        }

        public static /* synthetic */ HorizontalTo copy$default(HorizontalTo horizontalTo, float f, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f = horizontalTo.f406x;
            }
            return horizontalTo.copy(f);
        }

        public final float component1() {
            return this.f406x;
        }

        public final HorizontalTo copy(float f) {
            return new HorizontalTo(f);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof HorizontalTo) && Float.compare(this.f406x, ((HorizontalTo) obj).f406x) == 0;
        }

        public final float getX() {
            return this.f406x;
        }

        public int hashCode() {
            return Float.hashCode(this.f406x);
        }

        public String toString() {
            return a5.a.l(new StringBuilder("HorizontalTo(x="), this.f406x, ')');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @Immutable
    public static final class LineTo extends PathNode {

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final float f407x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final float f408y;

        /* JADX WARN: Illegal instructions before constructor call */
        public LineTo(float f, float f8) {
            boolean z10 = false;
            super(z10, z10, 3, null);
            this.f407x = f;
            this.f408y = f8;
        }

        public static /* synthetic */ LineTo copy$default(LineTo lineTo, float f, float f8, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f = lineTo.f407x;
            }
            if ((i10 & 2) != 0) {
                f8 = lineTo.f408y;
            }
            return lineTo.copy(f, f8);
        }

        public final float component1() {
            return this.f407x;
        }

        public final float component2() {
            return this.f408y;
        }

        public final LineTo copy(float f, float f8) {
            return new LineTo(f, f8);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LineTo)) {
                return false;
            }
            LineTo lineTo = (LineTo) obj;
            return Float.compare(this.f407x, lineTo.f407x) == 0 && Float.compare(this.f408y, lineTo.f408y) == 0;
        }

        public final float getX() {
            return this.f407x;
        }

        public final float getY() {
            return this.f408y;
        }

        public int hashCode() {
            return Float.hashCode(this.f408y) + (Float.hashCode(this.f407x) * 31);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("LineTo(x=");
            sb.append(this.f407x);
            sb.append(", y=");
            return a5.a.l(sb, this.f408y, ')');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @Immutable
    public static final class MoveTo extends PathNode {

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final float f409x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final float f410y;

        /* JADX WARN: Illegal instructions before constructor call */
        public MoveTo(float f, float f8) {
            boolean z10 = false;
            super(z10, z10, 3, null);
            this.f409x = f;
            this.f410y = f8;
        }

        public static /* synthetic */ MoveTo copy$default(MoveTo moveTo, float f, float f8, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f = moveTo.f409x;
            }
            if ((i10 & 2) != 0) {
                f8 = moveTo.f410y;
            }
            return moveTo.copy(f, f8);
        }

        public final float component1() {
            return this.f409x;
        }

        public final float component2() {
            return this.f410y;
        }

        public final MoveTo copy(float f, float f8) {
            return new MoveTo(f, f8);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MoveTo)) {
                return false;
            }
            MoveTo moveTo = (MoveTo) obj;
            return Float.compare(this.f409x, moveTo.f409x) == 0 && Float.compare(this.f410y, moveTo.f410y) == 0;
        }

        public final float getX() {
            return this.f409x;
        }

        public final float getY() {
            return this.f410y;
        }

        public int hashCode() {
            return Float.hashCode(this.f410y) + (Float.hashCode(this.f409x) * 31);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("MoveTo(x=");
            sb.append(this.f409x);
            sb.append(", y=");
            return a5.a.l(sb, this.f410y, ')');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @Immutable
    public static final class QuadTo extends PathNode {

        /* JADX INFO: renamed from: x1, reason: collision with root package name */
        private final float f411x1;

        /* JADX INFO: renamed from: x2, reason: collision with root package name */
        private final float f412x2;

        /* JADX INFO: renamed from: y1, reason: collision with root package name */
        private final float f413y1;

        /* JADX INFO: renamed from: y2, reason: collision with root package name */
        private final float f414y2;

        public QuadTo(float f, float f8, float f10, float f11) {
            super(false, true, 1 == true ? 1 : 0, null);
            this.f411x1 = f;
            this.f413y1 = f8;
            this.f412x2 = f10;
            this.f414y2 = f11;
        }

        public static /* synthetic */ QuadTo copy$default(QuadTo quadTo, float f, float f8, float f10, float f11, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f = quadTo.f411x1;
            }
            if ((i10 & 2) != 0) {
                f8 = quadTo.f413y1;
            }
            if ((i10 & 4) != 0) {
                f10 = quadTo.f412x2;
            }
            if ((i10 & 8) != 0) {
                f11 = quadTo.f414y2;
            }
            return quadTo.copy(f, f8, f10, f11);
        }

        public final float component1() {
            return this.f411x1;
        }

        public final float component2() {
            return this.f413y1;
        }

        public final float component3() {
            return this.f412x2;
        }

        public final float component4() {
            return this.f414y2;
        }

        public final QuadTo copy(float f, float f8, float f10, float f11) {
            return new QuadTo(f, f8, f10, f11);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof QuadTo)) {
                return false;
            }
            QuadTo quadTo = (QuadTo) obj;
            return Float.compare(this.f411x1, quadTo.f411x1) == 0 && Float.compare(this.f413y1, quadTo.f413y1) == 0 && Float.compare(this.f412x2, quadTo.f412x2) == 0 && Float.compare(this.f414y2, quadTo.f414y2) == 0;
        }

        public final float getX1() {
            return this.f411x1;
        }

        public final float getX2() {
            return this.f412x2;
        }

        public final float getY1() {
            return this.f413y1;
        }

        public final float getY2() {
            return this.f414y2;
        }

        public int hashCode() {
            return Float.hashCode(this.f414y2) + a5.a.b(this.f412x2, a5.a.b(this.f413y1, Float.hashCode(this.f411x1) * 31, 31), 31);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("QuadTo(x1=");
            sb.append(this.f411x1);
            sb.append(", y1=");
            sb.append(this.f413y1);
            sb.append(", x2=");
            sb.append(this.f412x2);
            sb.append(", y2=");
            return a5.a.l(sb, this.f414y2, ')');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @Immutable
    public static final class ReflectiveCurveTo extends PathNode {

        /* JADX INFO: renamed from: x1, reason: collision with root package name */
        private final float f415x1;

        /* JADX INFO: renamed from: x2, reason: collision with root package name */
        private final float f416x2;

        /* JADX INFO: renamed from: y1, reason: collision with root package name */
        private final float f417y1;

        /* JADX INFO: renamed from: y2, reason: collision with root package name */
        private final float f418y2;

        public ReflectiveCurveTo(float f, float f8, float f10, float f11) {
            super(true, false, 2, null);
            this.f415x1 = f;
            this.f417y1 = f8;
            this.f416x2 = f10;
            this.f418y2 = f11;
        }

        public static /* synthetic */ ReflectiveCurveTo copy$default(ReflectiveCurveTo reflectiveCurveTo, float f, float f8, float f10, float f11, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f = reflectiveCurveTo.f415x1;
            }
            if ((i10 & 2) != 0) {
                f8 = reflectiveCurveTo.f417y1;
            }
            if ((i10 & 4) != 0) {
                f10 = reflectiveCurveTo.f416x2;
            }
            if ((i10 & 8) != 0) {
                f11 = reflectiveCurveTo.f418y2;
            }
            return reflectiveCurveTo.copy(f, f8, f10, f11);
        }

        public final float component1() {
            return this.f415x1;
        }

        public final float component2() {
            return this.f417y1;
        }

        public final float component3() {
            return this.f416x2;
        }

        public final float component4() {
            return this.f418y2;
        }

        public final ReflectiveCurveTo copy(float f, float f8, float f10, float f11) {
            return new ReflectiveCurveTo(f, f8, f10, f11);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ReflectiveCurveTo)) {
                return false;
            }
            ReflectiveCurveTo reflectiveCurveTo = (ReflectiveCurveTo) obj;
            return Float.compare(this.f415x1, reflectiveCurveTo.f415x1) == 0 && Float.compare(this.f417y1, reflectiveCurveTo.f417y1) == 0 && Float.compare(this.f416x2, reflectiveCurveTo.f416x2) == 0 && Float.compare(this.f418y2, reflectiveCurveTo.f418y2) == 0;
        }

        public final float getX1() {
            return this.f415x1;
        }

        public final float getX2() {
            return this.f416x2;
        }

        public final float getY1() {
            return this.f417y1;
        }

        public final float getY2() {
            return this.f418y2;
        }

        public int hashCode() {
            return Float.hashCode(this.f418y2) + a5.a.b(this.f416x2, a5.a.b(this.f417y1, Float.hashCode(this.f415x1) * 31, 31), 31);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("ReflectiveCurveTo(x1=");
            sb.append(this.f415x1);
            sb.append(", y1=");
            sb.append(this.f417y1);
            sb.append(", x2=");
            sb.append(this.f416x2);
            sb.append(", y2=");
            return a5.a.l(sb, this.f418y2, ')');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @Immutable
    public static final class ReflectiveQuadTo extends PathNode {

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final float f419x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final float f420y;

        public ReflectiveQuadTo(float f, float f8) {
            super(false, true, 1 == true ? 1 : 0, null);
            this.f419x = f;
            this.f420y = f8;
        }

        public static /* synthetic */ ReflectiveQuadTo copy$default(ReflectiveQuadTo reflectiveQuadTo, float f, float f8, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f = reflectiveQuadTo.f419x;
            }
            if ((i10 & 2) != 0) {
                f8 = reflectiveQuadTo.f420y;
            }
            return reflectiveQuadTo.copy(f, f8);
        }

        public final float component1() {
            return this.f419x;
        }

        public final float component2() {
            return this.f420y;
        }

        public final ReflectiveQuadTo copy(float f, float f8) {
            return new ReflectiveQuadTo(f, f8);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ReflectiveQuadTo)) {
                return false;
            }
            ReflectiveQuadTo reflectiveQuadTo = (ReflectiveQuadTo) obj;
            return Float.compare(this.f419x, reflectiveQuadTo.f419x) == 0 && Float.compare(this.f420y, reflectiveQuadTo.f420y) == 0;
        }

        public final float getX() {
            return this.f419x;
        }

        public final float getY() {
            return this.f420y;
        }

        public int hashCode() {
            return Float.hashCode(this.f420y) + (Float.hashCode(this.f419x) * 31);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("ReflectiveQuadTo(x=");
            sb.append(this.f419x);
            sb.append(", y=");
            return a5.a.l(sb, this.f420y, ')');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @Immutable
    public static final class RelativeArcTo extends PathNode {
        private final float arcStartDx;
        private final float arcStartDy;
        private final float horizontalEllipseRadius;
        private final boolean isMoreThanHalf;
        private final boolean isPositiveArc;
        private final float theta;
        private final float verticalEllipseRadius;

        /* JADX WARN: Illegal instructions before constructor call */
        public RelativeArcTo(float f, float f8, float f10, boolean z10, boolean z11, float f11, float f12) {
            boolean z12 = false;
            super(z12, z12, 3, null);
            this.horizontalEllipseRadius = f;
            this.verticalEllipseRadius = f8;
            this.theta = f10;
            this.isMoreThanHalf = z10;
            this.isPositiveArc = z11;
            this.arcStartDx = f11;
            this.arcStartDy = f12;
        }

        public static /* synthetic */ RelativeArcTo copy$default(RelativeArcTo relativeArcTo, float f, float f8, float f10, boolean z10, boolean z11, float f11, float f12, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f = relativeArcTo.horizontalEllipseRadius;
            }
            if ((i10 & 2) != 0) {
                f8 = relativeArcTo.verticalEllipseRadius;
            }
            if ((i10 & 4) != 0) {
                f10 = relativeArcTo.theta;
            }
            if ((i10 & 8) != 0) {
                z10 = relativeArcTo.isMoreThanHalf;
            }
            if ((i10 & 16) != 0) {
                z11 = relativeArcTo.isPositiveArc;
            }
            if ((i10 & 32) != 0) {
                f11 = relativeArcTo.arcStartDx;
            }
            if ((i10 & 64) != 0) {
                f12 = relativeArcTo.arcStartDy;
            }
            float f13 = f11;
            float f14 = f12;
            boolean z12 = z11;
            float f15 = f10;
            return relativeArcTo.copy(f, f8, f15, z10, z12, f13, f14);
        }

        public final float component1() {
            return this.horizontalEllipseRadius;
        }

        public final float component2() {
            return this.verticalEllipseRadius;
        }

        public final float component3() {
            return this.theta;
        }

        public final boolean component4() {
            return this.isMoreThanHalf;
        }

        public final boolean component5() {
            return this.isPositiveArc;
        }

        public final float component6() {
            return this.arcStartDx;
        }

        public final float component7() {
            return this.arcStartDy;
        }

        public final RelativeArcTo copy(float f, float f8, float f10, boolean z10, boolean z11, float f11, float f12) {
            return new RelativeArcTo(f, f8, f10, z10, z11, f11, f12);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RelativeArcTo)) {
                return false;
            }
            RelativeArcTo relativeArcTo = (RelativeArcTo) obj;
            return Float.compare(this.horizontalEllipseRadius, relativeArcTo.horizontalEllipseRadius) == 0 && Float.compare(this.verticalEllipseRadius, relativeArcTo.verticalEllipseRadius) == 0 && Float.compare(this.theta, relativeArcTo.theta) == 0 && this.isMoreThanHalf == relativeArcTo.isMoreThanHalf && this.isPositiveArc == relativeArcTo.isPositiveArc && Float.compare(this.arcStartDx, relativeArcTo.arcStartDx) == 0 && Float.compare(this.arcStartDy, relativeArcTo.arcStartDy) == 0;
        }

        public final float getArcStartDx() {
            return this.arcStartDx;
        }

        public final float getArcStartDy() {
            return this.arcStartDy;
        }

        public final float getHorizontalEllipseRadius() {
            return this.horizontalEllipseRadius;
        }

        public final float getTheta() {
            return this.theta;
        }

        public final float getVerticalEllipseRadius() {
            return this.verticalEllipseRadius;
        }

        public int hashCode() {
            return Float.hashCode(this.arcStartDy) + a5.a.b(this.arcStartDx, a5.a.d(a5.a.d(a5.a.b(this.theta, a5.a.b(this.verticalEllipseRadius, Float.hashCode(this.horizontalEllipseRadius) * 31, 31), 31), 31, this.isMoreThanHalf), 31, this.isPositiveArc), 31);
        }

        public final boolean isMoreThanHalf() {
            return this.isMoreThanHalf;
        }

        public final boolean isPositiveArc() {
            return this.isPositiveArc;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("RelativeArcTo(horizontalEllipseRadius=");
            sb.append(this.horizontalEllipseRadius);
            sb.append(", verticalEllipseRadius=");
            sb.append(this.verticalEllipseRadius);
            sb.append(", theta=");
            sb.append(this.theta);
            sb.append(", isMoreThanHalf=");
            sb.append(this.isMoreThanHalf);
            sb.append(", isPositiveArc=");
            sb.append(this.isPositiveArc);
            sb.append(", arcStartDx=");
            sb.append(this.arcStartDx);
            sb.append(", arcStartDy=");
            return a5.a.l(sb, this.arcStartDy, ')');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @Immutable
    public static final class RelativeCurveTo extends PathNode {
        private final float dx1;
        private final float dx2;
        private final float dx3;
        private final float dy1;
        private final float dy2;
        private final float dy3;

        public RelativeCurveTo(float f, float f8, float f10, float f11, float f12, float f13) {
            super(true, false, 2, null);
            this.dx1 = f;
            this.dy1 = f8;
            this.dx2 = f10;
            this.dy2 = f11;
            this.dx3 = f12;
            this.dy3 = f13;
        }

        public static /* synthetic */ RelativeCurveTo copy$default(RelativeCurveTo relativeCurveTo, float f, float f8, float f10, float f11, float f12, float f13, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f = relativeCurveTo.dx1;
            }
            if ((i10 & 2) != 0) {
                f8 = relativeCurveTo.dy1;
            }
            if ((i10 & 4) != 0) {
                f10 = relativeCurveTo.dx2;
            }
            if ((i10 & 8) != 0) {
                f11 = relativeCurveTo.dy2;
            }
            if ((i10 & 16) != 0) {
                f12 = relativeCurveTo.dx3;
            }
            if ((i10 & 32) != 0) {
                f13 = relativeCurveTo.dy3;
            }
            float f14 = f12;
            float f15 = f13;
            return relativeCurveTo.copy(f, f8, f10, f11, f14, f15);
        }

        public final float component1() {
            return this.dx1;
        }

        public final float component2() {
            return this.dy1;
        }

        public final float component3() {
            return this.dx2;
        }

        public final float component4() {
            return this.dy2;
        }

        public final float component5() {
            return this.dx3;
        }

        public final float component6() {
            return this.dy3;
        }

        public final RelativeCurveTo copy(float f, float f8, float f10, float f11, float f12, float f13) {
            return new RelativeCurveTo(f, f8, f10, f11, f12, f13);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RelativeCurveTo)) {
                return false;
            }
            RelativeCurveTo relativeCurveTo = (RelativeCurveTo) obj;
            return Float.compare(this.dx1, relativeCurveTo.dx1) == 0 && Float.compare(this.dy1, relativeCurveTo.dy1) == 0 && Float.compare(this.dx2, relativeCurveTo.dx2) == 0 && Float.compare(this.dy2, relativeCurveTo.dy2) == 0 && Float.compare(this.dx3, relativeCurveTo.dx3) == 0 && Float.compare(this.dy3, relativeCurveTo.dy3) == 0;
        }

        public final float getDx1() {
            return this.dx1;
        }

        public final float getDx2() {
            return this.dx2;
        }

        public final float getDx3() {
            return this.dx3;
        }

        public final float getDy1() {
            return this.dy1;
        }

        public final float getDy2() {
            return this.dy2;
        }

        public final float getDy3() {
            return this.dy3;
        }

        public int hashCode() {
            return Float.hashCode(this.dy3) + a5.a.b(this.dx3, a5.a.b(this.dy2, a5.a.b(this.dx2, a5.a.b(this.dy1, Float.hashCode(this.dx1) * 31, 31), 31), 31), 31);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("RelativeCurveTo(dx1=");
            sb.append(this.dx1);
            sb.append(", dy1=");
            sb.append(this.dy1);
            sb.append(", dx2=");
            sb.append(this.dx2);
            sb.append(", dy2=");
            sb.append(this.dy2);
            sb.append(", dx3=");
            sb.append(this.dx3);
            sb.append(", dy3=");
            return a5.a.l(sb, this.dy3, ')');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @Immutable
    public static final class RelativeHorizontalTo extends PathNode {
        private final float dx;

        /* JADX WARN: Illegal instructions before constructor call */
        public RelativeHorizontalTo(float f) {
            boolean z10 = false;
            super(z10, z10, 3, null);
            this.dx = f;
        }

        public static /* synthetic */ RelativeHorizontalTo copy$default(RelativeHorizontalTo relativeHorizontalTo, float f, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f = relativeHorizontalTo.dx;
            }
            return relativeHorizontalTo.copy(f);
        }

        public final float component1() {
            return this.dx;
        }

        public final RelativeHorizontalTo copy(float f) {
            return new RelativeHorizontalTo(f);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof RelativeHorizontalTo) && Float.compare(this.dx, ((RelativeHorizontalTo) obj).dx) == 0;
        }

        public final float getDx() {
            return this.dx;
        }

        public int hashCode() {
            return Float.hashCode(this.dx);
        }

        public String toString() {
            return a5.a.l(new StringBuilder("RelativeHorizontalTo(dx="), this.dx, ')');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @Immutable
    public static final class RelativeLineTo extends PathNode {
        private final float dx;
        private final float dy;

        /* JADX WARN: Illegal instructions before constructor call */
        public RelativeLineTo(float f, float f8) {
            boolean z10 = false;
            super(z10, z10, 3, null);
            this.dx = f;
            this.dy = f8;
        }

        public static /* synthetic */ RelativeLineTo copy$default(RelativeLineTo relativeLineTo, float f, float f8, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f = relativeLineTo.dx;
            }
            if ((i10 & 2) != 0) {
                f8 = relativeLineTo.dy;
            }
            return relativeLineTo.copy(f, f8);
        }

        public final float component1() {
            return this.dx;
        }

        public final float component2() {
            return this.dy;
        }

        public final RelativeLineTo copy(float f, float f8) {
            return new RelativeLineTo(f, f8);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RelativeLineTo)) {
                return false;
            }
            RelativeLineTo relativeLineTo = (RelativeLineTo) obj;
            return Float.compare(this.dx, relativeLineTo.dx) == 0 && Float.compare(this.dy, relativeLineTo.dy) == 0;
        }

        public final float getDx() {
            return this.dx;
        }

        public final float getDy() {
            return this.dy;
        }

        public int hashCode() {
            return Float.hashCode(this.dy) + (Float.hashCode(this.dx) * 31);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("RelativeLineTo(dx=");
            sb.append(this.dx);
            sb.append(", dy=");
            return a5.a.l(sb, this.dy, ')');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @Immutable
    public static final class RelativeMoveTo extends PathNode {
        private final float dx;
        private final float dy;

        /* JADX WARN: Illegal instructions before constructor call */
        public RelativeMoveTo(float f, float f8) {
            boolean z10 = false;
            super(z10, z10, 3, null);
            this.dx = f;
            this.dy = f8;
        }

        public static /* synthetic */ RelativeMoveTo copy$default(RelativeMoveTo relativeMoveTo, float f, float f8, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f = relativeMoveTo.dx;
            }
            if ((i10 & 2) != 0) {
                f8 = relativeMoveTo.dy;
            }
            return relativeMoveTo.copy(f, f8);
        }

        public final float component1() {
            return this.dx;
        }

        public final float component2() {
            return this.dy;
        }

        public final RelativeMoveTo copy(float f, float f8) {
            return new RelativeMoveTo(f, f8);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RelativeMoveTo)) {
                return false;
            }
            RelativeMoveTo relativeMoveTo = (RelativeMoveTo) obj;
            return Float.compare(this.dx, relativeMoveTo.dx) == 0 && Float.compare(this.dy, relativeMoveTo.dy) == 0;
        }

        public final float getDx() {
            return this.dx;
        }

        public final float getDy() {
            return this.dy;
        }

        public int hashCode() {
            return Float.hashCode(this.dy) + (Float.hashCode(this.dx) * 31);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("RelativeMoveTo(dx=");
            sb.append(this.dx);
            sb.append(", dy=");
            return a5.a.l(sb, this.dy, ')');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @Immutable
    public static final class RelativeQuadTo extends PathNode {
        private final float dx1;
        private final float dx2;
        private final float dy1;
        private final float dy2;

        public RelativeQuadTo(float f, float f8, float f10, float f11) {
            super(false, true, 1 == true ? 1 : 0, null);
            this.dx1 = f;
            this.dy1 = f8;
            this.dx2 = f10;
            this.dy2 = f11;
        }

        public static /* synthetic */ RelativeQuadTo copy$default(RelativeQuadTo relativeQuadTo, float f, float f8, float f10, float f11, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f = relativeQuadTo.dx1;
            }
            if ((i10 & 2) != 0) {
                f8 = relativeQuadTo.dy1;
            }
            if ((i10 & 4) != 0) {
                f10 = relativeQuadTo.dx2;
            }
            if ((i10 & 8) != 0) {
                f11 = relativeQuadTo.dy2;
            }
            return relativeQuadTo.copy(f, f8, f10, f11);
        }

        public final float component1() {
            return this.dx1;
        }

        public final float component2() {
            return this.dy1;
        }

        public final float component3() {
            return this.dx2;
        }

        public final float component4() {
            return this.dy2;
        }

        public final RelativeQuadTo copy(float f, float f8, float f10, float f11) {
            return new RelativeQuadTo(f, f8, f10, f11);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RelativeQuadTo)) {
                return false;
            }
            RelativeQuadTo relativeQuadTo = (RelativeQuadTo) obj;
            return Float.compare(this.dx1, relativeQuadTo.dx1) == 0 && Float.compare(this.dy1, relativeQuadTo.dy1) == 0 && Float.compare(this.dx2, relativeQuadTo.dx2) == 0 && Float.compare(this.dy2, relativeQuadTo.dy2) == 0;
        }

        public final float getDx1() {
            return this.dx1;
        }

        public final float getDx2() {
            return this.dx2;
        }

        public final float getDy1() {
            return this.dy1;
        }

        public final float getDy2() {
            return this.dy2;
        }

        public int hashCode() {
            return Float.hashCode(this.dy2) + a5.a.b(this.dx2, a5.a.b(this.dy1, Float.hashCode(this.dx1) * 31, 31), 31);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("RelativeQuadTo(dx1=");
            sb.append(this.dx1);
            sb.append(", dy1=");
            sb.append(this.dy1);
            sb.append(", dx2=");
            sb.append(this.dx2);
            sb.append(", dy2=");
            return a5.a.l(sb, this.dy2, ')');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @Immutable
    public static final class RelativeReflectiveCurveTo extends PathNode {
        private final float dx1;
        private final float dx2;
        private final float dy1;
        private final float dy2;

        public RelativeReflectiveCurveTo(float f, float f8, float f10, float f11) {
            super(true, false, 2, null);
            this.dx1 = f;
            this.dy1 = f8;
            this.dx2 = f10;
            this.dy2 = f11;
        }

        public static /* synthetic */ RelativeReflectiveCurveTo copy$default(RelativeReflectiveCurveTo relativeReflectiveCurveTo, float f, float f8, float f10, float f11, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f = relativeReflectiveCurveTo.dx1;
            }
            if ((i10 & 2) != 0) {
                f8 = relativeReflectiveCurveTo.dy1;
            }
            if ((i10 & 4) != 0) {
                f10 = relativeReflectiveCurveTo.dx2;
            }
            if ((i10 & 8) != 0) {
                f11 = relativeReflectiveCurveTo.dy2;
            }
            return relativeReflectiveCurveTo.copy(f, f8, f10, f11);
        }

        public final float component1() {
            return this.dx1;
        }

        public final float component2() {
            return this.dy1;
        }

        public final float component3() {
            return this.dx2;
        }

        public final float component4() {
            return this.dy2;
        }

        public final RelativeReflectiveCurveTo copy(float f, float f8, float f10, float f11) {
            return new RelativeReflectiveCurveTo(f, f8, f10, f11);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RelativeReflectiveCurveTo)) {
                return false;
            }
            RelativeReflectiveCurveTo relativeReflectiveCurveTo = (RelativeReflectiveCurveTo) obj;
            return Float.compare(this.dx1, relativeReflectiveCurveTo.dx1) == 0 && Float.compare(this.dy1, relativeReflectiveCurveTo.dy1) == 0 && Float.compare(this.dx2, relativeReflectiveCurveTo.dx2) == 0 && Float.compare(this.dy2, relativeReflectiveCurveTo.dy2) == 0;
        }

        public final float getDx1() {
            return this.dx1;
        }

        public final float getDx2() {
            return this.dx2;
        }

        public final float getDy1() {
            return this.dy1;
        }

        public final float getDy2() {
            return this.dy2;
        }

        public int hashCode() {
            return Float.hashCode(this.dy2) + a5.a.b(this.dx2, a5.a.b(this.dy1, Float.hashCode(this.dx1) * 31, 31), 31);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("RelativeReflectiveCurveTo(dx1=");
            sb.append(this.dx1);
            sb.append(", dy1=");
            sb.append(this.dy1);
            sb.append(", dx2=");
            sb.append(this.dx2);
            sb.append(", dy2=");
            return a5.a.l(sb, this.dy2, ')');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @Immutable
    public static final class RelativeReflectiveQuadTo extends PathNode {
        private final float dx;
        private final float dy;

        public RelativeReflectiveQuadTo(float f, float f8) {
            super(false, true, 1 == true ? 1 : 0, null);
            this.dx = f;
            this.dy = f8;
        }

        public static /* synthetic */ RelativeReflectiveQuadTo copy$default(RelativeReflectiveQuadTo relativeReflectiveQuadTo, float f, float f8, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f = relativeReflectiveQuadTo.dx;
            }
            if ((i10 & 2) != 0) {
                f8 = relativeReflectiveQuadTo.dy;
            }
            return relativeReflectiveQuadTo.copy(f, f8);
        }

        public final float component1() {
            return this.dx;
        }

        public final float component2() {
            return this.dy;
        }

        public final RelativeReflectiveQuadTo copy(float f, float f8) {
            return new RelativeReflectiveQuadTo(f, f8);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RelativeReflectiveQuadTo)) {
                return false;
            }
            RelativeReflectiveQuadTo relativeReflectiveQuadTo = (RelativeReflectiveQuadTo) obj;
            return Float.compare(this.dx, relativeReflectiveQuadTo.dx) == 0 && Float.compare(this.dy, relativeReflectiveQuadTo.dy) == 0;
        }

        public final float getDx() {
            return this.dx;
        }

        public final float getDy() {
            return this.dy;
        }

        public int hashCode() {
            return Float.hashCode(this.dy) + (Float.hashCode(this.dx) * 31);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("RelativeReflectiveQuadTo(dx=");
            sb.append(this.dx);
            sb.append(", dy=");
            return a5.a.l(sb, this.dy, ')');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @Immutable
    public static final class RelativeVerticalTo extends PathNode {
        private final float dy;

        /* JADX WARN: Illegal instructions before constructor call */
        public RelativeVerticalTo(float f) {
            boolean z10 = false;
            super(z10, z10, 3, null);
            this.dy = f;
        }

        public static /* synthetic */ RelativeVerticalTo copy$default(RelativeVerticalTo relativeVerticalTo, float f, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f = relativeVerticalTo.dy;
            }
            return relativeVerticalTo.copy(f);
        }

        public final float component1() {
            return this.dy;
        }

        public final RelativeVerticalTo copy(float f) {
            return new RelativeVerticalTo(f);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof RelativeVerticalTo) && Float.compare(this.dy, ((RelativeVerticalTo) obj).dy) == 0;
        }

        public final float getDy() {
            return this.dy;
        }

        public int hashCode() {
            return Float.hashCode(this.dy);
        }

        public String toString() {
            return a5.a.l(new StringBuilder("RelativeVerticalTo(dy="), this.dy, ')');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @Immutable
    public static final class VerticalTo extends PathNode {

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final float f421y;

        /* JADX WARN: Illegal instructions before constructor call */
        public VerticalTo(float f) {
            boolean z10 = false;
            super(z10, z10, 3, null);
            this.f421y = f;
        }

        public static /* synthetic */ VerticalTo copy$default(VerticalTo verticalTo, float f, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f = verticalTo.f421y;
            }
            return verticalTo.copy(f);
        }

        public final float component1() {
            return this.f421y;
        }

        public final VerticalTo copy(float f) {
            return new VerticalTo(f);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof VerticalTo) && Float.compare(this.f421y, ((VerticalTo) obj).f421y) == 0;
        }

        public final float getY() {
            return this.f421y;
        }

        public int hashCode() {
            return Float.hashCode(this.f421y);
        }

        public String toString() {
            return a5.a.l(new StringBuilder("VerticalTo(y="), this.f421y, ')');
        }
    }

    public /* synthetic */ PathNode(boolean z10, boolean z11, k kVar) {
        this(z10, z11);
    }

    public final boolean isCurve() {
        return this.isCurve;
    }

    public final boolean isQuad() {
        return this.isQuad;
    }

    private PathNode(boolean z10, boolean z11) {
        this.isCurve = z10;
        this.isQuad = z11;
    }

    public /* synthetic */ PathNode(boolean z10, boolean z11, int i10, k kVar) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11, null);
    }
}
