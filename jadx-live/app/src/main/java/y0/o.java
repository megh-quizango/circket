package y0;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import androidx.fragment.app.FragmentActivity;
import s0.b0;
import s0.m0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class o implements Handler.Callback {
    public static final m0 n = new m0(12);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile com.bumptech.glide.p f4012j;
    public final n k;
    public final g l;
    public final l m;

    public o(@Nullable n nVar) {
        new ArrayMap();
        nVar = nVar == null ? n : nVar;
        this.k = nVar;
        this.m = new l(nVar);
        this.l = (b0.f && b0.e) ? new f() : new m0(9);
    }

    public static Activity a(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return a(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public final com.bumptech.glide.p b(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("You cannot start a load on a null Context");
        }
        char[] cArr = f1.q.f1996a;
        if (Looper.myLooper() == Looper.getMainLooper() && !(context instanceof Application)) {
            if (context instanceof FragmentActivity) {
                return c((FragmentActivity) context);
            }
            if (context instanceof ContextWrapper) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                    return b(contextWrapper.getBaseContext());
                }
            }
        }
        if (this.f4012j == null) {
            synchronized (this) {
                try {
                    if (this.f4012j == null) {
                        com.bumptech.glide.c cVarA = com.bumptech.glide.c.a(context.getApplicationContext());
                        n nVar = this.k;
                        m0 m0Var = new m0(8);
                        m0 m0Var2 = new m0(10);
                        Context applicationContext = context.getApplicationContext();
                        ((m0) nVar).getClass();
                        this.f4012j = new com.bumptech.glide.p(cVarA, m0Var, m0Var2, applicationContext);
                    }
                } finally {
                }
            }
        }
        return this.f4012j;
    }

    public final com.bumptech.glide.p c(FragmentActivity fragmentActivity) {
        char[] cArr = f1.q.f1996a;
        if (!(Looper.myLooper() == Looper.getMainLooper())) {
            return b(fragmentActivity.getApplicationContext());
        }
        if (fragmentActivity.isDestroyed()) {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
        this.l.e(fragmentActivity);
        Activity activityA = a(fragmentActivity);
        return this.m.b(fragmentActivity, com.bumptech.glide.c.a(fragmentActivity.getApplicationContext()), fragmentActivity.getLifecycle(), fragmentActivity.getSupportFragmentManager(), activityA == null || !activityA.isFinishing());
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        return false;
    }
}
