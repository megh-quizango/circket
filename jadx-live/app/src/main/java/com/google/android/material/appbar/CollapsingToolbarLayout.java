package com.google.android.material.appbar;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.appcompat.R;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.facebook.shimmer.e;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$id;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.ArrayList;
import s2.i0;
import s2.z;
import z1.i;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class CollapsingToolbarLayout extends FrameLayout {
    public static final int U = R$style.Widget_Design_CollapsingToolbar;
    public Drawable A;
    public Drawable B;
    public int C;
    public boolean D;
    public ValueAnimator E;
    public long F;
    public final TimeInterpolator G;
    public final TimeInterpolator H;
    public int I;
    public d J;
    public int K;
    public int L;
    public int M;
    public WindowInsetsCompat N;
    public int O;
    public boolean P;
    public int Q;
    public int R;
    public boolean S;
    public int T;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f1090j;
    public final int k;
    public ViewGroup l;
    public View m;
    public View n;
    public int o;
    public int p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1091q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f1092r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f1093s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Rect f1094t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final s2.c f1095u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final s2.c f1096v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final p2.a f1097w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f1098x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f1099y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f1100z;

    public CollapsingToolbarLayout(@NonNull Context context) {
        this(context, null);
    }

    public static i b(View view) {
        i iVar = (i) view.getTag(R$id.view_offset_helper);
        if (iVar != null) {
            return iVar;
        }
        i iVar2 = new i(view);
        view.setTag(R$id.view_offset_helper, iVar2);
        return iVar2;
    }

    @ColorInt
    private int getDefaultContentScrimColorForTitleCollapseFadeMode() {
        Context context = getContext();
        TypedValue typedValueA = x2.c.a(context, R$attr.colorSurfaceContainer);
        ColorStateList colorStateListValueOf = null;
        if (typedValueA != null) {
            int i10 = typedValueA.resourceId;
            if (i10 != 0) {
                colorStateListValueOf = ContextCompat.getColorStateList(context, i10);
            } else {
                int i11 = typedValueA.data;
                if (i11 != 0) {
                    colorStateListValueOf = ColorStateList.valueOf(i11);
                }
            }
        }
        if (colorStateListValueOf != null) {
            return colorStateListValueOf.getDefaultColor();
        }
        float dimension = getResources().getDimension(R$dimen.design_appbar_elevation);
        p2.a aVar = this.f1097w;
        return aVar.a(dimension, aVar.d);
    }

    public final void a() {
        if (this.f1090j) {
            ViewGroup viewGroup = null;
            this.l = null;
            this.m = null;
            int i10 = this.k;
            if (i10 != -1) {
                ViewGroup viewGroup2 = (ViewGroup) findViewById(i10);
                this.l = viewGroup2;
                if (viewGroup2 != null) {
                    ViewParent parent = viewGroup2.getParent();
                    View view = viewGroup2;
                    while (parent != this && parent != null) {
                        if (parent instanceof View) {
                            view = (View) parent;
                        }
                        parent = parent.getParent();
                        view = view;
                    }
                    this.m = view;
                }
            }
            if (this.l == null) {
                int childCount = getChildCount();
                for (int i11 = 0; i11 < childCount; i11++) {
                    View childAt = getChildAt(i11);
                    if ((childAt instanceof Toolbar) || (childAt instanceof android.widget.Toolbar)) {
                        viewGroup = (ViewGroup) childAt;
                        break;
                    }
                }
                this.l = viewGroup;
            }
            c();
            this.f1090j = false;
        }
    }

    public final void c() {
        View view;
        if (!this.f1098x && (view = this.n) != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.n);
            }
        }
        if (!this.f1098x || this.l == null) {
            return;
        }
        if (this.n == null) {
            this.n = new View(getContext());
        }
        if (this.n.getParent() == null) {
            this.l.addView(this.n, -1, -1);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof a;
    }

    public final void d() {
        if (this.A == null && this.B == null) {
            return;
        }
        setScrimsShown(getHeight() + this.K < getScrimVisibleHeightTrigger());
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Drawable drawable;
        super.draw(canvas);
        a();
        if (this.l == null && (drawable = this.A) != null && this.C > 0) {
            drawable.mutate().setAlpha(this.C);
            this.A.draw(canvas);
        }
        if (this.f1098x && this.f1099y) {
            ViewGroup viewGroup = this.l;
            s2.c cVar = this.f1096v;
            s2.c cVar2 = this.f1095u;
            if (viewGroup == null || this.A == null || this.C <= 0 || this.M != 1 || cVar2.b >= cVar2.e) {
                cVar2.f(canvas);
                cVar.f(canvas);
            } else {
                int iSave = canvas.save();
                canvas.clipRect(this.A.getBounds(), Region.Op.DIFFERENCE);
                cVar2.f(canvas);
                cVar.f(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        if (this.B == null || this.C <= 0) {
            return;
        }
        WindowInsetsCompat windowInsetsCompat = this.N;
        int systemWindowInsetTop = windowInsetsCompat != null ? windowInsetsCompat.getSystemWindowInsetTop() : 0;
        if (systemWindowInsetTop > 0) {
            this.B.setBounds(0, -this.K, getWidth(), systemWindowInsetTop - this.K);
            this.B.mutate().setAlpha(this.C);
            this.B.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j10) {
        boolean z10;
        View view2;
        Drawable drawable = this.A;
        if (drawable == null || this.C <= 0 || ((view2 = this.m) == null || view2 == this ? view != this.l : view != view2)) {
            z10 = false;
        } else {
            int width = getWidth();
            int height = getHeight();
            if (this.M == 1 && view != null && this.f1098x) {
                height = view.getBottom();
            }
            drawable.setBounds(0, 0, width, height);
            this.A.mutate().setAlpha(this.C);
            this.A.draw(canvas);
            z10 = true;
        }
        return super.drawChild(canvas, view, j10) || z10;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        ColorStateList colorStateList;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.B;
        boolean z10 = false;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.A;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        s2.c cVar = this.f1095u;
        if (cVar != null) {
            cVar.S = drawableState;
            ColorStateList colorStateList2 = cVar.p;
            if ((colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = cVar.o) != null && colorStateList.isStateful())) {
                cVar.l(false);
                z10 = true;
            }
            state |= z10;
        }
        if (state) {
            invalidate();
        }
    }

    public final void e(int i10, int i11, int i12, int i13, boolean z10) {
        View view;
        int titleMarginBottom;
        int titleMarginEnd;
        int titleMarginTop;
        if (!this.f1098x || (view = this.n) == null) {
            return;
        }
        int titleMarginStart = 0;
        boolean z11 = view.isAttachedToWindow() && this.n.getVisibility() == 0;
        this.f1099y = z11;
        if (z11 || z10) {
            boolean z12 = getLayoutDirection() == 1;
            View view2 = this.m;
            if (view2 == null) {
                view2 = this.l;
            }
            int height = ((getHeight() - b(view2).b) - view2.getHeight()) - ((FrameLayout.LayoutParams) ((a) view2.getLayoutParams())).bottomMargin;
            View view3 = this.n;
            Rect rect = this.f1094t;
            s2.d.a(this, view3, rect);
            ViewGroup viewGroup = this.l;
            if (viewGroup instanceof Toolbar) {
                Toolbar toolbar = (Toolbar) viewGroup;
                titleMarginStart = toolbar.getTitleMarginStart();
                titleMarginEnd = toolbar.getTitleMarginEnd();
                titleMarginTop = toolbar.getTitleMarginTop();
                titleMarginBottom = toolbar.getTitleMarginBottom();
            } else if (viewGroup instanceof android.widget.Toolbar) {
                android.widget.Toolbar toolbar2 = (android.widget.Toolbar) viewGroup;
                titleMarginStart = toolbar2.getTitleMarginStart();
                titleMarginEnd = toolbar2.getTitleMarginEnd();
                titleMarginTop = toolbar2.getTitleMarginTop();
                titleMarginBottom = toolbar2.getTitleMarginBottom();
            } else {
                titleMarginBottom = 0;
                titleMarginEnd = 0;
                titleMarginTop = 0;
            }
            int i14 = rect.left + (z12 ? titleMarginEnd : titleMarginStart);
            int i15 = rect.right - (z12 ? titleMarginStart : titleMarginEnd);
            int i16 = rect.top + height + titleMarginTop;
            int i17 = (rect.bottom + height) - titleMarginBottom;
            s2.c cVar = this.f1096v;
            TextPaint textPaint = cVar.V;
            textPaint.setTextSize(cVar.n);
            textPaint.setTypeface(cVar.f3206x);
            textPaint.setLetterSpacing(cVar.f3181g0);
            int iDescent = (int) (i17 - (textPaint.descent() + (-textPaint.ascent())));
            s2.c cVar2 = this.f1095u;
            TextPaint textPaint2 = cVar2.V;
            textPaint2.setTextSize(cVar2.n);
            textPaint2.setTypeface(cVar2.f3206x);
            textPaint2.setLetterSpacing(cVar2.f3181g0);
            int iDescent2 = (int) (textPaint2.descent() + (-textPaint2.ascent()) + i16);
            if (TextUtils.isEmpty(cVar.H)) {
                cVar2.o(i14, i16, i15, i17);
            } else {
                cVar2.o(i14, i16, i15, iDescent);
                cVar.o(i14, iDescent2, i15, i17);
            }
            if (this.f1100z == 0) {
                s2.d.a(this, this, rect);
                int i18 = rect.left + (z12 ? titleMarginEnd : titleMarginStart);
                int i19 = rect.right;
                if (!z12) {
                    titleMarginStart = titleMarginEnd;
                }
                int i20 = i19 - titleMarginStart;
                if (TextUtils.isEmpty(cVar.H)) {
                    cVar2.p(i18, i16, i20, i17);
                } else {
                    cVar2.p(i18, i16, i20, iDescent);
                    cVar.p(i18, iDescent2, i20, i17);
                }
            }
            int i21 = z12 ? this.f1091q : this.o;
            int i22 = rect.top + this.p;
            int i23 = (i12 - i10) - (z12 ? this.o : this.f1091q);
            int i24 = (i13 - i11) - this.f1092r;
            if (TextUtils.isEmpty(cVar.H)) {
                this.f1095u.u(i21, i22, i23, i24, true);
                cVar2.l(z10);
            } else {
                this.f1095u.u(i21, i22, i23, (int) ((i24 - (cVar.i() + this.R)) - this.f1093s), false);
                this.f1096v.u(i21, (int) (cVar2.i() + this.Q + i22 + this.f1093s), i23, i24, false);
                cVar2.l(z10);
                cVar.l(z10);
            }
        }
    }

    public final void f() {
        ViewGroup viewGroup = this.l;
        if (viewGroup == null || !this.f1098x) {
            return;
        }
        CharSequence subtitle = null;
        CharSequence title = viewGroup instanceof Toolbar ? ((Toolbar) viewGroup).getTitle() : viewGroup instanceof android.widget.Toolbar ? ((android.widget.Toolbar) viewGroup).getTitle() : null;
        if (TextUtils.isEmpty(this.f1095u.H) && !TextUtils.isEmpty(title)) {
            setTitle(title);
        }
        ViewGroup viewGroup2 = this.l;
        if (viewGroup2 instanceof Toolbar) {
            subtitle = ((Toolbar) viewGroup2).getSubtitle();
        } else if (viewGroup2 instanceof android.widget.Toolbar) {
            subtitle = ((android.widget.Toolbar) viewGroup2).getSubtitle();
        }
        if (!TextUtils.isEmpty(this.f1096v.H) || TextUtils.isEmpty(subtitle)) {
            return;
        }
        setSubtitle(subtitle);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new a(-1, -1);
    }

    public float getCollapsedSubtitleTextSize() {
        return this.f1096v.n;
    }

    @NonNull
    public Typeface getCollapsedSubtitleTypeface() {
        Typeface typeface = this.f1096v.f3206x;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    public int getCollapsedTitleGravity() {
        return this.f1095u.l;
    }

    public float getCollapsedTitleTextSize() {
        return this.f1095u.n;
    }

    @NonNull
    public Typeface getCollapsedTitleTypeface() {
        Typeface typeface = this.f1095u.f3206x;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    @Nullable
    public Drawable getContentScrim() {
        return this.A;
    }

    public float getExpandedSubtitleTextSize() {
        return this.f1096v.m;
    }

    @NonNull
    public Typeface getExpandedSubtitleTypeface() {
        Typeface typeface = this.f1096v.A;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    public int getExpandedTitleGravity() {
        return this.f1095u.k;
    }

    public int getExpandedTitleMarginBottom() {
        return this.f1092r;
    }

    public int getExpandedTitleMarginEnd() {
        return this.f1091q;
    }

    public int getExpandedTitleMarginStart() {
        return this.o;
    }

    public int getExpandedTitleMarginTop() {
        return this.p;
    }

    public int getExpandedTitleSpacing() {
        return this.f1093s;
    }

    public float getExpandedTitleTextSize() {
        return this.f1095u.m;
    }

    @NonNull
    public Typeface getExpandedTitleTypeface() {
        Typeface typeface = this.f1095u.A;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    @RequiresApi(23)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public int getHyphenationFrequency() {
        return this.f1095u.f3198s0;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public int getLineCount() {
        StaticLayout staticLayout = this.f1095u.f3186j0;
        if (staticLayout != null) {
            return staticLayout.getLineCount();
        }
        return 0;
    }

    @RequiresApi(23)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public float getLineSpacingAdd() {
        return this.f1095u.f3186j0.getSpacingAdd();
    }

    @RequiresApi(23)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public float getLineSpacingMultiplier() {
        return this.f1095u.f3186j0.getSpacingMultiplier();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public int getMaxLines() {
        return this.f1095u.f3191o0;
    }

    public int getScrimAlpha() {
        return this.C;
    }

    public long getScrimAnimationDuration() {
        return this.F;
    }

    public int getScrimVisibleHeightTrigger() {
        int i10 = this.I;
        if (i10 >= 0) {
            return i10 + this.O + this.Q + this.R + this.T;
        }
        WindowInsetsCompat windowInsetsCompat = this.N;
        int systemWindowInsetTop = windowInsetsCompat != null ? windowInsetsCompat.getSystemWindowInsetTop() : 0;
        int minimumHeight = getMinimumHeight();
        return minimumHeight > 0 ? Math.min((minimumHeight * 2) + systemWindowInsetTop, getHeight()) : getHeight() / 3;
    }

    @Nullable
    public Drawable getStatusBarScrim() {
        return this.B;
    }

    @Nullable
    public CharSequence getSubtitle() {
        if (this.f1098x) {
            return this.f1096v.H;
        }
        return null;
    }

    @Nullable
    public CharSequence getTitle() {
        if (this.f1098x) {
            return this.f1095u.H;
        }
        return null;
    }

    public int getTitleCollapseMode() {
        return this.M;
    }

    @Nullable
    public TimeInterpolator getTitlePositionInterpolator() {
        return this.f1095u.W;
    }

    @NonNull
    public TextUtils.TruncateAt getTitleTextEllipsize() {
        return this.f1095u.G;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            AppBarLayout appBarLayout = (AppBarLayout) parent;
            if (this.M == 1) {
                appBarLayout.setLiftOnScroll(false);
            }
            setFitsSystemWindows(appBarLayout.getFitsSystemWindows());
            if (this.J == null) {
                this.J = new d(this);
            }
            d dVar = this.J;
            if (appBarLayout.f1072q == null) {
                appBarLayout.f1072q = new ArrayList();
            }
            if (dVar != null && !appBarLayout.f1072q.contains(dVar)) {
                appBarLayout.f1072q.add(dVar);
            }
            requestApplyInsets();
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        s2.c cVar = this.f1095u;
        cVar.k(configuration);
        if (this.L != configuration.orientation && this.S && cVar.b == 1.0f) {
            ViewParent parent = getParent();
            if (parent instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) parent;
                if (appBarLayout.getPendingAction() == 0) {
                    appBarLayout.setPendingAction(2);
                }
            }
        }
        this.L = configuration.orientation;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ArrayList arrayList;
        ViewParent parent = getParent();
        d dVar = this.J;
        if (dVar != null && (parent instanceof AppBarLayout) && (arrayList = ((AppBarLayout) parent).f1072q) != null) {
            arrayList.remove(dVar);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        WindowInsetsCompat windowInsetsCompat = this.N;
        if (windowInsetsCompat != null) {
            int systemWindowInsetTop = windowInsetsCompat.getSystemWindowInsetTop();
            int childCount = getChildCount();
            for (int i14 = 0; i14 < childCount; i14++) {
                View childAt = getChildAt(i14);
                if (!childAt.getFitsSystemWindows() && childAt.getTop() < systemWindowInsetTop) {
                    ViewCompat.offsetTopAndBottom(childAt, systemWindowInsetTop);
                }
            }
        }
        int childCount2 = getChildCount();
        for (int i15 = 0; i15 < childCount2; i15++) {
            i iVarB = b(getChildAt(i15));
            View view = iVarB.f4072a;
            iVarB.b = view.getTop();
            iVarB.c = view.getLeft();
        }
        e(i10, i11, i12, i13, false);
        f();
        d();
        int childCount3 = getChildCount();
        for (int i16 = 0; i16 < childCount3; i16++) {
            b(getChildAt(i16)).a();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00c3  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r10, int r11) {
        /*
            Method dump skipped, instruction units count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.CollapsingToolbarLayout.onMeasure(int, int):void");
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        Drawable drawable = this.A;
        if (drawable != null) {
            ViewGroup viewGroup = this.l;
            if (this.M == 1 && viewGroup != null && this.f1098x) {
                i11 = viewGroup.getBottom();
            }
            drawable.setBounds(0, 0, i10, i11);
        }
    }

    public void setCollapsedSubtitleTextAppearance(@StyleRes int i10) {
        this.f1096v.q(i10);
    }

    public void setCollapsedSubtitleTextColor(@ColorInt int i10) {
        setCollapsedSubtitleTextColor(ColorStateList.valueOf(i10));
    }

    public void setCollapsedSubtitleTextSize(float f) {
        s2.c cVar = this.f1096v;
        if (cVar.n != f) {
            cVar.n = f;
            cVar.l(false);
        }
    }

    public void setCollapsedSubtitleTypeface(@Nullable Typeface typeface) {
        s2.c cVar = this.f1096v;
        if (cVar.t(typeface)) {
            cVar.l(false);
        }
    }

    public void setCollapsedTitleGravity(int i10) {
        this.f1095u.s(i10);
        this.f1096v.s(i10);
    }

    public void setCollapsedTitleTextAppearance(@StyleRes int i10) {
        this.f1095u.q(i10);
    }

    public void setCollapsedTitleTextColor(@ColorInt int i10) {
        setCollapsedTitleTextColor(ColorStateList.valueOf(i10));
    }

    public void setCollapsedTitleTextSize(float f) {
        s2.c cVar = this.f1095u;
        if (cVar.n != f) {
            cVar.n = f;
            cVar.l(false);
        }
    }

    public void setCollapsedTitleTypeface(@Nullable Typeface typeface) {
        s2.c cVar = this.f1095u;
        if (cVar.t(typeface)) {
            cVar.l(false);
        }
    }

    public void setContentScrim(@Nullable Drawable drawable) {
        Drawable drawable2 = this.A;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.A = drawableMutate;
            if (drawableMutate != null) {
                int width = getWidth();
                int height = getHeight();
                ViewGroup viewGroup = this.l;
                if (this.M == 1 && viewGroup != null && this.f1098x) {
                    height = viewGroup.getBottom();
                }
                drawableMutate.setBounds(0, 0, width, height);
                this.A.setCallback(this);
                this.A.setAlpha(this.C);
            }
            postInvalidateOnAnimation();
        }
    }

    public void setContentScrimColor(@ColorInt int i10) {
        setContentScrim(new ColorDrawable(i10));
    }

    public void setContentScrimResource(@DrawableRes int i10) {
        setContentScrim(getContext().getDrawable(i10));
    }

    public void setExpandedSubtitleColor(@ColorInt int i10) {
        setExpandedSubtitleTextColor(ColorStateList.valueOf(i10));
    }

    public void setExpandedSubtitleTextAppearance(@StyleRes int i10) {
        this.f1096v.w(i10);
    }

    public void setExpandedSubtitleTextColor(@NonNull ColorStateList colorStateList) {
        s2.c cVar = this.f1096v;
        if (cVar.o != colorStateList) {
            cVar.o = colorStateList;
            cVar.l(false);
        }
    }

    public void setExpandedSubtitleTextSize(float f) {
        this.f1096v.y(f);
    }

    public void setExpandedSubtitleTypeface(@Nullable Typeface typeface) {
        s2.c cVar = this.f1096v;
        if (cVar.z(typeface)) {
            cVar.l(false);
        }
    }

    public void setExpandedTitleColor(@ColorInt int i10) {
        setExpandedTitleTextColor(ColorStateList.valueOf(i10));
    }

    public void setExpandedTitleGravity(int i10) {
        this.f1095u.x(i10);
        this.f1096v.x(i10);
    }

    public void setExpandedTitleMarginBottom(int i10) {
        this.f1092r = i10;
        requestLayout();
    }

    public void setExpandedTitleMarginEnd(int i10) {
        this.f1091q = i10;
        requestLayout();
    }

    public void setExpandedTitleMarginStart(int i10) {
        this.o = i10;
        requestLayout();
    }

    public void setExpandedTitleMarginTop(int i10) {
        this.p = i10;
        requestLayout();
    }

    public void setExpandedTitleSpacing(int i10) {
        this.f1093s = i10;
        requestLayout();
    }

    public void setExpandedTitleTextAppearance(@StyleRes int i10) {
        this.f1095u.w(i10);
    }

    public void setExpandedTitleTextColor(@NonNull ColorStateList colorStateList) {
        s2.c cVar = this.f1095u;
        if (cVar.o != colorStateList) {
            cVar.o = colorStateList;
            cVar.l(false);
        }
    }

    public void setExpandedTitleTextSize(float f) {
        this.f1095u.y(f);
    }

    public void setExpandedTitleTypeface(@Nullable Typeface typeface) {
        s2.c cVar = this.f1095u;
        if (cVar.z(typeface)) {
            cVar.l(false);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setExtraMultilineHeightEnabled(boolean z10) {
        this.S = z10;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setForceApplySystemWindowInsetTop(boolean z10) {
        this.P = z10;
    }

    @RequiresApi(23)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setHyphenationFrequency(int i10) {
        this.f1095u.f3198s0 = i10;
    }

    @RequiresApi(23)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setLineSpacingAdd(float f) {
        this.f1095u.f3194q0 = f;
    }

    @RequiresApi(23)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setLineSpacingMultiplier(@FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) float f) {
        this.f1095u.f3196r0 = f;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setMaxLines(int i10) {
        this.f1095u.v(i10);
        this.f1096v.v(i10);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setRtlTextDirectionHeuristicsEnabled(boolean z10) {
        this.f1095u.K = z10;
    }

    public void setScrimAlpha(int i10) {
        ViewGroup viewGroup;
        if (i10 != this.C) {
            if (this.A != null && (viewGroup = this.l) != null) {
                viewGroup.postInvalidateOnAnimation();
            }
            this.C = i10;
            postInvalidateOnAnimation();
        }
    }

    public void setScrimAnimationDuration(@IntRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_LONG) long j10) {
        this.F = j10;
    }

    public void setScrimVisibleHeightTrigger(@IntRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_LONG) int i10) {
        if (this.I != i10) {
            this.I = i10;
            d();
        }
    }

    public void setScrimsShown(boolean z10) {
        boolean z11 = isLaidOut() && !isInEditMode();
        if (this.D != z10) {
            if (z11) {
                int i10 = z10 ? 255 : 0;
                a();
                ValueAnimator valueAnimator = this.E;
                if (valueAnimator == null) {
                    ValueAnimator valueAnimator2 = new ValueAnimator();
                    this.E = valueAnimator2;
                    valueAnimator2.setInterpolator(i10 > this.C ? this.G : this.H);
                    this.E.addUpdateListener(new e(this, 6));
                } else if (valueAnimator.isRunning()) {
                    this.E.cancel();
                }
                this.E.setDuration(this.F);
                this.E.setIntValues(this.C, i10);
                this.E.start();
            } else {
                setScrimAlpha(z10 ? 255 : 0);
            }
            this.D = z10;
        }
    }

    @RequiresApi(23)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setStaticLayoutBuilderConfigurer(@Nullable z1.d dVar) {
        s2.c cVar = this.f1095u;
        cVar.getClass();
        if (dVar != null) {
            cVar.l(true);
        }
    }

    public void setStatusBarScrim(@Nullable Drawable drawable) {
        Drawable drawable2 = this.B;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.B = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.B.setState(getDrawableState());
                }
                DrawableCompat.setLayoutDirection(this.B, getLayoutDirection());
                this.B.setVisible(getVisibility() == 0, false);
                this.B.setCallback(this);
                this.B.setAlpha(this.C);
            }
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarScrimColor(@ColorInt int i10) {
        setStatusBarScrim(new ColorDrawable(i10));
    }

    public void setStatusBarScrimResource(@DrawableRes int i10) {
        setStatusBarScrim(getContext().getDrawable(i10));
    }

    public void setSubtitle(@Nullable CharSequence charSequence) {
        this.f1096v.B(charSequence);
    }

    public void setTitle(@Nullable CharSequence charSequence) {
        this.f1095u.B(charSequence);
        setContentDescription(getTitle());
    }

    public void setTitleCollapseMode(int i10) {
        this.M = i10;
        boolean z10 = i10 == 1;
        this.f1095u.c = z10;
        this.f1096v.c = z10;
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            AppBarLayout appBarLayout = (AppBarLayout) parent;
            if (this.M == 1) {
                appBarLayout.setLiftOnScroll(false);
            }
        }
        if (z10 && this.A == null) {
            setContentScrimColor(getDefaultContentScrimColorForTitleCollapseFadeMode());
        }
    }

    public void setTitleEllipsize(@NonNull TextUtils.TruncateAt truncateAt) {
        s2.c cVar = this.f1095u;
        cVar.G = truncateAt;
        cVar.l(false);
    }

    public void setTitleEnabled(boolean z10) {
        if (z10 != this.f1098x) {
            this.f1098x = z10;
            setContentDescription(getTitle());
            c();
            requestLayout();
        }
    }

    public void setTitlePositionInterpolator(@Nullable TimeInterpolator timeInterpolator) {
        s2.c cVar = this.f1095u;
        cVar.W = timeInterpolator;
        cVar.l(false);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        boolean z10 = i10 == 0;
        Drawable drawable = this.B;
        if (drawable != null && drawable.isVisible() != z10) {
            this.B.setVisible(z10, false);
        }
        Drawable drawable2 = this.A;
        if (drawable2 == null || drawable2.isVisible() == z10) {
            return;
        }
        this.A.setVisible(z10, false);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.A || drawable == this.B;
    }

    public CollapsingToolbarLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.collapsingToolbarLayoutStyle);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new a(-1, -1);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    public void setCollapsedSubtitleTextColor(@NonNull ColorStateList colorStateList) {
        this.f1096v.r(colorStateList);
    }

    public void setCollapsedTitleTextColor(@NonNull ColorStateList colorStateList) {
        this.f1095u.r(colorStateList);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CollapsingToolbarLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        ColorStateList colorStateListA;
        ColorStateList colorStateListA2;
        TextUtils.TruncateAt truncateAt;
        int i11 = U;
        super(i3.a.a(context, attributeSet, i10, i11), attributeSet, i10);
        this.f1090j = true;
        this.f1094t = new Rect();
        this.I = -1;
        this.O = 0;
        this.Q = 0;
        this.R = 0;
        this.T = 0;
        Context context2 = getContext();
        this.L = getResources().getConfiguration().orientation;
        s2.c cVar = new s2.c(this);
        this.f1095u = cVar;
        DecelerateInterpolator decelerateInterpolator = y1.a.e;
        cVar.X = decelerateInterpolator;
        cVar.l(false);
        cVar.K = false;
        this.f1097w = new p2.a(context2);
        TypedArray typedArrayD = i0.d(context2, attributeSet, R$styleable.CollapsingToolbarLayout, i10, i11, new int[0]);
        int i12 = typedArrayD.getInt(R$styleable.CollapsingToolbarLayout_expandedTitleGravity, 8388691);
        int i13 = typedArrayD.getInt(R$styleable.CollapsingToolbarLayout_collapsedTitleGravity, 8388627);
        this.f1100z = typedArrayD.getInt(R$styleable.CollapsingToolbarLayout_collapsedTitleGravityMode, 1);
        cVar.x(i12);
        cVar.s(i13);
        int dimensionPixelSize = typedArrayD.getDimensionPixelSize(R$styleable.CollapsingToolbarLayout_expandedTitleMargin, 0);
        this.f1092r = dimensionPixelSize;
        this.f1091q = dimensionPixelSize;
        this.p = dimensionPixelSize;
        this.o = dimensionPixelSize;
        if (typedArrayD.hasValue(R$styleable.CollapsingToolbarLayout_expandedTitleMarginStart)) {
            this.o = typedArrayD.getDimensionPixelSize(R$styleable.CollapsingToolbarLayout_expandedTitleMarginStart, 0);
        }
        if (typedArrayD.hasValue(R$styleable.CollapsingToolbarLayout_expandedTitleMarginEnd)) {
            this.f1091q = typedArrayD.getDimensionPixelSize(R$styleable.CollapsingToolbarLayout_expandedTitleMarginEnd, 0);
        }
        if (typedArrayD.hasValue(R$styleable.CollapsingToolbarLayout_expandedTitleMarginTop)) {
            this.p = typedArrayD.getDimensionPixelSize(R$styleable.CollapsingToolbarLayout_expandedTitleMarginTop, 0);
        }
        if (typedArrayD.hasValue(R$styleable.CollapsingToolbarLayout_expandedTitleMarginBottom)) {
            this.f1092r = typedArrayD.getDimensionPixelSize(R$styleable.CollapsingToolbarLayout_expandedTitleMarginBottom, 0);
        }
        if (typedArrayD.hasValue(R$styleable.CollapsingToolbarLayout_expandedTitleSpacing)) {
            this.f1093s = typedArrayD.getDimensionPixelSize(R$styleable.CollapsingToolbarLayout_expandedTitleSpacing, 0);
        }
        this.f1098x = typedArrayD.getBoolean(R$styleable.CollapsingToolbarLayout_titleEnabled, true);
        setTitle(typedArrayD.getText(R$styleable.CollapsingToolbarLayout_title));
        cVar.w(R$style.TextAppearance_Design_CollapsingToolbar_Expanded);
        cVar.q(R.style.TextAppearance_AppCompat_Widget_ActionBar_Title);
        if (typedArrayD.hasValue(R$styleable.CollapsingToolbarLayout_expandedTitleTextAppearance)) {
            cVar.w(typedArrayD.getResourceId(R$styleable.CollapsingToolbarLayout_expandedTitleTextAppearance, 0));
        }
        if (typedArrayD.hasValue(R$styleable.CollapsingToolbarLayout_collapsedTitleTextAppearance)) {
            cVar.q(typedArrayD.getResourceId(R$styleable.CollapsingToolbarLayout_collapsedTitleTextAppearance, 0));
        }
        if (typedArrayD.hasValue(R$styleable.CollapsingToolbarLayout_titleTextEllipsize)) {
            int i14 = typedArrayD.getInt(R$styleable.CollapsingToolbarLayout_titleTextEllipsize, -1);
            if (i14 == 0) {
                truncateAt = TextUtils.TruncateAt.START;
            } else if (i14 == 1) {
                truncateAt = TextUtils.TruncateAt.MIDDLE;
            } else if (i14 != 3) {
                truncateAt = TextUtils.TruncateAt.END;
            } else {
                truncateAt = TextUtils.TruncateAt.MARQUEE;
            }
            setTitleEllipsize(truncateAt);
        }
        if (typedArrayD.hasValue(R$styleable.CollapsingToolbarLayout_expandedTitleTextColor) && cVar.o != (colorStateListA2 = x2.d.a(context2, typedArrayD, R$styleable.CollapsingToolbarLayout_expandedTitleTextColor))) {
            cVar.o = colorStateListA2;
            cVar.l(false);
        }
        if (typedArrayD.hasValue(R$styleable.CollapsingToolbarLayout_collapsedTitleTextColor)) {
            cVar.r(x2.d.a(context2, typedArrayD, R$styleable.CollapsingToolbarLayout_collapsedTitleTextColor));
        }
        this.I = typedArrayD.getDimensionPixelSize(R$styleable.CollapsingToolbarLayout_scrimVisibleHeightTrigger, -1);
        if (typedArrayD.hasValue(R$styleable.CollapsingToolbarLayout_titleMaxLines)) {
            cVar.v(typedArrayD.getInt(R$styleable.CollapsingToolbarLayout_titleMaxLines, 1));
        } else if (typedArrayD.hasValue(R$styleable.CollapsingToolbarLayout_maxLines)) {
            cVar.v(typedArrayD.getInt(R$styleable.CollapsingToolbarLayout_maxLines, 1));
        }
        if (typedArrayD.hasValue(R$styleable.CollapsingToolbarLayout_titlePositionInterpolator)) {
            cVar.W = AnimationUtils.loadInterpolator(context2, typedArrayD.getResourceId(R$styleable.CollapsingToolbarLayout_titlePositionInterpolator, 0));
            cVar.l(false);
        }
        s2.c cVar2 = new s2.c(this);
        this.f1096v = cVar2;
        cVar2.X = decelerateInterpolator;
        cVar2.l(false);
        cVar2.K = false;
        if (typedArrayD.hasValue(R$styleable.CollapsingToolbarLayout_subtitle)) {
            setSubtitle(typedArrayD.getText(R$styleable.CollapsingToolbarLayout_subtitle));
        }
        cVar2.x(i12);
        cVar2.s(i13);
        cVar2.w(R.style.TextAppearance_AppCompat_Headline);
        cVar2.q(R.style.TextAppearance_AppCompat_Widget_ActionBar_Subtitle);
        if (typedArrayD.hasValue(R$styleable.CollapsingToolbarLayout_expandedSubtitleTextAppearance)) {
            cVar2.w(typedArrayD.getResourceId(R$styleable.CollapsingToolbarLayout_expandedSubtitleTextAppearance, 0));
        }
        if (typedArrayD.hasValue(R$styleable.CollapsingToolbarLayout_collapsedSubtitleTextAppearance)) {
            cVar2.q(typedArrayD.getResourceId(R$styleable.CollapsingToolbarLayout_collapsedSubtitleTextAppearance, 0));
        }
        if (typedArrayD.hasValue(R$styleable.CollapsingToolbarLayout_expandedSubtitleTextColor) && cVar2.o != (colorStateListA = x2.d.a(context2, typedArrayD, R$styleable.CollapsingToolbarLayout_expandedSubtitleTextColor))) {
            cVar2.o = colorStateListA;
            cVar2.l(false);
        }
        if (typedArrayD.hasValue(R$styleable.CollapsingToolbarLayout_collapsedSubtitleTextColor)) {
            cVar2.r(x2.d.a(context2, typedArrayD, R$styleable.CollapsingToolbarLayout_collapsedSubtitleTextColor));
        }
        if (typedArrayD.hasValue(R$styleable.CollapsingToolbarLayout_subtitleMaxLines)) {
            cVar2.v(typedArrayD.getInt(R$styleable.CollapsingToolbarLayout_subtitleMaxLines, 1));
        }
        if (typedArrayD.hasValue(R$styleable.CollapsingToolbarLayout_titlePositionInterpolator)) {
            cVar2.W = AnimationUtils.loadInterpolator(context2, typedArrayD.getResourceId(R$styleable.CollapsingToolbarLayout_titlePositionInterpolator, 0));
            cVar2.l(false);
        }
        this.F = typedArrayD.getInt(R$styleable.CollapsingToolbarLayout_scrimAnimationDuration, 600);
        this.G = p9.a.H(context2, R$attr.motionEasingStandardInterpolator, y1.a.c);
        this.H = p9.a.H(context2, R$attr.motionEasingStandardInterpolator, y1.a.d);
        setContentScrim(typedArrayD.getDrawable(R$styleable.CollapsingToolbarLayout_contentScrim));
        setStatusBarScrim(typedArrayD.getDrawable(R$styleable.CollapsingToolbarLayout_statusBarScrim));
        setTitleCollapseMode(typedArrayD.getInt(R$styleable.CollapsingToolbarLayout_titleCollapseMode, 0));
        this.k = typedArrayD.getResourceId(R$styleable.CollapsingToolbarLayout_toolbarId, -1);
        this.P = typedArrayD.getBoolean(R$styleable.CollapsingToolbarLayout_forceApplySystemWindowInsetTop, false);
        this.S = typedArrayD.getBoolean(R$styleable.CollapsingToolbarLayout_extraMultilineHeightEnabled, false);
        typedArrayD.recycle();
        setWillNotDraw(false);
        ViewCompat.setOnApplyWindowInsetsListener(this, new z(this, 2));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new a(layoutParams);
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class a extends FrameLayout.LayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f1101a;
        public final float b;

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1101a = 0;
            this.b = 0.5f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.CollapsingToolbarLayout_Layout);
            this.f1101a = typedArrayObtainStyledAttributes.getInt(R$styleable.CollapsingToolbarLayout_Layout_layout_collapseMode, 0);
            this.b = typedArrayObtainStyledAttributes.getFloat(R$styleable.CollapsingToolbarLayout_Layout_layout_collapseParallaxMultiplier, 0.5f);
            typedArrayObtainStyledAttributes.recycle();
        }

        public a(int i10, int i11) {
            super(i10, i11);
            this.f1101a = 0;
            this.b = 0.5f;
        }

        public a(int i10, int i11, int i12) {
            super(i10, i11, i12);
            this.f1101a = 0;
            this.b = 0.5f;
        }

        public a(@NonNull ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1101a = 0;
            this.b = 0.5f;
        }

        public a(@NonNull ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f1101a = 0;
            this.b = 0.5f;
        }

        public a(@NonNull FrameLayout.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1101a = 0;
            this.b = 0.5f;
        }

        public a(@NonNull a aVar) {
            super((FrameLayout.LayoutParams) aVar);
            this.f1101a = 0;
            this.b = 0.5f;
            this.f1101a = aVar.f1101a;
            this.b = aVar.b;
        }
    }
}
