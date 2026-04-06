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
import com.bumptech.glide.c;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ApiClient.ApiInterface;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.CommonUtils.ViewPagerFragment;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.commantary.CommentsMain;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.commantary.Inning;
import com.livecricket.matchupdate.fastcricketscore.R;
import d4.h;
import i4.a;
import k4.e;
import k4.f;
import retrofit2.Call;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class Ing3rdCommFragment extends ViewPagerFragment {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public h f1637j;
    public Call k;
    public Call l;
    public l0.h m;
    public Inning n;
    public final e o = new e(this, 0);

    public static void d(Ing3rdCommFragment ing3rdCommFragment) {
        l0.h hVar = ing3rdCommFragment.m;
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
        l0.h hVar = this.m;
        if (hVar != null) {
            ((ImageView) hVar.l).setVisibility(0);
        }
        Call<CommentsMain> matchComments = ((ApiInterface) a.a().create(ApiInterface.class)).getMatchComments(j4.a.b, ExifInterface.GPS_MEASUREMENT_3D);
        this.k = matchComments;
        matchComments.enqueue(new e(this, 1));
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.m = l0.h.f(layoutInflater, viewGroup);
        c.f(this).j().A(Integer.valueOf(R.drawable.loading_spinner)).x((ImageView) this.m.l);
        RecyclerView recyclerView = (RecyclerView) this.m.m;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setRecycledViewPool(new RecyclerView.RecycledViewPool());
        recyclerView.setItemAnimator(new f());
        h hVar = new h(getActivity(), this.o);
        this.f1637j = hVar;
        recyclerView.setAdapter(hVar);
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
