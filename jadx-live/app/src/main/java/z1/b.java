package z1;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.google.android.material.appbar.AppBarLayout;
import java.util.Iterator;
import z2.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4067a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ b(int i10, Object obj, Object obj2) {
        this.f4067a = i10;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i10 = this.f4067a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i10) {
            case 0:
                AppBarLayout appBarLayout = (AppBarLayout) obj2;
                int i11 = AppBarLayout.K;
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((b3.i) obj).q(fFloatValue);
                Drawable drawable = appBarLayout.G;
                if (drawable instanceof b3.i) {
                    ((b3.i) drawable).q(fFloatValue);
                }
                Iterator it = appBarLayout.A.iterator();
                if (it.hasNext()) {
                    it.next().getClass();
                    throw new ClassCastException();
                }
                Iterator it2 = appBarLayout.B.iterator();
                while (it2.hasNext()) {
                    ((AppBarLayout.d) it2.next()).a(fFloatValue / appBarLayout.I);
                }
                return;
            default:
                k kVar = (k) obj2;
                Rect rect = (Rect) obj;
                kVar.getClass();
                rect.right = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                kVar.f4085j.setClipBounds(rect);
                return;
        }
    }
}
