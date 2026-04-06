package z2;

import android.animation.AnimatorSet;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f4077j;
    public final /* synthetic */ k k;

    public /* synthetic */ d(k kVar, int i10) {
        this.f4077j = i10;
        this.k = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f4077j) {
            case 0:
                this.k.l();
                break;
            case 1:
                k kVar = this.k;
                AnimatorSet animatorSetD = kVar.d(true);
                animatorSetD.addListener(new j(kVar, 0));
                animatorSetD.start();
                break;
            default:
                k kVar2 = this.k;
                kVar2.c.setTranslationY(r1.getHeight());
                AnimatorSet animatorSetG = kVar2.g(true);
                animatorSetG.addListener(new j(kVar2, 2));
                animatorSetG.start();
                break;
        }
    }
}
