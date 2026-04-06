package m4;

import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.CommonUtils.ViewPagerFragment;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Fragment.commentary.Ing1stCommFragment;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Fragment.commentary.Ing2ndCommFragment;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Fragment.commentary.Ing3rdCommFragment;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Fragment.commentary.Ing4thCommFragment;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Fragment.summary.FragmentCommentary;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.commantary.CommentsMain;
import d4.k;
import java.util.ArrayList;
import l0.h;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements Callback {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ FragmentCommentary f2634j;

    public void a() {
        k kVar;
        FragmentCommentary fragmentCommentary = this.f2634j;
        if (!fragmentCommentary.isAdded() || (kVar = fragmentCommentary.k) == null) {
            return;
        }
        ArrayList arrayList = kVar.f1806a;
        if (arrayList.isEmpty()) {
            return;
        }
        ((ViewPagerFragment) androidx.compose.ui.graphics.vector.a.g(arrayList, 1)).b();
    }

    @Override // retrofit2.Callback
    public void onFailure(Call call, Throwable th) {
    }

    @Override // retrofit2.Callback
    public void onResponse(Call call, Response response) {
        FragmentCommentary fragmentCommentary = this.f2634j;
        if (!fragmentCommentary.isAdded() || response.body() == null) {
            return;
        }
        CommentsMain commentsMain = (CommentsMain) response.body();
        if (commentsMain.getInnings() == null) {
            return;
        }
        int size = commentsMain.getInnings().size();
        if (size >= 1) {
            fragmentCommentary.k.a(new Ing1stCommFragment(), FragmentCommentary.b(0, "1st", commentsMain));
        }
        if (size >= 2) {
            fragmentCommentary.k.a(new Ing2ndCommFragment(), FragmentCommentary.b(1, "2nd", commentsMain));
        }
        if (size >= 3) {
            fragmentCommentary.k.a(new Ing3rdCommFragment(), FragmentCommentary.b(2, "3rd", commentsMain));
        }
        if (size >= 4) {
            fragmentCommentary.k.a(new Ing4thCommFragment(), FragmentCommentary.b(3, "4th", commentsMain));
        }
        ((ViewPager) fragmentCommentary.l.m).setOffscreenPageLimit(size);
        ((ViewPager) fragmentCommentary.l.m).setAdapter(fragmentCommentary.k);
        h hVar = fragmentCommentary.l;
        ((TabLayout) hVar.l).setupWithViewPager((ViewPager) hVar.m);
    }
}
