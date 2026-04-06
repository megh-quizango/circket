package p4;

import android.app.Dialog;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import com.livecricket.matchupdate.fastcricketscore.SplashExit.OneStartActivity;
import com.livecricket.matchupdate.fastcricketscore.SplashExit.X_Utils.AppSharedPref;
import com.personal.sdk.AdConstValue;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class h implements View.OnClickListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Button f2885j;
    public final /* synthetic */ EditText k;
    public final /* synthetic */ Dialog l;
    public final /* synthetic */ OneStartActivity m;

    public h(Button button, EditText editText, Dialog dialog, OneStartActivity oneStartActivity) {
        this.f2885j = button;
        this.k = editText;
        this.l = dialog;
        this.m = oneStartActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean zEqualsIgnoreCase = this.f2885j.getText().toString().equalsIgnoreCase("Submit");
        Dialog dialog = this.l;
        OneStartActivity oneStartActivity = this.m;
        if (!zEqualsIgnoreCase) {
            dialog.dismiss();
            AppSharedPref.putBoolean(AdConstValue.isRateDialogCheck, true);
            a.a(oneStartActivity);
        } else if (this.k.getText().toString().isEmpty()) {
            AppSharedPref.putBoolean(AdConstValue.isRateDialogCheck, false);
            Toast.makeText(oneStartActivity, "Please Write Your Comment", 0).show();
        } else {
            dialog.dismiss();
            AppSharedPref.putBoolean(AdConstValue.isRateDialogCheck, true);
            Toast.makeText(oneStartActivity, "Thank you for your helpful feedback", 0).show();
        }
    }
}
