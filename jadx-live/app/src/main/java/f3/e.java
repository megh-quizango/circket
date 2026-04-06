package f3;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import com.google.android.material.tabs.TabLayout;
import s2.o0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class e extends LinearLayout {
    public static final /* synthetic */ int l = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ValueAnimator f2013j;
    public final /* synthetic */ TabLayout k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(TabLayout tabLayout, Context context) {
        super(context);
        this.k = tabLayout;
        setWillNotDraw(false);
    }

    public final void a(int i10) {
        TabLayout tabLayout = this.k;
        if (tabLayout.f1347h0 == 0 || (tabLayout.getTabSelectedIndicator().getBounds().left == -1 && tabLayout.getTabSelectedIndicator().getBounds().right == -1)) {
            View childAt = getChildAt(i10);
            com.google.android.material.tabs.a aVar = tabLayout.S;
            Drawable drawable = tabLayout.f1357x;
            aVar.getClass();
            RectF rectFA = com.google.android.material.tabs.a.a(tabLayout, childAt);
            drawable.setBounds((int) rectFA.left, drawable.getBounds().top, (int) rectFA.right, drawable.getBounds().bottom);
            tabLayout.f1349j = i10;
        }
    }

    public final void b(int i10) {
        TabLayout tabLayout = this.k;
        Rect bounds = tabLayout.f1357x.getBounds();
        tabLayout.f1357x.setBounds(bounds.left, 0, bounds.right, i10);
        requestLayout();
    }

    public final void c(View view, View view2, float f) {
        TabLayout tabLayout = this.k;
        if (view == null || view.getWidth() <= 0) {
            Drawable drawable = tabLayout.f1357x;
            drawable.setBounds(-1, drawable.getBounds().top, -1, tabLayout.f1357x.getBounds().bottom);
        } else {
            tabLayout.S.b(tabLayout, view, view2, f, tabLayout.f1357x);
        }
        postInvalidateOnAnimation();
    }

    public final void d(int i10, int i11, boolean z10) {
        TabLayout tabLayout = this.k;
        if (tabLayout.f1349j == i10) {
            return;
        }
        View childAt = getChildAt(tabLayout.getSelectedTabPosition());
        View childAt2 = getChildAt(i10);
        if (childAt2 == null) {
            a(tabLayout.getSelectedTabPosition());
            return;
        }
        tabLayout.f1349j = i10;
        d dVar = new d(this, childAt, childAt2);
        if (!z10) {
            this.f2013j.removeAllUpdateListeners();
            this.f2013j.addUpdateListener(dVar);
            return;
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        this.f2013j = valueAnimator;
        valueAnimator.setInterpolator(tabLayout.T);
        valueAnimator.setDuration(i11);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        valueAnimator.addUpdateListener(dVar);
        valueAnimator.start();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int height;
        TabLayout tabLayout = this.k;
        int iHeight = tabLayout.f1357x.getBounds().height();
        if (iHeight < 0) {
            iHeight = tabLayout.f1357x.getIntrinsicHeight();
        }
        int i10 = tabLayout.L;
        if (i10 == 0) {
            height = getHeight() - iHeight;
            iHeight = getHeight();
        } else if (i10 != 1) {
            height = 0;
            if (i10 != 2) {
                iHeight = i10 != 3 ? 0 : getHeight();
            }
        } else {
            height = (getHeight() - iHeight) / 2;
            iHeight = (getHeight() + iHeight) / 2;
        }
        if (tabLayout.f1357x.getBounds().width() > 0) {
            Rect bounds = tabLayout.f1357x.getBounds();
            tabLayout.f1357x.setBounds(bounds.left, height, bounds.right, iHeight);
            tabLayout.f1357x.draw(canvas);
        }
        super.draw(canvas);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        ValueAnimator valueAnimator = this.f2013j;
        TabLayout tabLayout = this.k;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            d(tabLayout.getSelectedTabPosition(), -1, false);
            return;
        }
        if (tabLayout.f1349j == -1) {
            tabLayout.f1349j = tabLayout.getSelectedTabPosition();
        }
        a(tabLayout.f1349j);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (View.MeasureSpec.getMode(i10) != 1073741824) {
            return;
        }
        TabLayout tabLayout = this.k;
        boolean z10 = true;
        if (tabLayout.J == 1 || tabLayout.M == 2) {
            int childCount = getChildCount();
            int iMax = 0;
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = getChildAt(i12);
                if (childAt.getVisibility() == 0) {
                    iMax = Math.max(iMax, childAt.getMeasuredWidth());
                }
            }
            if (iMax <= 0) {
                return;
            }
            if (iMax * childCount <= getMeasuredWidth() - (((int) o0.c(getContext(), 16)) * 2)) {
                boolean z11 = false;
                for (int i13 = 0; i13 < childCount; i13++) {
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getChildAt(i13).getLayoutParams();
                    if (layoutParams.width != iMax || layoutParams.weight != 0.0f) {
                        layoutParams.width = iMax;
                        layoutParams.weight = 0.0f;
                        z11 = true;
                    }
                }
                z10 = z11;
            } else {
                tabLayout.J = 0;
                tabLayout.o(false);
            }
            if (z10) {
                super.onMeasure(i10, i11);
            }
        }
    }
}
