package a4;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.livecricket.matchupdate.fastcricketscore.R;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends m {
    public static b b;

    @Override // a4.m, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int itemCount = this.f144a.getItemCount();
        return (itemCount / b.f133a) + itemCount;
    }

    @Override // a4.m, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i10) {
        int i11 = i10 + 1;
        int i12 = b.f133a;
        if (i11 % (i12 + 1) == 0) {
            return 900;
        }
        return this.f144a.getItemViewType(i10 - (i11 / (i12 + 1)));
    }

    @Override // a4.m, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i10) {
        if (getItemViewType(i10) == 900) {
            return;
        }
        super.onBindViewHolder(viewHolder, i10 - ((i10 + 1) / (b.f133a + 1)));
    }

    @Override // a4.m, androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        if (i10 != 900) {
            return this.f144a.onCreateViewHolder(viewGroup, i10);
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        View viewInflate = layoutInflaterFrom.inflate(b.b, viewGroup, false);
        ((ViewGroup) viewInflate.findViewById(b.c)).addView((FrameLayout) layoutInflaterFrom.inflate(R.layout.don_item_facebook_native_ad, viewGroup, false));
        return new a(viewInflate);
    }
}
