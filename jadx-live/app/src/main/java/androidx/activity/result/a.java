package androidx.activity.result;

import androidx.compose.ui.graphics.colorspace.DoubleFunction;
import androidx.compose.ui.graphics.colorspace.Rgb;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements ActivityResultCallback, DoubleFunction {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f198j;
    public final /* synthetic */ c k;

    public /* synthetic */ a(c cVar, int i10) {
        this.f198j = i10;
        this.k = cVar;
    }

    @Override // androidx.compose.ui.graphics.colorspace.DoubleFunction
    public double invoke(double d) {
        switch (this.f198j) {
            case 2:
                return Rgb._init_$lambda$2(this.k, d);
            case 3:
                return Rgb._init_$lambda$3(this.k, d);
            case 4:
                return Rgb._init_$lambda$4(this.k, d);
            default:
                return Rgb._init_$lambda$5(this.k, d);
        }
    }

    @Override // androidx.activity.result.ActivityResultCallback
    public void onActivityResult(Object obj) {
        switch (this.f198j) {
            case 0:
                this.k.invoke(obj);
                break;
            default:
                this.k.invoke(obj);
                break;
        }
    }
}
