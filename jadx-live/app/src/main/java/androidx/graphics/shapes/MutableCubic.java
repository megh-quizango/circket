package androidx.graphics.shapes;

import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class MutableCubic extends Cubic {
    public MutableCubic() {
        super(null, 1, null);
    }

    private final void transformOnePoint(PointTransformer pointTransformer, int i10) {
        int i11 = i10 + 1;
        long jMo7145transformXgqJiTY = pointTransformer.mo7145transformXgqJiTY(getPoints$graphics_shapes_release()[i10], getPoints$graphics_shapes_release()[i11]);
        getPoints$graphics_shapes_release()[i10] = Float.intBitsToFloat((int) (jMo7145transformXgqJiTY >> 32));
        getPoints$graphics_shapes_release()[i11] = Float.intBitsToFloat((int) (jMo7145transformXgqJiTY & 4294967295L));
    }

    public final void interpolate(Cubic c12, Cubic c22, float f) {
        s.g(c12, "c1");
        s.g(c22, "c2");
        for (int i10 = 0; i10 < 8; i10++) {
            getPoints$graphics_shapes_release()[i10] = Utils.interpolate(c12.getPoints$graphics_shapes_release()[i10], c22.getPoints$graphics_shapes_release()[i10], f);
        }
    }

    public final void transform(PointTransformer f) {
        s.g(f, "f");
        transformOnePoint(f, 0);
        transformOnePoint(f, 2);
        transformOnePoint(f, 4);
        transformOnePoint(f, 6);
    }
}
