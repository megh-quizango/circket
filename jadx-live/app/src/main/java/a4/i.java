package a4;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.livecricket.matchupdate.fastcricketscore.Models.DON_ResultDatum;
import com.livecricket.matchupdate.fastcricketscore.R;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class i extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f138a;
    public final Activity b;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public class a extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ImageView f139a;
        public final ImageView b;
        public final TextView c;
        public final TextView d;
        public final TextView e;
        public final TextView f;

        public a(i iVar, View view) {
            super(view);
            this.b = (ImageView) view.findViewById(R.id.teamAFlag);
            this.f139a = (ImageView) view.findViewById(R.id.teamBFlag);
            this.c = (TextView) view.findViewById(R.id.teamA);
            this.d = (TextView) view.findViewById(R.id.teamB);
            this.e = (TextView) view.findViewById(R.id.txt_matchdate);
            this.f = (TextView) view.findViewById(R.id.txt_tournament);
        }
    }

    public i(Activity activity, List<DON_ResultDatum> list) {
        this.b = activity;
        this.f138a = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.f138a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i10) {
        a aVar = (a) viewHolder;
        List list = this.f138a;
        String[] strArrSplit = ((DON_ResultDatum) list.get(i10)).getMatchDate().split(" ");
        Activity activity = this.b;
        com.bumptech.glide.c.d(activity).m(((DON_ResultDatum) list.get(i10)).getTeam1data().get(0).getTeamLogo()).x(aVar.b);
        com.bumptech.glide.c.e(activity.getApplicationContext()).m(((DON_ResultDatum) list.get(i10)).getTeam2data().get(0).getTeamLogo()).x(aVar.f139a);
        TextView textView = aVar.e;
        StringBuilder sb = new StringBuilder();
        sb.append(strArrSplit[0]);
        sb.append(" ");
        String strConcat = strArrSplit[1];
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("hh:mm");
            String str = simpleDateFormat.format(simpleDateFormat.parse(strConcat));
            strConcat = str.equals(strConcat) ? str.concat(" AM") : str.concat(" PM");
        } catch (ParseException e) {
            e.printStackTrace();
        }
        sb.append(strConcat);
        textView.setText(sb.toString());
        aVar.f.setText(((DON_ResultDatum) list.get(i10)).getTournamentName());
        aVar.c.setText(((DON_ResultDatum) list.get(i10)).getTeam1data().get(0).getTeamName());
        aVar.d.setText(((DON_ResultDatum) list.get(i10)).getTeam2data().get(0).getTeamName());
        aVar.itemView.setOnClickListener(new h(this, i10));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new a(this, LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.don_prediction_item, viewGroup, false));
    }
}
