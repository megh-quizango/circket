package c3;

import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.bumptech.glide.n;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f964a;
    public int b;
    public boolean c;
    public final Runnable d;
    public final /* synthetic */ CoordinatorLayout.Behavior e;

    public d(SideSheetBehavior sideSheetBehavior) {
        this.f964a = 0;
        this.e = sideSheetBehavior;
        this.d = new androidx.compose.material.ripple.a(this, 11);
    }

    public final void a(int i10) {
        switch (this.f964a) {
            case 0:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.e;
                WeakReference weakReference = sideSheetBehavior.f1333y;
                if (weakReference != null && weakReference.get() != null) {
                    this.b = i10;
                    if (!this.c) {
                        ((View) sideSheetBehavior.f1333y.get()).postOnAnimation((androidx.compose.material.ripple.a) this.d);
                        this.c = true;
                    }
                    break;
                }
                break;
            default:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.e;
                WeakReference weakReference2 = bottomSheetBehavior.f1148f0;
                if (weakReference2 != null && weakReference2.get() != null) {
                    this.b = i10;
                    if (!this.c) {
                        ((View) bottomSheetBehavior.f1148f0.get()).postOnAnimation((n) this.d);
                        this.c = true;
                    }
                    break;
                }
                break;
        }
    }

    public d(BottomSheetBehavior bottomSheetBehavior) {
        this.f964a = 1;
        this.e = bottomSheetBehavior;
        this.d = new n(this, 2);
    }
}
