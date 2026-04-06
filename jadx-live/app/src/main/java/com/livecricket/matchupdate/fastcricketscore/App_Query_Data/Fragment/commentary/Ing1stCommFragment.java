package com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Fragment.commentary;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.extractor.metadata.icy.IcyHeaders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.c;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ApiClient.ApiInterface;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.CommonUtils.ViewPagerFragment;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.commantary.CommentsMain;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.commantary.Inning;
import com.livecricket.matchupdate.fastcricketscore.R;
import d4.d;
import k4.a;
import k4.b;
import l0.h;
import retrofit2.Call;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class Ing1stCommFragment extends ViewPagerFragment {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public d f1635j;
    public Call k;
    public Call l;
    public h m;
    public Inning n;
    public final a o = new a(this, 0);

    public static void d(Ing1stCommFragment ing1stCommFragment) {
        h hVar = ing1stCommFragment.m;
        if (hVar != null) {
            ((ImageView) hVar.l).setVisibility(8);
        }
    }

    @Override // com.livecricket.matchupdate.fastcricketscore.App_Query_Data.CommonUtils.ViewPagerFragment
    public final void b() {
        e();
    }

    public final void e() {
        if (getActivity() == null || getActivity().isDestroyed()) {
            return;
        }
        h hVar = this.m;
        if (hVar != null) {
            ((ImageView) hVar.l).setVisibility(0);
        }
        Call<CommentsMain> matchComments = ((ApiInterface) i4.a.a().create(ApiInterface.class)).getMatchComments(j4.a.b, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
        this.k = matchComments;
        matchComments.enqueue(new a(this, 1));
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.m = h.f(layoutInflater, viewGroup);
        c.f(this).j().A(Integer.valueOf(R.drawable.loading_spinner)).x((ImageView) this.m.l);
        RecyclerView recyclerView = (RecyclerView) this.m.m;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setRecycledViewPool(new RecyclerView.RecycledViewPool());
        recyclerView.setItemAnimator(new b());
        d dVar = new d(getActivity(), this.o);
        this.f1635j = dVar;
        recyclerView.setAdapter(dVar);
        e();
        return (ConstraintLayout) this.m.k;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        Call call = this.k;
        if (call != null) {
            call.cancel();
        }
        Call call2 = this.l;
        if (call2 != null) {
            call2.cancel();
        }
        super.onDestroy();
    }
}
