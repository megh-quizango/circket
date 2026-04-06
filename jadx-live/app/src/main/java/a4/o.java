package a4;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.ads.NativeAdLayout;
import com.livecricket.matchupdate.fastcricketscore.Models.MatchModel;
import com.livecricket.matchupdate.fastcricketscore.R;
import com.personal.sdk.FlowManage;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class o extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Activity f146a;
    public final ArrayList b;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class a extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final NativeAdLayout f147a;
        public final ImageView b;

        public a(View view) {
            super(view);
            this.f147a = (NativeAdLayout) view.findViewById(R.id.native_container);
            this.b = (ImageView) view.findViewById(R.id.native_space_img);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class b extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ImageView f148a;
        public final TextView b;

        public b(View view) {
            super(view);
            this.f148a = (ImageView) view.findViewById(R.id.ivImg);
            this.b = (TextView) view.findViewById(R.id.tvTitle);
        }
    }

    public o(Activity activity, ArrayList<MatchModel> arrayList, String str) {
        this.f146a = activity;
        this.b = arrayList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ArrayList arrayList = this.b;
        return arrayList.size() + (arrayList.size() / 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i10) {
        return (i10 + 1) % 3 == 0 ? 1 : 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i10) {
        int itemViewType = getItemViewType(i10);
        Activity activity = this.f146a;
        if (itemViewType == 1) {
            a aVar = (a) viewHolder;
            FlowManage.getInstance(activity).showNativeView(this.f146a, aVar.f147a, aVar.b, false, 1);
            return;
        }
        try {
            b bVar = (b) viewHolder;
            MatchModel matchModel = (MatchModel) this.b.get(i10 - (i10 / 3));
            bVar.b.setSelected(true);
            com.bumptech.glide.c.d(activity).m(matchModel.getBanner()).x(bVar.f148a);
            bVar.b.setText(matchModel.getMatch_name());
            bVar.itemView.setOnClickListener(new n(this, matchModel));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return i10 == 1 ? new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ad_item_layout, viewGroup, false)) : new b(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_tournament, viewGroup, false));
    }
}
