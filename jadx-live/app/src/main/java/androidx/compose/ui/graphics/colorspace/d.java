package androidx.compose.ui.graphics.colorspace;

import androidx.compose.ui.graphics.colorspace.Rgb;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements DoubleFunction {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f397j;
    public final /* synthetic */ TransferParameters k;

    public /* synthetic */ d(TransferParameters transferParameters, int i10) {
        this.f397j = i10;
        this.k = transferParameters;
    }

    @Override // androidx.compose.ui.graphics.colorspace.DoubleFunction
    public final double invoke(double d) {
        switch (this.f397j) {
            case 0:
                return Rgb.Companion.generateEotf$lambda$4(this.k, d);
            case 1:
                return Rgb.Companion.generateEotf$lambda$5(this.k, d);
            case 2:
                return Rgb.Companion.generateEotf$lambda$6(this.k, d);
            case 3:
                return Rgb.Companion.generateEotf$lambda$7(this.k, d);
            case 4:
                return Rgb.Companion.generateOetf$lambda$0(this.k, d);
            case 5:
                return Rgb.Companion.generateOetf$lambda$1(this.k, d);
            case 6:
                return Rgb.Companion.generateOetf$lambda$2(this.k, d);
            default:
                return Rgb.Companion.generateOetf$lambda$3(this.k, d);
        }
    }
}
