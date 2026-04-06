package n4;

import android.content.Intent;
import android.view.View;
import androidx.webkit.internal.AssetHelper;
import com.livecricket.matchupdate.fastcricketscore.R;
import com.livecricket.matchupdate.fastcricketscore.SplashExit.InApp_Purchase_Activity;
import com.livecricket.matchupdate.fastcricketscore.SplashExit.OneStartActivity;
import com.personal.sdk.FlowManage;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d implements View.OnClickListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2703j;
    public final /* synthetic */ OneStartActivity k;

    public /* synthetic */ d(OneStartActivity oneStartActivity, int i10) {
        this.f2703j = i10;
        this.k = oneStartActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f2703j) {
            case 0:
                OneStartActivity oneStartActivity = this.k;
                oneStartActivity.startActivity(new Intent(oneStartActivity, (Class<?>) InApp_Purchase_Activity.class).putExtra("isActivityFinishToBack", "0"));
                break;
            case 1:
                p4.j.a(this.k, new a4.g(this, 22), true);
                break;
            case 2:
                p4.a.a(this.k);
                break;
            case 3:
                FlowManage.showPrivacyPolicyLink(this.k);
                break;
            default:
                OneStartActivity oneStartActivity2 = this.k;
                try {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType(AssetHelper.DEFAULT_MIME_TYPE);
                    intent.putExtra("android.intent.extra.SUBJECT", oneStartActivity2.getString(R.string.app_name));
                    intent.putExtra("android.intent.extra.TEXT", "\nLet me recommend you this application\n\nhttps://play.google.com/store/apps/details?id=" + oneStartActivity2.getPackageName() + "\n\n");
                    oneStartActivity2.startActivity(Intent.createChooser(intent, "choose one"));
                } catch (Exception unused) {
                    return;
                }
                break;
        }
    }
}
