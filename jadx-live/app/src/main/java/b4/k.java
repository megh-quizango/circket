package b4;

import androidx.viewpager.widget.ViewPager;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Activity.SquadsActivity;
import com.personal.sdk.FlowManage;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class k extends ViewPager.SimpleOnPageChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SquadsActivity f894a;

    public k(SquadsActivity squadsActivity) {
        this.f894a = squadsActivity;
    }

    @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i10) {
        FlowManage.showInterstitialView(this.f894a, new c(2));
    }
}
