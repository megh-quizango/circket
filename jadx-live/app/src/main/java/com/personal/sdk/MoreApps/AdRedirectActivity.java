package com.personal.sdk.MoreApps;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.c;
import com.makeramen.roundedimageview.RoundedImageView;
import com.personal.sdk.AdConstValue;
import com.personal.sdk.Ad_SharedPref;
import com.personal.sdk.BaseSplashActivity;
import com.personal.sdk.FlowManage;
import com.personal.sdk.R$id;
import com.personal.sdk.R$layout;
import com.personal.sdk.r0;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class AdRedirectActivity extends AppCompatActivity {
    private ImageView icSkip;
    private RecyclerView rvRedirectApps;
    private TextView tvTitle;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public class MyRedirectAppsAdapter extends RecyclerView.Adapter<MyViewHolder> {
        private Activity activity;
        private long mLastClickTime = 0;
        private ArrayList<RedirectAppsModel> myRedirectAppsList;

        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        public class MyViewHolder extends RecyclerView.ViewHolder {
            TextView btnAppInstall;
            RatingBar rbAppsRating;
            RoundedImageView rvAppLogo;
            TextView rvAppTitle;

            public MyViewHolder(View view) {
                super(view);
                this.rvAppLogo = (RoundedImageView) view.findViewById(R$id.rvAppLogo);
                this.rvAppTitle = (TextView) view.findViewById(R$id.rvAppTitle);
                this.btnAppInstall = (TextView) view.findViewById(R$id.btnAppInstall);
                this.rbAppsRating = (RatingBar) view.findViewById(R$id.rbAppsRating);
            }
        }

        public MyRedirectAppsAdapter(Activity activity, ArrayList<RedirectAppsModel> arrayList) {
            this.activity = activity;
            this.myRedirectAppsList = arrayList;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.myRedirectAppsList.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(final MyViewHolder myViewHolder, int i10) {
            try {
                final RedirectAppsModel redirectAppsModel = this.myRedirectAppsList.get(i10);
                myViewHolder.rvAppTitle.setSelected(true);
                c.d(this.activity).m(redirectAppsModel.getMy_appLogo()).x(myViewHolder.rvAppLogo);
                myViewHolder.rvAppTitle.setText(redirectAppsModel.getMy_appName());
                myViewHolder.rbAppsRating.setRating(Float.parseFloat(redirectAppsModel.getMy_appRatting()));
                myViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.personal.sdk.MoreApps.AdRedirectActivity.MyRedirectAppsAdapter.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (SystemClock.elapsedRealtime() - MyRedirectAppsAdapter.this.mLastClickTime < 1000) {
                            return;
                        }
                        MyRedirectAppsAdapter.this.mLastClickTime = SystemClock.elapsedRealtime();
                        try {
                            MyRedirectAppsAdapter.this.activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + redirectAppsModel.getMy_appPkg())));
                        } catch (ActivityNotFoundException unused) {
                        }
                    }
                });
                myViewHolder.btnAppInstall.setOnClickListener(new View.OnClickListener() { // from class: com.personal.sdk.MoreApps.AdRedirectActivity.MyRedirectAppsAdapter.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        myViewHolder.itemView.performClick();
                    }
                });
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public MyViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
            return new MyViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.layout_redirect_apps_adp, viewGroup, false));
        }
    }

    private void initView() {
        try {
            this.rvRedirectApps = (RecyclerView) findViewById(R$id.rvRedirectApps);
            this.tvTitle = (TextView) findViewById(R$id.tvTitle);
            this.icSkip = (ImageView) findViewById(R$id.icSkip);
            this.rvRedirectApps.setLayoutManager(new GridLayoutManager(this, 3));
            ArrayList<RedirectAppsModel> arrayList = FlowManage.myRedirectAppsList;
            if (arrayList != null && !arrayList.isEmpty()) {
                this.rvRedirectApps.setAdapter(new MyRedirectAppsAdapter(this, FlowManage.myRedirectAppsList));
            }
            this.icSkip.setOnClickListener(new View.OnClickListener() { // from class: com.personal.sdk.MoreApps.AdRedirectActivity.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    AdRedirectActivity.this.onBackPressed();
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        try {
            if (Ad_SharedPref.getInteger(AdConstValue.Redirect_Skip, 0).intValue() == 1) {
                BaseSplashActivity.MySplashCallBack(this);
            } else {
                finishAffinity();
                System.exit(0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        getWindow().setFlags(1024, 1024);
        if (Build.VERSION.SDK_INT < 26) {
            setRequestedOrientation(1);
        }
        setContentView(R$layout.activity_ad_redirect);
        try {
            r0.b(this);
            initView();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
