package g0;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.work.WorkRequest;
import com.google.android.gms.internal.play_billing.zza;
import com.google.android.gms.internal.play_billing.zzap;
import com.google.android.gms.internal.play_billing.zzbd;
import com.google.android.gms.internal.play_billing.zzbl;
import com.google.android.gms.internal.play_billing.zzbo;
import com.google.android.gms.internal.play_billing.zzbw;
import com.google.android.gms.internal.play_billing.zzc;
import com.google.android.gms.internal.play_billing.zzcx;
import com.google.android.gms.internal.play_billing.zzdc;
import com.google.android.gms.internal.play_billing.zziu;
import com.google.android.gms.internal.play_billing.zziw;
import com.google.android.gms.internal.play_billing.zziy;
import com.google.android.gms.internal.play_billing.zzja;
import com.google.android.gms.internal.play_billing.zzjd;
import com.google.android.gms.internal.play_billing.zzjk;
import com.google.android.gms.internal.play_billing.zzjp;
import com.google.android.gms.internal.play_billing.zzjr;
import com.google.android.gms.internal.play_billing.zzks;
import com.google.android.gms.internal.play_billing.zzku;
import com.livecricket.matchupdate.fastcricketscore.SplashExit.InApp_Purchase_Activity;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class e extends d {
    public final String c;
    public final String d;
    public volatile s f;
    public final Context g;
    public final d0.c h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile zzap f2050i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile e0 f2051j;
    public boolean k;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f2052q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f2053r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f2054s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f2055t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f2056u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final b4.c f2057v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final boolean f2058w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ExecutorService f2059x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Long f2060y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final zzbo f2061z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2049a = new Object();
    public volatile int b = 0;
    public final Handler e = new Handler(Looper.getMainLooper());
    public int l = 0;

    public e(b4.c cVar, Context context, c cVar2) {
        long jNextLong = new Random().nextLong();
        this.f2060y = Long.valueOf(jNextLong);
        this.f2061z = zzbd.zza();
        this.c = "8.3.0";
        String strH = h();
        this.d = strH;
        this.g = context.getApplicationContext();
        zzjp zzjpVarZza = zzjr.zza();
        zzjpVarZza.zzx("8.3.0");
        if (strH != null) {
            zzjpVarZza.zzy(strH);
        }
        zzjpVarZza.zzq(this.g.getPackageName());
        zzjpVarZza.zzd(jNextLong);
        zzjpVarZza.zzw(false);
        zzjpVarZza.zza(Build.VERSION.SDK_INT);
        zzjpVarZza.zzp(846465066L);
        w(zzjpVarZza, context);
        try {
            zzjpVarZza.zzb(this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode);
        } catch (Throwable th) {
            zzc.zzp("BillingClient", "Error getting app version code.", th);
        }
        this.h = new d0.c(this.g, (zzjr) zzjpVarZza.zzi());
        zzc.zzo("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f = new s(this.g, null, this.h);
        this.f2057v = cVar;
        this.g.getPackageName();
    }

    public static Future f(Callable callable, long j10, final Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            final Future futureSubmit = executorService.submit(callable);
            handler.postDelayed(new Runnable() { // from class: g0.y
                @Override // java.lang.Runnable
                public final void run() {
                    Future future = futureSubmit;
                    if (future.isDone() || future.isCancelled()) {
                        return;
                    }
                    future.cancel(true);
                    zzc.zzo("BillingClient", "Async task is taking too long, cancel it!");
                    Runnable runnable2 = runnable;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                }
            }, (long) (j10 * 0.95d));
            return futureSubmit;
        } catch (Exception e) {
            zzc.zzp("BillingClient", "Async task throws exception!", e);
            return null;
        }
    }

    public static String h() {
        try {
            return (String) Class.forName("com.android.billingclient.ktx.BuildConfig").getField("VERSION_NAME").get(null);
        } catch (Exception unused) {
            return null;
        }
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
    public static void j(e eVar, int i10) {
        if (i10 != 0) {
            eVar.r(0);
            return;
        }
        synchronized (eVar.f2049a) {
            try {
                if (eVar.b == 3) {
                    return;
                }
                eVar.r(2);
                s sVar = eVar.f != null ? eVar.f : null;
                if (sVar != null) {
                    boolean z10 = eVar.f2056u;
                    IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
                    IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
                    intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
                    sVar.f = z10;
                    r rVar = sVar.e;
                    Context context = sVar.f2085a;
                    rVar.a(context, intentFilter2);
                    if (!sVar.f) {
                        sVar.d.a(context, intentFilter);
                        return;
                    }
                    r rVar2 = sVar.d;
                    synchronized (rVar2) {
                        try {
                            if (rVar2.f2084a) {
                                return;
                            }
                            if (Build.VERSION.SDK_INT >= 33) {
                                context.registerReceiver(rVar2, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, true != rVar2.b ? 4 : 2);
                            } else {
                                context.registerReceiver(rVar2, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                            }
                            rVar2.f2084a = true;
                        } finally {
                        }
                    }
                }
            } finally {
            }
        }
    }

    public static final void w(zzjp zzjpVar, Context context) {
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null) {
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                activityManager.getMemoryInfo(memoryInfo);
                zzjpVar.zzv((int) (memoryInfo.totalMem / 1048576));
                zzjpVar.zzr(Build.BRAND);
                zzjpVar.zzu(Build.MODEL);
                zzjpVar.zzt(Build.MANUFACTURER);
                zzjpVar.zzs(Build.FINGERPRINT);
            }
        } catch (RuntimeException e) {
            zzc.zzp("BillingClient", "Runtime error while populating device info.", e);
        }
    }

    public final void A(zzjd zzjdVar, h hVar, String str, long j10, boolean z10) {
        try {
            int i10 = q0.f2083a;
            try {
                this.h.u(q0.b(zzjdVar, 2, hVar, str, zzjk.BROADCAST_ACTION_UNSPECIFIED), this.l, j10, z10);
            } catch (Throwable th) {
                zzc.zzp("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            zzc.zzp("BillingClient", "Unable to log.", th2);
        }
    }

    public final void B(final h hVar) {
        if (Thread.interrupted()) {
            return;
        }
        this.e.post(new Runnable() { // from class: g0.x
            @Override // java.lang.Runnable
            public final void run() {
                e eVar = this.f2097j;
                h hVar2 = hVar;
                if (eVar.f.b != null) {
                    ((InApp_Purchase_Activity) eVar.f.b).s(hVar2, null);
                } else {
                    zzc.zzo("BillingClient", "No valid listener is set in BroadcastManager");
                }
            }
        });
    }

    public void a(final a aVar, final b bVar) {
        if (f(new Callable() { // from class: g0.v
            @Override // java.util.concurrent.Callable
            public final Object call() {
                zzap zzapVar;
                e eVar = this.f2093j;
                b bVar2 = bVar;
                a aVar2 = aVar;
                eVar.getClass();
                try {
                    if (!eVar.u()) {
                        zzjd zzjdVar = zzjd.SERVICE_CONNECTION_NOT_READY;
                        h hVar = s0.f2087i;
                        eVar.x(3, zzjdVar, hVar);
                        ((n4.c) bVar2).a(hVar);
                        return null;
                    }
                    if (TextUtils.isEmpty(aVar2.f2043a)) {
                        zzc.zzo("BillingClient", "Please provide a valid purchase token.");
                        zzjd zzjdVar2 = zzjd.EMPTY_PURCHASE_TOKEN;
                        h hVar2 = s0.f;
                        eVar.x(3, zzjdVar2, hVar2);
                        ((n4.c) bVar2).a(hVar2);
                        return null;
                    }
                    if (!eVar.n) {
                        zzjd zzjdVar3 = zzjd.API_VERSION_NOT_V9;
                        h hVar3 = s0.f2086a;
                        eVar.x(3, zzjdVar3, hVar3);
                        ((n4.c) bVar2).a(hVar3);
                        return null;
                    }
                    synchronized (eVar.f2049a) {
                        zzapVar = eVar.f2050i;
                    }
                    if (zzapVar == null) {
                        eVar.i(bVar2, s0.f2087i, zzjd.SERVICE_RESET_TO_NULL, null);
                        return null;
                    }
                    String packageName = eVar.g.getPackageName();
                    String str = aVar2.f2043a;
                    String str2 = eVar.c;
                    String str3 = eVar.d;
                    long jLongValue = eVar.f2060y.longValue();
                    int i10 = zzc.zza;
                    Bundle bundle = new Bundle();
                    zzc.zzc(bundle, str2, str3, jLongValue);
                    Bundle bundleZzd = zzapVar.zzd(9, packageName, str, bundle);
                    ((n4.c) bVar2).a(s0.a(zzc.zzb(bundleZzd, "BillingClient"), zzc.zzk(bundleZzd, "BillingClient")));
                    return null;
                } catch (DeadObjectException e) {
                    eVar.i(bVar2, s0.f2087i, zzjd.ACKNOWLEDGE_PURCHASE_SERVICE_CALL_EXCEPTION, e);
                    return null;
                } catch (Exception e10) {
                    eVar.i(bVar2, s0.g, zzjd.ACKNOWLEDGE_PURCHASE_SERVICE_CALL_EXCEPTION, e10);
                    return null;
                }
            }
        }, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, new Runnable() { // from class: g0.w
            @Override // java.lang.Runnable
            public final void run() {
                zzjd zzjdVar = zzjd.EXECUTE_ASYNC_TIMEOUT;
                h hVar = s0.f2088j;
                this.f2095j.x(3, zzjdVar, hVar);
                ((n4.c) bVar).a(hVar);
            }
        }, Looper.myLooper() == null ? this.e : new Handler(Looper.myLooper()), e()) == null) {
            h hVarM = m();
            x(3, zzjd.MISSING_RESULT_FROM_EXECUTE_ASYNC, hVarM);
            ((n4.c) bVar).a(hVarM);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x05c4  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x05cc  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x05d4  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x05dc  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x061b  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0624  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0628  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x062b  */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r19v5 */
    /* JADX WARN: Type inference failed for: r19v6 */
    /* JADX WARN: Type inference failed for: r30v0, types: [g0.e] */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v46 */
    /* JADX WARN: Type inference failed for: r4v47 */
    /* JADX WARN: Type inference failed for: r4v48 */
    /* JADX WARN: Type inference failed for: r4v49 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v17, types: [long] */
    /* JADX WARN: Type inference failed for: r5v18, types: [long] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v60 */
    /* JADX WARN: Type inference failed for: r6v61 */
    /* JADX WARN: Type inference failed for: r6v62 */
    /* JADX WARN: Type inference failed for: r6v63 */
    /* JADX WARN: Type inference failed for: r6v64 */
    /* JADX WARN: Type inference failed for: r6v65 */
    /* JADX WARN: Type inference failed for: r6v66 */
    /* JADX WARN: Type inference failed for: r6v67 */
    /* JADX WARN: Type inference failed for: r6v68 */
    /* JADX WARN: Type inference failed for: r7v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v3, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public g0.h b(android.app.Activity r31, final g0.g r32) {
        /*
            Method dump skipped, instruction units count: 1997
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g0.e.b(android.app.Activity, g0.g):g0.h");
    }

    public void c(final p pVar, final l lVar) {
        if (f(new Callable() { // from class: g0.z
            @Override // java.util.concurrent.Callable
            public final Object call() throws Throwable {
                l lVar2;
                f0 f0Var;
                zzap zzapVar;
                boolean z10;
                int i10;
                e eVar = this.f2101j;
                l lVar3 = lVar;
                p pVar2 = pVar;
                Exception exc = null;
                if (!eVar.u()) {
                    zzjd zzjdVar = zzjd.SERVICE_CONNECTION_NOT_READY;
                    h hVar = s0.f2087i;
                    eVar.x(7, zzjdVar, hVar);
                    ((n4.c) lVar3).b(hVar, new d0.c(4, zzbw.zzk(), zzbw.zzk()));
                    return null;
                }
                if (!eVar.f2053r) {
                    zzc.zzo("BillingClient", "Querying product details is not supported.");
                    zzjd zzjdVar2 = zzjd.PRODUCT_DETAILS_NOT_SUPPORTED;
                    h hVar2 = s0.n;
                    eVar.x(7, zzjdVar2, hVar2);
                    ((n4.c) lVar3).b(hVar2, new d0.c(4, zzbw.zzk(), zzbw.zzk()));
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                String str = ((o) pVar2.f2081a.get(0)).b;
                zzbw zzbwVar = pVar2.f2081a;
                int size = zzbwVar.size();
                int i11 = 0;
                while (i11 < size) {
                    int i12 = i11 + 20;
                    ArrayList arrayList3 = new ArrayList(zzbwVar.subList(i11, i12 > size ? size : i12));
                    ArrayList<String> arrayList4 = new ArrayList<>();
                    int size2 = arrayList3.size();
                    for (int i13 = 0; i13 < size2; i13++) {
                        arrayList4.add(((o) arrayList3.get(i13)).f2079a);
                    }
                    Bundle bundle = new Bundle();
                    bundle.putStringArrayList("ITEM_ID_LIST", arrayList4);
                    String str2 = eVar.c;
                    bundle.putString("playBillingLibraryVersion", str2);
                    try {
                        synchronized (eVar.f2049a) {
                            try {
                                zzapVar = eVar.f2050i;
                            } catch (Throwable th) {
                                th = th;
                                lVar2 = lVar3;
                                while (true) {
                                    try {
                                        try {
                                            throw th;
                                        } catch (DeadObjectException e) {
                                            e = e;
                                            f0Var = eVar.k(s0.f2087i, zzjd.GET_SKU_DETAILS_SERVICE_CALL_EXCEPTION, "queryProductDetailsAsync got a remote exception (try to reconnect).", e);
                                            ((n4.c) lVar2).b(s0.a(f0Var.f2064a, (String) f0Var.d), new d0.c(4, (ArrayList) f0Var.b, (ArrayList) f0Var.c));
                                            return null;
                                        } catch (Exception e10) {
                                            e = e10;
                                            f0Var = eVar.k(s0.g, zzjd.GET_SKU_DETAILS_SERVICE_CALL_EXCEPTION, "queryProductDetailsAsync got a remote exception (try to reconnect).", e);
                                            ((n4.c) lVar2).b(s0.a(f0Var.f2064a, (String) f0Var.d), new d0.c(4, (ArrayList) f0Var.b, (ArrayList) f0Var.c));
                                            return null;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                }
                            }
                        }
                        if (zzapVar == null) {
                            f0Var = eVar.k(s0.f2087i, zzjd.SERVICE_RESET_TO_NULL, "Service has been reset to null.", exc);
                        } else {
                            if (eVar.f2054s) {
                                eVar.f2057v.getClass();
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            eVar.g();
                            eVar.g();
                            eVar.g();
                            eVar.g();
                            Bundle bundleZzj = zzapVar.zzj(true != eVar.f2055t ? 17 : 20, eVar.g.getPackageName(), str, bundle, zzc.zzg(str2, eVar.d, arrayList3, null, null, zza.zza(z10, true, true, true, false, true), eVar.f2060y.longValue()));
                            if (bundleZzj == null) {
                                f0Var = eVar.k(s0.o, zzjd.NULL_BUNDLE_FROM_GET_SKU_DETAILS_SERVICE_CALL, "queryProductDetailsAsync got empty product details response.", null);
                            } else if (bundleZzj.containsKey("DETAILS_LIST")) {
                                ArrayList<String> stringArrayList = bundleZzj.getStringArrayList("DETAILS_LIST");
                                if (stringArrayList == null) {
                                    f0Var = eVar.k(s0.o, zzjd.NULL_DETAILS_LIST_IN_GET_SKU_DETAILS_RESPONSE, "queryProductDetailsAsync got null response list", null);
                                } else {
                                    ArrayList arrayList5 = new ArrayList();
                                    int size3 = stringArrayList.size();
                                    int i14 = 0;
                                    while (i14 < size3) {
                                        zzbw zzbwVar2 = zzbwVar;
                                        try {
                                            k kVar = new k(stringArrayList.get(i14));
                                            zzc.zzn("BillingClient", "Got product details: ".concat(kVar.toString()));
                                            arrayList5.add(kVar);
                                            i14++;
                                            zzbwVar = zzbwVar2;
                                        } catch (JSONException e11) {
                                            f0Var = eVar.k(s0.a(6, "Error trying to decode SkuDetails."), zzjd.ERROR_DECODING_SKU_DETAILS, "Got a JSON exception trying to decode ProductDetails. \n Exception: ", e11);
                                        }
                                    }
                                    zzbw zzbwVar3 = zzbwVar;
                                    ArrayList<String> stringArrayList2 = bundleZzj.getStringArrayList("UNFETCHED_PRODUCT_LIST");
                                    new ArrayList();
                                    try {
                                        ArrayList arrayList6 = new ArrayList();
                                        if (stringArrayList2 != null) {
                                            int size4 = stringArrayList2.size();
                                            int i15 = 0;
                                            while (i15 < size4) {
                                                String str3 = stringArrayList2.get(i15);
                                                i15++;
                                                q qVar = new q(str3);
                                                zzc.zzn("BillingClient", "Got unfetchedProduct: ".concat(qVar.toString()));
                                                arrayList6.add(qVar);
                                            }
                                        } else {
                                            int size5 = arrayList3.size();
                                            int i16 = 0;
                                            while (i16 < size5) {
                                                Object obj = arrayList3.get(i16);
                                                i16++;
                                                o oVar = (o) obj;
                                                int size6 = arrayList5.size();
                                                int i17 = 0;
                                                while (true) {
                                                    if (i17 >= size6) {
                                                        i10 = size5;
                                                        lVar2 = lVar3;
                                                        arrayList6.add(new q(new JSONObject().put("productId", oVar.f2079a).put("type", oVar.b).put("statusCode", 0).toString()));
                                                        break;
                                                    }
                                                    Object obj2 = arrayList5.get(i17);
                                                    i17++;
                                                    k kVar2 = (k) obj2;
                                                    i10 = size5;
                                                    lVar2 = lVar3;
                                                    try {
                                                        if (!oVar.f2079a.equals(kVar2.c) || !oVar.b.equals(kVar2.d)) {
                                                            size5 = i10;
                                                            lVar3 = lVar2;
                                                        }
                                                    } catch (JSONException e12) {
                                                        e = e12;
                                                        f0Var = eVar.k(s0.a(6, "Error trying to decode SkuDetails."), zzjd.ERROR_DECODING_SKU_DETAILS, "Got a JSON exception trying to decode UnfetchedProduct. \n Exception: ", e);
                                                        ((n4.c) lVar2).b(s0.a(f0Var.f2064a, (String) f0Var.d), new d0.c(4, (ArrayList) f0Var.b, (ArrayList) f0Var.c));
                                                        return null;
                                                    }
                                                }
                                                size5 = i10;
                                                lVar3 = lVar2;
                                            }
                                        }
                                        l lVar4 = lVar3;
                                        arrayList.addAll(arrayList5);
                                        arrayList2.addAll(arrayList6);
                                        i11 = i12;
                                        zzbwVar = zzbwVar3;
                                        lVar3 = lVar4;
                                        exc = null;
                                    } catch (JSONException e13) {
                                        e = e13;
                                        lVar2 = lVar3;
                                    }
                                }
                            } else {
                                int iZzb = zzc.zzb(bundleZzj, "BillingClient");
                                String strZzk = zzc.zzk(bundleZzj, "BillingClient");
                                f0Var = iZzb != 0 ? eVar.k(s0.a(iZzb, strZzk), zzjd.BILLING_RESULT_RECEIVED_FROM_PHONESKY, a5.a.h(iZzb, "getSkuDetails() failed for queryProductDetailsAsync. Response code: "), null) : eVar.k(s0.a(6, strZzk), zzjd.MISSING_DETAILS_LIST_IN_GET_SKU_DETAILS_RESPONSE, "getSkuDetails() returned a bundle with neither an error nor a product detail list for queryProductDetailsAsync.", null);
                            }
                        }
                        lVar2 = lVar3;
                        break;
                    } catch (DeadObjectException e14) {
                        e = e14;
                        lVar2 = lVar3;
                    } catch (Exception e15) {
                        e = e15;
                        lVar2 = lVar3;
                    }
                }
                lVar2 = lVar3;
                f0Var = new f0(0, "", arrayList, arrayList2);
                ((n4.c) lVar2).b(s0.a(f0Var.f2064a, (String) f0Var.d), new d0.c(4, (ArrayList) f0Var.b, (ArrayList) f0Var.c));
                return null;
            }
        }, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, new Runnable() { // from class: g0.a0
            @Override // java.lang.Runnable
            public final void run() {
                zzjd zzjdVar = zzjd.EXECUTE_ASYNC_TIMEOUT;
                h hVar = s0.f2088j;
                this.f2044j.x(7, zzjdVar, hVar);
                ((n4.c) lVar).b(hVar, new d0.c(4, zzbw.zzk(), zzbw.zzk()));
            }
        }, Looper.myLooper() == null ? this.e : new Handler(Looper.myLooper()), e()) == null) {
            h hVarM = m();
            x(7, zzjd.MISSING_RESULT_FROM_EXECUTE_ASYNC, hVarM);
            ((n4.c) lVar).b(hVarM, new d0.c(4, zzbw.zzk(), zzbw.zzk()));
        }
    }

    public void d(a4.g gVar) {
        s(gVar, 0);
    }

    public final synchronized ExecutorService e() {
        try {
            if (this.f2059x == null) {
                this.f2059x = Executors.newFixedThreadPool(zzc.zza, new b0(this));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f2059x;
    }

    public final void g() {
        if (TextUtils.isEmpty(null)) {
            this.g.getPackageName();
        }
    }

    public final void i(b bVar, h hVar, zzjd zzjdVar, Exception exc) {
        zzc.zzp("BillingClient", "Error in acknowledge purchase!", exc);
        try {
            o(q0.b(zzjdVar, 3, hVar, q0.a(exc), zzjk.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            zzc.zzp("BillingClient", "Unable to log.", th);
        }
        ((n4.c) bVar).a(hVar);
    }

    public final f0 k(h hVar, zzjd zzjdVar, String str, Exception exc) {
        zzc.zzp("BillingClient", str, exc);
        try {
            o(q0.b(zzjdVar, 7, hVar, q0.a(exc), zzjk.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            zzc.zzp("BillingClient", "Unable to log.", th);
        }
        return new f0(hVar.f2067a, hVar.c, new ArrayList(), new ArrayList());
    }

    public final h l(int i10) {
        zzc.zzn("BillingClient", "Service connection is valid. No need to re-initialize.");
        zziy zziyVarZza = zzja.zza();
        zziyVarZza.zze(6);
        zzks zzksVarZza = zzku.zza();
        zzksVarZza.zze(true);
        zzksVarZza.zza(i10 > 0);
        zzksVarZza.zzb(i10);
        zziyVarZza.zzd(zzksVarZza);
        p((zzja) zziyVarZza.zzi());
        return s0.h;
    }

    public final h m() {
        int[] iArr = {0, 3};
        synchronized (this.f2049a) {
            for (int i10 = 0; i10 < 2; i10++) {
                if (this.b == iArr[i10]) {
                    return s0.f2087i;
                }
            }
            return s0.g;
        }
    }

    public final zzdc n(int i10) {
        zzc.zzn("BillingClient", "Already connected or not opted into auto reconnection.");
        return zzcx.zza(s0.h);
    }

    public final void o(zziw zziwVar) {
        try {
            d0.c cVar = this.h;
            int i10 = this.l;
            cVar.getClass();
            try {
                zzjp zzjpVar = (zzjp) ((zzjr) cVar.k).zzq();
                zzjpVar.zzc(i10);
                cVar.k = (zzjr) zzjpVar.zzi();
                cVar.r(zziwVar);
            } catch (Throwable th) {
                zzc.zzp("BillingLogger", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            zzc.zzp("BillingClient", "Unable to log.", th2);
        }
    }

    public final void p(zzja zzjaVar) {
        try {
            d0.c cVar = this.h;
            int i10 = this.l;
            cVar.getClass();
            try {
                zzjp zzjpVar = (zzjp) ((zzjr) cVar.k).zzq();
                zzjpVar.zzc(i10);
                zzjr zzjrVar = (zzjr) zzjpVar.zzi();
                cVar.k = zzjrVar;
                try {
                    cVar.x(zzjaVar, zzjrVar);
                } catch (Throwable th) {
                    zzc.zzp("BillingLogger", "Unable to log.", th);
                }
            } catch (Throwable th2) {
                zzc.zzp("BillingLogger", "Unable to log.", th2);
            }
        } catch (Throwable th3) {
            zzc.zzp("BillingClient", "Unable to log.", th3);
        }
    }

    public final void q(int i10, zzjd zzjdVar, h hVar) {
        try {
            int i11 = q0.f2083a;
            zziu zziuVar = (zziu) q0.b(zzjdVar, 6, hVar, null, zzjk.BROADCAST_ACTION_UNSPECIFIED).zzq();
            zzks zzksVarZza = zzku.zza();
            zzksVarZza.zza(i10 > 0);
            zzksVarZza.zzb(i10);
            zziuVar.zze(zzksVarZza);
            o((zziw) zziuVar.zzi());
        } catch (Throwable th) {
            zzc.zzp("BillingClient", "Unable to log.", th);
        }
    }

    public final void r(int i10) {
        synchronized (this.f2049a) {
            try {
                if (this.b == 3) {
                    return;
                }
                int i11 = this.b;
                zzc.zzn("BillingClient", "Setting clientState from " + (i11 != 0 ? i11 != 1 ? i11 != 2 ? "CLOSED" : "CONNECTED" : "CONNECTING" : "DISCONNECTED") + " to " + (i10 != 0 ? i10 != 1 ? i10 != 2 ? "CLOSED" : "CONNECTED" : "CONNECTING" : "DISCONNECTED"));
                this.b = i10;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void s(a4.g gVar, int i10) {
        zzjd zzjdVar;
        h hVarL;
        h hVar;
        synchronized (this.f2049a) {
            try {
                if (v()) {
                    hVarL = l(i10);
                } else {
                    if (this.b == 1) {
                        zzc.zzo("BillingClient", "Client is already in the process of connecting to billing service.");
                        zzjd zzjdVar2 = zzjd.BILLING_CLIENT_CONNECTING;
                        hVar = s0.d;
                        q(i10, zzjdVar2, hVar);
                    } else if (this.b == 3) {
                        zzc.zzo("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                        zzjd zzjdVar3 = zzjd.BILLING_CLIENT_CLOSED;
                        hVar = s0.f2087i;
                        q(i10, zzjdVar3, hVar);
                    } else {
                        r(1);
                        if (i10 == 0) {
                            i10 = 0;
                        }
                        t();
                        zzc.zzn("BillingClient", "Starting in-app billing setup.");
                        this.f2051j = new e0(this, gVar, i10);
                        e0 e0Var = this.f2051j;
                        synchronized (e0Var.n.f2049a) {
                            zzbl zzblVar = e0Var.k;
                            zzblVar.zzd();
                            zzblVar.zze();
                        }
                        Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
                        intent.setPackage("com.android.vending");
                        List<ResolveInfo> listQueryIntentServices = this.g.getPackageManager().queryIntentServices(intent, 0);
                        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                            zzjdVar = zzjd.INTENT_SERVICE_NOT_FOUND;
                        } else {
                            ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
                            if (serviceInfo != null) {
                                String str = serviceInfo.packageName;
                                String str2 = serviceInfo.name;
                                if (!Objects.equals(str, "com.android.vending") || str2 == null) {
                                    zzjdVar = zzjd.INVALID_PHONESKY_PACKAGE;
                                    zzc.zzo("BillingClient", "The device doesn't have valid Play Store.");
                                } else {
                                    ComponentName componentName = new ComponentName(str, str2);
                                    Intent intent2 = new Intent(intent);
                                    intent2.setComponent(componentName);
                                    intent2.putExtra("playBillingLibraryVersion", this.c);
                                    synchronized (this.f2049a) {
                                        try {
                                            if (this.b == 2) {
                                                hVarL = l(i10);
                                            } else if (this.b != 1) {
                                                zzc.zzo("BillingClient", "Client state no longer CONNECTING, returning service disconnected.");
                                                zzjd zzjdVar4 = zzjd.BILLING_CLIENT_TRANSITIONED_OUT_OF_CONNECTING;
                                                hVar = s0.f2087i;
                                                q(i10, zzjdVar4, hVar);
                                            } else {
                                                e0 e0Var2 = this.f2051j;
                                                if ((i10 <= 0 || Build.VERSION.SDK_INT < 29) ? this.g.bindService(intent2, e0Var2, 1) : this.g.bindService(intent2, 1, e(), e0Var2)) {
                                                    zzc.zzn("BillingClient", "Service was bonded successfully.");
                                                    hVarL = null;
                                                } else {
                                                    zzjdVar = zzjd.BILLING_SERVICE_BLOCKED;
                                                    zzc.zzo("BillingClient", "Connection to Billing service is blocked.");
                                                }
                                            }
                                        } finally {
                                        }
                                    }
                                }
                            } else {
                                zzjdVar = zzjd.INVALID_PHONESKY_PACKAGE;
                                zzc.zzo("BillingClient", "The device doesn't have valid Play Store.");
                            }
                        }
                        r(0);
                        zzc.zzn("BillingClient", "Billing service unavailable on device.");
                        h hVar2 = s0.b;
                        q(i10, zzjdVar, hVar2);
                        hVarL = hVar2;
                    }
                    hVarL = hVar;
                }
            } finally {
            }
        }
        if (hVarL != null) {
            gVar.e(hVarL);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t() {
        synchronized (this.f2049a) {
            if (this.f2051j != null) {
                try {
                    this.g.unbindService(this.f2051j);
                } catch (Throwable th) {
                    try {
                        zzc.zzp("BillingClient", "There was an exception while unbinding service!", th);
                        this.f2050i = null;
                        this.f2051j = null;
                    } finally {
                        this.f2050i = null;
                        this.f2051j = null;
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean u() {
        long jMax;
        zzbl zzblVarZzb = zzbl.zzb(this.f2061z);
        long jZza = 30000;
        for (int i10 = 1; i10 <= 3; i10++) {
            try {
                jMax = Math.max(0L, jZza);
            } catch (Exception e) {
                if (e instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                zzc.zzp("BillingClient", "Error during reconnection attempt: ", e);
            }
            if (jMax <= 0) {
                zzc.zzo("BillingClient", "No time remaining for reconnection attempt.");
                return v();
            }
            int i11 = ((h) n(i10).get(jMax, TimeUnit.MILLISECONDS)).f2067a;
            if (i11 == 0) {
                zzc.zzn("BillingClient", "Reconnection succeeded with result: " + i11);
                return v();
            }
            zzc.zzo("BillingClient", "Reconnection failed with result: " + i11);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            jZza = WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS - zzblVarZzb.zza(timeUnit);
            long jPow = ((long) Math.pow(2.0d, i10 - 1)) * 1000;
            if (jZza < jPow) {
                zzc.zzo("BillingClient", "Reconnection failed due to timeout limit reached.");
                return v();
            }
            if (i10 < 3 && jPow > 0) {
                try {
                    Thread.sleep(jPow);
                    jZza = WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS - zzblVarZzb.zza(timeUnit);
                } catch (InterruptedException e10) {
                    Thread.currentThread().interrupt();
                    zzc.zzp("BillingClient", "Error sleeping during reconnection attempt: ", e10);
                }
            }
        }
        zzc.zzo("BillingClient", "Max retries reached.");
        return v();
    }

    public final boolean v() {
        boolean z10;
        synchronized (this.f2049a) {
            try {
                z10 = false;
                if (this.b == 2 && this.f2050i != null && this.f2051j != null) {
                    z10 = true;
                }
            } finally {
            }
        }
        return z10;
    }

    public final void x(int i10, zzjd zzjdVar, h hVar) {
        try {
            int i11 = q0.f2083a;
            o(q0.b(zzjdVar, i10, hVar, null, zzjk.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            zzc.zzp("BillingClient", "Unable to log.", th);
        }
    }

    public final void y(zzjd zzjdVar, h hVar, long j10) {
        try {
            int i10 = q0.f2083a;
            try {
                this.h.s(q0.b(zzjdVar, 2, hVar, null, zzjk.BROADCAST_ACTION_UNSPECIFIED), this.l, j10);
            } catch (Throwable th) {
                zzc.zzp("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            zzc.zzp("BillingClient", "Unable to log.", th2);
        }
    }

    public final void z(zzjd zzjdVar, h hVar, long j10, boolean z10) {
        try {
            int i10 = q0.f2083a;
            try {
                this.h.u(q0.b(zzjdVar, 2, hVar, null, zzjk.BROADCAST_ACTION_UNSPECIFIED), this.l, j10, z10);
            } catch (Throwable th) {
                zzc.zzp("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            zzc.zzp("BillingClient", "Unable to log.", th2);
        }
    }

    public e(b4.c cVar, Context context, m mVar, c cVar2) {
        long jNextLong = new Random().nextLong();
        this.f2060y = Long.valueOf(jNextLong);
        this.f2061z = zzbd.zza();
        this.c = "8.3.0";
        String strH = h();
        this.d = strH;
        this.g = context.getApplicationContext();
        zzjp zzjpVarZza = zzjr.zza();
        zzjpVarZza.zzx("8.3.0");
        if (strH != null) {
            zzjpVarZza.zzy(strH);
        }
        zzjpVarZza.zzq(this.g.getPackageName());
        zzjpVarZza.zzd(jNextLong);
        zzjpVarZza.zzw(false);
        zzjpVarZza.zza(Build.VERSION.SDK_INT);
        zzjpVarZza.zzp(846465066L);
        w(zzjpVarZza, context);
        try {
            zzjpVarZza.zzb(this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode);
        } catch (Throwable th) {
            zzc.zzp("BillingClient", "Error getting app version code.", th);
        }
        this.h = new d0.c(this.g, (zzjr) zzjpVarZza.zzi());
        if (mVar == null) {
            zzc.zzo("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f = new s(this.g, mVar, this.h);
        this.f2057v = cVar;
        this.f2058w = false;
        this.g.getPackageName();
    }
}
