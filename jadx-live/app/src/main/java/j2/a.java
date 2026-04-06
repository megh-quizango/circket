package j2;

import android.view.KeyEvent;
import android.widget.CompoundButton;
import androidx.core.content.ContextCompat;
import androidx.core.widget.CompoundButtonCompat;
import com.google.android.material.chip.Chip;
import com.livecricket.matchupdate.fastcricketscore.R;
import com.livecricket.matchupdate.fastcricketscore.SplashExit.Privacy_Policy_Activity;
import o3.x;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2372a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ a(KeyEvent.Callback callback, int i10) {
        this.f2372a = i10;
        this.b = callback;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        int i10 = this.f2372a;
        KeyEvent.Callback callback = this.b;
        switch (i10) {
            case 0:
                Chip chip = (Chip) callback;
                s2.j jVar = chip.o;
                if (jVar != null) {
                    s2.a aVar = (s2.a) ((x) jVar).k;
                    if (!z10 ? aVar.e(chip, aVar.e) : aVar.a(chip)) {
                        aVar.d();
                    }
                }
                CompoundButton.OnCheckedChangeListener onCheckedChangeListener = chip.n;
                if (onCheckedChangeListener != null) {
                    onCheckedChangeListener.onCheckedChanged(compoundButton, z10);
                }
                break;
            default:
                Privacy_Policy_Activity privacy_Policy_Activity = (Privacy_Policy_Activity) callback;
                int i11 = Privacy_Policy_Activity.f1667u;
                privacy_Policy_Activity.getClass();
                if (!z10) {
                    CompoundButtonCompat.setButtonTintList(privacy_Policy_Activity.f1670r, ContextCompat.getColorStateList(privacy_Policy_Activity, R.color.checkbox_filter_tint));
                    privacy_Policy_Activity.l.setTextColor(privacy_Policy_Activity.getResources().getColor(R.color.white));
                    privacy_Policy_Activity.f1670r.setClickable(true);
                    privacy_Policy_Activity.f1670r.setEnabled(true);
                    privacy_Policy_Activity.f1670r.setFocusable(true);
                    privacy_Policy_Activity.k.setBackgroundResource(R.drawable.ic_ad_bg_btn_normal);
                    privacy_Policy_Activity.k.setTextColor(privacy_Policy_Activity.getResources().getColor(R.color.app_color));
                } else {
                    CompoundButtonCompat.setButtonTintList(privacy_Policy_Activity.f1670r, ContextCompat.getColorStateList(privacy_Policy_Activity, R.color.checkbox_filter_tint));
                    privacy_Policy_Activity.l.setTextColor(privacy_Policy_Activity.getResources().getColor(R.color.white));
                    privacy_Policy_Activity.f1670r.setClickable(false);
                    privacy_Policy_Activity.f1670r.setEnabled(false);
                    privacy_Policy_Activity.f1670r.setFocusable(false);
                    privacy_Policy_Activity.k.setBackgroundResource(R.drawable.ic_ad_bg_btn_pressed);
                    privacy_Policy_Activity.k.setTextColor(privacy_Policy_Activity.getResources().getColor(R.color.app_color));
                }
                break;
        }
    }
}
