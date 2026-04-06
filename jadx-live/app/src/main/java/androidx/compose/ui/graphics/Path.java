package androidx.compose.ui.graphics;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RoundRect;
import androidx.compose.ui.graphics.PathIterator;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public interface Path {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        /* JADX INFO: renamed from: combine-xh6zSI8, reason: not valid java name */
        public final Path m4414combinexh6zSI8(int i10, Path path, Path path2) {
            Path Path = AndroidPath_androidKt.Path();
            if (Path.mo4022opN5in7k0(path, path2, i10)) {
                return Path;
            }
            throw new IllegalArgumentException("Path.combine() failed.  This may be due an invalid path; in particular, check for NaN values.");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class DefaultImpls {
        @Deprecated
        public static Path and(Path path, Path path2) {
            return Path.super.and(path2);
        }

        @Deprecated
        public static void arcToRad(Path path, Rect rect, float f, float f8, boolean z10) {
            Path.super.arcToRad(rect, f, f8, z10);
        }

        @Deprecated
        public static PathIterator iterator(Path path) {
            return Path.super.iterator();
        }

        @Deprecated
        public static Path minus(Path path, Path path2) {
            return Path.super.minus(path2);
        }

        @Deprecated
        public static Path or(Path path, Path path2) {
            return Path.super.or(path2);
        }

        @Deprecated
        public static Path plus(Path path, Path path2) {
            return Path.super.plus(path2);
        }

        @Deprecated
        public static void quadraticTo(Path path, float f, float f8, float f10, float f11) {
            Path.super.quadraticTo(f, f8, f10, f11);
        }

        @Deprecated
        public static void relativeQuadraticTo(Path path, float f, float f8, float f10, float f11) {
            Path.super.relativeQuadraticTo(f, f8, f10, f11);
        }

        @Deprecated
        public static void rewind(Path path) {
            Path.super.rewind();
        }

        @Deprecated
        /* JADX INFO: renamed from: transform-58bKbWc, reason: not valid java name */
        public static void m4416transform58bKbWc(Path path, float[] fArr) {
            Path.super.mo4024transform58bKbWc(fArr);
        }

        @Deprecated
        public static Path xor(Path path, Path path2) {
            return Path.super.xor(path2);
        }

        @Deprecated
        public static PathIterator iterator(Path path, PathIterator.ConicEvaluation conicEvaluation, float f) {
            return Path.super.iterator(conicEvaluation, f);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Direction {
        private static final /* synthetic */ l9.a $ENTRIES;
        private static final /* synthetic */ Direction[] $VALUES;
        public static final Direction CounterClockwise = new Direction("CounterClockwise", 0);
        public static final Direction Clockwise = new Direction("Clockwise", 1);

        private static final /* synthetic */ Direction[] $values() {
            return new Direction[]{CounterClockwise, Clockwise};
        }

        static {
            Direction[] directionArr$values = $values();
            $VALUES = directionArr$values;
            $ENTRIES = com.bumptech.glide.d.E(directionArr$values);
        }

        private Direction(String str, int i10) {
        }

        public static l9.a getEntries() {
            return $ENTRIES;
        }

        public static Direction valueOf(String str) {
            return (Direction) Enum.valueOf(Direction.class, str);
        }

        public static Direction[] values() {
            return (Direction[]) $VALUES.clone();
        }
    }

    static /* synthetic */ void addOval$default(Path path, Rect rect, Direction direction, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addOval");
        }
        if ((i10 & 2) != 0) {
            direction = Direction.CounterClockwise;
        }
        path.addOval(rect, direction);
    }

    /* JADX INFO: renamed from: addPath-Uv8p0NA$default, reason: not valid java name */
    static /* synthetic */ void m4413addPathUv8p0NA$default(Path path, Path path2, long j10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addPath-Uv8p0NA");
        }
        if ((i10 & 2) != 0) {
            j10 = Offset.Companion.m3904getZeroF1C5BW0();
        }
        path.mo4020addPathUv8p0NA(path2, j10);
    }

    static /* synthetic */ void addRect$default(Path path, Rect rect, Direction direction, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addRect");
        }
        if ((i10 & 2) != 0) {
            direction = Direction.CounterClockwise;
        }
        path.addRect(rect, direction);
    }

    static /* synthetic */ void addRoundRect$default(Path path, RoundRect roundRect, Direction direction, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addRoundRect");
        }
        if ((i10 & 2) != 0) {
            direction = Direction.CounterClockwise;
        }
        path.addRoundRect(roundRect, direction);
    }

    static /* synthetic */ PathIterator iterator$default(Path path, PathIterator.ConicEvaluation conicEvaluation, float f, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: iterator");
        }
        if ((i10 & 2) != 0) {
            f = 0.25f;
        }
        return path.iterator(conicEvaluation, f);
    }

    void addArc(Rect rect, float f, float f8);

    void addArcRad(Rect rect, float f, float f8);

    @d9.e
    /* synthetic */ void addOval(Rect rect);

    void addOval(Rect rect, Direction direction);

    /* JADX INFO: renamed from: addPath-Uv8p0NA */
    void mo4020addPathUv8p0NA(Path path, long j10);

    @d9.e
    /* synthetic */ void addRect(Rect rect);

    void addRect(Rect rect, Direction direction);

    @d9.e
    /* synthetic */ void addRoundRect(RoundRect roundRect);

    void addRoundRect(RoundRect roundRect, Direction direction);

    default Path and(Path path) {
        Path Path = AndroidPath_androidKt.Path();
        Path.mo4022opN5in7k0(this, path, PathOperation.Companion.m4436getIntersectb3I0S0c());
        return Path;
    }

    void arcTo(Rect rect, float f, float f8, boolean z10);

    default void arcToRad(Rect rect, float f, float f8, boolean z10) {
        arcTo(rect, DegreesKt.degrees(f), DegreesKt.degrees(f8), z10);
    }

    void close();

    void cubicTo(float f, float f8, float f10, float f11, float f12, float f13);

    Rect getBounds();

    /* JADX INFO: renamed from: getFillType-Rg-k1Os */
    int mo4021getFillTypeRgk1Os();

    boolean isConvex();

    boolean isEmpty();

    default PathIterator iterator() {
        return AndroidPathIterator_androidKt.PathIterator$default(this, null, 0.0f, 6, null);
    }

    void lineTo(float f, float f8);

    default Path minus(Path path) {
        Path Path = AndroidPath_androidKt.Path();
        Path.mo4022opN5in7k0(this, path, PathOperation.Companion.m4435getDifferenceb3I0S0c());
        return Path;
    }

    void moveTo(float f, float f8);

    /* JADX INFO: renamed from: op-N5in7k0 */
    boolean mo4022opN5in7k0(Path path, Path path2, int i10);

    default Path or(Path path) {
        return plus(path);
    }

    default Path plus(Path path) {
        Path Path = AndroidPath_androidKt.Path();
        Path.mo4022opN5in7k0(this, path, PathOperation.Companion.m4438getUnionb3I0S0c());
        return Path;
    }

    @d9.e
    void quadraticBezierTo(float f, float f8, float f10, float f11);

    default void quadraticTo(float f, float f8, float f10, float f11) {
        quadraticBezierTo(f, f8, f10, f11);
    }

    void relativeCubicTo(float f, float f8, float f10, float f11, float f12, float f13);

    void relativeLineTo(float f, float f8);

    void relativeMoveTo(float f, float f8);

    @d9.e
    void relativeQuadraticBezierTo(float f, float f8, float f10, float f11);

    default void relativeQuadraticTo(float f, float f8, float f10, float f11) {
        relativeQuadraticBezierTo(f, f8, f10, f11);
    }

    void reset();

    default void rewind() {
        reset();
    }

    /* JADX INFO: renamed from: setFillType-oQ8Xj4U */
    void mo4023setFillTypeoQ8Xj4U(int i10);

    /* JADX INFO: renamed from: transform-58bKbWc */
    default void mo4024transform58bKbWc(float[] fArr) {
    }

    /* JADX INFO: renamed from: translate-k-4lQ0M */
    void mo4025translatek4lQ0M(long j10);

    default Path xor(Path path) {
        Path Path = AndroidPath_androidKt.Path();
        Path.mo4022opN5in7k0(this, path, PathOperation.Companion.m4439getXorb3I0S0c());
        return Path;
    }

    default PathIterator iterator(PathIterator.ConicEvaluation conicEvaluation, float f) {
        return AndroidPathIterator_androidKt.PathIterator(this, conicEvaluation, f);
    }
}
