package a4;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.ads.NativeAdLayout;
import com.livecricket.matchupdate.fastcricketscore.R;
import com.personal.sdk.AdConstValue;
import com.personal.sdk.Ad_SharedPref;
import com.personal.sdk.FlowManage;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FrameLayout f134a;

    public d(View view) {
        super(view);
        FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.fb_native_ad_container);
        this.f134a = frameLayout;
        if (Ad_SharedPref.getInteger(AdConstValue.Native_Banner_OnCreate_Resume_Status, 0).intValue() == 1) {
            FlowManage.getInstance((Activity) frameLayout.getContext()).showOnResumeNativeView((Activity) frameLayout.getContext(), (NativeAdLayout) view.findViewById(R.id.native_container), (ImageView) view.findViewById(R.id.native_space_img), false, FlowManage.NATIVE_BIG);
        } else {
            FlowManage.getInstance((Activity) frameLayout.getContext()).showNativeView((Activity) frameLayout.getContext(), (NativeAdLayout) view.findViewById(R.id.native_container), (ImageView) view.findViewById(R.id.native_space_img), false, FlowManage.NATIVE_BIG);
        }
    }
}
