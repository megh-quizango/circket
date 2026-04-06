package e2;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ View f1883j;
    public final /* synthetic */ int k;
    public final /* synthetic */ BottomSheetBehavior l;

    public a(BottomSheetBehavior bottomSheetBehavior, View view, int i10) {
        this.l = bottomSheetBehavior;
        this.f1883j = view;
        this.k = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = BottomSheetBehavior.f1142q0;
        this.l.t(this.f1883j, this.k, false);
    }
}
