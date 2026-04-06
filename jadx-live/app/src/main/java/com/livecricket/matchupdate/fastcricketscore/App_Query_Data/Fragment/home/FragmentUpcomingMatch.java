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
import d0.c;
import e4.e;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class FragmentUpcomingMatch extends Fragment {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public e f1641j;
    public c k;
    public ArrayList l = new ArrayList();
    public final g m = new g(this, 13);

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.k = c.j(layoutInflater, viewGroup);
        if (getActivity() instanceof HomeCricActivity) {
            ((HomeCricActivity) getActivity()).p = this.m;
        }
        RecyclerView recyclerView = (RecyclerView) this.k.l;
        recyclerView.setItemAnimator(new DefaultItemAnimator());
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext(), 1, false));
        recyclerView.setRecycledViewPool(new RecyclerView.RecycledViewPool());
        e eVar = new e(requireActivity());
        this.f1641j = eVar;
        recyclerView.setAdapter(eVar);
        return (RelativeLayout) this.k.k;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.k = null;
    }
}
