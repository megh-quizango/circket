package z3;

import android.content.Intent;
import androidx.media3.extractor.metadata.icy.IcyHeaders;
import com.livecricket.matchupdate.fastcricketscore.Activity.LiveStreamingListActivity;
import com.livecricket.matchupdate.fastcricketscore.Activity.NoLiveStreamingActivity;
import com.livecricket.matchupdate.fastcricketscore.Activity.WebLiveStreamingActivity;
import com.personal.sdk.AdConstValue;
import com.personal.sdk.Ad_SharedPref;
import com.personal.sdk.MyCallback;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class g implements MyCallback {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f4091j;
    public final /* synthetic */ LiveStreamingListActivity k;

    public /* synthetic */ g(LiveStreamingListActivity liveStreamingListActivity, int i10) {
        this.f4091j = i10;
        this.k = liveStreamingListActivity;
    }

    @Override // com.personal.sdk.MyCallback
    public final void callbackCall() {
        switch (this.f4091j) {
            case 0:
                boolean zEqualsIgnoreCase = Ad_SharedPref.getString(AdConstValue.App_Not_Streaming_Status, "").equalsIgnoreCase(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
                LiveStreamingListActivity liveStreamingListActivity = this.k;
                if (zEqualsIgnoreCase || liveStreamingListActivity.f1572j.equalsIgnoreCase("")) {
                    Intent intent = new Intent(liveStreamingListActivity, (Class<?>) NoLiveStreamingActivity.class);
                    intent.putExtra("league_name", liveStreamingListActivity.R);
                    intent.putExtra("league_banner", liveStreamingListActivity.S);
                    liveStreamingListActivity.startActivity(intent);
                } else {
                    Intent intent2 = new Intent(liveStreamingListActivity, (Class<?>) WebLiveStreamingActivity.class);
                    intent2.putExtra("liveStreamingUrl", liveStreamingListActivity.f1572j);
                    intent2.putExtra("HideLogo", liveStreamingListActivity.k);
                    intent2.putExtra("HideLogoBottom", liveStreamingListActivity.l);
                    liveStreamingListActivity.startActivity(intent2);
                }
                break;
            case 1:
                boolean zEqualsIgnoreCase2 = Ad_SharedPref.getString(AdConstValue.App_Not_Streaming_Status, "").equalsIgnoreCase(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
                LiveStreamingListActivity liveStreamingListActivity2 = this.k;
                if (zEqualsIgnoreCase2 || liveStreamingListActivity2.f1572j.equalsIgnoreCase("")) {
                    Intent intent3 = new Intent(liveStreamingListActivity2, (Class<?>) NoLiveStreamingActivity.class);
                    intent3.putExtra("league_name", liveStreamingListActivity2.R);
                    intent3.putExtra("league_banner", liveStreamingListActivity2.S);
                    liveStreamingListActivity2.startActivity(intent3);
                } else {
                    Intent intent4 = new Intent(liveStreamingListActivity2, (Class<?>) WebLiveStreamingActivity.class);
                    intent4.putExtra("liveStreamingUrl", liveStreamingListActivity2.f1572j);
                    intent4.putExtra("HideLogo", liveStreamingListActivity2.k);
                    intent4.putExtra("HideLogoBottom", liveStreamingListActivity2.l);
                    liveStreamingListActivity2.startActivity(intent4);
                }
                break;
            default:
                this.k.finish();
                break;
        }
    }
}
