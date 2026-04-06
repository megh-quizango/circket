package com.google.android.material.transformation;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import d0.c;
import y1.a;
import y1.h;
import y1.i;
import y1.j;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {
    public final Rect l;
    public final RectF m;
    public final RectF n;
    public final int[] o;
    public float p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f1467q;

    public FabTransformationBehavior() {
        this.l = new Rect();
        this.m = new RectF();
        this.n = new RectF();
        this.o = new int[2];
    }

    public static Pair g(float f, float f8, boolean z10, c cVar) {
        i iVarF;
        i iVarF2;
        if (f == 0.0f || f8 == 0.0f) {
            iVarF = ((h) cVar.k).f("translationXLinear");
            iVarF2 = ((h) cVar.k).f("translationYLinear");
        } else if ((!z10 || f8 >= 0.0f) && (z10 || f8 <= 0.0f)) {
            iVarF = ((h) cVar.k).f("translationXCurveDownwards");
            iVarF2 = ((h) cVar.k).f("translationYCurveDownwards");
        } else {
            iVarF = ((h) cVar.k).f("translationXCurveUpwards");
            iVarF2 = ((h) cVar.k).f("translationYCurveUpwards");
        }
        return new Pair(iVarF, iVarF2);
    }

    public static float j(c cVar, i iVar, float f) {
        long j10 = iVar.f4026a;
        long j11 = iVar.b;
        i iVarF = ((h) cVar.k).f("expansion");
        return a.a(f, 0.0f, iVar.b().getInterpolation((((iVarF.f4026a + iVarF.b) + 17) - j10) / j11));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0351  */
    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.animation.AnimatorSet f(android.view.View r28, android.view.View r29, boolean r30, boolean r31) {
        /*
            Method dump skipped, instruction units count: 955
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.transformation.FabTransformationBehavior.f(android.view.View, android.view.View, boolean, boolean):android.animation.AnimatorSet");
    }

    public final float h(View view, View view2, j jVar) {
        float fCenterX;
        float fCenterX2;
        float f;
        RectF rectF = this.m;
        k(view, rectF);
        rectF.offset(this.p, this.f1467q);
        RectF rectF2 = this.n;
        k(view2, rectF2);
        int i10 = jVar.f4027a & 7;
        if (i10 == 1) {
            fCenterX = rectF2.centerX();
            fCenterX2 = rectF.centerX();
        } else if (i10 == 3) {
            fCenterX = rectF2.left;
            fCenterX2 = rectF.left;
        } else {
            if (i10 != 5) {
                f = 0.0f;
                return f + jVar.b;
            }
            fCenterX = rectF2.right;
            fCenterX2 = rectF.right;
        }
        f = fCenterX - fCenterX2;
        return f + jVar.b;
    }

    public final float i(View view, View view2, j jVar) {
        float fCenterY;
        float fCenterY2;
        float f;
        RectF rectF = this.m;
        k(view, rectF);
        rectF.offset(this.p, this.f1467q);
        RectF rectF2 = this.n;
        k(view2, rectF2);
        int i10 = jVar.f4027a & 112;
        if (i10 == 16) {
            fCenterY = rectF2.centerY();
            fCenterY2 = rectF.centerY();
        } else if (i10 == 48) {
            fCenterY = rectF2.top;
            fCenterY2 = rectF.top;
        } else {
            if (i10 != 80) {
                f = 0.0f;
                return f + jVar.c;
            }
            fCenterY = rectF2.bottom;
            fCenterY2 = rectF.bottom;
        }
        f = fCenterY - fCenterY2;
        return f + jVar.c;
    }

    public final void k(View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        view.getLocationInWindow(this.o);
        rectF.offsetTo(r0[0], r0[1]);
        rectF.offset((int) (-view.getTranslationX()), (int) (-view.getTranslationY()));
    }

    public abstract c l(Context context, boolean z10);

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean layoutDependsOn(CoordinatorLayout coordinatorLayout, View view, View view2) {
        if (view.getVisibility() == 8) {
            throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
        }
        if (!(view2 instanceof FloatingActionButton)) {
            return false;
        }
        int expandedComponentIdHint = ((FloatingActionButton) view2).getExpandedComponentIdHint();
        return expandedComponentIdHint == 0 || expandedComponentIdHint == view.getId();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onAttachedToLayoutParams(CoordinatorLayout.LayoutParams layoutParams) {
        if (layoutParams.dodgeInsetEdges == 0) {
            layoutParams.dodgeInsetEdges = 80;
        }
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.l = new Rect();
        this.m = new RectF();
        this.n = new RectF();
        this.o = new int[2];
    }
}
