package c3;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.sidesheet.SideSheetBehavior;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends com.bumptech.glide.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f961a;
    public final SideSheetBehavior b;

    public /* synthetic */ a(SideSheetBehavior sideSheetBehavior, int i10) {
        this.f961a = i10;
        this.b = sideSheetBehavior;
    }

    @Override // com.bumptech.glide.d
    public final int J(ViewGroup.MarginLayoutParams marginLayoutParams) {
        switch (this.f961a) {
            case 0:
                return marginLayoutParams.leftMargin;
            default:
                return marginLayoutParams.rightMargin;
        }
    }

    @Override // com.bumptech.glide.d
    public final int K() {
        switch (this.f961a) {
            case 0:
                SideSheetBehavior sideSheetBehavior = this.b;
                return Math.max(0, sideSheetBehavior.f1331w + sideSheetBehavior.f1332x);
            default:
                SideSheetBehavior sideSheetBehavior2 = this.b;
                return Math.max(0, (sideSheetBehavior2.f1330v - sideSheetBehavior2.f1329u) - sideSheetBehavior2.f1332x);
        }
    }

    @Override // com.bumptech.glide.d
    public final int L() {
        switch (this.f961a) {
            case 0:
                SideSheetBehavior sideSheetBehavior = this.b;
                return (-sideSheetBehavior.f1329u) - sideSheetBehavior.f1332x;
            default:
                return this.b.f1330v;
        }
    }

    @Override // com.bumptech.glide.d
    public final int M() {
        switch (this.f961a) {
            case 0:
                return this.b.f1332x;
            default:
                return this.b.f1330v;
        }
    }

    @Override // com.bumptech.glide.d
    public final int N() {
        switch (this.f961a) {
            case 0:
                return -this.b.f1329u;
            default:
                return K();
        }
    }

    @Override // com.bumptech.glide.d
    public final int P(View view) {
        switch (this.f961a) {
            case 0:
                return view.getRight() + this.b.f1332x;
            default:
                return view.getLeft() - this.b.f1332x;
        }
    }

    @Override // com.bumptech.glide.d
    public final int Q(CoordinatorLayout coordinatorLayout) {
        switch (this.f961a) {
            case 0:
                return coordinatorLayout.getLeft();
            default:
                return coordinatorLayout.getRight();
        }
    }

    @Override // com.bumptech.glide.d
    public final int S() {
        switch (this.f961a) {
            case 0:
                return 1;
            default:
                return 0;
        }
    }

    @Override // com.bumptech.glide.d
    public final boolean W(float f) {
        switch (this.f961a) {
            case 0:
                if (f > 0.0f) {
                }
                break;
            default:
                if (f < 0.0f) {
                }
                break;
        }
        return false;
    }

    @Override // com.bumptech.glide.d
    public final boolean Y(View view) {
        switch (this.f961a) {
            case 0:
                if (view.getRight() < (K() - L()) / 2) {
                }
                break;
            default:
                if (view.getLeft() > (K() + this.b.f1330v) / 2) {
                }
                break;
        }
        return false;
    }

    @Override // com.bumptech.glide.d
    public final boolean Z(float f, float f8) {
        switch (this.f961a) {
            case 0:
                if (Math.abs(f) <= Math.abs(f8) || Math.abs(f) <= 500) {
                }
                break;
            default:
                if (Math.abs(f) <= Math.abs(f8) || Math.abs(f) <= 500) {
                }
                break;
        }
        return false;
    }

    @Override // com.bumptech.glide.d
    public final int h(ViewGroup.MarginLayoutParams marginLayoutParams) {
        switch (this.f961a) {
            case 0:
                return marginLayoutParams.leftMargin;
            default:
                return marginLayoutParams.rightMargin;
        }
    }

    @Override // com.bumptech.glide.d
    public final float i(int i10) {
        switch (this.f961a) {
            case 0:
                float fL = L();
                return (i10 - fL) / (K() - fL);
            default:
                float f = this.b.f1330v;
                return (f - i10) / (f - K());
        }
    }

    @Override // com.bumptech.glide.d
    public final boolean n0(View view, float f) {
        switch (this.f961a) {
            case 0:
                float left = view.getLeft();
                SideSheetBehavior sideSheetBehavior = this.b;
                float fAbs = Math.abs((f * sideSheetBehavior.f1328t) + left);
                sideSheetBehavior.getClass();
                if (fAbs > 0.5f) {
                }
                break;
            default:
                float right = view.getRight();
                SideSheetBehavior sideSheetBehavior2 = this.b;
                float fAbs2 = Math.abs((f * sideSheetBehavior2.f1328t) + right);
                sideSheetBehavior2.getClass();
                if (fAbs2 > 0.5f) {
                }
                break;
        }
        return false;
    }

    @Override // com.bumptech.glide.d
    public final void u0(ViewGroup.MarginLayoutParams marginLayoutParams, int i10) {
        switch (this.f961a) {
            case 0:
                marginLayoutParams.leftMargin = i10;
                break;
            default:
                marginLayoutParams.rightMargin = i10;
                break;
        }
    }

    @Override // com.bumptech.glide.d
    public final void v0(ViewGroup.MarginLayoutParams marginLayoutParams, int i10, int i11) {
        switch (this.f961a) {
            case 0:
                if (i10 <= this.b.f1330v) {
                    marginLayoutParams.leftMargin = i11;
                }
                break;
            default:
                int i12 = this.b.f1330v;
                if (i10 <= i12) {
                    marginLayoutParams.rightMargin = i12 - i10;
                }
                break;
        }
    }
}
