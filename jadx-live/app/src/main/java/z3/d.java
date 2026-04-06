package z3;

import android.app.Activity;
import android.media.MediaPlayer;
import com.livecricket.matchupdate.fastcricketscore.Activity.LiveStreamingListActivity;
import com.livecricket.matchupdate.fastcricketscore.Activity.WebLiveStreamingActivity;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class d implements MediaPlayer.OnPreparedListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f4088j;
    public final /* synthetic */ Activity k;

    public /* synthetic */ d(Activity activity, int i10) {
        this.f4088j = i10;
        this.k = activity;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        switch (this.f4088j) {
            case 0:
                LiveStreamingListActivity liveStreamingListActivity = (LiveStreamingListActivity) this.k;
                liveStreamingListActivity.n = false;
                liveStreamingListActivity.p.setVisibility(8);
                liveStreamingListActivity.f1573q.start();
                break;
            default:
                WebLiveStreamingActivity webLiveStreamingActivity = (WebLiveStreamingActivity) this.k;
                webLiveStreamingActivity.k.setVisibility(8);
                webLiveStreamingActivity.n.start();
                break;
        }
    }
}
