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
import n4.h;
import n4.i;
import p4.d;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class SelectPlayersActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ int f1673r = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public RecyclerView f1674j;
    public ArrayList k;
    public ArrayList m;
    public ArrayList n;
    public ImageView o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public RelativeLayout f1675q;
    public String l = "";
    public long p = 0;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public class a extends RecyclerView.Adapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List f1676a;
        public int b = -1;
        public final i c;
        public final Activity d;

        /* JADX INFO: renamed from: com.livecricket.matchupdate.fastcricketscore.SplashExit.SelectPlayersActivity$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        public class C0151a extends RecyclerView.ViewHolder {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final TextView f1677a;

            public C0151a(@NonNull a aVar, View view) {
                super(view);
                this.f1677a = (TextView) view.findViewById(R.id.tvCountryName);
            }
        }

        public a(SelectPlayersActivity selectPlayersActivity, Activity activity, List<d> list, i iVar) {
            this.d = activity;
            this.f1676a = list;
            this.c = iVar;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemCount() {
            return this.f1676a.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i10) {
            C0151a c0151a = (C0151a) viewHolder;
            d dVar = (d) this.f1676a.get(i10);
            c0151a.f1677a.setSelected(true);
            TextView textView = c0151a.f1677a;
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
            c0151a.itemView.setOnClickListener(new com.livecricket.matchupdate.fastcricketscore.SplashExit.a(this, dVar, i10));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
            return new C0151a(this, LayoutInflater.from(viewGroup.getContext()).inflate(R.layout._item_name, viewGroup, false));
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        FlowManage.showInterstitialBackView(this, new h(this));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        ArrayList<AnimationViewModel> arrayList;
        super.onCreate(bundle);
        getWindow().addFlags(Integer.MIN_VALUE);
        getWindow().clearFlags(67108864);
        getWindow().setStatusBarColor(getResources().getColor(R.color.status_bar_color));
        setRequestedOrientation(1);
        getWindow().getDecorView().post(new androidx.compose.material.ripple.a(this, 26));
        setContentView(R.layout.activity_select_players);
        FlowManage.getInstance(this).showNativeView(this, (NativeAdLayout) findViewById(R.id.native_container), (ImageView) findViewById(R.id.native_space_img), false, FlowManage.NATIVE_MEDIUM);
        this.k = new ArrayList();
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.rvList);
        this.f1674j = recyclerView;
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        String string = Ad_SharedPref.getString(AdConstValue.Cricket_Players, "");
        if (!string.isEmpty()) {
            List listAsList = Arrays.asList(string.split(","));
            for (int i10 = 0; i10 < listAsList.size(); i10++) {
                d dVar = new d();
                dVar.b = ((String) listAsList.get(i10)).trim();
                dVar.c = false;
                this.k.add(dVar);
            }
            this.f1674j.setAdapter(new a(this, this, this.k, new h(this)));
        }
        findViewById(R.id.ivContinueBtn).setOnClickListener(new b4.a(this, 4));
        this.m = new ArrayList();
        this.n = new ArrayList();
        this.o = (ImageView) findViewById(R.id.ivAnimationAd);
        this.f1675q = (RelativeLayout) findViewById(R.id.llAnimationAd);
        if (Ad_SharedPref.getInteger(AdConstValue.AnimationAdStatus, 0).intValue() != 1 || (arrayList = FlowManage.myAnimationViewList) == null || arrayList.isEmpty()) {
            this.f1675q.setVisibility(4);
            return;
        }
        this.f1675q.setVisibility(0);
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
        this.o.setOnClickListener(new b4.b(this, 4, this));
        this.n.remove(0);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        FlowManage.getInstance(this).showOnResumeNativeView(this, (NativeAdLayout) findViewById(R.id.native_container), (ImageView) findViewById(R.id.native_space_img), false, FlowManage.NATIVE_MEDIUM);
    }
}
