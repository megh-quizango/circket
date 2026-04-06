package z3;

import android.app.Activity;
import com.livecricket.matchupdate.fastcricketscore.Activity.LiveStreamingListActivity;
import com.livecricket.matchupdate.fastcricketscore.Activity.NoLiveStreamingActivity;
import com.livecricket.matchupdate.fastcricketscore.R;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class h implements b1.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4092a;
    public final /* synthetic */ Activity b;

    public /* synthetic */ h(Activity activity, int i10) {
        this.f4092a = i10;
        this.b = activity;
    }

    @Override // b1.f
    public final void a(Object obj) {
        switch (this.f4092a) {
            case 0:
                ((LiveStreamingListActivity) this.b).P.setVisibility(8);
                break;
            default:
                ((NoLiveStreamingActivity) this.b).f1584j.setVisibility(8);
                break;
        }
    }

    @Override // b1.f
    public final void b() {
        switch (this.f4092a) {
            case 0:
                LiveStreamingListActivity liveStreamingListActivity = (LiveStreamingListActivity) this.b;
                liveStreamingListActivity.P.setVisibility(8);
                com.bumptech.glide.c.e(liveStreamingListActivity.getApplicationContext()).l(Integer.valueOf(R.drawable.dk_no_more_banner)).x(liveStreamingListActivity.O);
                break;
            default:
                NoLiveStreamingActivity noLiveStreamingActivity = (NoLiveStreamingActivity) this.b;
                noLiveStreamingActivity.f1584j.setVisibility(8);
                com.bumptech.glide.c.b(noLiveStreamingActivity).c(noLiveStreamingActivity).l(Integer.valueOf(R.drawable.dk_no_more_banner)).x(noLiveStreamingActivity.k);
                break;
        }
    }
}
