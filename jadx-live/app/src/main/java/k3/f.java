package k3;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import g0.o0;
import java.util.ArrayList;
import java.util.HashMap;
import l3.n;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class f extends l3.h {
    public final /* synthetic */ int k = 1;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    public f(o0 o0Var, IBinder iBinder) {
        this.l = iBinder;
        this.m = o0Var;
    }

    @Override // l3.h
    public final void a() {
        HashMap map;
        l3.e cVar = null;
        int i10 = 0;
        switch (this.k) {
            case 0:
                try {
                    h hVar = (h) this.m;
                    l3.e eVar = hVar.f2459a.m;
                    String str = hVar.b;
                    Bundle bundle = new Bundle();
                    HashMap map2 = i.f2460a;
                    synchronized (i.class) {
                        map = i.f2460a;
                        map.put("java", 20002);
                    }
                    bundle.putInt("playcore_version_code", ((Integer) map.get("java")).intValue());
                    if (map.containsKey("native")) {
                        bundle.putInt("playcore_native_version", ((Integer) map.get("native")).intValue());
                    }
                    if (map.containsKey("unity")) {
                        bundle.putInt("playcore_unity_version", ((Integer) map.get("unity")).intValue());
                    }
                    h hVar2 = (h) this.m;
                    TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.l;
                    String str2 = hVar2.b;
                    g gVar = new g(hVar2, taskCompletionSource);
                    l3.c cVar2 = (l3.c) eVar;
                    cVar2.getClass();
                    Parcel parcelObtain = Parcel.obtain();
                    parcelObtain.writeInterfaceToken("com.google.android.play.core.inappreview.protocol.IInAppReviewService");
                    parcelObtain.writeString(str);
                    int i11 = l3.b.f2549a;
                    parcelObtain.writeInt(1);
                    bundle.writeToParcel(parcelObtain, 0);
                    parcelObtain.writeStrongBinder(gVar);
                    try {
                        cVar2.f2550j.transact(2, parcelObtain, null, 1);
                        parcelObtain.recycle();
                        return;
                    } catch (Throwable th) {
                        parcelObtain.recycle();
                        throw th;
                    }
                } catch (RemoteException e) {
                    h hVar3 = (h) this.m;
                    l3.g gVar2 = h.c;
                    Object[] objArr = {hVar3.b};
                    gVar2.getClass();
                    if (Log.isLoggable("PlayCore", 6)) {
                        Log.e("PlayCore", l3.g.c(gVar2.f2552a, "error requesting in-app review for %s", objArr), e);
                    }
                    ((TaskCompletionSource) this.l).trySetException(new RuntimeException(e));
                    return;
                }
            default:
                n nVar = (n) ((o0) this.m).k;
                IBinder iBinder = (IBinder) this.l;
                int i12 = l3.d.f2551j;
                if (iBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.inappreview.protocol.IInAppReviewService");
                    cVar = iInterfaceQueryLocalInterface instanceof l3.e ? (l3.e) iInterfaceQueryLocalInterface : new l3.c(iBinder);
                }
                nVar.m = cVar;
                l3.g gVar3 = nVar.b;
                gVar3.a("linkToDeath", new Object[0]);
                try {
                    ((l3.c) nVar.m).f2550j.linkToDeath(nVar.f2558j, 0);
                    break;
                } catch (RemoteException e10) {
                    Object[] objArr2 = new Object[0];
                    gVar3.getClass();
                    if (Log.isLoggable("PlayCore", 6)) {
                        Log.e("PlayCore", l3.g.c(gVar3.f2552a, "linkToDeath failed", objArr2), e10);
                    }
                }
                nVar.g = false;
                ArrayList arrayList = nVar.d;
                int size = arrayList.size();
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    ((Runnable) obj).run();
                }
                nVar.d.clear();
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(h hVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.l = taskCompletionSource2;
        this.m = hVar;
    }
}
