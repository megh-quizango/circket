package q4;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import de.hdodenhof.circleimageview.CircleImageView;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class j implements ViewBinding {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final CardView f2981j;
    public final CardView k;
    public final CircleImageView l;
    public final CircleImageView m;
    public final TextView n;
    public final TextView o;
    public final TextView p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final AppCompatTextView f2982q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final TextView f2983r;

    public j(CardView cardView, CardView cardView2, CircleImageView circleImageView, CircleImageView circleImageView2, TextView textView, TextView textView2, TextView textView3, AppCompatTextView appCompatTextView, TextView textView4) {
        this.f2981j = cardView;
        this.k = cardView2;
        this.l = circleImageView;
        this.m = circleImageView2;
        this.n = textView;
        this.o = textView2;
        this.p = textView3;
        this.f2982q = appCompatTextView;
        this.f2983r = textView4;
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        return this.f2981j;
    }
}
