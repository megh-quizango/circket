package androidx.activity;

import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import androidx.annotation.RequiresApi;
import d9.r0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class PipHintTrackerKt {
    @RequiresApi(26)
    public static final Object trackPipAnimationHintView(final Activity activity, View view, i9.e<? super r0> eVar) throws Throwable {
        Object objCollect = ha.m.d(new PipHintTrackerKt$trackPipAnimationHintView$flow$1(view, null)).collect(new ha.k() { // from class: androidx.activity.PipHintTrackerKt.trackPipAnimationHintView.2
            public final Object emit(Rect rect, i9.e<? super r0> eVar2) {
                Api26Impl.INSTANCE.setPipParamsSourceRectHint(activity, rect);
                return r0.f1833a;
            }

            @Override // ha.k
            public /* bridge */ /* synthetic */ Object emit(Object obj, i9.e eVar2) {
                return emit((Rect) obj, (i9.e<? super r0>) eVar2);
            }
        }, eVar);
        return objCollect == j9.a.f2417j ? objCollect : r0.f1833a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Rect trackPipAnimationHintView$positionInWindow(View view) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        return rect;
    }
}
