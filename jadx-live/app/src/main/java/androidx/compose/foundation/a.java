package androidx.compose.foundation;

import androidx.compose.foundation.MarqueeSpacing;
import androidx.compose.ui.unit.Density;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements MarqueeSpacing {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f235a;
    public final /* synthetic */ float b;

    public /* synthetic */ a(float f, int i10) {
        this.f235a = i10;
        this.b = f;
    }

    @Override // androidx.compose.foundation.MarqueeSpacing
    public final int calculateSpacing(Density density, int i10, int i11) {
        switch (this.f235a) {
            case 0:
                return BasicMarqueeKt.MarqueeSpacing_0680j_4$lambda$1(this.b, density, i10, i11);
            default:
                return MarqueeSpacing.Companion.fractionOfContainer$lambda$0(this.b, density, i10, i11);
        }
    }
}
