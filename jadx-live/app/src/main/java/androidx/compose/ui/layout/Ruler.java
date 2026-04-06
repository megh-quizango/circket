package androidx.compose.ui.layout;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.jvm.internal.k;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 1)
public abstract class Ruler {
    public static final int $stable = 0;
    private final e calculate;

    public /* synthetic */ Ruler(e eVar, k kVar) {
        this(eVar);
    }

    public abstract float calculateCoordinate$ui_release(float f, LayoutCoordinates layoutCoordinates, LayoutCoordinates layoutCoordinates2);

    public final e getCalculate$ui_release() {
        return this.calculate;
    }

    private Ruler(e eVar) {
        this.calculate = eVar;
    }
}
