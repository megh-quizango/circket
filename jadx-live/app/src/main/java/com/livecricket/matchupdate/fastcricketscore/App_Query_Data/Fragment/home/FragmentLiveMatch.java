package com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Fragment.home;

import a4.g;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Activity.HomeCricActivity;
import e4.c;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class FragmentLiveMatch extends Fragment {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public c f1639j;
    public d0.c k;
    public final g l;

    public FragmentLiveMatch() {
        new ArrayList();
        this.l = new g(this, 11);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.k = d0.c.j(layoutInflater, viewGroup);
        if (getActivity() instanceof HomeCricActivity) {
            ((HomeCricActivity) getActivity()).o = this.l;
        }
        RecyclerView recyclerView = (RecyclerView) this.k.l;
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext(), 1, false));
        recyclerView.setItemAnimator(new DefaultItemAnimator());
        recyclerView.setHasFixedSize(true);
        c cVar = new c(requireActivity());
        this.f1639j = cVar;
        recyclerView.setAdapter(cVar);
        return (RelativeLayout) this.k.k;
    }
}
