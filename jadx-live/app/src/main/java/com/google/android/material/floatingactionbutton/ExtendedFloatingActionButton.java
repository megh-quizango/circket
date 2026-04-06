package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.AnimatorRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import b3.n;
import com.google.android.material.R$animator;
import com.google.android.material.R$attr;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.button.MaterialButton;
import java.util.List;
import r2.c;
import r2.f;
import r2.g;
import r2.h;
import r2.i;
import s2.d;
import s2.i0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class ExtendedFloatingActionButton extends MaterialButton implements CoordinatorLayout.AttachedBehavior {

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final int f1258j0 = R$style.Widget_MaterialComponents_ExtendedFloatingActionButton_Icon;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final g f1259k0 = new g("width", 0, Float.class);

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final g f1260l0 = new g("height", 1, Float.class);

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final g f1261m0 = new g("paddingStart", 2, Float.class);

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final g f1262n0 = new g("paddingEnd", 3, Float.class);
    public int Q;
    public boolean R;
    public final h S;
    public final h T;
    public final b U;
    public final a V;
    public final int W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f1263a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f1264b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final ExtendedFloatingActionButtonBehavior f1265c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f1266d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f1267e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f1268f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public ColorStateList f1269g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public int f1270h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public int f1271i0;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public class a extends c {
        public boolean g;

        public a(r2.a aVar) {
            super(ExtendedFloatingActionButton.this, aVar);
        }

        @Override // r2.c
        public final int c() {
            return R$animator.mtrl_extended_fab_hide_motion_spec;
        }

        @Override // r2.c
        public final void d() {
            super.d();
            this.g = true;
        }

        @Override // r2.c
        public final void e() {
            this.d.f3043a = null;
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            extendedFloatingActionButton.Q = 0;
            if (this.g) {
                return;
            }
            extendedFloatingActionButton.setVisibility(8);
        }

        @Override // r2.c
        public final void f(Animator animator) {
            r2.a aVar = this.d;
            Animator animator2 = aVar.f3043a;
            if (animator2 != null) {
                animator2.cancel();
            }
            aVar.f3043a = animator;
            this.g = false;
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            extendedFloatingActionButton.setVisibility(0);
            extendedFloatingActionButton.Q = 1;
        }

        @Override // r2.c
        public final void g() {
            ExtendedFloatingActionButton.this.setVisibility(8);
        }

        @Override // r2.c
        public final boolean h() {
            int i10 = ExtendedFloatingActionButton.f1258j0;
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            if (extendedFloatingActionButton.getVisibility() == 0) {
                if (extendedFloatingActionButton.Q != 1) {
                    return false;
                }
            } else if (extendedFloatingActionButton.Q == 2) {
                return false;
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public class b extends c {
        public b(r2.a aVar) {
            super(ExtendedFloatingActionButton.this, aVar);
        }

        @Override // r2.c
        public final int c() {
            return R$animator.mtrl_extended_fab_show_motion_spec;
        }

        @Override // r2.c
        public final void e() {
            this.d.f3043a = null;
            ExtendedFloatingActionButton.this.Q = 0;
        }

        @Override // r2.c
        public final void f(Animator animator) {
            r2.a aVar = this.d;
            Animator animator2 = aVar.f3043a;
            if (animator2 != null) {
                animator2.cancel();
            }
            aVar.f3043a = animator;
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            extendedFloatingActionButton.setVisibility(0);
            extendedFloatingActionButton.Q = 2;
        }

        @Override // r2.c
        public final void g() {
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            extendedFloatingActionButton.setVisibility(0);
            extendedFloatingActionButton.setAlpha(1.0f);
            extendedFloatingActionButton.setScaleY(1.0f);
            extendedFloatingActionButton.setScaleX(1.0f);
        }

        @Override // r2.c
        public final boolean h() {
            int i10 = ExtendedFloatingActionButton.f1258j0;
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            if (extendedFloatingActionButton.getVisibility() != 0) {
                if (extendedFloatingActionButton.Q != 2) {
                    return false;
                }
            } else if (extendedFloatingActionButton.Q == 1) {
                return false;
            }
            return true;
        }
    }

    public ExtendedFloatingActionButton(@NonNull Context context) {
        this(context, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void k(com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r4, int r5) {
        /*
            r0 = 2
            r1 = 1
            if (r5 == 0) goto L23
            if (r5 == r1) goto L20
            if (r5 == r0) goto L1d
            r2 = 3
            if (r5 != r2) goto Le
            r2.h r2 = r4.T
            goto L25
        Le:
            r4.getClass()
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "Unknown strategy type: "
            java.lang.String r5 = a5.a.h(r5, r0)
            r4.<init>(r5)
            throw r4
        L1d:
            r2.h r2 = r4.S
            goto L25
        L20:
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$a r2 = r4.V
            goto L25
        L23:
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$b r2 = r4.U
        L25:
            boolean r3 = r2.h()
            if (r3 == 0) goto L2c
            return
        L2c:
            boolean r3 = r4.R
            if (r3 == 0) goto L96
            boolean r3 = r4.isLaidOut()
            if (r3 != 0) goto L4a
            int r3 = r4.getVisibility()
            if (r3 == 0) goto L41
            int r1 = r4.Q
            if (r1 != r0) goto L46
            goto L96
        L41:
            int r3 = r4.Q
            if (r3 == r1) goto L46
            goto L96
        L46:
            boolean r1 = r4.f1268f0
            if (r1 == 0) goto L96
        L4a:
            boolean r1 = r4.isInEditMode()
            if (r1 != 0) goto L96
            if (r5 != r0) goto L6d
            android.view.ViewGroup$LayoutParams r5 = r4.getLayoutParams()
            if (r5 == 0) goto L61
            int r0 = r5.width
            r4.f1270h0 = r0
            int r5 = r5.height
            r4.f1271i0 = r5
            goto L6d
        L61:
            int r5 = r4.getWidth()
            r4.f1270h0 = r5
            int r5 = r4.getHeight()
            r4.f1271i0 = r5
        L6d:
            r5 = 0
            r4.measure(r5, r5)
            android.animation.AnimatorSet r4 = r2.a()
            b2.c r0 = new b2.c
            r1 = 6
            r0.<init>(r2, r1)
            r4.addListener(r0)
            java.util.ArrayList r0 = r2.c
            int r1 = r0.size()
        L84:
            if (r5 >= r1) goto L92
            java.lang.Object r2 = r0.get(r5)
            int r5 = r5 + 1
            android.animation.Animator$AnimatorListener r2 = (android.animation.Animator.AnimatorListener) r2
            r4.addListener(r2)
            goto L84
        L92:
            r4.start()
            return
        L96:
            r2.g()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.k(com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton, int):void");
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "com.google.android.material.floatingactionbutton.FloatingActionButton";
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AttachedBehavior
    @NonNull
    public CoordinatorLayout.Behavior<ExtendedFloatingActionButton> getBehavior() {
        return this.f1265c0;
    }

    public int getCollapsedPadding() {
        return (getCollapsedSize() - getIconSize()) / 2;
    }

    @VisibleForTesting
    public int getCollapsedSize() {
        int i10 = this.W;
        if (i10 >= 0) {
            return i10;
        }
        return getIconSize() + (Math.min(getPaddingStart(), getPaddingEnd()) * 2);
    }

    @Nullable
    public y1.h getExtendMotionSpec() {
        return this.T.f;
    }

    @Nullable
    public y1.h getHideMotionSpec() {
        return this.V.f;
    }

    @Nullable
    public y1.h getShowMotionSpec() {
        return this.U.f;
    }

    @Nullable
    public y1.h getShrinkMotionSpec() {
        return this.S.f;
    }

    public final void l(ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
    }

    @Override // com.google.android.material.button.MaterialButton, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f1266d0 && TextUtils.isEmpty(getText()) && getIcon() != null) {
            this.f1266d0 = false;
            this.S.g();
        }
    }

    public void setAnimateShowBeforeLayout(boolean z10) {
        this.f1268f0 = z10;
    }

    public void setAnimationEnabled(boolean z10) {
        this.R = z10;
    }

    public void setExtendMotionSpec(@Nullable y1.h hVar) {
        this.T.f = hVar;
    }

    public void setExtendMotionSpecResource(@AnimatorRes int i10) {
        setExtendMotionSpec(y1.h.b(getContext(), i10));
    }

    public void setExtended(boolean z10) {
        if (this.f1266d0 == z10) {
            return;
        }
        h hVar = z10 ? this.T : this.S;
        if (hVar.h()) {
            return;
        }
        hVar.g();
    }

    public void setHideMotionSpec(@Nullable y1.h hVar) {
        this.V.f = hVar;
    }

    public void setHideMotionSpecResource(@AnimatorRes int i10) {
        setHideMotionSpec(y1.h.b(getContext(), i10));
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i10, int i11, int i12, int i13) {
        super.setPadding(i10, i11, i12, i13);
        if (!this.f1266d0 || this.f1267e0) {
            return;
        }
        this.f1263a0 = getPaddingStart();
        this.f1264b0 = getPaddingEnd();
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPaddingRelative(int i10, int i11, int i12, int i13) {
        super.setPaddingRelative(i10, i11, i12, i13);
        if (!this.f1266d0 || this.f1267e0) {
            return;
        }
        this.f1263a0 = i10;
        this.f1264b0 = i12;
    }

    public void setShowMotionSpec(@Nullable y1.h hVar) {
        this.U.f = hVar;
    }

    public void setShowMotionSpecResource(@AnimatorRes int i10) {
        setShowMotionSpec(y1.h.b(getContext(), i10));
    }

    public void setShrinkMotionSpec(@Nullable y1.h hVar) {
        this.S.f = hVar;
    }

    public void setShrinkMotionSpecResource(@AnimatorRes int i10) {
        setShrinkMotionSpec(y1.h.b(getContext(), i10));
    }

    @Override // android.widget.TextView
    public void setTextColor(int i10) {
        super.setTextColor(i10);
        this.f1269g0 = getTextColors();
    }

    public ExtendedFloatingActionButton(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.extendedFloatingActionButtonStyle);
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class ExtendedFloatingActionButtonBehavior<T extends ExtendedFloatingActionButton> extends CoordinatorLayout.Behavior<T> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public Rect f1272j;
        public final boolean k;
        public final boolean l;

        public ExtendedFloatingActionButtonBehavior() {
            this.k = false;
            this.l = true;
        }

        public final boolean e(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, ExtendedFloatingActionButton extendedFloatingActionButton) {
            CoordinatorLayout.LayoutParams layoutParams = (CoordinatorLayout.LayoutParams) extendedFloatingActionButton.getLayoutParams();
            boolean z10 = this.k;
            boolean z11 = this.l;
            if ((!z10 && !z11) || layoutParams.getAnchorId() != appBarLayout.getId()) {
                return false;
            }
            if (this.f1272j == null) {
                this.f1272j = new Rect();
            }
            Rect rect = this.f1272j;
            d.a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                ExtendedFloatingActionButton.k(extendedFloatingActionButton, z11 ? 2 : 1);
            } else {
                ExtendedFloatingActionButton.k(extendedFloatingActionButton, z11 ? 3 : 0);
            }
            return true;
        }

        public final boolean f(View view, ExtendedFloatingActionButton extendedFloatingActionButton) {
            CoordinatorLayout.LayoutParams layoutParams = (CoordinatorLayout.LayoutParams) extendedFloatingActionButton.getLayoutParams();
            boolean z10 = this.k;
            boolean z11 = this.l;
            if ((!z10 && !z11) || layoutParams.getAnchorId() != view.getId()) {
                return false;
            }
            if (view.getTop() < (extendedFloatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.LayoutParams) extendedFloatingActionButton.getLayoutParams())).topMargin) {
                ExtendedFloatingActionButton.k(extendedFloatingActionButton, z11 ? 2 : 1);
            } else {
                ExtendedFloatingActionButton.k(extendedFloatingActionButton, z11 ? 3 : 0);
            }
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public final boolean getInsetDodgeRect(CoordinatorLayout coordinatorLayout, View view, Rect rect) {
            return super.getInsetDodgeRect(coordinatorLayout, (ExtendedFloatingActionButton) view, rect);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public final void onAttachedToLayoutParams(CoordinatorLayout.LayoutParams layoutParams) {
            if (layoutParams.dodgeInsetEdges == 0) {
                layoutParams.dodgeInsetEdges = 80;
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public final boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, View view, View view2) {
            ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) view;
            if (view2 instanceof AppBarLayout) {
                e(coordinatorLayout, (AppBarLayout) view2, extendedFloatingActionButton);
            } else {
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if (layoutParams instanceof CoordinatorLayout.LayoutParams ? ((CoordinatorLayout.LayoutParams) layoutParams).getBehavior() instanceof BottomSheetBehavior : false) {
                    f(view2, extendedFloatingActionButton);
                }
            }
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public final boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i10) {
            ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) view;
            List<View> dependencies = coordinatorLayout.getDependencies(extendedFloatingActionButton);
            int size = dependencies.size();
            for (int i11 = 0; i11 < size; i11++) {
                View view2 = dependencies.get(i11);
                if (!(view2 instanceof AppBarLayout)) {
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    if ((layoutParams instanceof CoordinatorLayout.LayoutParams ? ((CoordinatorLayout.LayoutParams) layoutParams).getBehavior() instanceof BottomSheetBehavior : false) && f(view2, extendedFloatingActionButton)) {
                        break;
                    }
                } else {
                    if (e(coordinatorLayout, (AppBarLayout) view2, extendedFloatingActionButton)) {
                        break;
                    }
                }
            }
            coordinatorLayout.onLayoutChild(extendedFloatingActionButton, i10);
            return true;
        }

        public ExtendedFloatingActionButtonBehavior(@NonNull Context context, @Nullable AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ExtendedFloatingActionButton_Behavior_Layout);
            this.k = typedArrayObtainStyledAttributes.getBoolean(R$styleable.ExtendedFloatingActionButton_Behavior_Layout_behavior_autoHide, false);
            this.l = typedArrayObtainStyledAttributes.getBoolean(R$styleable.ExtendedFloatingActionButton_Behavior_Layout_behavior_autoShrink, true);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ExtendedFloatingActionButton(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        int i11 = f1258j0;
        super(i3.a.a(context, attributeSet, i10, i11), attributeSet, i10);
        this.Q = 0;
        this.R = true;
        r2.a aVar = new r2.a();
        b bVar = new b(aVar);
        this.U = bVar;
        a aVar2 = new a(aVar);
        this.V = aVar2;
        this.f1266d0 = true;
        this.f1267e0 = false;
        this.f1268f0 = false;
        Context context2 = getContext();
        this.f1265c0 = new ExtendedFloatingActionButtonBehavior(context2, attributeSet);
        TypedArray typedArrayD = i0.d(context2, attributeSet, R$styleable.ExtendedFloatingActionButton, i10, i11, new int[0]);
        y1.h hVarA = y1.h.a(context2, typedArrayD, R$styleable.ExtendedFloatingActionButton_showMotionSpec);
        y1.h hVarA2 = y1.h.a(context2, typedArrayD, R$styleable.ExtendedFloatingActionButton_hideMotionSpec);
        y1.h hVarA3 = y1.h.a(context2, typedArrayD, R$styleable.ExtendedFloatingActionButton_extendMotionSpec);
        y1.h hVarA4 = y1.h.a(context2, typedArrayD, R$styleable.ExtendedFloatingActionButton_shrinkMotionSpec);
        this.W = typedArrayD.getDimensionPixelSize(R$styleable.ExtendedFloatingActionButton_collapsedSize, -1);
        int i12 = typedArrayD.getInt(R$styleable.ExtendedFloatingActionButton_extendStrategy, 1);
        this.f1263a0 = getPaddingStart();
        this.f1264b0 = getPaddingEnd();
        r2.a aVar3 = new r2.a();
        i fVar = new f(this, 1);
        d0.c cVar = new d0.c(22, this, false, fVar);
        h hVar = new h(this, aVar3, i12 != 1 ? i12 != 2 ? new l0.h(this, cVar, fVar, 13, false) : cVar : fVar, true);
        this.T = hVar;
        h hVar2 = new h(this, aVar3, new f(this, 0), false);
        this.S = hVar2;
        bVar.f = hVarA;
        aVar2.f = hVarA2;
        hVar.f = hVarA3;
        hVar2.f = hVarA4;
        typedArrayD.recycle();
        setShapeAppearanceModel(n.d(context2, attributeSet, i10, i11, n.m).a());
        this.f1269g0 = getTextColors();
    }

    @Override // android.widget.TextView
    public void setTextColor(@NonNull ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
        this.f1269g0 = getTextColors();
    }
}
