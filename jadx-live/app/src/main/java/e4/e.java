package e4;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBindings;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.home.CompletedFixture;
import com.livecricket.matchupdate.fastcricketscore.R;
import de.hdodenhof.circleimageview.CircleImageView;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.TimeZone;
import q4.j;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class e extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Activity f1896a;
    public ArrayList b = new ArrayList();

    public e(Activity activity) {
        this.f1896a = activity;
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
        String str;
        CompletedFixture completedFixture = (CompletedFixture) this.b.get(i10);
        j jVar = ((d) viewHolder).f1895a;
        AppCompatTextView appCompatTextView = jVar.f2982q;
        String startDateTime = completedFixture.getStartDateTime();
        completedFixture.getEndDateTime();
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'");
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("dd MMM yyyy  hh:mmaa");
            simpleDateFormat2.setTimeZone(TimeZone.getDefault());
            str = simpleDateFormat2.format(simpleDateFormat.parse(startDateTime));
        } catch (ParseException unused) {
            str = "";
        }
        appCompatTextView.setText(str);
        Activity activity = this.f1896a;
        com.bumptech.glide.c.d(activity).i(Drawable.class).B(completedFixture.getHomeTeam() != null ? completedFixture.getHomeTeam().getLogoUrl() : Integer.valueOf(R.drawable.ic_flag)).x(jVar.m);
        com.bumptech.glide.c.e(activity.getApplicationContext()).i(Drawable.class).B(completedFixture.getAwayTeam() != null ? completedFixture.getAwayTeam().getLogoUrl() : Integer.valueOf(R.drawable.ic_flag)).x(jVar.l);
        jVar.o.setText(completedFixture.getHomeTeam() != null ? completedFixture.getHomeTeam().getName() : "Home");
        jVar.n.setText(completedFixture.getAwayTeam() != null ? completedFixture.getAwayTeam().getName() : "Away");
        jVar.f2983r.setText(completedFixture.getCompetition() != null ? completedFixture.getCompetition().getName() : completedFixture.getName());
        String name = completedFixture.getName();
        if (completedFixture.getVenue() != null) {
            StringBuilder sbT = a5.a.t(name, " • ");
            sbT.append(completedFixture.getVenue().getName());
            name = sbT.toString();
        }
        jVar.p.setText(name);
        jVar.k.setOnClickListener(new a(1, this, completedFixture));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.view_upcoming_match, viewGroup, false);
        int i11 = R.id.MT_type;
        if (((AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i11)) != null) {
            CardView cardView = (CardView) viewInflate;
            i11 = R.id.img_away_team;
            CircleImageView circleImageView = (CircleImageView) ViewBindings.findChildViewById(viewInflate, i11);
            if (circleImageView != null) {
                i11 = R.id.img_home_team;
                CircleImageView circleImageView2 = (CircleImageView) ViewBindings.findChildViewById(viewInflate, i11);
                if (circleImageView2 != null) {
                    i11 = R.id.ly_current_mt;
                    if (((LinearLayout) ViewBindings.findChildViewById(viewInflate, i11)) != null) {
                        i11 = R.id.tv_away_team_nm;
                        TextView textView = (TextView) ViewBindings.findChildViewById(viewInflate, i11);
                        if (textView != null) {
                            i11 = R.id.tv_home_team_nm;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(viewInflate, i11);
                            if (textView2 != null) {
                                i11 = R.id.tv_match_place;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(viewInflate, i11);
                                if (textView3 != null) {
                                    i11 = R.id.tv_result_text;
                                    AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i11);
                                    if (appCompatTextView != null) {
                                        i11 = R.id.tv_series_name;
                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(viewInflate, i11);
                                        if (textView4 != null) {
                                            j jVar = new j(cardView, cardView, circleImageView, circleImageView2, textView, textView2, textView3, appCompatTextView, textView4);
                                            d dVar = new d(cardView);
                                            dVar.f1895a = jVar;
                                            return dVar;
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
