package z3;

import android.view.View;
import com.livecricket.matchupdate.fastcricketscore.Activity.NoLiveStreamingActivity;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class k implements View.OnClickListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f4095j;
    public final /* synthetic */ NoLiveStreamingActivity k;

    public /* synthetic */ k(NoLiveStreamingActivity noLiveStreamingActivity, int i10) {
        this.f4095j = i10;
        this.k = noLiveStreamingActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f4095j) {
            case 0:
                this.k.onBackPressed();
                break;
            default:
                this.k.onBackPressed();
                break;
        }
    }
}
