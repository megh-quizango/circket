package androidx.graphics.shapes;

import androidx.collection.FloatFloatPair;
import e9.c0;
import f9.b;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public abstract class Feature {
    private final List<Cubic> cubics;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Corner extends Feature {
        private final boolean convex;
        private final long roundedCenter;
        private final long vertex;

        public /* synthetic */ Corner(List list, long j10, long j11, boolean z10, k kVar) {
            this(list, j10, j11, z10);
        }

        public final boolean getConvex() {
            return this.convex;
        }

        /* JADX INFO: renamed from: getRoundedCenter-1ufDz9w, reason: not valid java name */
        public final long m7125getRoundedCenter1ufDz9w() {
            return this.roundedCenter;
        }

        /* JADX INFO: renamed from: getVertex-1ufDz9w, reason: not valid java name */
        public final long m7126getVertex1ufDz9w() {
            return this.vertex;
        }

        public String toString() {
            return "Corner: vertex=" + ((Object) FloatFloatPair.m11toStringimpl(this.vertex)) + ", center=" + ((Object) FloatFloatPair.m11toStringimpl(this.roundedCenter)) + ", convex=" + this.convex;
        }

        @Override // androidx.graphics.shapes.Feature
        public Feature transformed$graphics_shapes_release(PointTransformer f) {
            s.g(f, "f");
            b bVarB = c0.b();
            int size = getCubics().size();
            for (int i10 = 0; i10 < size; i10++) {
                bVarB.add(getCubics().get(i10).transformed(f));
            }
            return new Corner(c0.a(bVarB), PointKt.m7143transformedso9K2fw(this.vertex, f), PointKt.m7143transformedso9K2fw(this.roundedCenter, f), this.convex, null);
        }

        public /* synthetic */ Corner(List list, long j10, long j11, boolean z10, int i10, k kVar) {
            this(list, j10, j11, (i10 & 8) != 0 ? true : z10, null);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private Corner(List<? extends Cubic> cubics, long j10, long j11, boolean z10) {
            super(cubics);
            s.g(cubics, "cubics");
            this.vertex = j10;
            this.roundedCenter = j11;
            this.convex = z10;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Edge extends Feature {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Edge(List<? extends Cubic> cubics) {
            super(cubics);
            s.g(cubics, "cubics");
        }

        public String toString() {
            return "Edge";
        }

        @Override // androidx.graphics.shapes.Feature
        public Edge transformed$graphics_shapes_release(PointTransformer f) {
            s.g(f, "f");
            b bVarB = c0.b();
            int size = getCubics().size();
            for (int i10 = 0; i10 < size; i10++) {
                bVarB.add(getCubics().get(i10).transformed(f));
            }
            return new Edge(c0.a(bVarB));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Feature(List<? extends Cubic> cubics) {
        s.g(cubics, "cubics");
        this.cubics = cubics;
    }

    public final List<Cubic> getCubics() {
        return this.cubics;
    }

    public abstract Feature transformed$graphics_shapes_release(PointTransformer pointTransformer);
}
