package z3;

import android.util.Log;
import android.widget.Toast;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.Player;
import com.livecricket.matchupdate.fastcricketscore.Activity.WebLiveStreamingActivity;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class m implements Player.Listener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ WebLiveStreamingActivity f4097j;

    public m(WebLiveStreamingActivity webLiveStreamingActivity) {
        this.f4097j = webLiveStreamingActivity;
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onIsPlayingChanged(boolean z10) {
        if (z10) {
            Log.e("Tiger", "Playing");
        } else {
            Log.e("Tiger", "Paused");
        }
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPlaybackStateChanged(int i10) {
        if (i10 == 1) {
            Log.d("Tiger", "Player is idle");
            return;
        }
        WebLiveStreamingActivity webLiveStreamingActivity = this.f4097j;
        if (i10 == 2) {
            webLiveStreamingActivity.k.setVisibility(0);
        } else if (i10 == 3) {
            webLiveStreamingActivity.k.setVisibility(8);
        } else {
            if (i10 != 4) {
                return;
            }
            webLiveStreamingActivity.k.setVisibility(8);
        }
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPlayerError(PlaybackException playbackException) {
        if (playbackException.errorCode == 2001) {
            Toast.makeText(this.f4097j, "Network connection failed. Check internet..!!", 0).show();
        }
        Log.e("Tiger", "Playback error: " + playbackException.getMessage());
        Log.e("Tiger", "Error code: " + playbackException.errorCode);
        Log.e("Tiger", "Cause: " + playbackException.getCause());
    }
}
