package androidx.compose.ui.layout;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.Offset;
import kotlin.jvm.internal.k;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 1)
public final class VerticalRuler extends Ruler {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        public final VerticalRuler derived(e eVar) {
            return new VerticalRuler(eVar, null);
        }

        public final VerticalRuler maxOf(VerticalRuler... verticalRulerArr) {
            return derived(new VerticalRuler$Companion$maxOf$1(verticalRulerArr));
        }

        public final VerticalRuler minOf(VerticalRuler... verticalRulerArr) {
            return derived(new VerticalRuler$Companion$minOf$1(verticalRulerArr));
        }

        private Companion() {
        }
    }

    public /* synthetic */ VerticalRuler(e eVar, k kVar) {
        this(eVar);
    }

    @Override // androidx.compose.ui.layout.Ruler
    public float calculateCoordinate$ui_release(float f, LayoutCoordinates layoutCoordinates, LayoutCoordinates layoutCoordinates2) {
        return Float.intBitsToFloat((int) (layoutCoordinates2.mo5552localPositionOfR5De75A(layoutCoordinates, Offset.m3880constructorimpl((((long) Float.floatToRawIntBits(((int) (layoutCoordinates.mo5551getSizeYbymL2g() & 4294967295L)) / 2.0f)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32))) >> 32));
    }

    private VerticalRuler(e eVar) {
        super(eVar, null);
    }

    public VerticalRuler() {
        this(null);
    }
}
