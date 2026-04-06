package d4;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.commantary.Over;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class f extends RecyclerView.Adapter {
    public static boolean f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Activity f1801a;
    public final j4.d b;
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();

    public f(Activity activity, j4.d dVar) {
        this.f1801a = activity;
        this.b = dVar;
        f = false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.e.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i10) {
        j4.d dVar;
        e eVar = (e) viewHolder;
        ArrayList arrayList = this.e;
        Over over = (Over) arrayList.get(i10);
        if (over.getOverNumber() == null || over.getOverNumber().intValue() != 0) {
            ((RecyclerView) eVar.f1800a.l).setVisibility(0);
            ((TextView) eVar.f1800a.m).setText("OVER " + over.getOverNumber() + "  " + over.getTotalInningRuns() + "-" + over.getTotalInningWickets() + " RUNS " + over.getTotalRuns());
            eVar.b.a(over.getBalls(), over.getOverNumber());
        } else {
            try {
                ((TextView) eVar.f1800a.m).setText(over.getBalls().get(0).getComments().get(0).getMessage());
                ((RecyclerView) eVar.f1800a.l).setVisibility(8);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (i10 != arrayList.size() - 1 || f || (dVar = this.b) == null || over.getOverNumber() == null || over.getOverNumber().intValue() == 0) {
            return;
        }
        f = true;
        dVar.a(over.getOverNumber().toString());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        l0.h hVarG = l0.h.g(LayoutInflater.from(viewGroup.getContext()), viewGroup);
        e eVar = new e((LinearLayout) hVarG.k);
        eVar.f1800a = hVarG;
        RecyclerView recyclerView = (RecyclerView) hVarG.l;
        recyclerView.setItemAnimator(new DefaultItemAnimator());
        Activity activity = this.f1801a;
        recyclerView.setLayoutManager(new LinearLayoutManager(activity, 1, false));
        recyclerView.setRecycledViewPool(new RecyclerView.RecycledViewPool());
        b bVar = new b(activity);
        eVar.b = bVar;
        recyclerView.setAdapter(bVar);
        return eVar;
    }
}
