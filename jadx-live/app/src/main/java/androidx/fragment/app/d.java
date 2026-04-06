package androidx.fragment.app;

import android.graphics.Rect;
import android.view.View;
import androidx.fragment.app.DefaultSpecialEffectsController;
import androidx.fragment.app.SpecialEffectsController;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f507j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    public /* synthetic */ d(Object obj, View view, Object obj2, int i10) {
        this.f507j = i10;
        this.k = obj;
        this.l = view;
        this.m = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f507j) {
            case 0:
                DefaultSpecialEffectsController.AnonymousClass3.onAnimationEnd$lambda$0((DefaultSpecialEffectsController) this.k, (View) this.l, (DefaultSpecialEffectsController.AnimationInfo) this.m);
                break;
            case 1:
                DefaultSpecialEffectsController.executeOperations$lambda$2((ArrayList) this.l, (SpecialEffectsController.Operation) this.m, (DefaultSpecialEffectsController) this.k);
                break;
            default:
                DefaultSpecialEffectsController.startTransitions$lambda$10((FragmentTransitionImpl) this.k, (View) this.l, (Rect) this.m);
                break;
        }
    }

    public /* synthetic */ d(ArrayList arrayList, SpecialEffectsController.Operation operation, DefaultSpecialEffectsController defaultSpecialEffectsController) {
        this.f507j = 1;
        this.l = arrayList;
        this.m = operation;
        this.k = defaultSpecialEffectsController;
    }
}
