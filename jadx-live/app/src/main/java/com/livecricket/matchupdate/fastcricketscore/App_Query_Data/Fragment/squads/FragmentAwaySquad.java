package com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Fragment.squads;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.summary.Player;
import d0.c;
import g4.b;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class FragmentAwaySquad extends Fragment {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public b f1646j;
    public c k;
    public int l;
    public ArrayList m = new ArrayList();
    public final ArrayList n = new ArrayList();

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.l = arguments.getInt("awayId");
            this.m = (ArrayList) arguments.getSerializable("playerList");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        c cVarK = c.k(layoutInflater, viewGroup);
        this.k = cVarK;
        int i10 = 0;
        ((RecyclerView) cVarK.l).setLayoutManager(new LinearLayoutManager(requireContext(), 1, false));
        ((RecyclerView) this.k.l).setItemAnimator(new DefaultItemAnimator());
        ((RecyclerView) this.k.l).setHasFixedSize(true);
        b bVar = new b(requireActivity());
        this.f1646j = bVar;
        ((RecyclerView) this.k.l).setAdapter(bVar);
        ArrayList arrayList = this.n;
        arrayList.clear();
        ArrayList arrayList2 = this.m;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            ArrayList arrayList3 = this.m;
            int size = arrayList3.size();
            while (i10 < size) {
                Object obj = arrayList3.get(i10);
                i10++;
                Player player = (Player) obj;
                if (player != null && player.getTeamId() != null && player.getTeamId().intValue() == this.l) {
                    arrayList.add(player);
                }
            }
        }
        b bVar2 = this.f1646j;
        bVar2.b = arrayList;
        bVar2.notifyDataSetChanged();
        return (ConstraintLayout) this.k.k;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.k = null;
    }
}
