package com.personal.sdk;

import android.app.Dialog;
import android.widget.Toast;
import androidx.activity.result.ActivityResultCallback;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class l implements ActivityResultCallback {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ BaseSplashActivity f1733j;

    public l(BaseSplashActivity baseSplashActivity) {
        this.f1733j = baseSplashActivity;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.activity.result.ActivityResultCallback
    public final void onActivityResult(Object obj) {
        BaseSplashActivity baseSplashActivity = this.f1733j;
        try {
            if (!FlowManage.isNetworkAvailable(baseSplashActivity)) {
                Toast.makeText(baseSplashActivity, "Check Again internet still not connected..", 0).show();
                return;
            }
            Dialog dialog = BaseSplashActivity.dialog;
            if (dialog == null || !dialog.isShowing()) {
                return;
            }
            BaseSplashActivity.dialog.dismiss();
            baseSplashActivity.ADSinit(baseSplashActivity, baseSplashActivity.versionCode, baseSplashActivity.versionName, baseSplashActivity.packageName, baseSplashActivity.FirebaseRemoteAppId, BaseSplashActivity.mmyCallback1);
        } catch (Exception unused) {
        }
    }
}
