package g3;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements View.OnFocusChangeListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2120j;
    public final /* synthetic */ q k;

    public /* synthetic */ a(q qVar, int i10) {
        this.f2120j = i10;
        this.k = qVar;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z10) {
        switch (this.f2120j) {
            case 0:
                d dVar = (d) this.k;
                dVar.s(dVar.t());
                break;
            default:
                l lVar = (l) this.k;
                lVar.l = z10;
                lVar.p();
                if (!z10) {
                    lVar.s(false);
                    lVar.m = false;
                }
                break;
        }
    }
}
