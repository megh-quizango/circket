package n4;

import android.content.Intent;
import com.livecricket.matchupdate.fastcricketscore.SplashExit.Extra_Country;
import com.livecricket.matchupdate.fastcricketscore.SplashExit.SelectTournamentActivity;
import com.personal.sdk.MyCallback;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements o4.c, MyCallback {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2700j;
    public final /* synthetic */ Extra_Country k;

    public /* synthetic */ a(Extra_Country extra_Country, int i10) {
        this.f2700j = i10;
        this.k = extra_Country;
    }

    @Override // com.personal.sdk.MyCallback
    public void callbackCall() {
        switch (this.f2700j) {
            case 1:
                Extra_Country extra_Country = this.k;
                extra_Country.startActivity(new Intent(extra_Country, (Class<?>) SelectTournamentActivity.class));
                break;
            default:
                this.k.finish();
                break;
        }
    }
}
