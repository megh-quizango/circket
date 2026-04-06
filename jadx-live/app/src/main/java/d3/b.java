package d3;

import androidx.annotation.NonNull;
import com.google.android.material.behavior.SwipeDismissBehavior;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class b {
    public b(@NonNull SwipeDismissBehavior<?> swipeDismissBehavior) {
        swipeDismissBehavior.getClass();
        swipeDismissBehavior.o = Math.min(Math.max(0.0f, 0.1f), 1.0f);
        swipeDismissBehavior.p = Math.min(Math.max(0.0f, 0.6f), 1.0f);
        swipeDismissBehavior.m = 0;
    }
}
