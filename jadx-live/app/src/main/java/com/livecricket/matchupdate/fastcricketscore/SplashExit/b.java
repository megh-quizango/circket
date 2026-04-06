package com.livecricket.matchupdate.fastcricketscore.SplashExit;

import android.view.View;
import com.livecricket.matchupdate.fastcricketscore.SplashExit.SelectTournamentActivity;
import n4.j;
import p4.d;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements View.OnClickListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ d f1688j;
    public final /* synthetic */ int k;
    public final /* synthetic */ SelectTournamentActivity.a l;

    public b(SelectTournamentActivity.a aVar, d dVar, int i10) {
        this.l = aVar;
        this.f1688j = dVar;
        this.k = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SelectTournamentActivity.a aVar = this.l;
        int i10 = aVar.b;
        if (i10 != -1) {
            ((d) aVar.f1681a.get(i10)).c = false;
            aVar.notifyItemChanged(aVar.b);
        }
        this.f1688j.c = true;
        int i11 = this.k;
        aVar.notifyItemChanged(i11);
        aVar.b = i11;
        SelectTournamentActivity selectTournamentActivity = ((j) aVar.c).f2708j;
        selectTournamentActivity.l = ((d) selectTournamentActivity.k.get(i11)).b;
    }
}
