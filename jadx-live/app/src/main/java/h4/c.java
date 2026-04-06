package h4;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBindings;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.standings.Standing;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.standings.StandingsFlag;
import com.livecricket.matchupdate.fastcricketscore.R;
import java.util.ArrayList;
import q4.i;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class c extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f2231a = new ArrayList();
    public StandingsFlag b;

    public c(Activity activity) {
    }

    public static void a(View view, Boolean bool, Number number) {
        if (bool == null || !bool.booleanValue()) {
            view.setVisibility(8);
            return;
        }
        view.setVisibility(0);
        if (view instanceof TextView) {
            ((TextView) view).setText(number != null ? number.toString() : "0");
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ArrayList arrayList = this.f2231a;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i10) {
        return ((Standing) this.f2231a.get(i10)).isGroup() ? 1 : 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i10) {
        Standing standing = (Standing) this.f2231a.get(i10);
        if (viewHolder instanceof b) {
            d0.c cVar = ((b) viewHolder).f2230a;
            if (standing.getGroupName() == null || standing.getGroupName().trim().isEmpty()) {
                ((AppCompatTextView) cVar.l).setVisibility(8);
                return;
            } else {
                ((AppCompatTextView) cVar.l).setVisibility(0);
                ((AppCompatTextView) cVar.l).setText(standing.getGroupName());
                return;
            }
        }
        i iVar = ((a) viewHolder).f2229a;
        iVar.n.setVisibility(8);
        iVar.k.setVisibility(0);
        try {
            iVar.f2977s.setText(standing.getTeam().getName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        a(iVar.p, this.b.getHasPlayed(), standing.getPlayed());
        a(iVar.f2980v, this.b.getHasWon(), standing.getWon());
        a(iVar.o, this.b.getHasLost(), standing.getLost());
        a(iVar.f2979u, this.b.getHasTied(), standing.getMatchTied());
        a(iVar.m, this.b.getHasDrawn(), standing.getDrawn());
        a(iVar.f2976r, this.b.getHasNoResult(), standing.getNoResult());
        a(iVar.l, this.b.getHasBonus(), standing.getBonus());
        a(iVar.f2978t, this.b.getHasPoints(), standing.getPoints());
        a(iVar.f2975q, this.b.getHasNetRunRate(), standing.getNetRunRate());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        if (i10 == 1) {
            View viewInflate = layoutInflaterFrom.inflate(R.layout.view_teams_group, viewGroup, false);
            int i11 = R.id.tv_group_nm;
            AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i11);
            if (appCompatTextView == null) {
                throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i11)));
            }
            LinearLayout linearLayout = (LinearLayout) viewInflate;
            d0.c cVar = new d0.c(21, linearLayout, appCompatTextView);
            b bVar = new b(linearLayout);
            bVar.f2230a = cVar;
            return bVar;
        }
        View viewInflate2 = layoutInflaterFrom.inflate(R.layout.view_teams_points, viewGroup, false);
        int i12 = R.id.grid_point_data;
        GridLayout gridLayout = (GridLayout) ViewBindings.findChildViewById(viewInflate2, i12);
        if (gridLayout != null) {
            LinearLayout linearLayout2 = (LinearLayout) viewInflate2;
            i12 = R.id.tv_bounce_point;
            AppCompatTextView appCompatTextView2 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate2, i12);
            if (appCompatTextView2 != null) {
                i12 = R.id.tv_draw;
                AppCompatTextView appCompatTextView3 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate2, i12);
                if (appCompatTextView3 != null) {
                    i12 = R.id.tv_group_name;
                    TextView textView = (TextView) ViewBindings.findChildViewById(viewInflate2, i12);
                    if (textView != null) {
                        i12 = R.id.tv_lost;
                        AppCompatTextView appCompatTextView4 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate2, i12);
                        if (appCompatTextView4 != null) {
                            i12 = R.id.tv_matches;
                            AppCompatTextView appCompatTextView5 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate2, i12);
                            if (appCompatTextView5 != null) {
                                i12 = R.id.tv_net_runrate;
                                AppCompatTextView appCompatTextView6 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate2, i12);
                                if (appCompatTextView6 != null) {
                                    i12 = R.id.tv_no_result;
                                    AppCompatTextView appCompatTextView7 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate2, i12);
                                    if (appCompatTextView7 != null) {
                                        i12 = R.id.tv_team_nm;
                                        AppCompatTextView appCompatTextView8 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate2, i12);
                                        if (appCompatTextView8 != null) {
                                            i12 = R.id.tv_team_point;
                                            AppCompatTextView appCompatTextView9 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate2, i12);
                                            if (appCompatTextView9 != null) {
                                                i12 = R.id.tv_tied;
                                                AppCompatTextView appCompatTextView10 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate2, i12);
                                                if (appCompatTextView10 != null) {
                                                    i12 = R.id.tv_won;
                                                    AppCompatTextView appCompatTextView11 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate2, i12);
                                                    if (appCompatTextView11 != null) {
                                                        i iVar = new i(linearLayout2, gridLayout, appCompatTextView2, appCompatTextView3, textView, appCompatTextView4, appCompatTextView5, appCompatTextView6, appCompatTextView7, appCompatTextView8, appCompatTextView9, appCompatTextView10, appCompatTextView11);
                                                        a aVar = new a(linearLayout2);
                                                        aVar.f2229a = iVar;
                                                        return aVar;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate2.getResources().getResourceName(i12)));
    }
}
