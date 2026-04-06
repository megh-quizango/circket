package z3;

import android.os.CountDownTimer;
import android.util.Log;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.livecricket.matchupdate.fastcricketscore.Activity.WebLiveStreamingActivity;
import com.personal.sdk.AdConstValue;
import com.personal.sdk.Ad_SharedPref;
import com.personal.sdk.FlowManage;
import o3.x;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class n extends CountDownTimer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WebLiveStreamingActivity f4098a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(WebLiveStreamingActivity webLiveStreamingActivity, long j10) {
        super(j10, 1000L);
        this.f4098a = webLiveStreamingActivity;
    }

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        WebLiveStreamingActivity webLiveStreamingActivity = this.f4098a;
        if (webLiveStreamingActivity.f1612z || Ad_SharedPref.getInteger(AdConstValue.Ads_CountDown, 0).intValue() < 1) {
            return;
        }
        webLiveStreamingActivity.f1612z = true;
        webLiveStreamingActivity.a();
        FlowManage.showRewardedVideoView(webLiveStreamingActivity, new x(this, 23));
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j10) {
        Log.e("Tiger", "onTick: Time left: " + (j10 / 1000) + CmcdData.STREAMING_FORMAT_SS);
    }
}
