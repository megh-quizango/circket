package com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Fragment.commentary;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ApiClient.ApiInterface;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.CommonUtils.ViewPagerFragment;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.commantary.CommentsMain;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.commantary.Inning;
import com.livecricket.matchupdate.fastcricketscore.R;
import d4.f;
import i4.a;
import k4.c;
import k4.d;
import l0.h;
import retrofit2.Call;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class Ing2ndCommFragment extends ViewPagerFragment {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public f f1636j;
    public Call k;
    public Call l;
    public h m;
    public Inning n;
    public final c o = new c(this, 0);

    public static void d(Ing2ndCommFragment ing2ndCommFragment) {
        h hVar = ing2ndCommFragment.m;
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
        Call<CommentsMain> matchComments = ((ApiInterface) a.a().create(ApiInterface.class)).getMatchComments(j4.a.b, ExifInterface.GPS_MEASUREMENT_2D);
        this.k = matchComments;
        matchComments.enqueue(new c(this, 1));
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.m = h.f(layoutInflater, viewGroup);
        com.bumptech.glide.c.f(this).j().A(Integer.valueOf(R.drawable.loading_spinner)).x((ImageView) this.m.l);
        RecyclerView recyclerView = (RecyclerView) this.m.m;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setRecycledViewPool(new RecyclerView.RecycledViewPool());
        recyclerView.setItemAnimator(new d());
        f fVar = new f(getActivity(), this.o);
        this.f1636j = fVar;
        recyclerView.setAdapter(fVar);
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
