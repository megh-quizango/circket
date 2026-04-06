package o4;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.livecricket.matchupdate.fastcricketscore.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class d extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f2752a;
    public final Activity b;
    public int c = -1;
    public final c d;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class a extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ImageView f2753a;
        public final ImageView b;
        public final TextView c;

        public a(View view) {
            super(view);
            this.f2753a = (ImageView) view.findViewById(R.id.ivCountry);
            this.c = (TextView) view.findViewById(R.id.tvCountryName);
            this.b = (ImageView) view.findViewById(R.id.ivBg);
        }
    }

    public d(Activity activity, ArrayList<p4.d> arrayList, c cVar) {
        this.f2752a = arrayList;
        this.b = activity;
        this.d = cVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.f2752a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i10) {
        a aVar = (a) viewHolder;
        p4.d dVar = (p4.d) this.f2752a.get(i10);
        ImageView imageView = aVar.f2753a;
        ImageView imageView2 = aVar.b;
        imageView.setImageResource(dVar.f2877a);
        TextView textView = aVar.c;
        textView.setText(dVar.b);
        boolean z10 = dVar.c;
        Activity activity = this.b;
        if (z10) {
            imageView2.setImageResource(R.drawable.ic_bg_selected);
            textView.setTextColor(activity.getResources().getColor(R.color.white));
        } else {
            imageView2.setImageResource(R.drawable.ic_bg_unselect);
            textView.setTextColor(activity.getResources().getColor(R.color.white));
        }
        aVar.itemView.setOnClickListener(new b(this, dVar, i10));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.list_item, viewGroup, false));
    }
}
