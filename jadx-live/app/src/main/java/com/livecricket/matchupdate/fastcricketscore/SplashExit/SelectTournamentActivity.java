package com.livecricket.matchupdate.fastcricketscore.SplashExit;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.c;
import com.facebook.ads.NativeAdLayout;
import com.livecricket.matchupdate.fastcricketscore.R;
import com.personal.sdk.AdConstValue;
import com.personal.sdk.Ad_SharedPref;
import com.personal.sdk.AnimationViewModel;
import com.personal.sdk.FlowManage;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import n4.j;
import n4.k;
import p4.d;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class SelectTournamentActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ int f1678r = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public RecyclerView f1679j;
    public ArrayList k;
    public ArrayList m;
    public ArrayList n;
    public ImageView o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public RelativeLayout f1680q;
    public String l = "";
    public long p = 0;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public class a extends RecyclerView.Adapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List f1681a;
        public int b = -1;
        public final k c;
        public final Activity d;

        /* JADX INFO: renamed from: com.livecricket.matchupdate.fastcricketscore.SplashExit.SelectTournamentActivity$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        public class C0152a extends RecyclerView.ViewHolder {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final TextView f1682a;

            public C0152a(@NonNull a aVar, View view) {
                super(view);
                this.f1682a = (TextView) view.findViewById(R.id.tvCountryName);
            }
        }

        public a(SelectTournamentActivity selectTournamentActivity, Activity activity, List<d> list, k kVar) {
            this.d = activity;
            this.f1681a = list;
            this.c = kVar;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemCount() {
            return this.f1681a.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i10) {
            C0152a c0152a = (C0152a) viewHolder;
            d dVar = (d) this.f1681a.get(i10);
            c0152a.f1682a.setSelected(true);
            TextView textView = c0152a.f1682a;
            textView.setText(dVar.b);
            boolean z10 = dVar.c;
            Activity activity = this.d;
            if (z10) {
                textView.setBackgroundResource(R.drawable.ic_btn_extra_unselected);
                textView.setTextColor(activity.getResources().getColor(R.color.black));
            } else {
                textView.setBackgroundResource(R.drawable.ic_btn_extra_selected);
                textView.setTextColor(activity.getResources().getColor(R.color.white));
            }
            c0152a.itemView.setOnClickListener(new b(this, dVar, i10));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
            return new C0152a(this, LayoutInflater.from(viewGroup.getContext()).inflate(R.layout._item_name, viewGroup, false));
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        FlowManage.showInterstitialBackView(this, new j(this));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        ArrayList<AnimationViewModel> arrayList;
        super.onCreate(bundle);
        getWindow().addFlags(Integer.MIN_VALUE);
        getWindow().clearFlags(67108864);
        getWindow().setStatusBarColor(getResources().getColor(R.color.status_bar_color));
        setRequestedOrientation(1);
        getWindow().getDecorView().post(new androidx.compose.material.ripple.a(this, 27));
        setContentView(R.layout.activity_select_tournament);
        FlowManage.getInstance(this).showNativeView(this, (NativeAdLayout) findViewById(R.id.native_container), (ImageView) findViewById(R.id.native_space_img), false, FlowManage.NATIVE_MEDIUM);
        this.k = new ArrayList();
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.rvList);
        this.f1679j = recyclerView;
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        String string = Ad_SharedPref.getString(AdConstValue.Cricket_Tournament, "");
        if (!string.isEmpty()) {
            List listAsList = Arrays.asList(string.split(","));
            for (int i10 = 0; i10 < listAsList.size(); i10++) {
                d dVar = new d();
                dVar.b = ((String) listAsList.get(i10)).trim();
                dVar.c = false;
                this.k.add(dVar);
            }
            this.f1679j.setAdapter(new a(this, this, this.k, new j(this)));
        }
        findViewById(R.id.ivContinueBtn).setOnClickListener(new b4.a(this, 5));
        this.m = new ArrayList();
        this.n = new ArrayList();
        this.o = (ImageView) findViewById(R.id.ivAnimationAd);
        this.f1680q = (RelativeLayout) findViewById(R.id.llAnimationAd);
        if (Ad_SharedPref.getInteger(AdConstValue.AnimationAdStatus, 0).intValue() != 1 || (arrayList = FlowManage.myAnimationViewList) == null || arrayList.isEmpty()) {
            this.f1680q.setVisibility(4);
            return;
        }
        this.f1680q.setVisibility(0);
        while (this.m.size() < 4) {
            ArrayList<AnimationViewModel> arrayList2 = FlowManage.myAnimationViewList;
            int size = arrayList2.size();
            int i11 = 0;
            while (i11 < size) {
                AnimationViewModel animationViewModel = arrayList2.get(i11);
                i11++;
                this.m.add(animationViewModel);
                if (this.m.size() >= 4) {
                    break;
                }
            }
        }
        Collections.shuffle(this.m);
        this.n.addAll(this.m);
        c.e(getApplicationContext()).m(((AnimationViewModel) this.m.get(0)).getAnima_logourl()).x(this.o);
        this.o.setOnClickListener(new b4.b(this, 5, this));
        this.n.remove(0);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        FlowManage.getInstance(this).showOnResumeNativeView(this, (NativeAdLayout) findViewById(R.id.native_container), (ImageView) findViewById(R.id.native_space_img), false, FlowManage.NATIVE_MEDIUM);
    }
}
