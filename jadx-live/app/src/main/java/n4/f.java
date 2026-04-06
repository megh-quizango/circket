package n4;

import android.view.View;
import com.livecricket.matchupdate.fastcricketscore.SplashExit.Privacy_Policy_Activity;
import com.personal.sdk.FlowManage;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class f implements View.OnClickListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2705j;
    public final /* synthetic */ Privacy_Policy_Activity k;

    public /* synthetic */ f(Privacy_Policy_Activity privacy_Policy_Activity, int i10) {
        this.f2705j = i10;
        this.k = privacy_Policy_Activity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f2705j) {
            case 0:
                FlowManage.showPrivacyPolicyLink(this.k);
                break;
            case 1:
                FlowManage.openChromeCustomTabUrl(this.k, "https://policies.google.com/privacy");
                break;
            case 2:
                FlowManage.openChromeCustomTabUrl(this.k, "https://support.google.com/admob/answer/6128543?hl=en");
                break;
            case 3:
                FlowManage.openChromeCustomTabUrl(this.k, "https://firebase.google.com/support/privacy/");
                break;
            case 4:
                FlowManage.openChromeCustomTabUrl(this.k, "https://www.facebook.com/about/privacy/update/printable");
                break;
            default:
                FlowManage.openChromeCustomTabUrl(this.k, "https://onesignal.com/privacy_policy");
                break;
        }
    }
}
