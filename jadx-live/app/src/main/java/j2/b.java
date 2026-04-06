package j2;

import android.graphics.Typeface;
import com.google.android.material.chip.Chip;
import s2.e0;
import s2.f0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends x2.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2373a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i10) {
        this.f2373a = i10;
        this.b = obj;
    }

    private final void c(int i10) {
    }

    @Override // x2.h
    public final void a(int i10) {
        switch (this.f2373a) {
            case 0:
                break;
            default:
                f0 f0Var = (f0) this.b;
                f0Var.e = true;
                e0 e0Var = (e0) f0Var.f.get();
                if (e0Var != null) {
                    e0Var.a();
                }
                break;
        }
    }

    @Override // x2.h
    public final void b(Typeface typeface, boolean z10) {
        switch (this.f2373a) {
            case 0:
                Chip chip = (Chip) this.b;
                e eVar = chip.f1203j;
                chip.setText(eVar.V0 ? eVar.X : chip.getText());
                chip.requestLayout();
                chip.invalidate();
                break;
            default:
                if (!z10) {
                    f0 f0Var = (f0) this.b;
                    f0Var.e = true;
                    e0 e0Var = (e0) f0Var.f.get();
                    if (e0Var != null) {
                        e0Var.a();
                    }
                    break;
                }
                break;
        }
    }
}
