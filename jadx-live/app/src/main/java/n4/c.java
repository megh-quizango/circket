package n4;

import android.text.TextUtils;
import android.util.Log;
import android.widget.Toast;
import com.google.android.gms.internal.play_billing.zzbj;
import com.google.android.gms.internal.play_billing.zzbw;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.livecricket.matchupdate.fastcricketscore.SplashExit.InApp_Purchase_Activity;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c implements g0.b, g0.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InApp_Purchase_Activity f2702a;

    public /* synthetic */ c(InApp_Purchase_Activity inApp_Purchase_Activity) {
        this.f2702a = inApp_Purchase_Activity;
    }

    public void a(g0.h hVar) {
        int i10 = InApp_Purchase_Activity.m;
        InApp_Purchase_Activity inApp_Purchase_Activity = this.f2702a;
        inApp_Purchase_Activity.getClass();
        if (hVar.f2067a == 0) {
            Log.d("BillingDemo", "Purchase acknowledged successfully");
            Toast.makeText(inApp_Purchase_Activity, "Purchase acknowledged successfully !!", 0).show();
        } else {
            Log.w("BillingDemo", "Acknowledgement failed: " + hVar.f2067a);
            Toast.makeText(inApp_Purchase_Activity, "Acknowledgement failed !!", 0).show();
        }
    }

    public void b(g0.h hVar, d0.c cVar) {
        InApp_Purchase_Activity inApp_Purchase_Activity = this.f2702a;
        ArrayList arrayList = inApp_Purchase_Activity.k;
        if (hVar.f2067a != 0) {
            Log.e("BillingDemo", "Query failed: " + hVar.c);
            return;
        }
        arrayList.clear();
        arrayList.addAll((List) cVar.k);
        Log.d("BillingDemo", "Products loaded: " + arrayList.size());
        if (arrayList.isEmpty()) {
            return;
        }
        g0.k kVar = (g0.k) arrayList.get(0);
        ArrayList arrayList2 = new ArrayList();
        d0.c cVar2 = new d0.c(3, false);
        cVar2.k = kVar;
        if (kVar.a() != null) {
            kVar.a().getClass();
            String str = kVar.a().f2070a;
            if (str != null) {
                cVar2.l = str;
            }
        }
        zzbj.zzc((g0.k) cVar2.k, "ProductDetails is required for constructing ProductDetailsParams.");
        arrayList2.add(new g0.f(cVar2));
        ArrayList arrayList3 = new ArrayList(arrayList2);
        boolean zIsEmpty = arrayList3.isEmpty();
        if (zIsEmpty) {
            throw new IllegalArgumentException("Details of the products must be provided.");
        }
        int size = arrayList3.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList3.get(i10);
            i10++;
            if (((g0.f) obj) == null) {
                throw new IllegalArgumentException("ProductDetailsParams cannot be null.");
            }
        }
        g0.g gVar = new g0.g();
        gVar.f2065a = (zIsEmpty || ((g0.f) arrayList3.get(0)).f2063a.b.optString(RemoteConfigConstants.RequestFieldKey.PACKAGE_NAME).isEmpty()) ? false : true;
        boolean z10 = (TextUtils.isEmpty(null) && TextUtils.isEmpty(null)) ? false : true;
        boolean zIsEmpty2 = TextUtils.isEmpty(null);
        if (z10 && !zIsEmpty2) {
            throw new IllegalArgumentException("Please provide Old SKU purchase information(token/id) or original external transaction id, not both.");
        }
        gVar.b = new b4.c(6);
        gVar.d = new ArrayList();
        gVar.c = zzbw.zzj(arrayList3);
        Log.d("BillingDemo", "Launch result: " + inApp_Purchase_Activity.f1665j.b(inApp_Purchase_Activity, gVar).f2067a);
    }
}
