package l3;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.tasks.TaskCompletionSource;
import g0.o0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class n {
    public static final HashMap n = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f2556a;
    public final g b;
    public boolean g;
    public final Intent h;
    public o0 l;
    public e m;
    public final ArrayList d = new ArrayList();
    public final HashSet e = new HashSet();
    public final Object f = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final i f2558j = new IBinder.DeathRecipient() { // from class: l3.i
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            n nVar = this.f2554a;
            int i10 = 0;
            nVar.b.a("reportBinderDeath", new Object[0]);
            if (nVar.f2557i.get() != null) {
                throw new ClassCastException();
            }
            nVar.b.a("%s : Binder has died.", nVar.c);
            ArrayList arrayList = nVar.d;
            int size = arrayList.size();
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                RemoteException remoteException = new RemoteException(String.valueOf(nVar.c).concat(" : Binder has died."));
                TaskCompletionSource taskCompletionSource = ((h) obj).f2553j;
                if (taskCompletionSource != null) {
                    taskCompletionSource.trySetException(remoteException);
                }
            }
            nVar.d.clear();
            synchronized (nVar.f) {
                nVar.c();
            }
        }
    };
    public final AtomicInteger k = new AtomicInteger(0);
    public final String c = "com.google.android.finsky.inappreviewservice.InAppReviewService";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final WeakReference f2557i = new WeakReference(null);

    /* JADX WARN: Type inference failed for: r3v4, types: [l3.i] */
    public n(Context context, g gVar, String str, Intent intent, k3.e eVar, @Nullable m mVar) {
        this.f2556a = context;
        this.b = gVar;
        this.h = intent;
    }

    public static void b(n nVar, k3.f fVar) {
        e eVar = nVar.m;
        g gVar = nVar.b;
        ArrayList arrayList = nVar.d;
        int i10 = 0;
        if (eVar != null || nVar.g) {
            if (!nVar.g) {
                fVar.run();
                return;
            } else {
                gVar.a("Waiting to bind to the service.", new Object[0]);
                arrayList.add(fVar);
                return;
            }
        }
        gVar.a("Initiate binding to the service.", new Object[0]);
        arrayList.add(fVar);
        o0 o0Var = new o0(nVar, 1);
        nVar.l = o0Var;
        nVar.g = true;
        if (nVar.f2556a.bindService(nVar.h, o0Var, 1)) {
            return;
        }
        gVar.a("Failed to bind to the service.", new Object[0]);
        nVar.g = false;
        int size = arrayList.size();
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            o oVar = new o();
            TaskCompletionSource taskCompletionSource = ((h) obj).f2553j;
            if (taskCompletionSource != null) {
                taskCompletionSource.trySetException(oVar);
            }
        }
        arrayList.clear();
    }

    public final Handler a() {
        Handler handler;
        HashMap map = n;
        synchronized (map) {
            try {
                if (!map.containsKey(this.c)) {
                    HandlerThread handlerThread = new HandlerThread(this.c, 10);
                    handlerThread.start();
                    map.put(this.c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public final void c() {
        HashSet hashSet = this.e;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((TaskCompletionSource) it.next()).trySetException(new RemoteException(String.valueOf(this.c).concat(" : Binder has died.")));
        }
        hashSet.clear();
    }
}
