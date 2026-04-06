package p4;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.livecricket.matchupdate.fastcricketscore.R;
import com.livecricket.matchupdate.fastcricketscore.SplashExit.OneStartActivity;
import com.nabinbhandari.android.permissions.a;
import com.personal.sdk.R$style;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f2886a;
    public static boolean b;
    public static boolean c;

    public static void a(Activity activity, i iVar, boolean z10) {
        if (Build.VERSION.SDK_INT < 33) {
            iVar.d();
            return;
        }
        a.C0153a c0153a = new a.C0153a();
        c0153a.f1701j = "Info";
        c0153a.k = "Warning";
        com.nabinbhandari.android.permissions.a.a(activity, new String[]{"android.permission.POST_NOTIFICATIONS"}, "Please provide permission...", c0153a, new f(activity, iVar, z10));
    }

    public static void b(OneStartActivity oneStartActivity) {
        Dialog dialog = new Dialog(oneStartActivity, R$style.AD_CustomBottomSheetDialogTheme);
        dialog.setCancelable(true);
        dialog.setCancelable(true);
        dialog.setContentView(oneStartActivity.getLayoutInflater().inflate(R.layout.ad_rating_dialog, (ViewGroup) null));
        if (!oneStartActivity.isFinishing()) {
            dialog.show();
        }
        Window window = dialog.getWindow();
        window.setLayout(-1, -2);
        window.getAttributes().gravity = 80;
        window.setBackgroundDrawable(new ColorDrawable(0));
        dialog.setOnDismissListener(new g());
        ImageView imageView = (ImageView) dialog.findViewById(R.id.ivEmoji);
        ImageView imageView2 = (ImageView) dialog.findViewById(R.id.ivRating1);
        ImageView imageView3 = (ImageView) dialog.findViewById(R.id.ivRating2);
        ImageView imageView4 = (ImageView) dialog.findViewById(R.id.ivRating3);
        ImageView imageView5 = (ImageView) dialog.findViewById(R.id.ivRating4);
        ImageView imageView6 = (ImageView) dialog.findViewById(R.id.ivRating5);
        TextView textView = (TextView) dialog.findViewById(R.id.tvTitle);
        CardView cardView = (CardView) dialog.findViewById(R.id.card1);
        LinearLayout linearLayout = (LinearLayout) dialog.findViewById(R.id.llRatingFeedBack);
        LinearLayout linearLayout2 = (LinearLayout) dialog.findViewById(R.id.llRating1);
        LinearLayout linearLayout3 = (LinearLayout) dialog.findViewById(R.id.llRating2);
        LinearLayout linearLayout4 = (LinearLayout) dialog.findViewById(R.id.llRating3);
        LinearLayout linearLayout5 = (LinearLayout) dialog.findViewById(R.id.llRating4);
        LinearLayout linearLayout6 = (LinearLayout) dialog.findViewById(R.id.llRating5);
        EditText editText = (EditText) dialog.findViewById(R.id.etFeedBack);
        Button button = (Button) dialog.findViewById(R.id.btnSubmit);
        dialog.findViewById(R.id.iv_rating_close).setOnClickListener(new b4.a(dialog, 6));
        button.setOnClickListener(new h(button, editText, dialog, oneStartActivity));
        linearLayout2.setOnClickListener(new e(imageView, linearLayout, editText, cardView, textView, button, imageView2, imageView3, imageView4, imageView5, imageView6, 1));
        linearLayout3.setOnClickListener(new e(imageView, linearLayout, editText, cardView, button, textView, imageView2, imageView3, imageView4, imageView5, imageView6, 2));
        linearLayout4.setOnClickListener(new e(imageView, linearLayout, editText, cardView, button, textView, imageView2, imageView3, imageView4, imageView5, imageView6, 3));
        linearLayout5.setOnClickListener(new e(imageView, linearLayout, editText, cardView, button, textView, imageView2, imageView3, imageView4, imageView5, imageView6, 4));
        linearLayout6.setOnClickListener(new e(imageView, linearLayout, editText, cardView, textView, button, imageView2, imageView3, imageView4, imageView5, imageView6, 0));
    }
}
