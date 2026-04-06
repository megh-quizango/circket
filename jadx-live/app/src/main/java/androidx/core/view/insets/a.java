package androidx.core.view.insets;

import android.animation.ValueAnimator;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f486a;
    public final /* synthetic */ Protection b;

    public /* synthetic */ a(Protection protection, int i10) {
        this.f486a = i10;
        this.b = protection;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f486a) {
            case 0:
                this.b.lambda$animateInsetsAmount$1(valueAnimator);
                break;
            default:
                this.b.lambda$animateAlpha$0(valueAnimator);
                break;
        }
    }
}
