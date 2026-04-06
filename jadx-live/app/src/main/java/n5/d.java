package n5;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.view.WindowManager;
import com.onesignal.core.R$string;
import java.util.Arrays;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d {
    public static final d INSTANCE = new d();

    private d() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$0(c callback, DialogInterface dialogInterface, int i10) {
        s.g(callback, "$callback");
        callback.onAccept();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$1(c callback, DialogInterface dialogInterface, int i10) {
        s.g(callback, "$callback");
        callback.onDecline();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$2(c callback, DialogInterface dialogInterface) {
        s.g(callback, "$callback");
        callback.onDecline();
    }

    public final void show(Activity activity, String titlePrefix, String previouslyDeniedPostfix, final c callback) {
        s.g(activity, "activity");
        s.g(titlePrefix, "titlePrefix");
        s.g(previouslyDeniedPostfix, "previouslyDeniedPostfix");
        s.g(callback, "callback");
        String string = activity.getString(R$string.permission_not_available_title);
        s.f(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{titlePrefix}, 1));
        String string2 = activity.getString(R$string.permission_not_available_message);
        s.f(string2, "getString(...)");
        try {
            new AlertDialog.Builder(activity).setTitle(str).setMessage(String.format(string2, Arrays.copyOf(new Object[]{previouslyDeniedPostfix}, 1))).setPositiveButton(R$string.permission_not_available_open_settings_option, new a(callback, 0)).setNegativeButton(R.string.no, new a(callback, 1)).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: n5.b
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    d.show$lambda$2(callback, dialogInterface);
                }
            }).show();
        } catch (WindowManager.BadTokenException unused) {
            com.onesignal.debug.internal.logging.b.log(s5.c.ERROR, "Alert dialog for Android settings was skipped because the activity was unavailable to display it.");
            callback.onDecline();
        }
    }
}
