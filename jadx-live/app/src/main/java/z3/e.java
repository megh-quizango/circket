package z3;

import android.app.Activity;
import android.media.MediaPlayer;
import com.livecricket.matchupdate.fastcricketscore.Activity.LiveStreamingListActivity;
import com.livecricket.matchupdate.fastcricketscore.Activity.WebLiveStreamingActivity;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class e implements MediaPlayer.OnErrorListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f4089j;
    public final /* synthetic */ Activity k;

    public /* synthetic */ e(Activity activity, int i10) {
        this.f4089j = i10;
        this.k = activity;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i10, int i11) {
        switch (this.f4089j) {
            case 0:
                LiveStreamingListActivity liveStreamingListActivity = (LiveStreamingListActivity) this.k;
                liveStreamingListActivity.p.setVisibility(8);
                liveStreamingListActivity.n = false;
                break;
            default:
                ((WebLiveStreamingActivity) this.k).k.setVisibility(8);
                break;
        }
        return true;
    }
}
