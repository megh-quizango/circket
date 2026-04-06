package g4;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBindings;
import com.bumptech.glide.c;
import com.bumptech.glide.m;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.summary.Player;
import com.livecricket.matchupdate.fastcricketscore.R;
import java.util.ArrayList;
import l0.p;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class b extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Activity f2175a;
    public ArrayList b = new ArrayList();

    public b(Activity activity) {
        this.f2175a = activity;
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
        a aVar = (a) viewHolder;
        Player player = (Player) this.b.get(i10);
        ((AppCompatTextView) aVar.f2174a.m).setText(player.getDisplayName());
        q1.a aVar2 = aVar.f2174a;
        ((AppCompatTextView) aVar2.n).setText(player.getType());
        ((m) ((m) c.d(this.f2175a).m(player.getImageUrl()).e(R.drawable.ic_cric_player)).d(p.f2525a)).x((ImageView) aVar2.l);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ipl_item_squads, viewGroup, false);
        int i11 = R.id.img_squad_player;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewInflate, i11);
        if (imageView != null) {
            i11 = R.id.tv_player_nm;
            AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i11);
            if (appCompatTextView != null) {
                i11 = R.id.tv_player_type;
                AppCompatTextView appCompatTextView2 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i11);
                if (appCompatTextView2 != null) {
                    CardView cardView = (CardView) viewInflate;
                    q1.a aVar = new q1.a(cardView, imageView, appCompatTextView, appCompatTextView2, 2);
                    a aVar2 = new a(cardView);
                    aVar2.f2174a = aVar;
                    return aVar2;
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i11)));
    }
}
