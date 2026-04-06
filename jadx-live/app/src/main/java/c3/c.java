package c3;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.math.MathUtils;
import androidx.customview.widget.ViewDragHelper;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends ViewDragHelper.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SideSheetBehavior f963a;

    public c(SideSheetBehavior sideSheetBehavior) {
        this.f963a = sideSheetBehavior;
    }

    @Override // androidx.customview.widget.ViewDragHelper.Callback
    public final int clampViewPositionHorizontal(View view, int i10, int i11) {
        SideSheetBehavior sideSheetBehavior = this.f963a;
        return MathUtils.clamp(i10, sideSheetBehavior.f1324j.N(), sideSheetBehavior.f1324j.M());
    }

    @Override // androidx.customview.widget.ViewDragHelper.Callback
    public final int clampViewPositionVertical(View view, int i10, int i11) {
        return view.getTop();
    }

    @Override // androidx.customview.widget.ViewDragHelper.Callback
    public final int getViewHorizontalDragRange(View view) {
        SideSheetBehavior sideSheetBehavior = this.f963a;
        return sideSheetBehavior.f1329u + sideSheetBehavior.f1332x;
    }

    @Override // androidx.customview.widget.ViewDragHelper.Callback
    public final void onViewDragStateChanged(int i10) {
        if (i10 == 1) {
            SideSheetBehavior sideSheetBehavior = this.f963a;
            if (sideSheetBehavior.p) {
                sideSheetBehavior.f(1);
            }
        }
    }

    @Override // androidx.customview.widget.ViewDragHelper.Callback
    public final void onViewPositionChanged(View view, int i10, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        SideSheetBehavior sideSheetBehavior = this.f963a;
        WeakReference weakReference = sideSheetBehavior.f1334z;
        View view2 = weakReference != null ? (View) weakReference.get() : null;
        if (view2 != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams()) != null) {
            sideSheetBehavior.f1324j.v0(marginLayoutParams, view.getLeft(), view.getRight());
            view2.setLayoutParams(marginLayoutParams);
        }
        LinkedHashSet linkedHashSet = sideSheetBehavior.E;
        if (linkedHashSet.isEmpty()) {
            return;
        }
        sideSheetBehavior.f1324j.i(i10);
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            ((e) it.next()).a();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0053  */
    @Override // androidx.customview.widget.ViewDragHelper.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewReleased(android.view.View r3, float r4, float r5) {
        /*
            r2 = this;
            com.google.android.material.sidesheet.SideSheetBehavior r0 = r2.f963a
            com.bumptech.glide.d r1 = r0.f1324j
            boolean r1 = r1.W(r4)
            if (r1 == 0) goto Lb
            goto L53
        Lb:
            com.bumptech.glide.d r1 = r0.f1324j
            boolean r1 = r1.n0(r3, r4)
            if (r1 == 0) goto L24
            com.bumptech.glide.d r1 = r0.f1324j
            boolean r4 = r1.Z(r4, r5)
            if (r4 != 0) goto L55
            com.bumptech.glide.d r4 = r0.f1324j
            boolean r4 = r4.Y(r3)
            if (r4 == 0) goto L53
            goto L55
        L24:
            r1 = 0
            int r1 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r1 == 0) goto L36
            float r4 = java.lang.Math.abs(r4)
            float r5 = java.lang.Math.abs(r5)
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto L36
            goto L55
        L36:
            int r4 = r3.getLeft()
            com.bumptech.glide.d r5 = r0.f1324j
            int r5 = r5.K()
            int r5 = r4 - r5
            int r5 = java.lang.Math.abs(r5)
            com.bumptech.glide.d r1 = r0.f1324j
            int r1 = r1.L()
            int r4 = r4 - r1
            int r4 = java.lang.Math.abs(r4)
            if (r5 >= r4) goto L55
        L53:
            r4 = 3
            goto L56
        L55:
            r4 = 5
        L56:
            r5 = 1
            r0.h(r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: c3.c.onViewReleased(android.view.View, float, float):void");
    }

    @Override // androidx.customview.widget.ViewDragHelper.Callback
    public final boolean tryCaptureView(View view, int i10) {
        WeakReference weakReference;
        SideSheetBehavior sideSheetBehavior = this.f963a;
        return (sideSheetBehavior.f1325q == 1 || (weakReference = sideSheetBehavior.f1333y) == null || weakReference.get() != view) ? false : true;
    }
}
