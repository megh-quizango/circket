package com.google.android.material.tabs;

import android.R;
import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.BoolRes;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.Dimension;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.TooltipCompat;
import androidx.compose.animation.core.AnimationConstants;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.util.Pools;
import androidx.core.view.GravityCompat;
import androidx.core.view.PointerIconCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.widget.TextViewCompat;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$layout;
import com.google.android.material.R$string;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import e8.i;
import f3.e;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import s2.i0;
import s2.o0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
@ViewPager.DecorView
public class TabLayout extends HorizontalScrollView {

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final int f1338j0 = R$style.Widget_Design_TabLayout;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final Pools.SynchronizedPool f1339k0 = new Pools.SynchronizedPool(16);
    public final float A;
    public final float B;
    public final float C;
    public final int D;
    public int E;
    public final int F;
    public final int G;
    public final int H;
    public final int I;
    public int J;
    public final int K;
    public int L;
    public int M;
    public boolean N;
    public boolean O;
    public int P;
    public int Q;
    public boolean R;
    public com.google.android.material.tabs.a S;
    public final TimeInterpolator T;
    public com.google.android.material.tabs.b U;
    public final ArrayList V;
    public d W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public ValueAnimator f1340a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public ViewPager f1341b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public PagerAdapter f1342c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public i f1343d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public b f1344e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public f3.c f1345f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f1346g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public int f1347h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final Pools.SimplePool f1348i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1349j;
    public final ArrayList k;
    public a l;
    public final e m;
    public final int n;
    public final int o;
    public final int p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f1350q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f1351r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f1352s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f1353t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ColorStateList f1354u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ColorStateList f1355v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ColorStateList f1356w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Drawable f1357x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f1358y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final PorterDuff.Mode f1359z;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Drawable f1360a;
        public CharSequence b;
        public CharSequence c;
        public int d = -1;
        public View e;
        public TabLayout f;
        public c g;

        public final void a() {
            c cVar = this.g;
            if (cVar != null) {
                cVar.d();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class b implements ViewPager.OnPageChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference f1361a;
        public int b;
        public int c;

        public b(TabLayout tabLayout) {
            this.f1361a = new WeakReference(tabLayout);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageScrollStateChanged(int i10) {
            this.b = this.c;
            this.c = i10;
            TabLayout tabLayout = (TabLayout) this.f1361a.get();
            if (tabLayout != null) {
                tabLayout.f1347h0 = this.c;
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageScrolled(int i10, float f, int i11) {
            boolean z10;
            TabLayout tabLayout = (TabLayout) this.f1361a.get();
            if (tabLayout != null) {
                int i12 = this.c;
                boolean z11 = true;
                if (i12 != 2 || this.b == 1) {
                    z10 = true;
                } else {
                    z10 = true;
                    z11 = false;
                }
                if (i12 == 2 && this.b == 0) {
                    z10 = false;
                }
                tabLayout.m(i10, f, z11, z10, false);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageSelected(int i10) {
            TabLayout tabLayout = (TabLayout) this.f1361a.get();
            if (tabLayout == null || tabLayout.getSelectedTabPosition() == i10 || i10 >= tabLayout.getTabCount()) {
                return;
            }
            int i11 = this.c;
            tabLayout.k(tabLayout.h(i10), i11 == 0 || (i11 == 2 && this.b == 0));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public final class c extends LinearLayout {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public static final /* synthetic */ int f1362u = 0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public a f1363j;
        public TextView k;
        public ImageView l;
        public View m;
        public a2.a n;
        public View o;
        public TextView p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public ImageView f1364q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public Drawable f1365r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f1366s;

        public c(@NonNull Context context) {
            super(context);
            this.f1366s = 2;
            e(context);
            setPaddingRelative(TabLayout.this.n, TabLayout.this.o, TabLayout.this.p, TabLayout.this.f1350q);
            setGravity(17);
            setOrientation(!TabLayout.this.N ? 1 : 0);
            setClickable(true);
            ViewCompat.setPointerIcon(this, PointerIconCompat.getSystemIcon(getContext(), 1002));
        }

        @Nullable
        private a2.a getBadge() {
            return this.n;
        }

        @NonNull
        private a2.a getOrCreateBadge() {
            if (this.n == null) {
                this.n = new a2.a(getContext(), null);
            }
            b();
            a2.a aVar = this.n;
            if (aVar != null) {
                return aVar;
            }
            throw new IllegalStateException("Unable to create badge");
        }

        public final void a() {
            if (this.n != null) {
                setClipChildren(true);
                setClipToPadding(true);
                ViewGroup viewGroup = (ViewGroup) getParent();
                if (viewGroup != null) {
                    viewGroup.setClipChildren(true);
                    viewGroup.setClipToPadding(true);
                }
                View view = this.m;
                if (view != null) {
                    a2.a aVar = this.n;
                    if (aVar != null) {
                        if (aVar.e() != null) {
                            aVar.e().setForeground(null);
                        } else {
                            view.getOverlay().remove(aVar);
                        }
                    }
                    this.m = null;
                }
            }
        }

        public final void b() {
            a aVar;
            if (this.n != null) {
                if (this.o != null) {
                    a();
                    return;
                }
                ImageView imageView = this.l;
                if (imageView != null && (aVar = this.f1363j) != null && aVar.f1360a != null) {
                    if (this.m == imageView) {
                        c(imageView);
                        return;
                    }
                    a();
                    ImageView imageView2 = this.l;
                    if (this.n == null || imageView2 == null) {
                        return;
                    }
                    setClipChildren(false);
                    setClipToPadding(false);
                    ViewGroup viewGroup = (ViewGroup) getParent();
                    if (viewGroup != null) {
                        viewGroup.setClipChildren(false);
                        viewGroup.setClipToPadding(false);
                    }
                    a2.a aVar2 = this.n;
                    Rect rect = new Rect();
                    imageView2.getDrawingRect(rect);
                    aVar2.setBounds(rect);
                    aVar2.j(imageView2, null);
                    if (aVar2.e() != null) {
                        aVar2.e().setForeground(aVar2);
                    } else {
                        imageView2.getOverlay().add(aVar2);
                    }
                    this.m = imageView2;
                    return;
                }
                TextView textView = this.k;
                if (textView == null || this.f1363j == null) {
                    a();
                    return;
                }
                if (this.m == textView) {
                    c(textView);
                    return;
                }
                a();
                TextView textView2 = this.k;
                if (this.n == null || textView2 == null) {
                    return;
                }
                setClipChildren(false);
                setClipToPadding(false);
                ViewGroup viewGroup2 = (ViewGroup) getParent();
                if (viewGroup2 != null) {
                    viewGroup2.setClipChildren(false);
                    viewGroup2.setClipToPadding(false);
                }
                a2.a aVar3 = this.n;
                Rect rect2 = new Rect();
                textView2.getDrawingRect(rect2);
                aVar3.setBounds(rect2);
                aVar3.j(textView2, null);
                if (aVar3.e() != null) {
                    aVar3.e().setForeground(aVar3);
                } else {
                    textView2.getOverlay().add(aVar3);
                }
                this.m = textView2;
            }
        }

        public final void c(View view) {
            a2.a aVar = this.n;
            if (aVar == null || view != this.m) {
                return;
            }
            Rect rect = new Rect();
            view.getDrawingRect(rect);
            aVar.setBounds(rect);
            aVar.j(view, null);
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0020  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void d() {
            /*
                r3 = this;
                r3.f()
                com.google.android.material.tabs.TabLayout$a r0 = r3.f1363j
                if (r0 == 0) goto L20
                com.google.android.material.tabs.TabLayout r1 = r0.f
                if (r1 == 0) goto L18
                int r1 = r1.getSelectedTabPosition()
                r2 = -1
                if (r1 == r2) goto L20
                int r0 = r0.d
                if (r1 != r0) goto L20
                r0 = 1
                goto L21
            L18:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.String r1 = "Tab not attached to a TabLayout"
                r0.<init>(r1)
                throw r0
            L20:
                r0 = 0
            L21:
                r3.setSelected(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.tabs.TabLayout.c.d():void");
        }

        @Override // android.view.ViewGroup, android.view.View
        public final void drawableStateChanged() {
            super.drawableStateChanged();
            int[] drawableState = getDrawableState();
            Drawable drawable = this.f1365r;
            if ((drawable == null || !drawable.isStateful()) ? false : this.f1365r.setState(drawableState)) {
                invalidate();
                TabLayout.this.invalidate();
            }
        }

        public final void e(Context context) {
            TabLayout tabLayout = TabLayout.this;
            int i10 = tabLayout.D;
            if (i10 != 0) {
                Drawable drawable = AppCompatResources.getDrawable(context, i10);
                this.f1365r = drawable;
                if (drawable != null && drawable.isStateful()) {
                    this.f1365r.setState(getDrawableState());
                }
            } else {
                this.f1365r = null;
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(0);
            Drawable rippleDrawable = gradientDrawable;
            if (tabLayout.f1356w != null) {
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setCornerRadius(1.0E-5f);
                gradientDrawable2.setColor(-1);
                ColorStateList colorStateListA = y2.a.a(tabLayout.f1356w);
                boolean z10 = tabLayout.R;
                GradientDrawable gradientDrawable3 = gradientDrawable;
                if (z10) {
                    gradientDrawable3 = null;
                }
                rippleDrawable = new RippleDrawable(colorStateListA, gradientDrawable3, z10 ? null : gradientDrawable2);
            }
            setBackground(rippleDrawable);
            tabLayout.invalidate();
        }

        public final void f() {
            int i10;
            ViewParent parent;
            a aVar = this.f1363j;
            View view = aVar != null ? aVar.e : null;
            if (view != null) {
                ViewParent parent2 = view.getParent();
                if (parent2 != this) {
                    if (parent2 != null) {
                        ((ViewGroup) parent2).removeView(view);
                    }
                    View view2 = this.o;
                    if (view2 != null && (parent = view2.getParent()) != null) {
                        ((ViewGroup) parent).removeView(this.o);
                    }
                    addView(view);
                }
                this.o = view;
                TextView textView = this.k;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.l;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.l.setImageDrawable(null);
                }
                TextView textView2 = (TextView) view.findViewById(R.id.text1);
                this.p = textView2;
                if (textView2 != null) {
                    this.f1366s = textView2.getMaxLines();
                }
                this.f1364q = (ImageView) view.findViewById(R.id.icon);
            } else {
                View view3 = this.o;
                if (view3 != null) {
                    removeView(view3);
                    this.o = null;
                }
                this.p = null;
                this.f1364q = null;
            }
            if (this.o == null) {
                if (this.l == null) {
                    ImageView imageView2 = (ImageView) LayoutInflater.from(getContext()).inflate(R$layout.design_layout_tab_icon, (ViewGroup) this, false);
                    this.l = imageView2;
                    addView(imageView2, 0);
                }
                if (this.k == null) {
                    TextView textView3 = (TextView) LayoutInflater.from(getContext()).inflate(R$layout.design_layout_tab_text, (ViewGroup) this, false);
                    this.k = textView3;
                    addView(textView3);
                    this.f1366s = this.k.getMaxLines();
                }
                TextView textView4 = this.k;
                TabLayout tabLayout = TabLayout.this;
                TextViewCompat.setTextAppearance(textView4, tabLayout.f1351r);
                if (!isSelected() || (i10 = tabLayout.f1353t) == -1) {
                    TextViewCompat.setTextAppearance(this.k, tabLayout.f1352s);
                } else {
                    TextViewCompat.setTextAppearance(this.k, i10);
                }
                ColorStateList colorStateList = tabLayout.f1354u;
                if (colorStateList != null) {
                    this.k.setTextColor(colorStateList);
                }
                g(this.k, this.l, true);
                b();
                ImageView imageView3 = this.l;
                if (imageView3 != null) {
                    imageView3.addOnLayoutChangeListener(new com.google.android.material.tabs.d(this, imageView3));
                }
                TextView textView5 = this.k;
                if (textView5 != null) {
                    textView5.addOnLayoutChangeListener(new com.google.android.material.tabs.d(this, textView5));
                }
            } else {
                TextView textView6 = this.p;
                if (textView6 != null || this.f1364q != null) {
                    g(textView6, this.f1364q, false);
                }
            }
            if (aVar == null || TextUtils.isEmpty(aVar.c)) {
                return;
            }
            setContentDescription(aVar.c);
        }

        public final void g(TextView textView, ImageView imageView, boolean z10) {
            boolean z11;
            Drawable drawable;
            a aVar = this.f1363j;
            Drawable drawableMutate = (aVar == null || (drawable = aVar.f1360a) == null) ? null : DrawableCompat.wrap(drawable).mutate();
            TabLayout tabLayout = TabLayout.this;
            if (drawableMutate != null) {
                drawableMutate.setTintList(tabLayout.f1355v);
                PorterDuff.Mode mode = tabLayout.f1359z;
                if (mode != null) {
                    drawableMutate.setTintMode(mode);
                }
            }
            a aVar2 = this.f1363j;
            CharSequence charSequence = aVar2 != null ? aVar2.b : null;
            if (imageView != null) {
                if (drawableMutate != null) {
                    imageView.setImageDrawable(drawableMutate);
                    imageView.setVisibility(0);
                    setVisibility(0);
                } else {
                    imageView.setVisibility(8);
                    imageView.setImageDrawable(null);
                }
            }
            boolean zIsEmpty = TextUtils.isEmpty(charSequence);
            if (textView != null) {
                if (zIsEmpty) {
                    z11 = false;
                } else {
                    this.f1363j.getClass();
                    z11 = true;
                }
                textView.setText(!zIsEmpty ? charSequence : null);
                textView.setVisibility(z11 ? 0 : 8);
                if (!zIsEmpty) {
                    setVisibility(0);
                }
            } else {
                z11 = false;
            }
            if (z10 && imageView != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                int iC = (z11 && imageView.getVisibility() == 0) ? (int) o0.c(getContext(), 8) : 0;
                if (tabLayout.N) {
                    if (iC != marginLayoutParams.getMarginEnd()) {
                        marginLayoutParams.setMarginEnd(iC);
                        marginLayoutParams.bottomMargin = 0;
                        imageView.setLayoutParams(marginLayoutParams);
                        imageView.requestLayout();
                    }
                } else if (iC != marginLayoutParams.bottomMargin) {
                    marginLayoutParams.bottomMargin = iC;
                    marginLayoutParams.setMarginEnd(0);
                    imageView.setLayoutParams(marginLayoutParams);
                    imageView.requestLayout();
                }
            }
            a aVar3 = this.f1363j;
            CharSequence charSequence2 = aVar3 != null ? aVar3.c : null;
            if (zIsEmpty) {
                charSequence = charSequence2;
            }
            TooltipCompat.setTooltipText(this, charSequence);
        }

        public int getContentHeight() {
            View[] viewArr = {this.k, this.l, this.o};
            int iMax = 0;
            int iMin = 0;
            boolean z10 = false;
            for (int i10 = 0; i10 < 3; i10++) {
                View view = viewArr[i10];
                if (view != null && view.getVisibility() == 0) {
                    iMin = z10 ? Math.min(iMin, view.getTop()) : view.getTop();
                    iMax = z10 ? Math.max(iMax, view.getBottom()) : view.getBottom();
                    z10 = true;
                }
            }
            return iMax - iMin;
        }

        public int getContentWidth() {
            View[] viewArr = {this.k, this.l, this.o};
            int iMax = 0;
            int iMin = 0;
            boolean z10 = false;
            for (int i10 = 0; i10 < 3; i10++) {
                View view = viewArr[i10];
                if (view != null && view.getVisibility() == 0) {
                    iMin = z10 ? Math.min(iMin, view.getLeft()) : view.getLeft();
                    iMax = z10 ? Math.max(iMax, view.getRight()) : view.getRight();
                    z10 = true;
                }
            }
            return iMax - iMin;
        }

        @Nullable
        public a getTab() {
            return this.f1363j;
        }

        @Override // android.view.View
        public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            AccessibilityNodeInfoCompat accessibilityNodeInfoCompatWrap = AccessibilityNodeInfoCompat.wrap(accessibilityNodeInfo);
            a2.a aVar = this.n;
            if (aVar != null && aVar.isVisible()) {
                accessibilityNodeInfoCompatWrap.setContentDescription(this.n.d());
            }
            accessibilityNodeInfoCompatWrap.setCollectionItemInfo(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(0, 1, this.f1363j.d, 1, false, isSelected()));
            if (isSelected()) {
                accessibilityNodeInfoCompatWrap.setClickable(false);
                accessibilityNodeInfoCompatWrap.removeAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK);
            }
            accessibilityNodeInfoCompatWrap.setRoleDescription(getResources().getString(R$string.item_view_role_description));
        }

        @Override // android.widget.LinearLayout, android.view.View
        public final void onMeasure(int i10, int i11) {
            int size = View.MeasureSpec.getSize(i10);
            int mode = View.MeasureSpec.getMode(i10);
            TabLayout tabLayout = TabLayout.this;
            int tabMaxWidth = tabLayout.getTabMaxWidth();
            if (tabMaxWidth > 0 && (mode == 0 || size > tabMaxWidth)) {
                i10 = View.MeasureSpec.makeMeasureSpec(tabLayout.E, Integer.MIN_VALUE);
            }
            super.onMeasure(i10, i11);
            if (this.k != null) {
                float f = tabLayout.A;
                if (isSelected() && tabLayout.f1353t != -1) {
                    f = tabLayout.B;
                }
                int i12 = this.f1366s;
                ImageView imageView = this.l;
                if (imageView == null || imageView.getVisibility() != 0) {
                    TextView textView = this.k;
                    if (textView != null && textView.getLineCount() > 1) {
                        f = tabLayout.C;
                    }
                } else {
                    i12 = 1;
                }
                float textSize = this.k.getTextSize();
                int lineCount = this.k.getLineCount();
                int maxLines = this.k.getMaxLines();
                if (f != textSize || (maxLines >= 0 && i12 != maxLines)) {
                    if (tabLayout.M == 1 && f > textSize && lineCount == 1) {
                        Layout layout = this.k.getLayout();
                        if (layout == null) {
                            return;
                        }
                        if ((f / layout.getPaint().getTextSize()) * layout.getLineWidth(0) > (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) {
                            return;
                        }
                    }
                    this.k.setTextSize(0, f);
                    this.k.setMaxLines(i12);
                    super.onMeasure(i10, i11);
                }
            }
        }

        @Override // android.view.View
        public final boolean performClick() {
            boolean zPerformClick = super.performClick();
            if (this.f1363j == null) {
                return zPerformClick;
            }
            if (!zPerformClick) {
                playSoundEffect(0);
            }
            a aVar = this.f1363j;
            TabLayout tabLayout = aVar.f;
            if (tabLayout == null) {
                throw new IllegalArgumentException("Tab not attached to a TabLayout");
            }
            tabLayout.k(aVar, true);
            return true;
        }

        @Override // android.view.View
        public void setSelected(boolean z10) {
            isSelected();
            super.setSelected(z10);
            TextView textView = this.k;
            if (textView != null) {
                textView.setSelected(z10);
            }
            ImageView imageView = this.l;
            if (imageView != null) {
                imageView.setSelected(z10);
            }
            View view = this.o;
            if (view != null) {
                view.setSelected(z10);
            }
        }

        public void setTab(@Nullable a aVar) {
            if (aVar != this.f1363j) {
                this.f1363j = aVar;
                d();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class d implements com.google.android.material.tabs.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ViewPager f1368a;

        public d(ViewPager viewPager) {
            this.f1368a = viewPager;
        }
    }

    public TabLayout(@NonNull Context context) {
        this(context, null);
    }

    public static ColorStateList f(int i10, int i11) {
        return new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{i11, i10});
    }

    @Dimension(unit = 0)
    private int getDefaultHeight() {
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            a aVar = (a) arrayList.get(i10);
            if (aVar != null && aVar.f1360a != null && !TextUtils.isEmpty(aVar.b)) {
                return !this.N ? 72 : 48;
            }
        }
        return 48;
    }

    private int getTabMinWidth() {
        int i10 = this.F;
        if (i10 != -1) {
            return i10;
        }
        int i11 = this.M;
        if (i11 == 0 || i11 == 2) {
            return this.H;
        }
        return 0;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.m.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    private void setSelectedTabView(int i10) {
        e eVar = this.m;
        int childCount = eVar.getChildCount();
        if (i10 < childCount) {
            int i11 = 0;
            while (i11 < childCount) {
                View childAt = eVar.getChildAt(i11);
                if ((i11 != i10 || childAt.isSelected()) && (i11 == i10 || !childAt.isSelected())) {
                    childAt.setSelected(i11 == i10);
                    childAt.setActivated(i11 == i10);
                } else {
                    childAt.setSelected(i11 == i10);
                    childAt.setActivated(i11 == i10);
                    if (childAt instanceof c) {
                        ((c) childAt).f();
                    }
                }
                i11++;
            }
        }
    }

    public final void a(a aVar, boolean z10) {
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        if (aVar.f != this) {
            throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
        }
        aVar.d = size;
        arrayList.add(size, aVar);
        int size2 = arrayList.size();
        int i10 = -1;
        for (int i11 = size + 1; i11 < size2; i11++) {
            if (((a) arrayList.get(i11)).d == this.f1349j) {
                i10 = i11;
            }
            ((a) arrayList.get(i11)).d = i11;
        }
        this.f1349j = i10;
        c cVar = aVar.g;
        cVar.setSelected(false);
        cVar.setActivated(false);
        int i12 = aVar.d;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        if (this.M == 1 && this.J == 0) {
            layoutParams.width = 0;
            layoutParams.weight = 1.0f;
        } else {
            layoutParams.width = -2;
            layoutParams.weight = 0.0f;
        }
        this.m.addView(cVar, i12, layoutParams);
        if (z10) {
            TabLayout tabLayout = aVar.f;
            if (tabLayout == null) {
                throw new IllegalArgumentException("Tab not attached to a TabLayout");
            }
            tabLayout.k(aVar, true);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view) {
        b(view);
    }

    public final void b(View view) {
        if (!(view instanceof f3.b)) {
            throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
        }
        f3.b bVar = (f3.b) view;
        a aVarI = i();
        CharSequence charSequence = bVar.f2010j;
        if (charSequence != null) {
            if (TextUtils.isEmpty(aVarI.c) && !TextUtils.isEmpty(charSequence)) {
                aVarI.g.setContentDescription(charSequence);
            }
            aVarI.b = charSequence;
            aVarI.a();
        }
        Drawable drawable = bVar.k;
        if (drawable != null) {
            aVarI.f1360a = drawable;
            TabLayout tabLayout = aVarI.f;
            if (tabLayout.J == 1 || tabLayout.M == 2) {
                tabLayout.o(true);
            }
            aVarI.a();
        }
        int i10 = bVar.l;
        if (i10 != 0) {
            aVarI.e = LayoutInflater.from(aVarI.g.getContext()).inflate(i10, (ViewGroup) aVarI.g, false);
            aVarI.a();
        }
        if (!TextUtils.isEmpty(bVar.getContentDescription())) {
            aVarI.c = bVar.getContentDescription();
            aVarI.a();
        }
        a(aVarI, this.k.isEmpty());
    }

    public final void c(int i10) {
        if (i10 == -1) {
            return;
        }
        if (getWindowToken() != null && isLaidOut()) {
            e eVar = this.m;
            int childCount = eVar.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                if (eVar.getChildAt(i11).getWidth() > 0) {
                }
            }
            int scrollX = getScrollX();
            int iE = e(0.0f, i10);
            if (scrollX != iE) {
                g();
                this.f1340a0.setIntValues(scrollX, iE);
                this.f1340a0.start();
            }
            ValueAnimator valueAnimator = eVar.f2013j;
            if (valueAnimator != null && valueAnimator.isRunning() && eVar.k.f1349j != i10) {
                eVar.f2013j.cancel();
            }
            eVar.d(i10, this.K, true);
            return;
        }
        m(i10, 0.0f, true, true, true);
    }

    public final void d() {
        int i10 = this.M;
        int iMax = (i10 == 0 || i10 == 2) ? Math.max(0, this.I - this.n) : 0;
        e eVar = this.m;
        eVar.setPaddingRelative(iMax, 0, 0, 0);
        int i11 = this.M;
        if (i11 == 0) {
            int i12 = this.J;
            if (i12 == 0) {
                Log.w("TabLayout", "MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead");
            } else if (i12 == 1) {
                eVar.setGravity(1);
            } else if (i12 == 2) {
            }
            eVar.setGravity(GravityCompat.START);
        } else if (i11 == 1 || i11 == 2) {
            if (this.J == 2) {
                Log.w("TabLayout", "GRAVITY_START is not supported with the current tab mode, GRAVITY_CENTER will be used instead");
            }
            eVar.setGravity(1);
        }
        o(true);
    }

    public final int e(float f, int i10) {
        e eVar;
        View childAt;
        int i11 = this.M;
        if ((i11 != 0 && i11 != 2) || (childAt = (eVar = this.m).getChildAt(i10)) == null) {
            return 0;
        }
        int i12 = i10 + 1;
        View childAt2 = i12 < eVar.getChildCount() ? eVar.getChildAt(i12) : null;
        int width = childAt.getWidth();
        int width2 = childAt2 != null ? childAt2.getWidth() : 0;
        int left = ((width / 2) + childAt.getLeft()) - (getWidth() / 2);
        int i13 = (int) ((width + width2) * 0.5f * f);
        return getLayoutDirection() == 0 ? left + i13 : left - i13;
    }

    public final void g() {
        if (this.f1340a0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f1340a0 = valueAnimator;
            valueAnimator.setInterpolator(this.T);
            this.f1340a0.setDuration(this.K);
            this.f1340a0.addUpdateListener(new com.facebook.shimmer.e(this, 2));
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    public int getSelectedTabPosition() {
        a aVar = this.l;
        if (aVar != null) {
            return aVar.d;
        }
        return -1;
    }

    public int getTabCount() {
        return this.k.size();
    }

    public int getTabGravity() {
        return this.J;
    }

    @Nullable
    public ColorStateList getTabIconTint() {
        return this.f1355v;
    }

    public int getTabIndicatorAnimationMode() {
        return this.Q;
    }

    public int getTabIndicatorGravity() {
        return this.L;
    }

    public int getTabMaxWidth() {
        return this.E;
    }

    public int getTabMode() {
        return this.M;
    }

    @Nullable
    public ColorStateList getTabRippleColor() {
        return this.f1356w;
    }

    @NonNull
    public Drawable getTabSelectedIndicator() {
        return this.f1357x;
    }

    @Nullable
    public ColorStateList getTabTextColors() {
        return this.f1354u;
    }

    public final a h(int i10) {
        if (i10 < 0 || i10 >= getTabCount()) {
            return null;
        }
        return (a) this.k.get(i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final a i() {
        a aVar = (a) f1339k0.acquire();
        if (aVar == null) {
            aVar = new a();
        }
        aVar.f = this;
        Pools.SimplePool simplePool = this.f1348i0;
        c cVar = simplePool != null ? (c) simplePool.acquire() : null;
        if (cVar == null) {
            cVar = new c(getContext());
        }
        cVar.setTab(aVar);
        cVar.setFocusable(true);
        cVar.setMinimumWidth(getTabMinWidth());
        if (TextUtils.isEmpty(aVar.c)) {
            cVar.setContentDescription(aVar.b);
        } else {
            cVar.setContentDescription(aVar.c);
        }
        aVar.g = cVar;
        return aVar;
    }

    public final void j() {
        int currentItem;
        e eVar = this.m;
        for (int childCount = eVar.getChildCount() - 1; childCount >= 0; childCount--) {
            c cVar = (c) eVar.getChildAt(childCount);
            eVar.removeViewAt(childCount);
            if (cVar != null) {
                cVar.setTab(null);
                cVar.setSelected(false);
                this.f1348i0.release(cVar);
            }
            requestLayout();
        }
        Iterator it = this.k.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            it.remove();
            aVar.f = null;
            aVar.g = null;
            aVar.f1360a = null;
            aVar.b = null;
            aVar.c = null;
            aVar.d = -1;
            aVar.e = null;
            f1339k0.release(aVar);
        }
        this.l = null;
        PagerAdapter pagerAdapter = this.f1342c0;
        if (pagerAdapter != null) {
            int count = pagerAdapter.getCount();
            for (int i10 = 0; i10 < count; i10++) {
                a aVarI = i();
                CharSequence pageTitle = this.f1342c0.getPageTitle(i10);
                if (TextUtils.isEmpty(aVarI.c) && !TextUtils.isEmpty(pageTitle)) {
                    aVarI.g.setContentDescription(pageTitle);
                }
                aVarI.b = pageTitle;
                aVarI.a();
                a(aVarI, false);
            }
            ViewPager viewPager = this.f1341b0;
            if (viewPager == null || count <= 0 || (currentItem = viewPager.getCurrentItem()) == getSelectedTabPosition() || currentItem >= getTabCount()) {
                return;
            }
            k(h(currentItem), true);
        }
    }

    public final void k(a aVar, boolean z10) {
        TabLayout tabLayout;
        a aVar2 = this.l;
        ArrayList arrayList = this.V;
        if (aVar2 == aVar) {
            if (aVar2 != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ((com.google.android.material.tabs.b) arrayList.get(size)).getClass();
                }
                c(aVar.d);
                return;
            }
            return;
        }
        int i10 = aVar != null ? aVar.d : -1;
        if (z10) {
            if ((aVar2 == null || aVar2.d == -1) && i10 != -1) {
                tabLayout = this;
                tabLayout.m(i10, 0.0f, true, true, true);
            } else {
                tabLayout = this;
                c(i10);
            }
            if (i10 != -1) {
                setSelectedTabView(i10);
            }
        } else {
            tabLayout = this;
        }
        tabLayout.l = aVar;
        if (aVar2 != null && aVar2.f != null) {
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                ((com.google.android.material.tabs.b) arrayList.get(size2)).getClass();
            }
        }
        if (aVar != null) {
            for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                ((d) ((com.google.android.material.tabs.b) arrayList.get(size3))).f1368a.setCurrentItem(aVar.d);
            }
        }
    }

    public final void l(PagerAdapter pagerAdapter, boolean z10) {
        i iVar;
        PagerAdapter pagerAdapter2 = this.f1342c0;
        if (pagerAdapter2 != null && (iVar = this.f1343d0) != null) {
            pagerAdapter2.unregisterDataSetObserver(iVar);
        }
        this.f1342c0 = pagerAdapter;
        if (z10 && pagerAdapter != null) {
            if (this.f1343d0 == null) {
                this.f1343d0 = new i(this, 1);
            }
            pagerAdapter.registerDataSetObserver(this.f1343d0);
        }
        j();
    }

    public final void m(int i10, float f, boolean z10, boolean z11, boolean z12) {
        float f8 = i10 + f;
        int iRound = Math.round(f8);
        if (iRound >= 0) {
            e eVar = this.m;
            if (iRound >= eVar.getChildCount()) {
                return;
            }
            if (z11) {
                eVar.k.f1349j = Math.round(f8);
                ValueAnimator valueAnimator = eVar.f2013j;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    eVar.f2013j.cancel();
                }
                eVar.c(eVar.getChildAt(i10), eVar.getChildAt(i10 + 1), f);
            }
            ValueAnimator valueAnimator2 = this.f1340a0;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.f1340a0.cancel();
            }
            int iE = e(f, i10);
            int scrollX = getScrollX();
            boolean z13 = (i10 < getSelectedTabPosition() && iE >= scrollX) || (i10 > getSelectedTabPosition() && iE <= scrollX) || i10 == getSelectedTabPosition();
            if (getLayoutDirection() == 1) {
                z13 = (i10 < getSelectedTabPosition() && iE <= scrollX) || (i10 > getSelectedTabPosition() && iE >= scrollX) || i10 == getSelectedTabPosition();
            }
            if (z13 || this.f1347h0 == 1 || z12) {
                if (i10 < 0) {
                    iE = 0;
                }
                scrollTo(iE, 0);
            }
            if (z10) {
                setSelectedTabView(iRound);
            }
        }
    }

    public final void n(ViewPager viewPager, boolean z10) {
        TabLayout tabLayout;
        ViewPager viewPager2 = this.f1341b0;
        if (viewPager2 != null) {
            b bVar = this.f1344e0;
            if (bVar != null) {
                viewPager2.removeOnPageChangeListener(bVar);
            }
            f3.c cVar = this.f1345f0;
            if (cVar != null) {
                this.f1341b0.removeOnAdapterChangeListener(cVar);
            }
        }
        d dVar = this.W;
        ArrayList arrayList = this.V;
        if (dVar != null) {
            arrayList.remove(dVar);
            this.W = null;
        }
        if (viewPager != null) {
            this.f1341b0 = viewPager;
            if (this.f1344e0 == null) {
                this.f1344e0 = new b(this);
            }
            b bVar2 = this.f1344e0;
            bVar2.c = 0;
            bVar2.b = 0;
            viewPager.addOnPageChangeListener(bVar2);
            d dVar2 = new d(viewPager);
            this.W = dVar2;
            if (!arrayList.contains(dVar2)) {
                arrayList.add(dVar2);
            }
            PagerAdapter adapter = viewPager.getAdapter();
            if (adapter != null) {
                l(adapter, true);
            }
            if (this.f1345f0 == null) {
                this.f1345f0 = new f3.c(this);
            }
            f3.c cVar2 = this.f1345f0;
            cVar2.f2011a = true;
            viewPager.addOnAdapterChangeListener(cVar2);
            m(viewPager.getCurrentItem(), 0.0f, true, true, true);
            tabLayout = this;
        } else {
            tabLayout = this;
            tabLayout.f1341b0 = null;
            l(null, false);
        }
        tabLayout.f1346g0 = z10;
    }

    public final void o(boolean z10) {
        int i10 = 0;
        while (true) {
            e eVar = this.m;
            if (i10 >= eVar.getChildCount()) {
                return;
            }
            View childAt = eVar.getChildAt(i10);
            childAt.setMinimumWidth(getTabMinWidth());
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            if (this.M == 1 && this.J == 0) {
                layoutParams.width = 0;
                layoutParams.weight = 1.0f;
            } else {
                layoutParams.width = -2;
                layoutParams.weight = 0.0f;
            }
            if (z10) {
                childAt.requestLayout();
            }
            i10++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.bumptech.glide.d.l0(this);
        if (this.f1341b0 == null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewPager) {
                n((ViewPager) parent, true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f1346g0) {
            setupWithViewPager(null);
            this.f1346g0 = false;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        c cVar;
        Drawable drawable;
        int i10 = 0;
        while (true) {
            e eVar = this.m;
            if (i10 >= eVar.getChildCount()) {
                super.onDraw(canvas);
                return;
            }
            View childAt = eVar.getChildAt(i10);
            if ((childAt instanceof c) && (drawable = (cVar = (c) childAt).f1365r) != null) {
                drawable.setBounds(cVar.getLeft(), cVar.getTop(), cVar.getRight(), cVar.getBottom());
                cVar.f1365r.draw(canvas);
            }
            i10++;
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        AccessibilityNodeInfoCompat.wrap(accessibilityNodeInfo).setCollectionInfo(AccessibilityNodeInfoCompat.CollectionInfoCompat.obtain(1, getTabCount(), false, 1));
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return (getTabMode() == 0 || getTabMode() == 2) && super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r7, int r8) {
        /*
            r6 = this;
            android.content.Context r0 = r6.getContext()
            int r1 = r6.getDefaultHeight()
            float r0 = s2.o0.c(r0, r1)
            int r0 = java.lang.Math.round(r0)
            int r1 = android.view.View.MeasureSpec.getMode(r8)
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = 0
            r4 = 1073741824(0x40000000, float:2.0)
            r5 = 1
            if (r1 == r2) goto L2e
            if (r1 == 0) goto L1f
            goto L41
        L1f:
            int r8 = r6.getPaddingTop()
            int r8 = r8 + r0
            int r0 = r6.getPaddingBottom()
            int r0 = r0 + r8
            int r8 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r4)
            goto L41
        L2e:
            int r1 = r6.getChildCount()
            if (r1 != r5) goto L41
            int r1 = android.view.View.MeasureSpec.getSize(r8)
            if (r1 < r0) goto L41
            android.view.View r1 = r6.getChildAt(r3)
            r1.setMinimumHeight(r0)
        L41:
            int r0 = android.view.View.MeasureSpec.getSize(r7)
            int r1 = android.view.View.MeasureSpec.getMode(r7)
            if (r1 == 0) goto L5f
            int r1 = r6.G
            if (r1 <= 0) goto L50
            goto L5d
        L50:
            float r0 = (float) r0
            android.content.Context r1 = r6.getContext()
            r2 = 56
            float r1 = s2.o0.c(r1, r2)
            float r0 = r0 - r1
            int r1 = (int) r0
        L5d:
            r6.E = r1
        L5f:
            super.onMeasure(r7, r8)
            int r7 = r6.getChildCount()
            if (r7 != r5) goto Laa
            android.view.View r7 = r6.getChildAt(r3)
            int r0 = r6.M
            if (r0 == 0) goto L82
            if (r0 == r5) goto L76
            r1 = 2
            if (r0 == r1) goto L82
            goto Laa
        L76:
            int r0 = r7.getMeasuredWidth()
            int r1 = r6.getMeasuredWidth()
            if (r0 == r1) goto L81
            goto L8c
        L81:
            return
        L82:
            int r0 = r7.getMeasuredWidth()
            int r1 = r6.getMeasuredWidth()
            if (r0 >= r1) goto Laa
        L8c:
            int r0 = r6.getPaddingTop()
            int r1 = r6.getPaddingBottom()
            int r1 = r1 + r0
            android.view.ViewGroup$LayoutParams r0 = r7.getLayoutParams()
            int r0 = r0.height
            int r8 = android.view.ViewGroup.getChildMeasureSpec(r8, r1, r0)
            int r0 = r6.getMeasuredWidth()
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r4)
            r7.measure(r0, r8)
        Laa:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.tabs.TabLayout.onMeasure(int, int):void");
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 8 || getTabMode() == 0 || getTabMode() == 2) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        com.bumptech.glide.d.j0(this, f);
    }

    public void setInlineLabel(boolean z10) {
        if (this.N == z10) {
            return;
        }
        this.N = z10;
        int i10 = 0;
        while (true) {
            e eVar = this.m;
            if (i10 >= eVar.getChildCount()) {
                d();
                return;
            }
            View childAt = eVar.getChildAt(i10);
            if (childAt instanceof c) {
                c cVar = (c) childAt;
                cVar.setOrientation(!TabLayout.this.N ? 1 : 0);
                TextView textView = cVar.p;
                if (textView == null && cVar.f1364q == null) {
                    cVar.g(cVar.k, cVar.l, true);
                } else {
                    cVar.g(textView, cVar.f1364q, false);
                }
            }
            i10++;
        }
    }

    public void setInlineLabelResource(@BoolRes int i10) {
        setInlineLabel(getResources().getBoolean(i10));
    }

    @Deprecated
    public void setOnTabSelectedListener(@Nullable com.google.android.material.tabs.c cVar) {
        setOnTabSelectedListener((com.google.android.material.tabs.b) cVar);
    }

    public void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        g();
        this.f1340a0.addListener(animatorListener);
    }

    public void setSelectedTabIndicator(@Nullable Drawable drawable) {
        if (drawable == null) {
            drawable = new GradientDrawable();
        }
        Drawable drawableMutate = DrawableCompat.wrap(drawable).mutate();
        this.f1357x = drawableMutate;
        int i10 = this.f1358y;
        if (i10 != 0) {
            drawableMutate.setTint(i10);
        } else {
            drawableMutate.setTintList(null);
        }
        int intrinsicHeight = this.P;
        if (intrinsicHeight == -1) {
            intrinsicHeight = this.f1357x.getIntrinsicHeight();
        }
        this.m.b(intrinsicHeight);
    }

    public void setSelectedTabIndicatorColor(@ColorInt int i10) {
        this.f1358y = i10;
        Drawable drawable = this.f1357x;
        if (i10 != 0) {
            drawable.setTint(i10);
        } else {
            drawable.setTintList(null);
        }
        o(false);
    }

    public void setSelectedTabIndicatorGravity(int i10) {
        if (this.L != i10) {
            this.L = i10;
            this.m.postInvalidateOnAnimation();
        }
    }

    @Deprecated
    public void setSelectedTabIndicatorHeight(int i10) {
        this.P = i10;
        this.m.b(i10);
    }

    public void setTabGravity(int i10) {
        if (this.J != i10) {
            this.J = i10;
            d();
        }
    }

    public void setTabIconTint(@Nullable ColorStateList colorStateList) {
        if (this.f1355v != colorStateList) {
            this.f1355v = colorStateList;
            ArrayList arrayList = this.k;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((a) arrayList.get(i10)).a();
            }
        }
    }

    public void setTabIconTintResource(@ColorRes int i10) {
        setTabIconTint(AppCompatResources.getColorStateList(getContext(), i10));
    }

    public void setTabIndicatorAnimationMode(int i10) {
        this.Q = i10;
        if (i10 == 0) {
            this.S = new com.google.android.material.tabs.a();
            return;
        }
        if (i10 == 1) {
            this.S = new f3.a(0);
        } else {
            if (i10 == 2) {
                this.S = new f3.a(1);
                return;
            }
            throw new IllegalArgumentException(i10 + " is not a valid TabIndicatorAnimationMode");
        }
    }

    public void setTabIndicatorFullWidth(boolean z10) {
        this.O = z10;
        int i10 = e.l;
        e eVar = this.m;
        eVar.a(eVar.k.getSelectedTabPosition());
        eVar.postInvalidateOnAnimation();
    }

    public void setTabMode(int i10) {
        if (i10 != this.M) {
            this.M = i10;
            d();
        }
    }

    public void setTabRippleColor(@Nullable ColorStateList colorStateList) {
        if (this.f1356w == colorStateList) {
            return;
        }
        this.f1356w = colorStateList;
        int i10 = 0;
        while (true) {
            e eVar = this.m;
            if (i10 >= eVar.getChildCount()) {
                return;
            }
            View childAt = eVar.getChildAt(i10);
            if (childAt instanceof c) {
                Context context = getContext();
                int i11 = c.f1362u;
                ((c) childAt).e(context);
            }
            i10++;
        }
    }

    public void setTabRippleColorResource(@ColorRes int i10) {
        setTabRippleColor(AppCompatResources.getColorStateList(getContext(), i10));
    }

    public void setTabTextColors(@Nullable ColorStateList colorStateList) {
        if (this.f1354u != colorStateList) {
            this.f1354u = colorStateList;
            ArrayList arrayList = this.k;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((a) arrayList.get(i10)).a();
            }
        }
    }

    @Deprecated
    public void setTabsFromPagerAdapter(@Nullable PagerAdapter pagerAdapter) {
        l(pagerAdapter, false);
    }

    public void setUnboundedRipple(boolean z10) {
        if (this.R == z10) {
            return;
        }
        this.R = z10;
        int i10 = 0;
        while (true) {
            e eVar = this.m;
            if (i10 >= eVar.getChildCount()) {
                return;
            }
            View childAt = eVar.getChildAt(i10);
            if (childAt instanceof c) {
                Context context = getContext();
                int i11 = c.f1362u;
                ((c) childAt).e(context);
            }
            i10++;
        }
    }

    public void setUnboundedRippleResource(@BoolRes int i10) {
        setUnboundedRipple(getResources().getBoolean(i10));
    }

    public void setupWithViewPager(@Nullable ViewPager viewPager) {
        n(viewPager, false);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return getTabScrollRange() > 0;
    }

    public TabLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.tabStyle);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view, int i10) {
        b(view);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    @Deprecated
    public void setOnTabSelectedListener(@Nullable com.google.android.material.tabs.b bVar) {
        com.google.android.material.tabs.b bVar2 = this.U;
        ArrayList arrayList = this.V;
        if (bVar2 != null) {
            arrayList.remove(bVar2);
        }
        this.U = bVar;
        if (bVar == null || arrayList.contains(bVar)) {
            return;
        }
        arrayList.add(bVar);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TabLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        int i11 = f1338j0;
        super(i3.a.a(context, attributeSet, i10, i11), attributeSet, i10);
        this.f1349j = -1;
        this.k = new ArrayList();
        this.f1353t = -1;
        this.f1358y = 0;
        this.E = Integer.MAX_VALUE;
        this.P = -1;
        this.V = new ArrayList();
        this.f1348i0 = new Pools.SimplePool(12);
        Context context2 = getContext();
        setHorizontalScrollBarEnabled(false);
        e eVar = new e(this, context2);
        this.m = eVar;
        super.addView(eVar, 0, new FrameLayout.LayoutParams(-2, -1));
        TypedArray typedArrayD = i0.d(context2, attributeSet, R$styleable.TabLayout, i10, i11, R$styleable.TabLayout_tabTextAppearance);
        ColorStateList colorStateListA = o2.c.a(getBackground());
        if (colorStateListA != null) {
            b3.i iVar = new b3.i();
            iVar.r(colorStateListA);
            iVar.n(context2);
            iVar.q(getElevation());
            setBackground(iVar);
        }
        setSelectedTabIndicator(x2.d.c(context2, typedArrayD, R$styleable.TabLayout_tabIndicator));
        setSelectedTabIndicatorColor(typedArrayD.getColor(R$styleable.TabLayout_tabIndicatorColor, 0));
        eVar.b(typedArrayD.getDimensionPixelSize(R$styleable.TabLayout_tabIndicatorHeight, -1));
        setSelectedTabIndicatorGravity(typedArrayD.getInt(R$styleable.TabLayout_tabIndicatorGravity, 0));
        setTabIndicatorAnimationMode(typedArrayD.getInt(R$styleable.TabLayout_tabIndicatorAnimationMode, 0));
        setTabIndicatorFullWidth(typedArrayD.getBoolean(R$styleable.TabLayout_tabIndicatorFullWidth, true));
        int dimensionPixelSize = typedArrayD.getDimensionPixelSize(R$styleable.TabLayout_tabPadding, 0);
        this.f1350q = dimensionPixelSize;
        this.p = dimensionPixelSize;
        this.o = dimensionPixelSize;
        this.n = dimensionPixelSize;
        this.n = typedArrayD.getDimensionPixelSize(R$styleable.TabLayout_tabPaddingStart, dimensionPixelSize);
        this.o = typedArrayD.getDimensionPixelSize(R$styleable.TabLayout_tabPaddingTop, dimensionPixelSize);
        this.p = typedArrayD.getDimensionPixelSize(R$styleable.TabLayout_tabPaddingEnd, dimensionPixelSize);
        this.f1350q = typedArrayD.getDimensionPixelSize(R$styleable.TabLayout_tabPaddingBottom, dimensionPixelSize);
        if (x2.c.b(context2, R$attr.isMaterial3Theme, false)) {
            this.f1351r = R$attr.textAppearanceTitleSmall;
        } else {
            this.f1351r = R$attr.textAppearanceButton;
        }
        int resourceId = typedArrayD.getResourceId(R$styleable.TabLayout_tabTextAppearance, R$style.TextAppearance_Design_Tab);
        this.f1352s = resourceId;
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(resourceId, androidx.appcompat.R.styleable.TextAppearance);
        try {
            this.A = typedArrayObtainStyledAttributes.getDimensionPixelSize(androidx.appcompat.R.styleable.TextAppearance_android_textSize, 0);
            this.f1354u = x2.d.a(context2, typedArrayObtainStyledAttributes, androidx.appcompat.R.styleable.TextAppearance_android_textColor);
            typedArrayObtainStyledAttributes.recycle();
            if (typedArrayD.hasValue(R$styleable.TabLayout_tabSelectedTextAppearance)) {
                this.f1353t = typedArrayD.getResourceId(R$styleable.TabLayout_tabSelectedTextAppearance, resourceId);
            }
            int i12 = this.f1353t;
            if (i12 != -1) {
                typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(i12, androidx.appcompat.R.styleable.TextAppearance);
                try {
                    this.B = typedArrayObtainStyledAttributes.getDimensionPixelSize(androidx.appcompat.R.styleable.TextAppearance_android_textSize, (int) r3);
                    ColorStateList colorStateListA2 = x2.d.a(context2, typedArrayObtainStyledAttributes, androidx.appcompat.R.styleable.TextAppearance_android_textColor);
                    if (colorStateListA2 != null) {
                        this.f1354u = f(this.f1354u.getDefaultColor(), colorStateListA2.getColorForState(new int[]{R.attr.state_selected}, colorStateListA2.getDefaultColor()));
                    }
                } finally {
                }
            }
            if (typedArrayD.hasValue(R$styleable.TabLayout_tabTextColor)) {
                this.f1354u = x2.d.a(context2, typedArrayD, R$styleable.TabLayout_tabTextColor);
            }
            if (typedArrayD.hasValue(R$styleable.TabLayout_tabSelectedTextColor)) {
                this.f1354u = f(this.f1354u.getDefaultColor(), typedArrayD.getColor(R$styleable.TabLayout_tabSelectedTextColor, 0));
            }
            this.f1355v = x2.d.a(context2, typedArrayD, R$styleable.TabLayout_tabIconTint);
            this.f1359z = o0.d(typedArrayD.getInt(R$styleable.TabLayout_tabIconTintMode, -1), null);
            this.f1356w = x2.d.a(context2, typedArrayD, R$styleable.TabLayout_tabRippleColor);
            this.K = typedArrayD.getInt(R$styleable.TabLayout_tabIndicatorAnimationDuration, AnimationConstants.DefaultDurationMillis);
            this.T = p9.a.H(context2, R$attr.motionEasingEmphasizedInterpolator, y1.a.b);
            this.F = typedArrayD.getDimensionPixelSize(R$styleable.TabLayout_tabMinWidth, -1);
            this.G = typedArrayD.getDimensionPixelSize(R$styleable.TabLayout_tabMaxWidth, -1);
            this.D = typedArrayD.getResourceId(R$styleable.TabLayout_tabBackground, 0);
            this.I = typedArrayD.getDimensionPixelSize(R$styleable.TabLayout_tabContentStart, 0);
            this.M = typedArrayD.getInt(R$styleable.TabLayout_tabMode, 1);
            this.J = typedArrayD.getInt(R$styleable.TabLayout_tabGravity, 0);
            this.N = typedArrayD.getBoolean(R$styleable.TabLayout_tabInlineLabel, false);
            this.R = typedArrayD.getBoolean(R$styleable.TabLayout_tabUnboundedRipple, false);
            typedArrayD.recycle();
            Resources resources = getResources();
            this.C = resources.getDimensionPixelSize(R$dimen.design_tab_text_size_2line);
            this.H = resources.getDimensionPixelSize(R$dimen.design_tab_scrollable_min_width);
            d();
        } finally {
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        b(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        b(view);
    }

    public void setSelectedTabIndicator(@DrawableRes int i10) {
        if (i10 != 0) {
            setSelectedTabIndicator(AppCompatResources.getDrawable(getContext(), i10));
        } else {
            setSelectedTabIndicator((Drawable) null);
        }
    }
}
