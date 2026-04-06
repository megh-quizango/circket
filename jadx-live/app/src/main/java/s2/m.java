package s2;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import androidx.annotation.NonNull;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class m implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f3221a;
    public final View[] b;

    @SuppressLint({"LambdaLast"})
    public m(@NonNull l lVar, @NonNull View... viewArr) {
        this.f3221a = lVar;
        this.b = viewArr;
    }

    public static m a(View... viewArr) {
        return new m(new g3.z(5), viewArr);
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        for (View view : this.b) {
            this.f3221a.b(view, valueAnimator);
        }
    }

    @SuppressLint({"LambdaLast"})
    public m(@NonNull l lVar, @NonNull Collection<View> collection) {
        this.f3221a = lVar;
        this.b = (View[]) collection.toArray(new View[0]);
    }
}
