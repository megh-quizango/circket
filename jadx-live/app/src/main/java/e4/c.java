package e4;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBindings;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.home.CompletedFixture;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.home.Inning;
import com.livecricket.matchupdate.fastcricketscore.R;
import de.hdodenhof.circleimageview.CircleImageView;
import java.util.ArrayList;
import q4.g;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class c extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Activity f1894a;
    public ArrayList b = new ArrayList();

    public c(Activity activity) {
        this.f1894a = activity;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ArrayList arrayList = this.b;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i10) {
        b bVar = (b) viewHolder;
        CompletedFixture completedFixture = (CompletedFixture) this.b.get(i10);
        String name = completedFixture.getCompetition() != null ? completedFixture.getCompetition().getName() : completedFixture.getName();
        g gVar = bVar.f1893a;
        gVar.n.setText(name);
        AppCompatTextView appCompatTextView = gVar.m;
        AppCompatTextView appCompatTextView2 = gVar.f2960s;
        AppCompatTextView appCompatTextView3 = gVar.f2961t;
        AppCompatTextView appCompatTextView4 = gVar.p;
        AppCompatTextView appCompatTextView5 = gVar.f2958q;
        appCompatTextView.setText(completedFixture.getResultType());
        gVar.f2963v.setText(completedFixture.getResultText());
        int i11 = 0;
        try {
            gVar.f2962u.setText((completedFixture.getCompetition() == null || completedFixture.getCompetition().getFormats() == null) ? completedFixture.getGameType() : completedFixture.getCompetition().getFormats().get(0).getAssociatedMatchType());
        } catch (Exception unused) {
        }
        gVar.o.setText(completedFixture.getHomeTeam() != null ? completedFixture.getHomeTeam().getShortName() : "Home");
        gVar.f2959r.setText(completedFixture.getAwayTeam() != null ? completedFixture.getAwayTeam().getShortName() : "Away");
        Activity activity = this.f1894a;
        com.bumptech.glide.c.d(activity).m(completedFixture.getHomeTeam() != null ? completedFixture.getHomeTeam().getLogoUrl() : null).x(gVar.k);
        com.bumptech.glide.c.e(activity.getApplicationContext()).m(completedFixture.getAwayTeam() != null ? completedFixture.getAwayTeam().getLogoUrl() : null).x(gVar.l);
        if (completedFixture.getInnings() == null || completedFixture.getInnings().isEmpty()) {
            appCompatTextView5.setText("0-0");
            appCompatTextView4.setText("(0.0)");
            appCompatTextView3.setText("0-0");
            appCompatTextView2.setText("(0.0)");
        } else {
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            StringBuilder sb3 = new StringBuilder();
            StringBuilder sb4 = new StringBuilder();
            ArrayList<Inning> innings = completedFixture.getInnings();
            int size = innings.size();
            while (i11 < size) {
                Inning inning = innings.get(i11);
                int i12 = i11 + 1;
                Inning inning2 = inning;
                boolean zEquals = completedFixture.getHomeTeamId().equals(inning2.getBattingTeamId());
                StringBuilder sb5 = new StringBuilder();
                sb5.append(inning2.getNumberOfWicketsFallen());
                sb5.append(inning2.getIsDeclared().booleanValue() ? "d-" : "-");
                sb5.append(inning2.getRunsScored());
                String string = sb5.toString();
                ArrayList<Inning> arrayList = innings;
                if (zEquals) {
                    if (sb.length() > 0) {
                        sb.append(" & ");
                    }
                    sb.append(string);
                    sb3.append(inning2.getOversBowled());
                    sb3.append(" ");
                } else {
                    if (sb2.length() > 0) {
                        sb2.append(" & ");
                    }
                    sb2.append(string);
                    sb4.append(inning2.getOversBowled());
                    sb4.append(" ");
                }
                i11 = i12;
                innings = arrayList;
            }
            appCompatTextView5.setText(sb.toString());
            appCompatTextView4.setText("(" + ((Object) sb3) + ")");
            appCompatTextView3.setText(sb2.toString());
            appCompatTextView2.setText("(" + ((Object) sb4) + ")");
        }
        gVar.f2964w.setOnClickListener(new a(0, this, completedFixture));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.view_current_match, viewGroup, false);
        int i11 = R.id.MT_iv_flag1;
        CircleImageView circleImageView = (CircleImageView) ViewBindings.findChildViewById(viewInflate, i11);
        if (circleImageView != null) {
            i11 = R.id.MT_iv_flag2;
            CircleImageView circleImageView2 = (CircleImageView) ViewBindings.findChildViewById(viewInflate, i11);
            if (circleImageView2 != null) {
                i11 = R.id.MT_result_tv;
                AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i11);
                if (appCompatTextView != null) {
                    i11 = R.id.MT_Series_name_tv;
                    AppCompatTextView appCompatTextView2 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i11);
                    if (appCompatTextView2 != null) {
                        i11 = R.id.MT_T1_name;
                        AppCompatTextView appCompatTextView3 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i11);
                        if (appCompatTextView3 != null) {
                            i11 = R.id.MT_T1_ovs;
                            AppCompatTextView appCompatTextView4 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i11);
                            if (appCompatTextView4 != null) {
                                i11 = R.id.MT_T1_score;
                                AppCompatTextView appCompatTextView5 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i11);
                                if (appCompatTextView5 != null) {
                                    i11 = R.id.MT_T1_score_00;
                                    if (((AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i11)) != null) {
                                        i11 = R.id.MT_T2_name;
                                        AppCompatTextView appCompatTextView6 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i11);
                                        if (appCompatTextView6 != null) {
                                            i11 = R.id.MT_T2_ovs;
                                            AppCompatTextView appCompatTextView7 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i11);
                                            if (appCompatTextView7 != null) {
                                                i11 = R.id.MT_T2_score;
                                                AppCompatTextView appCompatTextView8 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i11);
                                                if (appCompatTextView8 != null) {
                                                    i11 = R.id.MT_T2_score_00;
                                                    if (((AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i11)) != null) {
                                                        i11 = R.id.MT_type;
                                                        AppCompatTextView appCompatTextView9 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i11);
                                                        if (appCompatTextView9 != null) {
                                                            i11 = R.id.MT_won_tv;
                                                            AppCompatTextView appCompatTextView10 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i11);
                                                            if (appCompatTextView10 != null) {
                                                                CardView cardView = (CardView) viewInflate;
                                                                i11 = R.id.ly_current_mt;
                                                                if (((LinearLayout) ViewBindings.findChildViewById(viewInflate, i11)) != null) {
                                                                    g gVar = new g(cardView, circleImageView, circleImageView2, appCompatTextView, appCompatTextView2, appCompatTextView3, appCompatTextView4, appCompatTextView5, appCompatTextView6, appCompatTextView7, appCompatTextView8, appCompatTextView9, appCompatTextView10, cardView);
                                                                    b bVar = new b(cardView);
                                                                    bVar.f1893a = gVar;
                                                                    return bVar;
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
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i11)));
    }
}
