package com.google.android.material.behavior;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.compose.foundation.b;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.content.ContextCompat;
import androidx.interpolator.view.animation.LinearOutSlowInInterpolator;
import b2.a;
import b2.c;
import b2.d;
import com.google.android.material.R$attr;
import ea.f0;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class HideViewOnScrollBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f1115w = R$attr.motionDurationLong2;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f1116x = R$attr.motionDurationMedium4;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f1117y = R$attr.motionEasingEmphasizedInterpolator;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public f0 f1118j;
    public AccessibilityManager k;
    public a l;
    public final boolean m;
    public final LinkedHashSet n;
    public int o;
    public int p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public TimeInterpolator f1119q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public TimeInterpolator f1120r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f1121s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f1122t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ViewPropertyAnimator f1123u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final boolean f1124v;

    public HideViewOnScrollBehavior() {
        this.m = true;
        this.n = new LinkedHashSet();
        this.f1121s = 0;
        this.f1122t = 2;
        this.f1124v = false;
    }

    public final void e(int i10) {
        f0 f0Var = this.f1118j;
        if (f0Var == null || f0Var.D() != i10) {
            if (i10 == 0) {
                this.f1118j = new d(2);
            } else if (i10 == 1) {
                this.f1118j = new d(0);
            } else {
                if (i10 != 2) {
                    throw new IllegalArgumentException(b.p(i10, "Invalid view edge position value: ", ". Must be 0, 1 or 2."));
                }
                this.f1118j = new d(1);
            }
        }
    }

    public final void f(View view) {
        if (this.f1122t == 2) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f1123u;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            view.clearAnimation();
        }
        this.f1122t = 2;
        Iterator it = this.n.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
        this.f1118j.getClass();
        this.f1123u = this.f1118j.E(view, 0).setInterpolator(this.f1119q).setDuration(this.o).setListener(new c(this, 1));
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i10) {
        if (this.k == null) {
            this.k = (AccessibilityManager) ContextCompat.getSystemService(view.getContext(), AccessibilityManager.class);
        }
        AccessibilityManager accessibilityManager = this.k;
        if (accessibilityManager != null && this.l == null) {
            a aVar = new a(this, view, 1);
            this.l = aVar;
            accessibilityManager.addTouchExplorationStateChangeListener(aVar);
            view.addOnAttachStateChangeListener(new b2.b(this, 1));
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (!this.f1124v) {
            int i11 = ((CoordinatorLayout.LayoutParams) view.getLayoutParams()).gravity;
            if (i11 == 80 || i11 == 81) {
                e(1);
            } else {
                int absoluteGravity = Gravity.getAbsoluteGravity(i11, i10);
                e((absoluteGravity == 3 || absoluteGravity == 19) ? 2 : 0);
            }
        }
        this.f1121s = this.f1118j.A(view, marginLayoutParams);
        this.o = p9.a.G(view.getContext(), f1115w, 225);
        this.p = p9.a.G(view.getContext(), f1116x, 175);
        Context context = view.getContext();
        LinearOutSlowInInterpolator linearOutSlowInInterpolator = y1.a.d;
        int i12 = f1117y;
        this.f1119q = p9.a.H(context, i12, linearOutSlowInInterpolator);
        this.f1120r = p9.a.H(view.getContext(), i12, y1.a.c);
        return super.onLayoutChild(coordinatorLayout, view, i10);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        AccessibilityManager accessibilityManager;
        if (i11 <= 0) {
            if (i11 < 0) {
                f(view);
                return;
            }
            return;
        }
        if (this.f1122t == 1) {
            return;
        }
        if (this.m && (accessibilityManager = this.k) != null && accessibilityManager.isTouchExplorationEnabled()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f1123u;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            view.clearAnimation();
        }
        this.f1122t = 1;
        Iterator it = this.n.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
        this.f1123u = this.f1118j.E(view, this.f1121s).setInterpolator(this.f1120r).setDuration(this.p).setListener(new c(this, 1));
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i10, int i11) {
        return i10 == 2;
    }

    public HideViewOnScrollBehavior(int i10) {
        this();
        this.f1124v = true;
        e(i10);
    }

    public HideViewOnScrollBehavior(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.m = true;
        this.n = new LinkedHashSet();
        this.f1121s = 0;
        this.f1122t = 2;
        this.f1124v = false;
    }
}
