package n4;

import android.view.View;
import com.livecricket.matchupdate.fastcricketscore.SplashExit.OneStartActivity;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class e implements View.OnClickListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2704j;
    public final /* synthetic */ com.google.android.material.bottomsheet.e k;
    public final /* synthetic */ OneStartActivity l;

    public /* synthetic */ e(com.google.android.material.bottomsheet.e eVar, OneStartActivity oneStartActivity, int i10) {
        this.f2704j = i10;
        this.k = eVar;
        this.l = oneStartActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f2704j) {
            case 0:
                this.k.dismiss();
                this.l.finishAffinity();
                System.exit(0);
                break;
            default:
                this.k.dismiss();
                this.l.finishAffinity();
                System.exit(0);
                break;
        }
    }
}
