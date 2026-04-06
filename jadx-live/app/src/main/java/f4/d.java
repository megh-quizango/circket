package f4;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBindings;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.score.Player;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.score.Wicket;
import com.livecricket.matchupdate.fastcricketscore.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class d extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f2017a = new ArrayList();
    public ArrayList b = new ArrayList();

    public d(Activity activity) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ArrayList arrayList = this.f2017a;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i10) {
        Wicket wicket = (Wicket) this.f2017a.get(i10);
        q1.a aVar = ((c) viewHolder).f2016a;
        AppCompatTextView appCompatTextView = (AppCompatTextView) aVar.l;
        Integer playerId = wicket.getPlayerId();
        ArrayList arrayList = this.b;
        String displayName = "";
        if (arrayList != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = this.b;
            int size = arrayList2.size();
            int i11 = 0;
            while (true) {
                if (i11 >= size) {
                    break;
                }
                Object obj = arrayList2.get(i11);
                i11++;
                Player player = (Player) obj;
                if (playerId.equals(player.getId())) {
                    displayName = player.getDisplayName();
                    break;
                }
            }
        }
        appCompatTextView.setText(displayName);
        ((AppCompatTextView) aVar.m).setText(wicket.getOverBallDisplay());
        ((AppCompatTextView) aVar.n).setText(wicket.getRuns() + "-" + wicket.getOrder());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.view_fall_header_item, viewGroup, false);
        int i11 = R.id.tv_wkts_nm;
        AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i11);
        if (appCompatTextView != null) {
            i11 = R.id.tv_wkts_over;
            AppCompatTextView appCompatTextView2 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i11);
            if (appCompatTextView2 != null) {
                i11 = R.id.tv_wkts_score;
                AppCompatTextView appCompatTextView3 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i11);
                if (appCompatTextView3 != null) {
                    LinearLayout linearLayout = (LinearLayout) viewInflate;
                    q1.a aVar = new q1.a(linearLayout, appCompatTextView, appCompatTextView2, appCompatTextView3, 3);
                    c cVar = new c(linearLayout);
                    cVar.f2016a = aVar;
                    return cVar;
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i11)));
    }
}
