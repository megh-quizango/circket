package k4;

import android.widget.ImageView;
import androidx.exifinterface.media.ExifInterface;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ApiClient.ApiInterface;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Fragment.commentary.Ing2ndCommFragment;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.commantary.CommentsMain;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.commantary.Inning;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.commantary.Over;
import java.util.ArrayList;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements j4.d, Callback {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2462j;
    public final /* synthetic */ Ing2ndCommFragment k;

    public /* synthetic */ c(Ing2ndCommFragment ing2ndCommFragment, int i10) {
        this.f2462j = i10;
        this.k = ing2ndCommFragment;
    }

    @Override // j4.d
    public void a(String str) {
        Ing2ndCommFragment ing2ndCommFragment = this.k;
        if (ing2ndCommFragment.getActivity() == null || ing2ndCommFragment.getActivity().isDestroyed()) {
            return;
        }
        l0.h hVar = ing2ndCommFragment.m;
        if (hVar != null) {
            ((ImageView) hVar.l).setVisibility(0);
        }
        Call<CommentsMain> matchCommentsByOver = ((ApiInterface) i4.a.a().create(ApiInterface.class)).getMatchCommentsByOver(j4.a.b, ExifInterface.GPS_MEASUREMENT_2D, str);
        ing2ndCommFragment.l = matchCommentsByOver;
        matchCommentsByOver.enqueue(new c(ing2ndCommFragment, 2));
    }

    @Override // retrofit2.Callback
    public void onFailure(Call call, Throwable th) {
        switch (this.f2462j) {
            case 1:
                Ing2ndCommFragment.d(this.k);
                break;
            default:
                Ing2ndCommFragment.d(this.k);
                break;
        }
    }

    @Override // retrofit2.Callback
    public void onResponse(Call call, Response response) {
        switch (this.f2462j) {
            case 1:
                Ing2ndCommFragment ing2ndCommFragment = this.k;
                if (ing2ndCommFragment.getActivity() == null || ing2ndCommFragment.getActivity().isDestroyed()) {
                    Ing2ndCommFragment.d(ing2ndCommFragment);
                } else {
                    if (response.isSuccessful() && response.body() != null) {
                        CommentsMain commentsMain = (CommentsMain) response.body();
                        if (commentsMain.getInnings() != null && commentsMain.getInnings().size() > 1) {
                            Inning inning = commentsMain.getInnings().get(1);
                            ing2ndCommFragment.n = inning;
                            if (inning.getOvers() != null) {
                                d4.f fVar = ing2ndCommFragment.f1636j;
                                ArrayList<Over> overs = ing2ndCommFragment.n.getOvers();
                                ArrayList arrayList = fVar.c;
                                arrayList.clear();
                                if (overs != null) {
                                    arrayList.addAll(overs);
                                }
                                ArrayList arrayList2 = fVar.e;
                                arrayList2.clear();
                                arrayList2.addAll(fVar.c);
                                arrayList2.addAll(fVar.d);
                                fVar.notifyDataSetChanged();
                            }
                        }
                    }
                    Ing2ndCommFragment.d(ing2ndCommFragment);
                }
                break;
            default:
                Ing2ndCommFragment ing2ndCommFragment2 = this.k;
                if (ing2ndCommFragment2.getActivity() == null || ing2ndCommFragment2.getActivity().isDestroyed()) {
                    Ing2ndCommFragment.d(ing2ndCommFragment2);
                } else {
                    if (response.isSuccessful() && response.body() != null) {
                        CommentsMain commentsMain2 = (CommentsMain) response.body();
                        if (commentsMain2.getInnings() != null && commentsMain2.getInnings().size() > 1) {
                            Inning inning2 = commentsMain2.getInnings().get(1);
                            ing2ndCommFragment2.n = inning2;
                            if (inning2.getOvers() != null) {
                                d4.f fVar2 = ing2ndCommFragment2.f1636j;
                                ArrayList<Over> overs2 = ing2ndCommFragment2.n.getOvers();
                                if (overs2 != null) {
                                    fVar2.d.addAll(overs2);
                                }
                                ArrayList arrayList3 = fVar2.e;
                                arrayList3.clear();
                                arrayList3.addAll(fVar2.c);
                                arrayList3.addAll(fVar2.d);
                                d4.f.f = false;
                                fVar2.notifyDataSetChanged();
                            }
                        }
                    }
                    Ing2ndCommFragment.d(ing2ndCommFragment2);
                }
                break;
        }
    }
}
