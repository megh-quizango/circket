package androidx.compose.ui.layout;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.Offset;
import kotlin.jvm.internal.k;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 1)
public final class HorizontalRuler extends Ruler {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        public final HorizontalRuler derived(e eVar) {
            return new HorizontalRuler(eVar, null);
        }

        public final HorizontalRuler maxOf(HorizontalRuler... horizontalRulerArr) {
            return new HorizontalRuler(new HorizontalRuler$Companion$maxOf$1(horizontalRulerArr), null);
        }

        public final HorizontalRuler minOf(HorizontalRuler... horizontalRulerArr) {
            return new HorizontalRuler(new HorizontalRuler$Companion$minOf$1(horizontalRulerArr), null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ HorizontalRuler(e eVar, k kVar) {
        this(eVar);
    }

    @Override // androidx.compose.ui.layout.Ruler
    public float calculateCoordinate$ui_release(float f, LayoutCoordinates layoutCoordinates, LayoutCoordinates layoutCoordinates2) {
        return Float.intBitsToFloat((int) (layoutCoordinates2.mo5552localPositionOfR5De75A(layoutCoordinates, Offset.m3880constructorimpl((((long) Float.floatToRawIntBits(((int) (layoutCoordinates.mo5551getSizeYbymL2g() >> 32)) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L))) & 4294967295L));
    }

    private HorizontalRuler(e eVar) {
        super(eVar, null);
    }

    public HorizontalRuler() {
        this(null);
    }
}
