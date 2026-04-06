package f4;

import android.app.Activity;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBindings;
import androidx.webkit.ProxyConfig;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.score.Bowler;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.score.Player;
import com.livecricket.matchupdate.fastcricketscore.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class b extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f2015a = new ArrayList();
    public ArrayList b = new ArrayList();

    public b(Activity activity) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ArrayList arrayList = this.f2015a;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i10) {
        Bowler bowler = (Bowler) this.f2015a.get(i10);
        q4.c cVar = ((a) viewHolder).f2014a;
        AppCompatTextView appCompatTextView = (AppCompatTextView) cVar.n;
        appCompatTextView.setTextColor((bowler.getIsOnStrike() == null || !bowler.getIsOnStrike().booleanValue()) ? Color.parseColor("#FFFFFF") : Color.parseColor("#074DBB"));
        Integer playerId = bowler.getPlayerId();
        Boolean isOnStrike = bowler.getIsOnStrike();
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
                    if (isOnStrike == null || !isOnStrike.booleanValue()) {
                        displayName = player.getDisplayName();
                    } else {
                        displayName = player.getDisplayName() + ProxyConfig.MATCH_ALL_SCHEMES;
                    }
                }
            }
        }
        appCompatTextView.setText(displayName);
        ((AppCompatTextView) cVar.o).setText(bowler.getOversBowled() + "." + bowler.getBallsBowled());
        ((AppCompatTextView) cVar.m).setText(String.valueOf(bowler.getMaidensBowled()));
        ((AppCompatTextView) cVar.p).setText(String.valueOf(bowler.getRunsConceded()));
        ((AppCompatTextView) cVar.f2942q).setText(String.valueOf(bowler.getWicketsTaken()));
        ((AppCompatTextView) cVar.l).setText(String.valueOf(bowler.getEconomy()));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.view_inning_bowl_item, viewGroup, false);
        int i11 = R.id.tv_bowl_eco;
        AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i11);
        if (appCompatTextView != null) {
            i11 = R.id.tv_bowl_m;
            AppCompatTextView appCompatTextView2 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i11);
            if (appCompatTextView2 != null) {
                i11 = R.id.tv_bowl_men_nm;
                AppCompatTextView appCompatTextView3 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i11);
                if (appCompatTextView3 != null) {
                    i11 = R.id.tv_bowl_o;
                    AppCompatTextView appCompatTextView4 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i11);
                    if (appCompatTextView4 != null) {
                        i11 = R.id.tv_bowl_r;
                        AppCompatTextView appCompatTextView5 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i11);
                        if (appCompatTextView5 != null) {
                            i11 = R.id.tv_bowl_w;
                            AppCompatTextView appCompatTextView6 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i11);
                            if (appCompatTextView6 != null) {
                                LinearLayout linearLayout = (LinearLayout) viewInflate;
                                q4.c cVar = new q4.c(linearLayout, appCompatTextView, appCompatTextView2, appCompatTextView3, appCompatTextView4, appCompatTextView5, appCompatTextView6);
                                a aVar = new a(linearLayout);
                                aVar.f2014a = cVar;
                                return aVar;
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i11)));
    }
}
