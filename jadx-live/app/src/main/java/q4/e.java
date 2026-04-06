package q4;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.livecricket.matchupdate.fastcricketscore.R;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class e implements ViewBinding {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2954j = 1;
    public final TextView k;
    public final TextView l;
    public final ViewGroup m;
    public final View n;
    public final View o;
    public final View p;

    public e(LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4, View view) {
        this.m = linearLayout;
        this.k = textView;
        this.l = textView2;
        this.n = textView3;
        this.o = textView4;
        this.p = view;
    }

    public static e a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.ipl_fragmnet_inning, viewGroup, false);
        int i10 = R.id.recyclerView_fall_wickets;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(viewInflate, i10);
        if (recyclerView != null) {
            i10 = R.id.recyclerView_player_bats;
            RecyclerView recyclerView2 = (RecyclerView) ViewBindings.findChildViewById(viewInflate, i10);
            if (recyclerView2 != null) {
                i10 = R.id.recyclerView_player_bowls;
                RecyclerView recyclerView3 = (RecyclerView) ViewBindings.findChildViewById(viewInflate, i10);
                if (recyclerView3 != null) {
                    i10 = R.id.tv_inning_extra;
                    if (((TextView) ViewBindings.findChildViewById(viewInflate, i10)) != null) {
                        i10 = R.id.tv_inning_extra_total;
                        TextView textView = (TextView) ViewBindings.findChildViewById(viewInflate, i10);
                        if (textView != null) {
                            i10 = R.id.tv_inning_overs;
                            if (((TextView) ViewBindings.findChildViewById(viewInflate, i10)) != null) {
                                i10 = R.id.tv_inning_runs;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(viewInflate, i10);
                                if (textView2 != null) {
                                    return new e((NestedScrollView) viewInflate, recyclerView, recyclerView2, recyclerView3, textView, textView2);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i10)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        switch (this.f2954j) {
            case 0:
                return (NestedScrollView) this.m;
            default:
                return (LinearLayout) this.m;
        }
    }

    public e(NestedScrollView nestedScrollView, RecyclerView recyclerView, RecyclerView recyclerView2, RecyclerView recyclerView3, TextView textView, TextView textView2) {
        this.m = nestedScrollView;
        this.n = recyclerView;
        this.o = recyclerView2;
        this.p = recyclerView3;
        this.k = textView;
        this.l = textView2;
    }
}
