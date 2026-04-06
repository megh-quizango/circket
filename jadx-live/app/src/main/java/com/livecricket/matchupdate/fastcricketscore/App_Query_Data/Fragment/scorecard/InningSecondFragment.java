package com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Fragment.scorecard;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.CommonUtils.ViewPagerFragment;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.score.Inning;
import f4.b;
import f4.d;
import f4.f;
import java.util.ArrayList;
import q4.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class InningSecondFragment extends ViewPagerFragment {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public f f1644j;
    public b k;
    public d l;
    public e m;
    public Inning n;
    public ArrayList o = new ArrayList();

    @Override // com.livecricket.matchupdate.fastcricketscore.App_Query_Data.CommonUtils.ViewPagerFragment
    public final void c(Inning inning, ArrayList arrayList) {
        if (inning != null) {
            d(inning, arrayList);
        }
    }

    public final void d(Inning inning, ArrayList arrayList) {
        this.m.k.setText(inning.getTotalExtras().toString() + " (" + inning.getWideBalls() + "w, " + inning.getNoBalls() + "nb, " + inning.getByesRuns() + "b, " + inning.getLegByesRuns() + " lb) ");
        TextView textView = this.m.l;
        StringBuilder sb = new StringBuilder();
        sb.append(inning.getRunsScored().toString());
        sb.append("/");
        sb.append(inning.getNumberOfWicketsFallen().toString());
        sb.append(" (");
        sb.append(inning.getOversBowled());
        sb.append(" overs)");
        textView.setText(sb.toString());
        f fVar = this.f1644j;
        fVar.f2019a = inning.getBatsmen();
        fVar.b = arrayList;
        fVar.notifyDataSetChanged();
        b bVar = this.k;
        bVar.f2015a = inning.getBowlers();
        bVar.b = arrayList;
        bVar.notifyDataSetChanged();
        d dVar = this.l;
        dVar.f2017a = inning.getWickets();
        dVar.b = arrayList;
        dVar.notifyDataSetChanged();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.n = (Inning) arguments.getSerializable("2ndInning");
        this.o = (ArrayList) arguments.getSerializable("playerList");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        e eVarA = e.a(layoutInflater, viewGroup);
        this.m = eVarA;
        RecyclerView recyclerView = (RecyclerView) eVarA.o;
        getActivity();
        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        ((RecyclerView) this.m.o).setItemAnimator(new DefaultItemAnimator());
        f fVar = new f(getActivity());
        this.f1644j = fVar;
        ((RecyclerView) this.m.o).setAdapter(fVar);
        RecyclerView recyclerView2 = (RecyclerView) this.m.p;
        getActivity();
        recyclerView2.setLayoutManager(new LinearLayoutManager(getActivity()));
        ((RecyclerView) this.m.p).setItemAnimator(new DefaultItemAnimator());
        b bVar = new b(getActivity());
        this.k = bVar;
        ((RecyclerView) this.m.p).setAdapter(bVar);
        RecyclerView recyclerView3 = (RecyclerView) this.m.n;
        getActivity();
        recyclerView3.setLayoutManager(new LinearLayoutManager(getActivity()));
        ((RecyclerView) this.m.n).setItemAnimator(new DefaultItemAnimator());
        d dVar = new d(getActivity());
        this.l = dVar;
        ((RecyclerView) this.m.n).setAdapter(dVar);
        Inning inning = this.n;
        if (inning != null) {
            d(inning, this.o);
        }
        return (NestedScrollView) this.m.m;
    }
}
