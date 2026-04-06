package z2;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.LinearInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.TouchObserverFrameLayout;
import com.google.android.material.search.SearchBar;
import com.google.android.material.search.SearchView;
import g3.z;
import s2.j0;
import s2.m;
import s2.o0;
import s2.x;
import s2.y;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SearchView f4083a;
    public final View b;
    public final ClippableRoundedCornerLayout c;
    public final FrameLayout d;
    public final FrameLayout e;
    public final MaterialToolbar f;
    public final Toolbar g;
    public final LinearLayout h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextView f4084i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final EditText f4085j;
    public final ImageButton k;
    public final View l;
    public final TouchObserverFrameLayout m;
    public final u2.i n;
    public AnimatorSet o;
    public SearchBar p;

    public k(SearchView searchView) {
        this.f4083a = searchView;
        this.b = searchView.f1312j;
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = searchView.k;
        this.c = clippableRoundedCornerLayout;
        this.d = searchView.n;
        this.e = searchView.o;
        this.f = searchView.p;
        this.g = searchView.f1313q;
        this.f4084i = searchView.f1314r;
        this.f4085j = searchView.f1316t;
        this.k = searchView.f1317u;
        this.l = searchView.f1318v;
        this.m = searchView.f1319w;
        this.h = searchView.f1315s;
        this.n = new u2.i(clippableRoundedCornerLayout);
    }

    public static void a(k kVar, float f) {
        ActionMenuView actionMenuViewA;
        kVar.k.setAlpha(f);
        kVar.l.setAlpha(f);
        kVar.m.setAlpha(f);
        if (!kVar.f4083a.G || (actionMenuViewA = j0.a(kVar.f)) == null) {
            return;
        }
        actionMenuViewA.setAlpha(f);
    }

    public static AnimatorSet h(View view, int i10, int i11, boolean z10) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(i10, 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new m(new z(4), view));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(i11, 0.0f);
        valueAnimatorOfFloat2.addUpdateListener(m.a(view));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        animatorSet.setDuration(z10 ? 300L : 250L);
        animatorSet.setInterpolator(y.a(z10, y1.a.b));
        return animatorSet;
    }

    public final void b(AnimatorSet animatorSet) {
        ImageButton imageButtonB = j0.b(this.f);
        if (imageButtonB == null) {
            return;
        }
        Drawable drawableUnwrap = DrawableCompat.unwrap(imageButtonB.getDrawable());
        if (!this.f4083a.F) {
            if (drawableUnwrap instanceof DrawerArrowDrawable) {
                ((DrawerArrowDrawable) drawableUnwrap).setProgress(1.0f);
            }
            if (drawableUnwrap instanceof s2.f) {
                ((s2.f) drawableUnwrap).a(1.0f);
                return;
            }
            return;
        }
        if (drawableUnwrap instanceof DrawerArrowDrawable) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new com.onesignal.inAppMessages.internal.display.impl.j((DrawerArrowDrawable) drawableUnwrap, 6));
            animatorSet.playTogether(valueAnimatorOfFloat);
        }
        if (drawableUnwrap instanceof s2.f) {
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat2.addUpdateListener(new com.onesignal.inAppMessages.internal.display.impl.j((s2.f) drawableUnwrap, 7));
            animatorSet.playTogether(valueAnimatorOfFloat2);
        }
        SearchBar searchBar = this.p;
        if (searchBar == null || searchBar.getNavigationIcon() != null) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat3.addUpdateListener(new com.onesignal.inAppMessages.internal.display.impl.j(imageButtonB, 9));
        animatorSet.playTogether(valueAnimatorOfFloat3);
    }

    public final AnimatorSet c(boolean z10) {
        AnimatorSet animatorSet = new AnimatorSet();
        MaterialToolbar materialToolbar = this.f;
        ImageButton imageButtonB = j0.b(materialToolbar);
        if (imageButtonB != null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(j(j0.b(this.p), imageButtonB), 0.0f);
            valueAnimatorOfFloat.addUpdateListener(new m(new z(4), imageButtonB));
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(f(), 0.0f);
            valueAnimatorOfFloat2.addUpdateListener(m.a(imageButtonB));
            animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        }
        ActionMenuView actionMenuViewA = j0.a(materialToolbar);
        if (actionMenuViewA != null) {
            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(j(j0.a(this.p), actionMenuViewA), 0.0f);
            valueAnimatorOfFloat3.addUpdateListener(new m(new z(4), actionMenuViewA));
            ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(f(), 0.0f);
            valueAnimatorOfFloat4.addUpdateListener(m.a(actionMenuViewA));
            animatorSet.playTogether(valueAnimatorOfFloat3, valueAnimatorOfFloat4);
        }
        animatorSet.setDuration(z10 ? 300L : 250L);
        animatorSet.setInterpolator(y.a(z10, y1.a.b));
        return animatorSet;
    }

    public final AnimatorSet d(boolean z10) {
        EditText editText;
        Animator animator;
        AnimatorSet animatorSet = new AnimatorSet();
        if (this.o == null) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            b(animatorSet2);
            animatorSet2.setDuration(z10 ? 300L : 250L);
            animatorSet2.setInterpolator(y.a(z10, y1.a.b));
            animatorSet.playTogether(animatorSet2, c(z10));
        }
        TimeInterpolator timeInterpolator = z10 ? y1.a.f4019a : y1.a.b;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(z10 ? 300L : 250L);
        valueAnimatorOfFloat.setStartDelay(z10 ? 100L : 0L);
        valueAnimatorOfFloat.setInterpolator(y.a(z10, timeInterpolator));
        valueAnimatorOfFloat.addUpdateListener(new m(new z(7), this.b));
        u2.i iVar = this.n;
        Rect rect = iVar.f3763j;
        Rect rectA = iVar.k;
        SearchView searchView = this.f4083a;
        if (rect == null) {
            rect = new Rect(searchView.getLeft(), searchView.getTop(), searchView.getRight(), searchView.getBottom());
        }
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = this.c;
        if (rectA == null) {
            rectA = o0.a(clippableRoundedCornerLayout, this.p);
        }
        final Rect rect2 = new Rect(rectA);
        final float cornerSize = this.p.getCornerSize();
        float[] cornerRadii = clippableRoundedCornerLayout.getCornerRadii();
        float[] fArrC = iVar.c();
        final float[] fArr = {Math.max(cornerRadii[0], fArrC[0]), Math.max(cornerRadii[1], fArrC[1]), Math.max(cornerRadii[2], fArrC[2]), Math.max(cornerRadii[3], fArrC[3]), Math.max(cornerRadii[4], fArrC[4]), Math.max(cornerRadii[5], fArrC[5]), Math.max(cornerRadii[6], fArrC[6]), Math.max(cornerRadii[7], fArrC[7])};
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new x(rect2), rectA, rect);
        valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: z2.i
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                k kVar = this.f4081a;
                kVar.getClass();
                float animatedFraction = valueAnimator.getAnimatedFraction();
                float[] fArr2 = fArr;
                float f = fArr2[0];
                float f8 = cornerSize;
                float[] fArr3 = {y1.a.a(f8, f, animatedFraction), y1.a.a(f8, fArr2[1], animatedFraction), y1.a.a(f8, fArr2[2], animatedFraction), y1.a.a(f8, fArr2[3], animatedFraction), y1.a.a(f8, fArr2[4], animatedFraction), y1.a.a(f8, fArr2[5], animatedFraction), y1.a.a(f8, fArr2[6], animatedFraction), y1.a.a(f8, fArr2[7], animatedFraction)};
                ClippableRoundedCornerLayout clippableRoundedCornerLayout2 = kVar.c;
                clippableRoundedCornerLayout2.getClass();
                Rect rect3 = rect2;
                clippableRoundedCornerLayout2.a(fArr3, rect3.left, rect3.top, rect3.right, rect3.bottom);
            }
        });
        valueAnimatorOfObject.setDuration(z10 ? 300L : 250L);
        FastOutSlowInInterpolator fastOutSlowInInterpolator = y1.a.b;
        valueAnimatorOfObject.setInterpolator(y.a(z10, fastOutSlowInInterpolator));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setDuration(z10 ? 50L : 42L);
        valueAnimatorOfFloat2.setStartDelay(z10 ? 250L : 0L);
        LinearInterpolator linearInterpolator = y1.a.f4019a;
        valueAnimatorOfFloat2.setInterpolator(y.a(z10, linearInterpolator));
        valueAnimatorOfFloat2.addUpdateListener(new m(new z(7), this.k));
        AnimatorSet animatorSet3 = new AnimatorSet();
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat3.setDuration(z10 ? 150L : 83L);
        valueAnimatorOfFloat3.setStartDelay(z10 ? 75L : 0L);
        valueAnimatorOfFloat3.setInterpolator(y.a(z10, linearInterpolator));
        View view = this.l;
        TouchObserverFrameLayout touchObserverFrameLayout = this.m;
        valueAnimatorOfFloat3.addUpdateListener(new m(new z(7), view, touchObserverFrameLayout));
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat((touchObserverFrameLayout.getHeight() * 0.050000012f) / 2.0f, 0.0f);
        valueAnimatorOfFloat4.setDuration(z10 ? 300L : 250L);
        valueAnimatorOfFloat4.setInterpolator(y.a(z10, fastOutSlowInInterpolator));
        valueAnimatorOfFloat4.addUpdateListener(m.a(view));
        ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(0.95f, 1.0f);
        valueAnimatorOfFloat5.setDuration(z10 ? 300L : 250L);
        valueAnimatorOfFloat5.setInterpolator(y.a(z10, fastOutSlowInInterpolator));
        valueAnimatorOfFloat5.addUpdateListener(new m(new z(6), touchObserverFrameLayout));
        animatorSet3.playTogether(valueAnimatorOfFloat3, valueAnimatorOfFloat4, valueAnimatorOfFloat5);
        View view2 = this.d;
        Animator animatorH = h(view2, e(view2), f(), z10);
        Toolbar toolbar = this.g;
        Animator animatorH2 = h(toolbar, e(toolbar), f(), z10);
        ValueAnimator valueAnimatorOfFloat6 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat6.setDuration(z10 ? 300L : 250L);
        valueAnimatorOfFloat6.setInterpolator(y.a(z10, fastOutSlowInInterpolator));
        if (searchView.G) {
            valueAnimatorOfFloat6.addUpdateListener(new s2.g(j0.a(toolbar), j0.a(this.f)));
        }
        EditText editText2 = this.f4085j;
        Animator animatorI = i(editText2, z10);
        Animator animatorI2 = i(this.f4084i, z10);
        AnimatorSet animatorSet4 = new AnimatorSet();
        if (this.p == null || TextUtils.equals(editText2.getText(), this.p.getText())) {
            editText = editText2;
        } else {
            ValueAnimator valueAnimatorOfFloat7 = ValueAnimator.ofFloat(0.0f, 1.0f);
            editText = editText2;
            valueAnimatorOfFloat7.addUpdateListener(new com.onesignal.inAppMessages.internal.display.impl.j(this, 8));
            animatorSet4.playTogether(valueAnimatorOfFloat7);
        }
        if (this.p == null || !TextUtils.equals(editText.getText(), this.p.getText())) {
            animator = animatorH;
        } else {
            animator = animatorH;
            Rect rect3 = new Rect(0, 0, editText.getWidth(), editText.getHeight());
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.p.getTextView().getWidth(), editText.getWidth());
            valueAnimatorOfInt.addUpdateListener(new z1.b(1, this, rect3));
            animatorSet4.playTogether(valueAnimatorOfInt);
        }
        animatorSet4.setDuration(z10 ? 300L : 250L);
        animatorSet4.setInterpolator(y.a(z10, linearInterpolator));
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfObject, valueAnimatorOfFloat2, animatorSet3, animator, animatorH2, valueAnimatorOfFloat6, animatorI, animatorI2, animatorSet4);
        animatorSet.addListener(new j3.e(this, z10));
        return animatorSet;
    }

    public final int e(View view) {
        int marginEnd = ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).getMarginEnd();
        int iK = k(this.p);
        return this.p.getLayoutDirection() == 1 ? iK - marginEnd : ((this.p.getWidth() + iK) + marginEnd) - this.f4083a.getWidth();
    }

    public final int f() {
        FrameLayout frameLayout = this.e;
        int height = (frameLayout.getHeight() / 2) + frameLayout.getTop();
        SearchBar searchBar = this.p;
        int top = searchBar.getTop();
        for (ViewParent parent = searchBar.getParent(); (parent instanceof View) && parent != this.f4083a.getParent(); parent = parent.getParent()) {
            top += ((View) parent).getTop();
        }
        return ((this.p.getHeight() / 2) + top) - height;
    }

    public final AnimatorSet g(boolean z10) {
        AnimatorSet animatorSet = new AnimatorSet();
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = this.c;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(clippableRoundedCornerLayout.getHeight(), 0.0f);
        valueAnimatorOfFloat.addUpdateListener(m.a(clippableRoundedCornerLayout));
        animatorSet.playTogether(valueAnimatorOfFloat);
        b(animatorSet);
        animatorSet.setInterpolator(y.a(z10, y1.a.b));
        animatorSet.setDuration(z10 ? 350L : 300L);
        return animatorSet;
    }

    public final AnimatorSet i(View view, boolean z10) {
        TextView placeholderTextView = this.p.getPlaceholderTextView();
        if (TextUtils.isEmpty(placeholderTextView.getText()) || z10) {
            placeholderTextView = this.p.getTextView();
        }
        return h(view, k(placeholderTextView) - (this.h.getLeft() + view.getLeft()), f(), z10);
    }

    public final int j(View view, View view2) {
        if (view != null) {
            return k(view) - k(view2);
        }
        int marginStart = ((ViewGroup.MarginLayoutParams) view2.getLayoutParams()).getMarginStart();
        int paddingStart = this.p.getPaddingStart();
        int iK = k(this.p);
        return this.p.getLayoutDirection() == 1 ? (((this.p.getWidth() + iK) + marginStart) - paddingStart) - this.f4083a.getRight() : (iK - marginStart) + paddingStart;
    }

    public final int k(View view) {
        int left = view.getLeft();
        for (ViewParent parent = view.getParent(); (parent instanceof View) && parent != this.f4083a.getParent(); parent = parent.getParent()) {
            left += ((View) parent).getLeft();
        }
        return left;
    }

    public final AnimatorSet l() {
        SearchBar searchBar = this.p;
        SearchView searchView = this.f4083a;
        if (searchBar != null) {
            if (searchView.h()) {
                searchView.f();
            }
            AnimatorSet animatorSetD = d(false);
            animatorSetD.addListener(new j(this, 1));
            animatorSetD.start();
            return animatorSetD;
        }
        if (searchView.h()) {
            searchView.f();
        }
        AnimatorSet animatorSetG = g(false);
        animatorSetG.addListener(new j(this, 3));
        animatorSetG.start();
        return animatorSetG;
    }
}
