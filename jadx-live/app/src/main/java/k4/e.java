package k4;

import android.widget.ImageView;
import androidx.exifinterface.media.ExifInterface;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ApiClient.ApiInterface;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Fragment.commentary.Ing3rdCommFragment;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.commantary.CommentsMain;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.commantary.Inning;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.commantary.Over;
import java.util.ArrayList;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class e implements j4.d, Callback {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2463j;
    public final /* synthetic */ Ing3rdCommFragment k;

    public /* synthetic */ e(Ing3rdCommFragment ing3rdCommFragment, int i10) {
        this.f2463j = i10;
        this.k = ing3rdCommFragment;
    }

    @Override // j4.d
    public void a(String str) {
        Ing3rdCommFragment ing3rdCommFragment = this.k;
        if (ing3rdCommFragment.getActivity() == null || ing3rdCommFragment.getActivity().isDestroyed()) {
            return;
        }
        l0.h hVar = ing3rdCommFragment.m;
        if (hVar != null) {
            ((ImageView) hVar.l).setVisibility(0);
        }
        Call<CommentsMain> matchCommentsByOver = ((ApiInterface) i4.a.a().create(ApiInterface.class)).getMatchCommentsByOver(j4.a.b, ExifInterface.GPS_MEASUREMENT_3D, str);
        ing3rdCommFragment.l = matchCommentsByOver;
        matchCommentsByOver.enqueue(new e(ing3rdCommFragment, 2));
    }

    @Override // retrofit2.Callback
    public void onFailure(Call call, Throwable th) {
        switch (this.f2463j) {
            case 1:
                Ing3rdCommFragment.d(this.k);
                break;
            default:
                Ing3rdCommFragment.d(this.k);
                break;
        }
    }

    @Override // retrofit2.Callback
    public void onResponse(Call call, Response response) {
        switch (this.f2463j) {
            case 1:
                Ing3rdCommFragment ing3rdCommFragment = this.k;
                if (ing3rdCommFragment.getActivity() == null || ing3rdCommFragment.getActivity().isDestroyed()) {
                    Ing3rdCommFragment.d(ing3rdCommFragment);
                } else {
                    if (response.isSuccessful() && response.body() != null) {
                        CommentsMain commentsMain = (CommentsMain) response.body();
                        if (commentsMain.getInnings() != null && commentsMain.getInnings().size() > 2) {
                            Inning inning = commentsMain.getInnings().get(2);
                            ing3rdCommFragment.n = inning;
                            if (inning.getOvers() != null) {
                                d4.h hVar = ing3rdCommFragment.f1637j;
                                ArrayList<Over> overs = ing3rdCommFragment.n.getOvers();
                                ArrayList arrayList = hVar.c;
                                arrayList.clear();
                                if (overs != null) {
                                    arrayList.addAll(overs);
                                }
                                ArrayList arrayList2 = hVar.e;
                                arrayList2.clear();
                                arrayList2.addAll(hVar.c);
                                arrayList2.addAll(hVar.d);
                                hVar.notifyDataSetChanged();
                            }
                        }
                    }
                    Ing3rdCommFragment.d(ing3rdCommFragment);
                }
                break;
            default:
                Ing3rdCommFragment ing3rdCommFragment2 = this.k;
                if (ing3rdCommFragment2.getActivity() == null || ing3rdCommFragment2.getActivity().isDestroyed()) {
                    Ing3rdCommFragment.d(ing3rdCommFragment2);
                } else {
                    if (response.isSuccessful() && response.body() != null) {
                        CommentsMain commentsMain2 = (CommentsMain) response.body();
                        if (commentsMain2.getInnings() != null && commentsMain2.getInnings().size() > 2) {
                            Inning inning2 = commentsMain2.getInnings().get(2);
                            ing3rdCommFragment2.n = inning2;
                            if (inning2.getOvers() != null) {
                                d4.h hVar2 = ing3rdCommFragment2.f1637j;
                                ArrayList<Over> overs2 = ing3rdCommFragment2.n.getOvers();
                                if (overs2 != null) {
                                    hVar2.d.addAll(overs2);
                                }
                                ArrayList arrayList3 = hVar2.e;
                                arrayList3.clear();
                                arrayList3.addAll(hVar2.c);
                                arrayList3.addAll(hVar2.d);
                                d4.h.f = false;
                                hVar2.notifyDataSetChanged();
                            }
                        }
                    }
                    Ing3rdCommFragment.d(ing3rdCommFragment2);
                }
                break;
        }
    }
}
