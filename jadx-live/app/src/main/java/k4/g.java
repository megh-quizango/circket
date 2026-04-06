package k4;

import android.widget.ImageView;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ApiClient.ApiInterface;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Fragment.commentary.Ing4thCommFragment;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.commantary.CommentsMain;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.commantary.Inning;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.commantary.Over;
import d4.j;
import java.util.ArrayList;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class g implements j4.d, Callback {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2464j;
    public final /* synthetic */ Ing4thCommFragment k;

    public /* synthetic */ g(Ing4thCommFragment ing4thCommFragment, int i10) {
        this.f2464j = i10;
        this.k = ing4thCommFragment;
    }

    @Override // j4.d
    public void a(String str) {
        Ing4thCommFragment ing4thCommFragment = this.k;
        if (ing4thCommFragment.getActivity() == null || ing4thCommFragment.getActivity().isDestroyed()) {
            return;
        }
        l0.h hVar = ing4thCommFragment.m;
        if (hVar != null) {
            ((ImageView) hVar.l).setVisibility(0);
        }
        Call<CommentsMain> matchCommentsByOver = ((ApiInterface) i4.a.a().create(ApiInterface.class)).getMatchCommentsByOver(j4.a.b, "4", str);
        ing4thCommFragment.l = matchCommentsByOver;
        matchCommentsByOver.enqueue(new g(ing4thCommFragment, 2));
    }

    @Override // retrofit2.Callback
    public void onFailure(Call call, Throwable th) {
        switch (this.f2464j) {
            case 1:
                Ing4thCommFragment.d(this.k);
                break;
            default:
                Ing4thCommFragment.d(this.k);
                break;
        }
    }

    @Override // retrofit2.Callback
    public void onResponse(Call call, Response response) {
        switch (this.f2464j) {
            case 1:
                Ing4thCommFragment ing4thCommFragment = this.k;
                if (ing4thCommFragment.getActivity() == null || ing4thCommFragment.getActivity().isDestroyed()) {
                    Ing4thCommFragment.d(ing4thCommFragment);
                } else {
                    if (response.isSuccessful() && response.body() != null) {
                        CommentsMain commentsMain = (CommentsMain) response.body();
                        if (commentsMain.getInnings() != null && commentsMain.getInnings().size() > 3) {
                            Inning inning = commentsMain.getInnings().get(3);
                            ing4thCommFragment.n = inning;
                            if (inning.getOvers() != null) {
                                j jVar = ing4thCommFragment.f1638j;
                                ArrayList<Over> overs = ing4thCommFragment.n.getOvers();
                                ArrayList arrayList = jVar.c;
                                arrayList.clear();
                                if (overs != null) {
                                    arrayList.addAll(overs);
                                }
                                ArrayList arrayList2 = jVar.e;
                                arrayList2.clear();
                                arrayList2.addAll(jVar.c);
                                arrayList2.addAll(jVar.d);
                                jVar.notifyDataSetChanged();
                            }
                        }
                    }
                    Ing4thCommFragment.d(ing4thCommFragment);
                }
                break;
            default:
                Ing4thCommFragment ing4thCommFragment2 = this.k;
                if (ing4thCommFragment2.getActivity() == null || ing4thCommFragment2.getActivity().isDestroyed()) {
                    Ing4thCommFragment.d(ing4thCommFragment2);
                } else {
                    if (response.isSuccessful() && response.body() != null) {
                        CommentsMain commentsMain2 = (CommentsMain) response.body();
                        if (commentsMain2.getInnings() != null && commentsMain2.getInnings().size() > 3) {
                            Inning inning2 = commentsMain2.getInnings().get(3);
                            ing4thCommFragment2.n = inning2;
                            if (inning2.getOvers() != null) {
                                j jVar2 = ing4thCommFragment2.f1638j;
                                ArrayList<Over> overs2 = ing4thCommFragment2.n.getOvers();
                                if (overs2 != null) {
                                    jVar2.d.addAll(overs2);
                                }
                                ArrayList arrayList3 = jVar2.e;
                                arrayList3.clear();
                                arrayList3.addAll(jVar2.c);
                                arrayList3.addAll(jVar2.d);
                                j.f = false;
                                jVar2.notifyDataSetChanged();
                            }
                        }
                    }
                    Ing4thCommFragment.d(ing4thCommFragment2);
                }
                break;
        }
    }
}
