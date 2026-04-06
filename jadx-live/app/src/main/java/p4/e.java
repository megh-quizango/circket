package p4;

import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.livecricket.matchupdate.fastcricketscore.R;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class e implements View.OnClickListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2878j;
    public final /* synthetic */ ImageView k;
    public final /* synthetic */ LinearLayout l;
    public final /* synthetic */ EditText m;
    public final /* synthetic */ CardView n;
    public final /* synthetic */ TextView o;
    public final /* synthetic */ Button p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ ImageView f2879q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ ImageView f2880r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ ImageView f2881s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ ImageView f2882t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ ImageView f2883u;

    public /* synthetic */ e(ImageView imageView, LinearLayout linearLayout, EditText editText, CardView cardView, Button button, TextView textView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, int i10) {
        this.f2878j = i10;
        this.k = imageView;
        this.l = linearLayout;
        this.m = editText;
        this.n = cardView;
        this.p = button;
        this.o = textView;
        this.f2879q = imageView2;
        this.f2880r = imageView3;
        this.f2881s = imageView4;
        this.f2882t = imageView5;
        this.f2883u = imageView6;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f2878j) {
            case 0:
                this.k.setImageResource(R.drawable.ad_rating_1);
                this.l.setVisibility(0);
                this.m.setVisibility(8);
                this.n.setVisibility(8);
                this.o.setText("Excellent!\nThanks for loving Us!");
                this.p.setText("Rate us");
                this.f2879q.setImageResource(R.drawable.ad_star_selected);
                this.f2880r.setImageResource(R.drawable.ad_star_selected);
                this.f2881s.setImageResource(R.drawable.ad_star_selected);
                this.f2882t.setImageResource(R.drawable.ad_star_selected);
                this.f2883u.setImageResource(R.drawable.ad_star_selected);
                j.f2886a = true;
                j.b = true;
                j.c = true;
                break;
            case 1:
                this.k.setImageResource(R.drawable.ad_rating_2);
                this.l.setVisibility(8);
                this.m.setVisibility(8);
                this.n.setVisibility(8);
                this.o.setText("Rate Your Experience With Us!");
                this.p.setText("Submit");
                j.f2886a = false;
                j.b = false;
                j.c = false;
                this.f2879q.setImageResource(R.drawable.ad_star_selected);
                this.f2880r.setImageResource(R.drawable.ad_star_unselected);
                this.f2881s.setImageResource(R.drawable.ad_star_unselected);
                this.f2882t.setImageResource(R.drawable.ad_star_unselected);
                this.f2883u.setImageResource(R.drawable.ad_star_unselected);
                break;
            case 2:
                this.k.setImageResource(R.drawable.ad_rating_3);
                this.l.setVisibility(0);
                this.m.setVisibility(0);
                this.n.setVisibility(0);
                this.p.setText("Submit");
                this.o.setText("share your ideas on how we\ncan improve?");
                if (!j.f2886a) {
                    j.f2886a = true;
                    this.f2879q.setImageResource(R.drawable.ad_star_selected);
                    this.f2880r.setImageResource(R.drawable.ad_star_selected);
                } else {
                    j.f2886a = false;
                    j.b = false;
                    j.c = false;
                    this.f2881s.setImageResource(R.drawable.ad_star_unselected);
                    this.f2882t.setImageResource(R.drawable.ad_star_unselected);
                    this.f2883u.setImageResource(R.drawable.ad_star_unselected);
                }
                break;
            case 3:
                this.k.setImageResource(R.drawable.ad_rating_4);
                this.l.setVisibility(0);
                this.m.setVisibility(0);
                this.n.setVisibility(0);
                this.p.setText("Submit");
                this.o.setText("share your ideas on how we\ncan improve?");
                if (!j.b) {
                    j.b = true;
                    j.f2886a = true;
                    this.f2879q.setImageResource(R.drawable.ad_star_selected);
                    this.f2880r.setImageResource(R.drawable.ad_star_selected);
                    this.f2881s.setImageResource(R.drawable.ad_star_selected);
                } else {
                    j.b = false;
                    j.c = false;
                    this.f2882t.setImageResource(R.drawable.ad_star_unselected);
                    this.f2883u.setImageResource(R.drawable.ad_star_unselected);
                }
                break;
            default:
                this.k.setImageResource(R.drawable.ad_rating_5);
                this.l.setVisibility(0);
                this.m.setVisibility(0);
                this.n.setVisibility(0);
                this.p.setText("Submit");
                this.o.setText("share your ideas on how we\ncan improve?");
                if (!j.c) {
                    j.c = true;
                    j.f2886a = true;
                    j.b = true;
                    this.f2879q.setImageResource(R.drawable.ad_star_selected);
                    this.f2880r.setImageResource(R.drawable.ad_star_selected);
                    this.f2881s.setImageResource(R.drawable.ad_star_selected);
                    this.f2882t.setImageResource(R.drawable.ad_star_selected);
                } else {
                    j.c = false;
                    this.f2883u.setImageResource(R.drawable.ad_star_unselected);
                }
                break;
        }
    }

    public /* synthetic */ e(ImageView imageView, LinearLayout linearLayout, EditText editText, CardView cardView, TextView textView, Button button, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, int i10) {
        this.f2878j = i10;
        this.k = imageView;
        this.l = linearLayout;
        this.m = editText;
        this.n = cardView;
        this.o = textView;
        this.p = button;
        this.f2879q = imageView2;
        this.f2880r = imageView3;
        this.f2881s = imageView4;
        this.f2882t = imageView5;
        this.f2883u = imageView6;
    }
}
