package com.livecricket.matchupdate.fastcricketscore.SplashExit;

import android.view.View;
import com.livecricket.matchupdate.fastcricketscore.SplashExit.SelectPlayersActivity;
import n4.h;
import p4.d;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements View.OnClickListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ d f1687j;
    public final /* synthetic */ int k;
    public final /* synthetic */ SelectPlayersActivity.a l;

    public a(SelectPlayersActivity.a aVar, d dVar, int i10) {
        this.l = aVar;
        this.f1687j = dVar;
        this.k = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SelectPlayersActivity.a aVar = this.l;
        int i10 = aVar.b;
        if (i10 != -1) {
            ((d) aVar.f1676a.get(i10)).c = false;
            aVar.notifyItemChanged(aVar.b);
        }
        this.f1687j.c = true;
        int i11 = this.k;
        aVar.notifyItemChanged(i11);
        aVar.b = i11;
        SelectPlayersActivity selectPlayersActivity = ((h) aVar.c).f2707j;
        selectPlayersActivity.l = ((d) selectPlayersActivity.k.get(i11)).b;
    }
}
