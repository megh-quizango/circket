package com.livecricket.matchupdate.fastcricketscore.SplashExit;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.extractor.metadata.icy.IcyHeaders;
import com.android.billingclient.api.Purchase;
import com.livecricket.matchupdate.fastcricketscore.Activity.FirstPageActivity;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Activity.HomeCricActivity;
import com.livecricket.matchupdate.fastcricketscore.R;
import com.livecricket.matchupdate.fastcricketscore.SplashExit.InApp_Purchase_Activity;
import com.livecricket.matchupdate.fastcricketscore.SplashExit.X_Utils.AppSharedPref;
import com.personal.sdk.AdConstValue;
import com.personal.sdk.Ad_SharedPref;
import g0.e;
import g0.h;
import g0.m;
import g0.p0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import n4.c;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class InApp_Purchase_Activity extends AppCompatActivity implements m {
    public static final /* synthetic */ int m = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public e f1665j;
    public final ArrayList k = new ArrayList();
    public String l = "0";

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        r();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().addFlags(Integer.MIN_VALUE);
        getWindow().clearFlags(67108864);
        getWindow().setStatusBarColor(getResources().getColor(R.color.status_bar_color));
        setRequestedOrientation(1);
        getWindow().getDecorView().post(new androidx.compose.material.ripple.a(this, 23));
        setContentView(R.layout.activity_in_app_purchase);
        if (getIntent() != null && getIntent().getExtras() != null) {
            this.l = getIntent().getStringExtra("isActivityFinishToBack");
            Log.e("BillingDemo", "onCreate: " + this.l);
        }
        final int i10 = 0;
        findViewById(R.id.ivClose).setOnClickListener(new View.OnClickListener(this) { // from class: n4.b
            public final /* synthetic */ InApp_Purchase_Activity k;

            {
                this.k = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                g0.e p0Var;
                switch (i10) {
                    case 0:
                        InApp_Purchase_Activity inApp_Purchase_Activity = this.k;
                        int i11 = InApp_Purchase_Activity.m;
                        inApp_Purchase_Activity.r();
                        return;
                    default:
                        InApp_Purchase_Activity inApp_Purchase_Activity2 = this.k;
                        int i12 = InApp_Purchase_Activity.m;
                        g0.c cVar = new g0.c(inApp_Purchase_Activity2);
                        cVar.c = inApp_Purchase_Activity2;
                        cVar.f2046a = new b4.c(7);
                        if (cVar.c == null) {
                            throw new IllegalArgumentException("Please provide a valid listener for purchases updates.");
                        }
                        if (cVar.f2046a == null) {
                            throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
                        }
                        cVar.f2046a.getClass();
                        if (cVar.c != null) {
                            b4.c cVar2 = cVar.f2046a;
                            g0.m mVar = cVar.c;
                            p0Var = cVar.a() ? new p0(cVar2, inApp_Purchase_Activity2, mVar, cVar) : new g0.e(cVar2, inApp_Purchase_Activity2, mVar, cVar);
                        } else {
                            b4.c cVar3 = cVar.f2046a;
                            p0Var = cVar.a() ? new p0(cVar3, inApp_Purchase_Activity2, cVar) : new g0.e(cVar3, inApp_Purchase_Activity2, cVar);
                        }
                        inApp_Purchase_Activity2.f1665j = p0Var;
                        p0Var.d(new a4.g(inApp_Purchase_Activity2, 20));
                        return;
                }
            }
        });
        ((TextView) findViewById(R.id.btnPrice)).setText(Ad_SharedPref.getString(AdConstValue.InApp_Purchase_Amount, "Get Premium"));
        findViewById(R.id.llPrivacy).setOnClickListener(new b4.a(this, 3));
        final int i11 = 1;
        findViewById(R.id.btnPrice).setOnClickListener(new View.OnClickListener(this) { // from class: n4.b
            public final /* synthetic */ InApp_Purchase_Activity k;

            {
                this.k = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                g0.e p0Var;
                switch (i11) {
                    case 0:
                        InApp_Purchase_Activity inApp_Purchase_Activity = this.k;
                        int i112 = InApp_Purchase_Activity.m;
                        inApp_Purchase_Activity.r();
                        return;
                    default:
                        InApp_Purchase_Activity inApp_Purchase_Activity2 = this.k;
                        int i12 = InApp_Purchase_Activity.m;
                        g0.c cVar = new g0.c(inApp_Purchase_Activity2);
                        cVar.c = inApp_Purchase_Activity2;
                        cVar.f2046a = new b4.c(7);
                        if (cVar.c == null) {
                            throw new IllegalArgumentException("Please provide a valid listener for purchases updates.");
                        }
                        if (cVar.f2046a == null) {
                            throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
                        }
                        cVar.f2046a.getClass();
                        if (cVar.c != null) {
                            b4.c cVar2 = cVar.f2046a;
                            g0.m mVar = cVar.c;
                            p0Var = cVar.a() ? new p0(cVar2, inApp_Purchase_Activity2, mVar, cVar) : new g0.e(cVar2, inApp_Purchase_Activity2, mVar, cVar);
                        } else {
                            b4.c cVar3 = cVar.f2046a;
                            p0Var = cVar.a() ? new p0(cVar3, inApp_Purchase_Activity2, cVar) : new g0.e(cVar3, inApp_Purchase_Activity2, cVar);
                        }
                        inApp_Purchase_Activity2.f1665j = p0Var;
                        p0Var.d(new a4.g(inApp_Purchase_Activity2, 20));
                        return;
                }
            }
        });
    }

    public final void r() {
        if (this.l.equalsIgnoreCase("0")) {
            finish();
            return;
        }
        if (this.l.equalsIgnoreCase(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE)) {
            if (Ad_SharedPref.getString(AdConstValue.Start_Screen_Status, "0").equalsIgnoreCase(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE)) {
                startActivity(new Intent(this, (Class<?>) FirstPageActivity.class));
            } else {
                startActivity(new Intent(this, (Class<?>) HomeCricActivity.class));
            }
            finish();
            return;
        }
        if (Ad_SharedPref.getString(AdConstValue.App_Screen, "0").contains(ExifInterface.GPS_MEASUREMENT_2D)) {
            startActivity(new Intent(this, (Class<?>) SwipeScreenActivity.class));
        } else if (Ad_SharedPref.getInteger(AdConstValue.Extra_Screen_Status, 0).intValue() == 1) {
            startActivity(new Intent(this, (Class<?>) Extra_Country.class));
        } else {
            startActivity(new Intent(this, (Class<?>) OneStartActivity.class));
        }
    }

    public final void s(h hVar, List list) {
        int i10 = hVar.f2067a;
        if (i10 != 0 || list == null) {
            if (i10 == 1) {
                Log.d("BillingDemo", "Purchase canceled by user");
                Toast.makeText(this, "Purchase canceled by user !!", 0).show();
                return;
            } else {
                Log.e("BillingDemo", "Purchase failed: " + hVar.c);
                Toast.makeText(this, "Purchase failed !!", 0).show();
                return;
            }
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Purchase purchase = (Purchase) it.next();
            JSONObject jSONObject = purchase.c;
            JSONObject jSONObject2 = purchase.c;
            if ((jSONObject.optInt("purchaseState", 1) != 4 ? (char) 1 : (char) 2) == 1) {
                StringBuilder sb = new StringBuilder("Purchase completed: ");
                String strOptString = jSONObject2.optString("orderId");
                sb.append(TextUtils.isEmpty(strOptString) ? null : strOptString);
                Log.d("BillingDemo", sb.toString());
                Toast.makeText(this, "Purchase completed !!", 0).show();
                if (Ad_SharedPref.getString(AdConstValue.InApp_Purchase_AdsShow_Status, "").equalsIgnoreCase("0")) {
                    Ad_SharedPref.putInteger(AdConstValue.app_adShowStatus, 0);
                    Ad_SharedPref.putInteger(AdConstValue.AnimationAdStatus, 0);
                    Ad_SharedPref.putInteger(AdConstValue.App_MyAppCustAdStatus, 0);
                    Ad_SharedPref.putString(AdConstValue.InApp_Purchase_Status, "0");
                    AppSharedPref.putBoolean(AdConstValue.IsAppPurchase, true);
                    Ad_SharedPref.putString(AdConstValue.App_Screen, "0");
                    Ad_SharedPref.putInteger(AdConstValue.Exit_Dialog_Ads_Status, 0);
                    Ad_SharedPref.putInteger(AdConstValue.Extra_Screen_Status, 0);
                }
                r();
                if (jSONObject2.optBoolean("acknowledged", true)) {
                    continue;
                } else {
                    String strOptString2 = jSONObject2.optString("token", jSONObject2.optString("purchaseToken"));
                    if (strOptString2 == null) {
                        throw new IllegalArgumentException("Purchase token must be set");
                    }
                    g0.a aVar = new g0.a();
                    aVar.f2043a = strOptString2;
                    this.f1665j.a(aVar, new c(this));
                }
            } else if (jSONObject2.optInt("purchaseState", 1) != 4) {
                StringBuilder sb2 = new StringBuilder("Purchase state unknown or canceled: ");
                String strOptString3 = jSONObject2.optString("orderId");
                sb2.append(TextUtils.isEmpty(strOptString3) ? null : strOptString3);
                Log.d("BillingDemo", sb2.toString());
                Toast.makeText(this, "Purchase Cancelled !!", 0).show();
                r();
            } else {
                StringBuilder sb3 = new StringBuilder("Purchase pending: ");
                String strOptString4 = jSONObject2.optString("orderId");
                sb3.append(TextUtils.isEmpty(strOptString4) ? null : strOptString4);
                Log.d("BillingDemo", sb3.toString());
            }
        }
    }
}
