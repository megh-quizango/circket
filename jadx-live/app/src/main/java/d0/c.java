package d0;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.gms.internal.play_billing.zzc;
import com.google.android.gms.internal.play_billing.zziu;
import com.google.android.gms.internal.play_billing.zziw;
import com.google.android.gms.internal.play_billing.zzja;
import com.google.android.gms.internal.play_billing.zzjp;
import com.google.android.gms.internal.play_billing.zzjr;
import com.google.android.gms.internal.play_billing.zzjz;
import com.google.android.gms.internal.play_billing.zzkf;
import com.google.android.gms.internal.play_billing.zzkh;
import com.google.android.gms.internal.play_billing.zzkn;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.play.core.common.PlayCoreDialogWrapperActivity;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Activity.MatchSummaryActivity;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.home.CompletedFixture;
import com.livecricket.matchupdate.fastcricketscore.R;
import com.personal.sdk.MyCallback;
import f1.f;
import f1.h;
import g0.r0;
import g0.u0;
import g8.l;
import g8.p;
import g8.v;
import g8.x;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import k8.n;
import l0.l0;
import l0.m;
import l3.k;
import n0.g;
import n1.a0;
import p0.c0;
import r2.i;
import s0.f0;
import s0.r;
import s2.m0;
import s2.n0;
import s8.t4;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class c implements MyCallback, r0, com.bumptech.glide.load.data.d, n, k8.b, g, ViewBinding, i, r, OnApplyWindowInsetsListener, x {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1773j;
    public Object k;
    public Object l;

    public /* synthetic */ c(int i10, Object obj, Object obj2) {
        this.f1773j = i10;
        this.k = obj;
        this.l = obj2;
    }

    public static c j(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.ipl_fragment_home, viewGroup, false);
        int i10 = R.id.recyclerView_home;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(viewInflate, i10);
        if (recyclerView != null) {
            i10 = R.id.txt_nodata;
            if (((TextView) ViewBindings.findChildViewById(viewInflate, i10)) != null) {
                return new c(19, (RelativeLayout) viewInflate, recyclerView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i10)));
    }

    public static c k(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.ipl_fragment_squad, viewGroup, false);
        int i10 = R.id.recyclerview_squad;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(viewInflate, i10);
        if (recyclerView == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i10)));
        }
        return new c(20, (ConstraintLayout) viewInflate, recyclerView);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003a A[Catch: IOException -> 0x006a, TryCatch #0 {IOException -> 0x006a, blocks: (B:2:0x0000, B:3:0x000a, B:5:0x000d, B:7:0x001e, B:9:0x0026, B:21:0x0042, B:19:0x003a, B:20:0x003d, B:23:0x0047, B:24:0x004a, B:25:0x0059), top: B:30:0x0000 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static d0.c m(java.lang.String... r12) {
        /*
            int r0 = r12.length     // Catch: java.io.IOException -> L6a
            okio.ByteString[] r0 = new okio.ByteString[r0]     // Catch: java.io.IOException -> L6a
            okio.Buffer r1 = new okio.Buffer     // Catch: java.io.IOException -> L6a
            r1.<init>()     // Catch: java.io.IOException -> L6a
            r2 = 0
            r3 = r2
        La:
            int r4 = r12.length     // Catch: java.io.IOException -> L6a
            if (r3 >= r4) goto L59
            r4 = r12[r3]     // Catch: java.io.IOException -> L6a
            java.lang.String[] r5 = d0.d.n     // Catch: java.io.IOException -> L6a
            r6 = 34
            r1.writeByte(r6)     // Catch: java.io.IOException -> L6a
            int r7 = r4.length()     // Catch: java.io.IOException -> L6a
            r8 = r2
            r9 = r8
        L1c:
            if (r8 >= r7) goto L45
            char r10 = r4.charAt(r8)     // Catch: java.io.IOException -> L6a
            r11 = 128(0x80, float:1.794E-43)
            if (r10 >= r11) goto L2b
            r10 = r5[r10]     // Catch: java.io.IOException -> L6a
            if (r10 != 0) goto L38
            goto L42
        L2b:
            r11 = 8232(0x2028, float:1.1535E-41)
            if (r10 != r11) goto L32
            java.lang.String r10 = "\\u2028"
            goto L38
        L32:
            r11 = 8233(0x2029, float:1.1537E-41)
            if (r10 != r11) goto L42
            java.lang.String r10 = "\\u2029"
        L38:
            if (r9 >= r8) goto L3d
            r1.writeUtf8(r4, r9, r8)     // Catch: java.io.IOException -> L6a
        L3d:
            r1.writeUtf8(r10)     // Catch: java.io.IOException -> L6a
            int r9 = r8 + 1
        L42:
            int r8 = r8 + 1
            goto L1c
        L45:
            if (r9 >= r7) goto L4a
            r1.writeUtf8(r4, r9, r7)     // Catch: java.io.IOException -> L6a
        L4a:
            r1.writeByte(r6)     // Catch: java.io.IOException -> L6a
            r1.readByte()     // Catch: java.io.IOException -> L6a
            okio.ByteString r4 = r1.readByteString()     // Catch: java.io.IOException -> L6a
            r0[r3] = r4     // Catch: java.io.IOException -> L6a
            int r3 = r3 + 1
            goto La
        L59:
            d0.c r1 = new d0.c     // Catch: java.io.IOException -> L6a
            java.lang.Object r12 = r12.clone()     // Catch: java.io.IOException -> L6a
            java.lang.String[] r12 = (java.lang.String[]) r12     // Catch: java.io.IOException -> L6a
            okio.Options r0 = okio.Options.of(r0)     // Catch: java.io.IOException -> L6a
            r2 = 0
            r1.<init>(r2, r12, r0)     // Catch: java.io.IOException -> L6a
            return r1
        L6a:
            r12 = move-exception
            java.lang.AssertionError r0 = new java.lang.AssertionError
            r0.<init>(r12)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: d0.c.m(java.lang.String[]):d0.c");
    }

    @Override // r2.i
    public int a() {
        return ((ExtendedFloatingActionButton) this.l).f1264b0;
    }

    @Override // k8.b
    public void accept(Object obj, Object obj2) {
        ((Map) obj).put(((n) this.l).apply(obj2), ((n) this.k).apply(obj2));
    }

    @Override // k8.n
    public Object apply(Object obj) {
        switch (this.f1773j) {
            case 11:
                v vVar = (v) this.l;
                TimeUnit timeUnit = (TimeUnit) this.k;
                vVar.getClass();
                return new b9.g(obj, v.a(timeUnit), timeUnit);
            case 25:
                return ((k8.c) this.k).apply(this.l, obj);
            case 26:
                Object objApply = ((n) this.l).apply(obj);
                m8.i.b(objApply, "The mapper returned a null ObservableSource");
                return new t4((p) objApply, new c(25, (k8.c) this.k, obj));
            default:
                Object objApply2 = ((n) this.k).apply((l) obj);
                m8.i.b(objApply2, "The selector returned a null ObservableSource");
                return l.wrap((p) objApply2).observeOn((v) this.l);
        }
    }

    @Override // r2.i
    public int b() {
        return ((ExtendedFloatingActionButton) this.l).f1263a0;
    }

    @Override // com.bumptech.glide.load.data.d
    public void c(Exception exc) {
        l0 l0Var = (l0) this.l;
        c0 c0Var = (c0) this.k;
        c0 c0Var2 = l0Var.o;
        if (c0Var2 == null || c0Var2 != c0Var) {
            return;
        }
        l0 l0Var2 = (l0) this.l;
        c0 c0Var3 = (c0) this.k;
        m mVar = l0Var2.k;
        l0.g gVar = l0Var2.p;
        com.bumptech.glide.load.data.e eVar = c0Var3.c;
        mVar.a(gVar, exc, eVar, eVar.d());
    }

    @Override // com.personal.sdk.MyCallback
    public void callbackCall() {
        String name;
        String name2;
        switch (this.f1773j) {
            case 1:
                e4.c cVar = (e4.c) this.l;
                CompletedFixture completedFixture = (CompletedFixture) this.k;
                if (completedFixture.getHomeTeam() == null || completedFixture.getAwayTeam() == null) {
                    name = completedFixture.getName();
                } else {
                    name = completedFixture.getHomeTeam().getShortName() + " vs " + completedFixture.getAwayTeam().getShortName();
                }
                Intent intent = new Intent(cVar.f1894a, (Class<?>) MatchSummaryActivity.class);
                intent.putExtra("MatchId", String.valueOf(completedFixture.getId()));
                intent.putExtra("CompetitionId", String.valueOf(completedFixture.getCompetitionId()));
                intent.putExtra("title", name);
                intent.putExtra("isLiveMatch", completedFixture.getIsLive());
                intent.putExtra("series_name", completedFixture.getCompetition() != null ? completedFixture.getCompetition().getName() : completedFixture.getGameType());
                cVar.f1894a.startActivity(intent);
                break;
            default:
                e4.e eVar = (e4.e) this.l;
                CompletedFixture completedFixture2 = (CompletedFixture) this.k;
                if (completedFixture2.getHomeTeam() == null || completedFixture2.getAwayTeam() == null) {
                    name2 = completedFixture2.getName();
                } else {
                    name2 = completedFixture2.getHomeTeam().getShortName() + " vs " + completedFixture2.getAwayTeam().getShortName();
                }
                Intent intent2 = new Intent(eVar.f1896a, (Class<?>) MatchSummaryActivity.class);
                intent2.putExtra("MatchId", String.valueOf(completedFixture2.getId()));
                intent2.putExtra("CompetitionId", String.valueOf(completedFixture2.getCompetitionId()));
                intent2.putExtra("title", name2);
                intent2.putExtra("isLiveMatch", completedFixture2.getIsLive());
                intent2.putExtra("series_name", completedFixture2.getCompetition() != null ? completedFixture2.getCompetition().getName() : completedFixture2.getGameType());
                eVar.f1896a.startActivity(intent2);
                break;
        }
    }

    @Override // n0.g
    public File d() {
        String str = (String) this.l;
        File cacheDir = ((Context) this.k).getCacheDir();
        if (cacheDir == null) {
            return null;
        }
        return str != null ? new File(cacheDir, str) : cacheDir;
    }

    @Override // s0.r
    public void e() {
        f0 f0Var = (f0) this.k;
        synchronized (f0Var) {
            f0Var.l = f0Var.f3149j.length;
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public void f(Object obj) {
        l0 l0Var = (l0) this.l;
        c0 c0Var = (c0) this.k;
        c0 c0Var2 = l0Var.o;
        if (c0Var2 == null || c0Var2 != c0Var) {
            return;
        }
        l0 l0Var2 = (l0) this.l;
        c0 c0Var3 = (c0) this.k;
        l0.p pVar = l0Var2.f2512j.p;
        if (obj != null && pVar.c(c0Var3.c.d())) {
            l0Var2.n = obj;
            l0Var2.k.l(2);
        } else {
            m mVar = l0Var2.k;
            j0.g gVar = c0Var3.f2785a;
            com.bumptech.glide.load.data.e eVar = c0Var3.c;
            mVar.c(gVar, obj, eVar, eVar.d(), l0Var2.p);
        }
    }

    @Override // s0.r
    public void g(Bitmap bitmap, m0.d dVar) throws IOException {
        IOException iOException = ((f) this.l).k;
        if (iOException != null) {
            if (bitmap == null) {
                throw iOException;
            }
            dVar.b(bitmap);
            throw iOException;
        }
    }

    @Override // r2.i
    public int getHeight() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ExtendedFloatingActionButton extendedFloatingActionButton = ((r2.f) this.k).k;
        ExtendedFloatingActionButton extendedFloatingActionButton2 = (ExtendedFloatingActionButton) this.l;
        int i10 = extendedFloatingActionButton2.f1271i0;
        if (i10 != -1) {
            return (i10 == 0 || i10 == -2) ? extendedFloatingActionButton.getMeasuredHeight() : i10;
        }
        if (!(extendedFloatingActionButton2.getParent() instanceof View)) {
            return extendedFloatingActionButton.getMeasuredHeight();
        }
        View view = (View) extendedFloatingActionButton2.getParent();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null || layoutParams.height != -2) {
            return (view.getHeight() - ((!(extendedFloatingActionButton2.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) extendedFloatingActionButton2.getLayoutParams()) == null) ? 0 : marginLayoutParams.topMargin + marginLayoutParams.bottomMargin)) - (view.getPaddingBottom() + view.getPaddingTop());
        }
        return extendedFloatingActionButton.getMeasuredHeight();
    }

    @Override // r2.i
    public ViewGroup.LayoutParams getLayoutParams() {
        int i10 = ((ExtendedFloatingActionButton) this.l).f1271i0;
        if (i10 == 0) {
            i10 = -2;
        }
        return new ViewGroup.LayoutParams(-1, i10);
    }

    @Override // androidx.viewbinding.ViewBinding
    public View getRoot() {
        switch (this.f1773j) {
            case 17:
                return (RelativeLayout) this.k;
            case 18:
                return (CoordinatorLayout) this.k;
            case 19:
                return (RelativeLayout) this.k;
            case 20:
                return (ConstraintLayout) this.k;
            default:
                return (LinearLayout) this.k;
        }
    }

    @Override // r2.i
    public int getWidth() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        r2.f fVar = (r2.f) this.k;
        ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) this.l;
        if (!(extendedFloatingActionButton.getParent() instanceof View)) {
            return fVar.getWidth();
        }
        View view = (View) extendedFloatingActionButton.getParent();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null || layoutParams.width != -2) {
            return (view.getWidth() - ((!(extendedFloatingActionButton.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) extendedFloatingActionButton.getLayoutParams()) == null) ? 0 : marginLayoutParams.leftMargin + marginLayoutParams.rightMargin)) - (view.getPaddingRight() + view.getPaddingLeft());
        }
        return fVar.getWidth();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.google.android.datatransport.cct.CctBackendFactory h(java.lang.String r14) {
        /*
            Method dump skipped, instruction units count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d0.c.h(java.lang.String):com.google.android.datatransport.cct.CctBackendFactory");
    }

    public Object i(m0.m mVar) {
        HashMap map = (HashMap) this.l;
        m0.g gVar = (m0.g) map.get(mVar);
        if (gVar == null) {
            gVar = new m0.g(mVar);
            map.put(mVar, gVar);
        } else {
            mVar.a();
        }
        m0.g gVar2 = gVar.d;
        gVar2.c = gVar.c;
        gVar.c.d = gVar2;
        m0.g gVar3 = (m0.g) this.k;
        gVar.d = gVar3;
        m0.g gVar4 = gVar3.c;
        gVar.c = gVar4;
        gVar4.d = gVar;
        gVar.d.c = gVar;
        ArrayList arrayList = gVar.b;
        int size = arrayList != null ? arrayList.size() : 0;
        if (size > 0) {
            return gVar.b.remove(size - 1);
        }
        return null;
    }

    public Task l(Activity activity, k3.b bVar) {
        if (bVar.b()) {
            return Tasks.forResult(null);
        }
        Intent intent = new Intent(activity, (Class<?>) PlayCoreDialogWrapperActivity.class);
        intent.putExtra("confirmation_intent", bVar.a());
        intent.putExtra("window_flags", activity.getWindow().getDecorView().getWindowSystemUiVisibility());
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        intent.putExtra("result_receiver", new k3.d((Handler) this.l, taskCompletionSource));
        activity.startActivity(intent);
        return taskCompletionSource.getTask();
    }

    public void n(m0.m mVar, Object obj) {
        HashMap map = (HashMap) this.l;
        m0.g gVar = (m0.g) map.get(mVar);
        if (gVar == null) {
            gVar = new m0.g(mVar);
            gVar.d = gVar;
            m0.g gVar2 = (m0.g) this.k;
            gVar.d = gVar2.d;
            gVar.c = gVar2;
            gVar2.d = gVar;
            gVar.d.c = gVar;
            map.put(mVar, gVar);
        } else {
            mVar.a();
        }
        if (gVar.b == null) {
            gVar.b = new ArrayList();
        }
        gVar.b.add(obj);
    }

    public void o(String str) {
        n0.d dVar;
        synchronized (this) {
            try {
                dVar = (n0.d) ((HashMap) this.k).get(str);
                h.c(dVar, "Argument must not be null");
                int i10 = dVar.b;
                if (i10 < 1) {
                    throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + dVar.b);
                }
                int i11 = i10 - 1;
                dVar.b = i11;
                if (i11 == 0) {
                    n0.d dVar2 = (n0.d) ((HashMap) this.k).remove(str);
                    if (!dVar2.equals(dVar)) {
                        throw new IllegalStateException("Removed the wrong lock, expected to remove: " + dVar + ", but actually removed: " + dVar2 + ", safeKey: " + str);
                    }
                    n0.e eVar = (n0.e) this.l;
                    synchronized (eVar.f2657a) {
                        try {
                            if (eVar.f2657a.size() < 10) {
                                eVar.f2657a.offer(dVar2);
                            }
                        } finally {
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        dVar.f2656a.unlock();
    }

    @Override // androidx.core.view.OnApplyWindowInsetsListener
    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        return ((m0) this.k).b(view, windowInsetsCompat, new n0((n0) this.l));
    }

    @Override // g8.x
    public void onError(Throwable th) {
        ((x) this.k).onError(th);
    }

    @Override // g8.x
    public void onSubscribe(i8.b bVar) {
        ((x) this.k).onSubscribe(bVar);
    }

    @Override // g8.x
    public void onSuccess(Object obj) {
        try {
            Object objApply = ((n) this.l).apply(obj);
            m8.i.b(objApply, "The mapper function returned a null value.");
            ((x) this.k).onSuccess(objApply);
        } catch (Throwable th) {
            ea.f0.b0(th);
            onError(th);
        }
    }

    public Object p() {
        m0.g gVar = (m0.g) this.k;
        m0.g gVar2 = gVar.d;
        while (true) {
            boolean zEquals = gVar2.equals(gVar);
            Object obj = gVar2.f2581a;
            if (zEquals) {
                return null;
            }
            ArrayList arrayList = gVar2.b;
            int size = arrayList != null ? arrayList.size() : 0;
            Object objRemove = size > 0 ? gVar2.b.remove(size - 1) : null;
            if (objRemove != null) {
                return objRemove;
            }
            m0.g gVar3 = gVar2.d;
            gVar3.c = gVar2.c;
            gVar2.c.d = gVar3;
            ((HashMap) this.l).remove(obj);
            ((m0.m) obj).a();
            gVar2 = gVar2.d;
        }
    }

    public Task q() {
        k3.h hVar = (k3.h) this.k;
        String str = hVar.b;
        l3.g gVar = k3.h.c;
        gVar.a("requestInAppReview (%s)", str);
        l3.n nVar = hVar.f2459a;
        if (nVar == null) {
            Object[] objArr = new Object[0];
            if (Log.isLoggable("PlayCore", 6)) {
                Log.e("PlayCore", l3.g.c(gVar.f2552a, "Play Store app is either not installed or not the official version", objArr));
            }
            return Tasks.forException(new k3.a(-1));
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        k3.f fVar = new k3.f(hVar, taskCompletionSource, taskCompletionSource);
        nVar.a().post(new k(nVar, fVar.f2553j, taskCompletionSource, fVar));
        return taskCompletionSource.getTask();
    }

    public void r(zziw zziwVar) {
        try {
            w(zziwVar, (zzjr) this.k);
        } catch (Throwable th) {
            zzc.zzp("BillingLogger", "Unable to log.", th);
        }
    }

    public void s(zziw zziwVar, int i10, long j10) {
        try {
            zzjp zzjpVar = (zzjp) ((zzjr) this.k).zzq();
            zzjpVar.zzc(i10);
            zzjr zzjrVar = (zzjr) zzjpVar.zzi();
            this.k = zzjrVar;
            if (j10 != 0) {
                zzjp zzjpVar2 = (zzjp) zzjrVar.zzq();
                zzjpVar2.zze(j10);
                zzjrVar = (zzjr) zzjpVar2.zzi();
            }
            w(zziwVar, zzjrVar);
        } catch (Throwable th) {
            zzc.zzp("BillingLogger", "Unable to log.", th);
        }
    }

    public void t(zziw zziwVar, long j10, boolean z10) {
        zzjr zzjrVar;
        try {
            zziu zziuVar = (zziu) zziwVar.zzq();
            zzjz zzjzVar = (zzjz) zziwVar.zze().zzq();
            zzjzVar.zza(z10);
            zziuVar.zzd(zzjzVar);
            zziw zziwVar2 = (zziw) zziuVar.zzi();
            if (j10 == 0) {
                zzjrVar = (zzjr) this.k;
            } else {
                zzjp zzjpVar = (zzjp) ((zzjr) this.k).zzq();
                zzjpVar.zze(j10);
                zzjrVar = (zzjr) zzjpVar.zzi();
            }
            w(zziwVar2, zzjrVar);
        } catch (Throwable th) {
            zzc.zzp("BillingLogger", "Unable to log.", th);
        }
    }

    public String toString() {
        switch (this.f1773j) {
            case 10:
                StringBuilder sb = new StringBuilder("GroupedLinkedMap( ");
                m0.g gVar = (m0.g) this.k;
                m0.g gVar2 = gVar.c;
                boolean z10 = false;
                while (!gVar2.equals(gVar)) {
                    sb.append('{');
                    sb.append(gVar2.f2581a);
                    sb.append(':');
                    ArrayList arrayList = gVar2.b;
                    sb.append(arrayList != null ? arrayList.size() : 0);
                    sb.append("}, ");
                    gVar2 = gVar2.c;
                    z10 = true;
                }
                if (z10) {
                    sb.delete(sb.length() - 2, sb.length());
                }
                sb.append(" )");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public void u(zziw zziwVar, int i10, long j10, boolean z10) {
        zzjr zzjrVar;
        try {
            zzjp zzjpVar = (zzjp) ((zzjr) this.k).zzq();
            zzjpVar.zzc(i10);
            this.k = (zzjr) zzjpVar.zzi();
            zziu zziuVar = (zziu) zziwVar.zzq();
            zzjz zzjzVar = (zzjz) zziwVar.zze().zzq();
            zzjzVar.zza(z10);
            zziuVar.zzd(zzjzVar);
            zziw zziwVar2 = (zziw) zziuVar.zzi();
            if (j10 == 0) {
                zzjrVar = (zzjr) this.k;
            } else {
                zzjp zzjpVar2 = (zzjp) ((zzjr) this.k).zzq();
                zzjpVar2.zze(j10);
                zzjrVar = (zzjr) zzjpVar2.zzi();
            }
            w(zziwVar2, zzjrVar);
        } catch (Throwable th) {
            zzc.zzp("BillingLogger", "Unable to log.", th);
        }
    }

    public void v(zzkn zzknVar) {
        try {
            u0 u0Var = (u0) this.l;
            zzkf zzkfVarZza = zzkh.zza();
            zzkfVarZza.zzd((zzjr) this.k);
            zzkfVarZza.zze(zzknVar);
            u0Var.b((zzkh) zzkfVarZza.zzi());
        } catch (Throwable th) {
            zzc.zzp("BillingLogger", "Unable to log.", th);
        }
    }

    public void w(zziw zziwVar, zzjr zzjrVar) {
        if (zziwVar == null) {
            return;
        }
        try {
            zzkf zzkfVarZza = zzkh.zza();
            zzkfVarZza.zzd(zzjrVar);
            zzkfVarZza.zza(zziwVar);
            ((u0) this.l).b((zzkh) zzkfVarZza.zzi());
        } catch (Throwable th) {
            zzc.zzp("BillingLogger", "Unable to log.", th);
        }
    }

    public void x(zzja zzjaVar, zzjr zzjrVar) {
        if (zzjaVar == null) {
            return;
        }
        try {
            zzkf zzkfVarZza = zzkh.zza();
            zzkfVarZza.zzd(zzjrVar);
            zzkfVarZza.zzb(zzjaVar);
            ((u0) this.l).b((zzkh) zzkfVarZza.zzi());
        } catch (Throwable th) {
            zzc.zzp("BillingLogger", "Unable to log.", th);
        }
    }

    public /* synthetic */ c(int i10, Object obj, boolean z10, Object obj2) {
        this.f1773j = i10;
        this.l = obj;
        this.k = obj2;
    }

    public /* synthetic */ c(int i10, boolean z10) {
        this.f1773j = i10;
    }

    public c(Context context, zzjr zzjrVar) {
        this.f1773j = 5;
        u0 u0Var = new u0();
        try {
            a0.b(context);
            u0Var.k = a0.a().c(l1.a.e).a("PLAY_BILLING_LIBRARY", new k1.c("proto"), new k1.h() { // from class: g0.t0
                @Override // k1.h
                public final Object apply(Object obj) {
                    return ((zzkh) obj).zzQ();
                }
            });
        } catch (Throwable unused) {
            u0Var.f2092j = true;
        }
        this.l = u0Var;
        this.k = zzjrVar;
    }

    public c(k3.h hVar) {
        this.f1773j = 7;
        this.l = new Handler(Looper.getMainLooper());
        this.k = hVar;
    }

    public c(int i10) {
        this.f1773j = i10;
        switch (i10) {
            case 13:
                this.k = new HashMap();
                this.l = new n0.e(0);
                break;
            default:
                this.k = new m0.g(null);
                this.l = new HashMap();
                break;
        }
    }

    public c(Context context) {
        this.f1773j = 15;
        this.l = null;
        this.k = context;
    }
}
