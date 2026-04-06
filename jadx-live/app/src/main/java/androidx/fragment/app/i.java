package androidx.fragment.app;

import androidx.fragment.app.DefaultSpecialEffectsController;
import androidx.fragment.app.SpecialEffectsController;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f512j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ SpecialEffectsController.Operation l;

    public /* synthetic */ i(Object obj, SpecialEffectsController.Operation operation, int i10) {
        this.f512j = i10;
        this.k = obj;
        this.l = operation;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f512j) {
            case 0:
                SpecialEffectsController.enqueue$lambda$4$lambda$2((SpecialEffectsController) this.k, (SpecialEffectsController.FragmentStateManagerOperation) this.l);
                break;
            case 1:
                SpecialEffectsController.enqueue$lambda$4$lambda$3((SpecialEffectsController) this.k, (SpecialEffectsController.FragmentStateManagerOperation) this.l);
                break;
            default:
                DefaultSpecialEffectsController.startTransitions$lambda$14$lambda$13((DefaultSpecialEffectsController.TransitionInfo) this.k, this.l);
                break;
        }
    }
}
