package o3;

import android.content.Intent;
import android.util.Log;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.livecricket.matchupdate.fastcricketscore.Activity.FantasyActivity;
import com.livecricket.matchupdate.fastcricketscore.Activity.FirstPageActivity;
import com.livecricket.matchupdate.fastcricketscore.Activity.NoLiveStreamingActivity;
import com.livecricket.matchupdate.fastcricketscore.Activity.PredictionListActivity;
import com.livecricket.matchupdate.fastcricketscore.Activity.PredictionViewActivity;
import com.livecricket.matchupdate.fastcricketscore.Activity.TournamentListActivity;
import com.livecricket.matchupdate.fastcricketscore.Activity.WebLiveStreamingActivity;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Activity.HomeCricActivity;
import com.personal.sdk.AdConstValue;
import com.personal.sdk.Ad_SharedPref;
import com.personal.sdk.FlowManage;
import com.personal.sdk.MyCallback;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Iterator;
import p3.x1;
import s8.la;
import s8.qa;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class x implements y, OnCompleteListener, x1, s0.n, s2.j, k8.c, k8.f, k8.n, MyCallback, p4.i {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2748j;
    public final Object k;

    public /* synthetic */ x(Object obj, int i10) {
        this.f2748j = i10;
        this.k = obj;
    }

    @Override // p3.x1
    public Object a(Object obj, Object obj2) {
        return ((l) this.k).apply(obj2);
    }

    @Override // k8.f
    public void accept(Object obj) {
        qa qaVar = (qa) this.k;
        qaVar.getClass();
        l8.c.d(qaVar, (i8.b) obj);
    }

    @Override // k8.c
    public Object apply(Object obj, Object obj2) {
        ((k8.b) this.k).accept(obj, (g8.e) obj2);
        return obj;
    }

    @Override // s0.n
    public int b() {
        return (f() << 8) | f();
    }

    @Override // o3.y
    public Iterator c(z zVar, CharSequence charSequence) {
        return new w(this, zVar, charSequence, 0);
    }

    @Override // com.personal.sdk.MyCallback
    public void callbackCall() {
        switch (this.f2748j) {
            case 11:
                ((FantasyActivity) this.k).finish();
                break;
            case 12:
                x xVar = (x) this.k;
                ((z3.b) xVar.k).k.startActivity(new Intent(((z3.b) xVar.k).k, (Class<?>) TournamentListActivity.class));
                break;
            case 13:
            case 15:
            case 17:
            default:
                ((WebLiveStreamingActivity) this.k).finish();
                break;
            case 14:
                x xVar2 = (x) this.k;
                ((z3.b) xVar2.k).k.startActivity(new Intent(((z3.b) xVar2.k).k, (Class<?>) HomeCricActivity.class));
                break;
            case 16:
                x xVar3 = (x) this.k;
                ((z3.b) xVar3.k).k.startActivity(new Intent(((z3.b) xVar3.k).k, (Class<?>) FantasyActivity.class));
                break;
            case 18:
                ((FirstPageActivity) this.k).finish();
                break;
            case 19:
                ((NoLiveStreamingActivity) this.k).finish();
                break;
            case 20:
                ((PredictionListActivity) this.k).finish();
                break;
            case 21:
                ((PredictionViewActivity) this.k).finish();
                break;
            case 22:
                ((TournamentListActivity) this.k).finish();
                break;
            case 23:
                Log.e("Tiger", "Restarting...");
                WebLiveStreamingActivity webLiveStreamingActivity = ((z3.n) this.k).f4098a;
                webLiveStreamingActivity.f1612z = false;
                z3.n nVar = new z3.n(webLiveStreamingActivity, ((long) Ad_SharedPref.getInteger(AdConstValue.Ads_CountDown, 0).intValue()) * 60000);
                webLiveStreamingActivity.A = nVar;
                nVar.start();
                break;
        }
    }

    @Override // p4.i
    public void d() {
        switch (this.f2748j) {
            case 13:
                FlowManage.showInterstitialView(((z3.b) this.k).k, new x(this, 12));
                break;
            case 14:
            default:
                FlowManage.showInterstitialView(((z3.b) this.k).k, new x(this, 16));
                break;
            case 15:
                FlowManage.showInterstitialView(((z3.b) this.k).k, new x(this, 14));
                break;
        }
    }

    @Override // s0.n
    public int e(byte[] bArr, int i10) throws s0.m {
        int i11 = 0;
        int i12 = 0;
        while (i11 < i10 && (i12 = ((InputStream) this.k).read(bArr, i11, i10 - i11)) != -1) {
            i11 += i12;
        }
        if (i11 == 0 && i12 == -1) {
            throw new s0.m();
        }
        return i11;
    }

    @Override // s0.n
    public short f() throws IOException {
        int i10 = ((InputStream) this.k).read();
        if (i10 != -1) {
            return (short) i10;
        }
        throw new s0.m();
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        ea.k kVar = (ea.k) this.k;
        Exception exception = task.getException();
        if (exception != null) {
            int i10 = d9.u.f1836j;
            kVar.resumeWith(com.bumptech.glide.d.D(exception));
        } else if (task.isCanceled()) {
            kVar.g(null);
        } else {
            int i11 = d9.u.f1836j;
            kVar.resumeWith(task.getResult());
        }
    }

    @Override // s0.n
    public long skip(long j10) throws IOException {
        InputStream inputStream = (InputStream) this.k;
        if (j10 < 0) {
            return 0L;
        }
        long j11 = j10;
        while (j11 > 0) {
            long jSkip = inputStream.skip(j11);
            if (jSkip <= 0) {
                if (inputStream.read() == -1) {
                    break;
                }
                jSkip = 1;
            }
            j11 -= jSkip;
        }
        return j10 - j11;
    }

    public x() {
        this.f2748j = 3;
        this.k = new HashSet();
    }

    @Override // k8.n
    public Object apply(Object obj) {
        Object objApply = ((la) this.k).m.apply(new Object[]{obj});
        m8.i.b(objApply, "The combiner returned a null value");
        return objApply;
    }
}
