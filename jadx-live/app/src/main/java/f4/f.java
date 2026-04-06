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
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.score.Batsman;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.score.Player;
import com.livecricket.matchupdate.fastcricketscore.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class f extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f2019a = new ArrayList();
    public ArrayList b = new ArrayList();

    public f(Activity activity) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ArrayList arrayList = this.f2019a;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i10) {
        Batsman batsman = (Batsman) this.f2019a.get(i10);
        q4.f fVar = ((e) viewHolder).f2018a;
        AppCompatTextView appCompatTextView = fVar.o;
        appCompatTextView.setTextColor((batsman.getIsBatting() == null || !batsman.getIsBatting().booleanValue()) ? Color.parseColor("#FFFFFF") : Color.parseColor("#074DBB"));
        Integer playerId = batsman.getPlayerId();
        Boolean isOnStrike = batsman.getIsOnStrike();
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
        AppCompatTextView appCompatTextView2 = fVar.n;
        AppCompatTextView appCompatTextView3 = fVar.f2956q;
        AppCompatTextView appCompatTextView4 = fVar.l;
        AppCompatTextView appCompatTextView5 = fVar.k;
        AppCompatTextView appCompatTextView6 = fVar.m;
        AppCompatTextView appCompatTextView7 = fVar.p;
        appCompatTextView2.setText(batsman.getDismissalText());
        if (batsman.getDismissalText() == null || batsman.getDismissalText().isEmpty()) {
            appCompatTextView7.setText("-");
            appCompatTextView6.setText("-");
            appCompatTextView5.setText("-");
            appCompatTextView4.setText("-");
            appCompatTextView3.setText("-");
            return;
        }
        appCompatTextView7.setText(String.valueOf(batsman.getRunsScored()));
        appCompatTextView6.setText(String.valueOf(batsman.getBallsFaced()));
        appCompatTextView5.setText(String.valueOf(batsman.getFoursScored()));
        appCompatTextView4.setText(String.valueOf(batsman.getSixesScored()));
        appCompatTextView3.setText(String.valueOf(batsman.getStrikeRate()));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ipl_item_scoreboard_batter, viewGroup, false);
        LinearLayout linearLayout = (LinearLayout) viewInflate;
        int i11 = R.id.tv_bats_4s;
        AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i11);
        if (appCompatTextView != null) {
            i11 = R.id.tv_bats_6s;
            AppCompatTextView appCompatTextView2 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i11);
            if (appCompatTextView2 != null) {
                i11 = R.id.tv_bats_ball;
                AppCompatTextView appCompatTextView3 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i11);
                if (appCompatTextView3 != null) {
                    i11 = R.id.tv_bats_men_desc;
                    AppCompatTextView appCompatTextView4 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i11);
                    if (appCompatTextView4 != null) {
                        i11 = R.id.tv_bats_men_nm;
                        AppCompatTextView appCompatTextView5 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i11);
                        if (appCompatTextView5 != null) {
                            i11 = R.id.tv_bats_run;
                            AppCompatTextView appCompatTextView6 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i11);
                            if (appCompatTextView6 != null) {
                                i11 = R.id.tv_bats_sr;
                                AppCompatTextView appCompatTextView7 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i11);
                                if (appCompatTextView7 != null) {
                                    q4.f fVar = new q4.f(linearLayout, appCompatTextView, appCompatTextView2, appCompatTextView3, appCompatTextView4, appCompatTextView5, appCompatTextView6, appCompatTextView7);
                                    e eVar = new e(linearLayout);
                                    eVar.f2018a = fVar;
                                    return eVar;
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i11)));
    }
}
