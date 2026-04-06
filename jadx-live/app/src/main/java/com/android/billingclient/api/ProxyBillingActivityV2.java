package com.android.billingclient.api;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.os.ResultReceiver;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.IntentSenderRequest;
import androidx.activity.result.contract.ActivityResultContracts;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.internal.play_billing.zzc;
import com.google.android.gms.internal.play_billing.zzjd;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
@UsedByReflection("PlatformActivityProxy")
public class ProxyBillingActivityV2 extends ComponentActivity {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ActivityResultLauncher f989j;
    public ActivityResultLauncher k;
    public ActivityResultLauncher l;
    public ActivityResultLauncher m;
    public ResultReceiver n;
    public ResultReceiver o;
    public ResultReceiver p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ResultReceiver f990q;

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f989j = registerForActivityResult(new ActivityResultContracts.StartIntentSenderForResult(), new ActivityResultCallback() { // from class: g0.v0
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                ActivityResult activityResult = (ActivityResult) obj;
                ProxyBillingActivityV2 proxyBillingActivityV2 = this.f2094j;
                proxyBillingActivityV2.getClass();
                Intent data = activityResult.getData();
                int i10 = zzc.zzi(data, "ProxyBillingActivityV2").f2067a;
                ResultReceiver resultReceiver = proxyBillingActivityV2.n;
                if (resultReceiver != null) {
                    resultReceiver.send(i10, data == null ? null : data.getExtras());
                }
                if (activityResult.getResultCode() != -1 || i10 != 0) {
                    zzc.zzo("ProxyBillingActivityV2", "Alternative billing only dialog finished with resultCode " + activityResult.getResultCode() + " and billing's responseCode: " + i10);
                }
                proxyBillingActivityV2.finish();
            }
        });
        this.k = registerForActivityResult(new ActivityResultContracts.StartIntentSenderForResult(), new ActivityResultCallback() { // from class: g0.w0
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                ActivityResult activityResult = (ActivityResult) obj;
                ProxyBillingActivityV2 proxyBillingActivityV2 = this.f2096j;
                proxyBillingActivityV2.getClass();
                Intent data = activityResult.getData();
                int i10 = zzc.zzi(data, "ProxyBillingActivityV2").f2067a;
                ResultReceiver resultReceiver = proxyBillingActivityV2.o;
                if (resultReceiver != null) {
                    resultReceiver.send(i10, data == null ? null : data.getExtras());
                }
                if (activityResult.getResultCode() != -1 || i10 != 0) {
                    zzc.zzo("ProxyBillingActivityV2", "External offer dialog finished with resultCode: " + activityResult.getResultCode() + " and billing's responseCode: " + i10);
                }
                proxyBillingActivityV2.finish();
            }
        });
        this.l = registerForActivityResult(new ActivityResultContracts.StartIntentSenderForResult(), new ActivityResultCallback() { // from class: g0.x0
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                ActivityResult activityResult = (ActivityResult) obj;
                ProxyBillingActivityV2 proxyBillingActivityV2 = this.f2098j;
                proxyBillingActivityV2.getClass();
                Intent data = activityResult.getData();
                Bundle extras = data == null ? null : data.getExtras();
                if (activityResult.getResultCode() != -1) {
                    if (extras == null) {
                        extras = new Bundle();
                    }
                    zzc.zzo("ProxyBillingActivityV2", "External offer flow finished with resultCode: " + activityResult.getResultCode());
                    extras.putInt("INTERNAL_LOG_ERROR_REASON", zzjd.ERROR_IN_ACTIVITY_RESULT.zza());
                    extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "External offer flow finished with error resultCode: " + activityResult.getResultCode());
                }
                int i10 = zzc.zzi(data, "ProxyBillingActivityV2").f2067a;
                ResultReceiver resultReceiver = proxyBillingActivityV2.p;
                if (resultReceiver != null) {
                    resultReceiver.send(i10, extras);
                } else {
                    zzc.zzo("ProxyBillingActivityV2", "External offer flow result receiver is null");
                }
                if (i10 != 0) {
                    zzc.zzo("ProxyBillingActivityV2", "External offer flow finished with billing responseCode: " + i10);
                }
                proxyBillingActivityV2.finish();
            }
        });
        this.m = registerForActivityResult(new ActivityResultContracts.StartIntentSenderForResult(), new ActivityResultCallback() { // from class: g0.y0
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                ActivityResult activityResult = (ActivityResult) obj;
                ProxyBillingActivityV2 proxyBillingActivityV2 = this.f2100j;
                proxyBillingActivityV2.getClass();
                Intent data = activityResult.getData();
                Bundle extras = data == null ? null : data.getExtras();
                if (activityResult.getResultCode() != -1) {
                    if (extras == null) {
                        extras = new Bundle();
                    }
                    zzc.zzo("ProxyBillingActivityV2", "Launch external link flow finished with resultCode: " + activityResult.getResultCode());
                    extras.putInt("INTERNAL_LOG_ERROR_REASON", zzjd.ERROR_IN_ACTIVITY_RESULT.zza());
                    extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "Launch external link flow finished with error resultCode: " + activityResult.getResultCode());
                }
                int i10 = zzc.zzi(data, "ProxyBillingActivityV2").f2067a;
                ResultReceiver resultReceiver = proxyBillingActivityV2.f990q;
                if (resultReceiver != null) {
                    resultReceiver.send(i10, extras);
                } else {
                    zzc.zzo("ProxyBillingActivityV2", "Launch external link flow result receiver is null");
                }
                if (i10 != 0) {
                    zzc.zzo("ProxyBillingActivityV2", "Launch external link flow finished with billing responseCode: " + i10);
                }
                proxyBillingActivityV2.finish();
            }
        });
        if (bundle != null) {
            if (bundle.containsKey("alternative_billing_only_dialog_result_receiver")) {
                this.n = (ResultReceiver) bundle.getParcelable("alternative_billing_only_dialog_result_receiver");
            }
            if (bundle.containsKey("external_payment_dialog_result_receiver")) {
                this.o = (ResultReceiver) bundle.getParcelable("external_payment_dialog_result_receiver");
            }
            if (bundle.containsKey("external_offer_flow_result_receiver")) {
                this.p = (ResultReceiver) bundle.getParcelable("external_offer_flow_result_receiver");
            }
            if (bundle.containsKey("launch_external_link_result_receiver")) {
                this.f990q = (ResultReceiver) bundle.getParcelable("launch_external_link_result_receiver");
                return;
            }
            return;
        }
        zzc.zzn("ProxyBillingActivityV2", "Launching Play Store billing dialog");
        if (getIntent().hasExtra("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT")) {
            PendingIntent pendingIntent = (PendingIntent) getIntent().getParcelableExtra("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT");
            this.n = (ResultReceiver) getIntent().getParcelableExtra("alternative_billing_only_dialog_result_receiver");
            this.f989j.launch(new IntentSenderRequest.Builder(pendingIntent).build());
            return;
        }
        if (getIntent().hasExtra("external_payment_dialog_pending_intent")) {
            PendingIntent pendingIntent2 = (PendingIntent) getIntent().getParcelableExtra("external_payment_dialog_pending_intent");
            this.o = (ResultReceiver) getIntent().getParcelableExtra("external_payment_dialog_result_receiver");
            this.k.launch(new IntentSenderRequest.Builder(pendingIntent2).build());
        } else if (getIntent().hasExtra("external_offer_flow_pending_intent")) {
            PendingIntent pendingIntent3 = (PendingIntent) getIntent().getParcelableExtra("external_offer_flow_pending_intent");
            this.p = (ResultReceiver) getIntent().getParcelableExtra("external_offer_flow_result_receiver");
            this.l.launch(new IntentSenderRequest.Builder(pendingIntent3).build());
        } else if (getIntent().hasExtra("launch_external_link_flow_pending_intent")) {
            PendingIntent pendingIntent4 = (PendingIntent) getIntent().getParcelableExtra("launch_external_link_flow_pending_intent");
            this.f990q = (ResultReceiver) getIntent().getParcelableExtra("launch_external_link_result_receiver");
            this.m.launch(new IntentSenderRequest.Builder(pendingIntent4).build());
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ResultReceiver resultReceiver = this.n;
        if (resultReceiver != null) {
            bundle.putParcelable("alternative_billing_only_dialog_result_receiver", resultReceiver);
        }
        ResultReceiver resultReceiver2 = this.o;
        if (resultReceiver2 != null) {
            bundle.putParcelable("external_payment_dialog_result_receiver", resultReceiver2);
        }
        ResultReceiver resultReceiver3 = this.p;
        if (resultReceiver3 != null) {
            bundle.putParcelable("external_offer_flow_result_receiver", resultReceiver3);
        }
        ResultReceiver resultReceiver4 = this.f990q;
        if (resultReceiver4 != null) {
            bundle.putParcelable("launch_external_link_result_receiver", resultReceiver4);
        }
    }
}
