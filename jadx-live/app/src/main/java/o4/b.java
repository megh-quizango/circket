package o4;

import android.view.View;
import com.livecricket.matchupdate.fastcricketscore.SplashExit.Extra_Country;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements View.OnClickListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p4.d f2751j;
    public final /* synthetic */ int k;
    public final /* synthetic */ d l;

    public b(d dVar, p4.d dVar2, int i10) {
        this.l = dVar;
        this.f2751j = dVar2;
        this.k = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        d dVar = this.l;
        int i10 = dVar.c;
        if (i10 != -1) {
            ((p4.d) dVar.f2752a.get(i10)).c = false;
            dVar.notifyItemChanged(dVar.c);
        }
        this.f2751j.c = true;
        int i11 = this.k;
        dVar.notifyItemChanged(i11);
        dVar.c = i11;
        Extra_Country extra_Country = ((n4.a) dVar.d).k;
        extra_Country.l = ((p4.d) extra_Country.k.get(i11)).b;
    }
}
