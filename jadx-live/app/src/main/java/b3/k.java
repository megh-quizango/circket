package b3;

import androidx.dynamicanimation.animation.FloatPropertyCompat;
import com.google.android.material.button.MaterialButton;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class k extends FloatPropertyCompat {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f866a;

    public k(int i10) {
        super(a5.a.h(i10, "cornerSizeAtIndex"));
        this.f866a = i10;
    }

    @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
    public final float getValue(Object obj) {
        float[] fArr = ((i) obj).L;
        if (fArr != null) {
            return fArr[this.f866a];
        }
        return 0.0f;
    }

    @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
    public final void setValue(Object obj, float f) {
        i iVar = (i) obj;
        float[] fArr = iVar.L;
        if (fArr != null) {
            int i10 = this.f866a;
            if (fArr[i10] != f) {
                fArr[i10] = f;
                j jVar = iVar.N;
                if (jVar != null) {
                    float fI = iVar.i();
                    MaterialButton materialButton = (MaterialButton) ((androidx.activity.compose.b) jVar).k;
                    int i11 = (int) (fI * 0.11f);
                    if (materialButton.D != i11) {
                        materialButton.D = i11;
                        materialButton.j();
                        materialButton.invalidate();
                    }
                }
                iVar.invalidateSelf();
            }
        }
    }
}
