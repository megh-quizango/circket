package k4;

import android.widget.ImageView;
import androidx.media3.extractor.metadata.icy.IcyHeaders;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ApiClient.ApiInterface;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Fragment.commentary.Ing1stCommFragment;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.commantary.CommentsMain;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.commantary.Inning;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.commantary.Over;
import java.util.ArrayList;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements j4.d, Callback {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2461j;
    public final /* synthetic */ Ing1stCommFragment k;

    public /* synthetic */ a(Ing1stCommFragment ing1stCommFragment, int i10) {
        this.f2461j = i10;
        this.k = ing1stCommFragment;
    }

    @Override // j4.d
    public void a(String str) {
        Ing1stCommFragment ing1stCommFragment = this.k;
        if (ing1stCommFragment.getActivity() == null || ing1stCommFragment.getActivity().isDestroyed()) {
            return;
        }
        l0.h hVar = ing1stCommFragment.m;
        if (hVar != null) {
            ((ImageView) hVar.l).setVisibility(0);
        }
        Call<CommentsMain> matchCommentsByOver = ((ApiInterface) i4.a.a().create(ApiInterface.class)).getMatchCommentsByOver(j4.a.b, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, str);
        ing1stCommFragment.l = matchCommentsByOver;
        matchCommentsByOver.enqueue(new a(ing1stCommFragment, 2));
    }

    @Override // retrofit2.Callback
    public void onFailure(Call call, Throwable th) {
        switch (this.f2461j) {
            case 1:
                Ing1stCommFragment.d(this.k);
                break;
            default:
                Ing1stCommFragment.d(this.k);
                break;
        }
    }

    @Override // retrofit2.Callback
    public void onResponse(Call call, Response response) {
        switch (this.f2461j) {
            case 1:
                Ing1stCommFragment ing1stCommFragment = this.k;
                if (ing1stCommFragment.getActivity() == null || ing1stCommFragment.getActivity().isDestroyed()) {
                    Ing1stCommFragment.d(ing1stCommFragment);
                } else {
                    if (response.isSuccessful() && response.body() != null) {
                        CommentsMain commentsMain = (CommentsMain) response.body();
                        if (commentsMain.getInnings() != null && !commentsMain.getInnings().isEmpty()) {
                            Inning inning = commentsMain.getInnings().get(0);
                            ing1stCommFragment.n = inning;
                            if (inning.getOvers() != null) {
                                d4.d dVar = ing1stCommFragment.f1635j;
                                ArrayList<Over> overs = ing1stCommFragment.n.getOvers();
                                ArrayList arrayList = dVar.c;
                                arrayList.clear();
                                arrayList.addAll(overs);
                                ArrayList arrayList2 = dVar.e;
                                arrayList2.clear();
                                arrayList2.addAll(dVar.c);
                                arrayList2.addAll(dVar.d);
                                dVar.notifyDataSetChanged();
                            }
                        }
                    }
                    Ing1stCommFragment.d(ing1stCommFragment);
                }
                break;
            default:
                Ing1stCommFragment ing1stCommFragment2 = this.k;
                if (ing1stCommFragment2.getActivity() == null || ing1stCommFragment2.getActivity().isDestroyed()) {
                    Ing1stCommFragment.d(ing1stCommFragment2);
                } else {
                    if (response.isSuccessful() && response.body() != null) {
                        CommentsMain commentsMain2 = (CommentsMain) response.body();
                        if (commentsMain2.getInnings() != null && !commentsMain2.getInnings().isEmpty()) {
                            Inning inning2 = commentsMain2.getInnings().get(0);
                            ing1stCommFragment2.n = inning2;
                            if (inning2.getOvers() != null) {
                                d4.d dVar2 = ing1stCommFragment2.f1635j;
                                ArrayList<Over> overs2 = ing1stCommFragment2.n.getOvers();
                                ArrayList arrayList3 = dVar2.e;
                                ArrayList arrayList4 = dVar2.d;
                                int size = arrayList3.size();
                                arrayList4.addAll(overs2);
                                ArrayList arrayList5 = dVar2.e;
                                arrayList5.clear();
                                arrayList5.addAll(dVar2.c);
                                arrayList5.addAll(arrayList4);
                                dVar2.notifyItemRangeInserted(size, overs2.size());
                                d4.d.f = false;
                            }
                        }
                    }
                    Ing1stCommFragment.d(ing1stCommFragment2);
                }
                break;
        }
    }
}
