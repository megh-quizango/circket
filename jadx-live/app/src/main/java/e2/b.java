package e2;

import com.google.android.material.bottomsheet.BottomSheetBehavior;
import s2.m0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements m0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f1884j;
    public final /* synthetic */ BottomSheetBehavior k;

    public b(BottomSheetBehavior bottomSheetBehavior, boolean z10) {
        this.k = bottomSheetBehavior;
        this.f1884j = z10;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0084  */
    @Override // s2.m0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.core.view.WindowInsetsCompat b(android.view.View r12, androidx.core.view.WindowInsetsCompat r13, s2.n0 r14) {
        /*
            r11 = this;
            int r0 = androidx.core.view.WindowInsetsCompat.Type.systemBars()
            androidx.core.graphics.Insets r0 = r13.getInsets(r0)
            int r1 = androidx.core.view.WindowInsetsCompat.Type.mandatorySystemGestures()
            androidx.core.graphics.Insets r1 = r13.getInsets(r1)
            com.google.android.material.bottomsheet.BottomSheetBehavior r2 = r11.k
            boolean r3 = r2.f1167x
            int r4 = r0.top
            r2.F = r4
            int r4 = r12.getLayoutDirection()
            r5 = 0
            r6 = 1
            if (r4 != r6) goto L22
            r4 = r6
            goto L23
        L22:
            r4 = r5
        L23:
            int r7 = r12.getPaddingBottom()
            int r8 = r12.getPaddingLeft()
            int r9 = r12.getPaddingRight()
            if (r3 == 0) goto L3a
            int r7 = r13.getSystemWindowInsetBottom()
            r2.E = r7
            int r10 = r14.d
            int r7 = r7 + r10
        L3a:
            boolean r10 = r2.f1168y
            if (r10 == 0) goto L48
            if (r4 == 0) goto L43
            int r8 = r14.c
            goto L45
        L43:
            int r8 = r14.f3222a
        L45:
            int r10 = r0.left
            int r8 = r8 + r10
        L48:
            boolean r10 = r2.f1169z
            if (r10 == 0) goto L57
            if (r4 == 0) goto L51
            int r14 = r14.f3222a
            goto L53
        L51:
            int r14 = r14.c
        L53:
            int r4 = r0.right
            int r9 = r14 + r4
        L57:
            android.view.ViewGroup$LayoutParams r14 = r12.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r14 = (android.view.ViewGroup.MarginLayoutParams) r14
            boolean r4 = r2.B
            if (r4 == 0) goto L6a
            int r4 = r14.leftMargin
            int r10 = r0.left
            if (r4 == r10) goto L6a
            r14.leftMargin = r10
            r5 = r6
        L6a:
            boolean r4 = r2.C
            if (r4 == 0) goto L77
            int r4 = r14.rightMargin
            int r10 = r0.right
            if (r4 == r10) goto L77
            r14.rightMargin = r10
            r5 = r6
        L77:
            boolean r4 = r2.D
            if (r4 == 0) goto L84
            int r4 = r14.topMargin
            int r0 = r0.top
            if (r4 == r0) goto L84
            r14.topMargin = r0
            goto L85
        L84:
            r6 = r5
        L85:
            if (r6 == 0) goto L8a
            r12.setLayoutParams(r14)
        L8a:
            int r14 = r12.getPaddingTop()
            r12.setPadding(r8, r14, r9, r7)
            boolean r12 = r11.f1884j
            if (r12 == 0) goto L99
            int r14 = r1.bottom
            r2.f1165v = r14
        L99:
            if (r3 != 0) goto L9f
            if (r12 == 0) goto L9e
            goto L9f
        L9e:
            return r13
        L9f:
            r2.x()
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: e2.b.b(android.view.View, androidx.core.view.WindowInsetsCompat, s2.n0):androidx.core.view.WindowInsetsCompat");
    }
}
