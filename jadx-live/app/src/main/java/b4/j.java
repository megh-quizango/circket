package b4;

import android.text.Editable;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.EditText;
import com.google.android.material.datepicker.MaterialDatePicker;
import com.livecricket.matchupdate.fastcricketscore.Activity.TournamentListActivity;
import com.livecricket.matchupdate.fastcricketscore.Activity.WebLiveStreamingActivity;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Activity.SquadsActivity;
import com.livecricket.matchupdate.fastcricketscore.SplashExit.Privacy_Policy_Activity;
import com.livecricket.matchupdate.fastcricketscore.SplashExit.X_Utils.AppSharedPref;
import com.personal.sdk.AdConstValue;
import com.personal.sdk.R$anim;
import g3.x;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class j implements View.OnClickListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f893j;
    public final /* synthetic */ Object k;

    public /* synthetic */ j(Object obj, int i10) {
        this.f893j = i10;
        this.k = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i10 = this.f893j;
        Object obj = this.k;
        switch (i10) {
            case 0:
                int i11 = SquadsActivity.f1624v;
                ((SquadsActivity) obj).onBackPressed();
                return;
            case 1:
                ((MaterialDatePicker) obj).b();
                throw null;
            case 2:
                g3.d dVar = (g3.d) obj;
                EditText editText = dVar.f2125i;
                if (editText == null) {
                    return;
                }
                Editable text = editText.getText();
                if (text != null) {
                    text.clear();
                }
                dVar.p();
                return;
            case 3:
                ((g3.l) obj).t();
                return;
            case 4:
                x xVar = (x) obj;
                EditText editText2 = xVar.f;
                if (editText2 == null) {
                    return;
                }
                int selectionEnd = editText2.getSelectionEnd();
                EditText editText3 = xVar.f;
                if (editText3 == null || !(editText3.getTransformationMethod() instanceof PasswordTransformationMethod)) {
                    xVar.f.setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    xVar.f.setTransformationMethod(null);
                }
                if (selectionEnd >= 0) {
                    xVar.f.setSelection(selectionEnd);
                }
                xVar.p();
                return;
            case 5:
                Privacy_Policy_Activity privacy_Policy_Activity = (Privacy_Policy_Activity) obj;
                if (privacy_Policy_Activity.f1670r.isChecked()) {
                    AppSharedPref.putBoolean(AdConstValue.isCheckPrivacy, true);
                    p4.j.a(privacy_Policy_Activity, new a4.g(privacy_Policy_Activity, 25), false);
                    return;
                } else {
                    privacy_Policy_Activity.f1671s.startAnimation(AnimationUtils.loadAnimation(privacy_Policy_Activity, R$anim.ad_shake));
                    return;
                }
            case 6:
                int i12 = TournamentListActivity.f1597t;
                ((TournamentListActivity) obj).onBackPressed();
                return;
            default:
                int i13 = WebLiveStreamingActivity.B;
                ((WebLiveStreamingActivity) obj).onBackPressed();
                return;
        }
    }
}
