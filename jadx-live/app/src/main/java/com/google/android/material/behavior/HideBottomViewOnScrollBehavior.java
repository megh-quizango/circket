package com.google.android.material.behavior;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityManager;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.content.ContextCompat;
import androidx.interpolator.view.animation.LinearOutSlowInInterpolator;
import b2.a;
import b2.b;
import b2.c;
import com.google.android.material.R$attr;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public class HideBottomViewOnScrollBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f1106v = R$attr.motionDurationLong2;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f1107w = R$attr.motionDurationMedium4;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f1108x = R$attr.motionEasingEmphasizedInterpolator;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LinkedHashSet f1109j;
    public int k;
    public int l;
    public TimeInterpolator m;
    public TimeInterpolator n;
    public int o;
    public AccessibilityManager p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public a f1110q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f1111r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f1112s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f1113t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ViewPropertyAnimator f1114u;

    public HideBottomViewOnScrollBehavior() {
        this.f1109j = new LinkedHashSet();
        this.o = 0;
        this.f1111r = true;
        this.f1112s = 2;
        this.f1113t = 0;
    }

    public final void e(View view) {
        if (this.f1112s == 2) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f1114u;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            view.clearAnimation();
        }
        this.f1112s = 2;
        Iterator it = this.f1109j.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
        this.f1114u = view.animate().translationY(0).setInterpolator(this.m).setDuration(this.k).setListener(new c(this, 0));
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i10) {
        this.o = view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin;
        this.k = p9.a.G(view.getContext(), f1106v, 225);
        this.l = p9.a.G(view.getContext(), f1107w, 175);
        Context context = view.getContext();
        LinearOutSlowInInterpolator linearOutSlowInInterpolator = y1.a.d;
        int i11 = f1108x;
        this.m = p9.a.H(context, i11, linearOutSlowInInterpolator);
        this.n = p9.a.H(view.getContext(), i11, y1.a.c);
        if (this.p == null) {
            this.p = (AccessibilityManager) ContextCompat.getSystemService(view.getContext(), AccessibilityManager.class);
        }
        AccessibilityManager accessibilityManager = this.p;
        if (accessibilityManager != null && this.f1110q == null) {
            a aVar = new a(this, view, 0);
            this.f1110q = aVar;
            accessibilityManager.addTouchExplorationStateChangeListener(aVar);
            view.addOnAttachStateChangeListener(new b(this, 0));
        }
        return super.onLayoutChild(coordinatorLayout, view, i10);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        AccessibilityManager accessibilityManager;
        if (i11 <= 0) {
            if (i11 < 0) {
                e(view);
                return;
            }
            return;
        }
        if (this.f1112s == 1) {
            return;
        }
        if (this.f1111r && (accessibilityManager = this.p) != null && accessibilityManager.isTouchExplorationEnabled()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f1114u;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            view.clearAnimation();
        }
        this.f1112s = 1;
        Iterator it = this.f1109j.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
        this.f1114u = view.animate().translationY(this.o + this.f1113t).setInterpolator(this.n).setDuration(this.l).setListener(new c(this, 0));
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i10, int i11) {
        return i10 == 2;
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1109j = new LinkedHashSet();
        this.o = 0;
        this.f1111r = true;
        this.f1112s = 2;
        this.f1113t = 0;
    }
}
