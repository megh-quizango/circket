package s2;

import android.animation.TypeEvaluator;
import android.graphics.Rect;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class x implements TypeEvaluator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f3240a;

    public x(@NonNull Rect rect) {
        this.f3240a = rect;
    }

    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f, Object obj, Object obj2) {
        Rect rect = (Rect) obj;
        Rect rect2 = (Rect) obj2;
        int i10 = rect.left + ((int) ((rect2.left - r0) * f));
        int i11 = rect.top + ((int) ((rect2.top - r1) * f));
        int i12 = rect.right + ((int) ((rect2.right - r2) * f));
        int i13 = rect.bottom + ((int) ((rect2.bottom - r6) * f));
        Rect rect3 = this.f3240a;
        rect3.set(i10, i11, i12, i13);
        return rect3;
    }
}
