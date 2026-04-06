package b4;

import android.graphics.Bitmap;
import android.util.Log;
import android.view.View;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.personal.sdk.MyCallback;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import k8.o;
import l0.h0;
import org.json.JSONObject;
import s0.r;
import s2.m0;
import s2.n0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements MyCallback, com.bumptech.glide.b, m0, g1.f, j0.h, g1.c, o, k8.a, k8.f, k8.n, k8.d, n3.e, OnCompleteListener, r {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f887j;

    public /* synthetic */ c(int i10) {
        this.f887j = i10;
    }

    private final void f(Object obj) {
    }

    private final void h() {
    }

    private final void i() {
    }

    private final void j() {
    }

    @Override // j0.h
    public void a(byte[] bArr, Object obj, MessageDigest messageDigest) {
    }

    @Override // k8.f
    public void accept(Object obj) {
        switch (this.f887j) {
            case 20:
                break;
            default:
                com.bumptech.glide.d.d0(new j8.d((Throwable) obj));
                break;
        }
    }

    @Override // k8.n
    public Object apply(Object obj) {
        return obj;
    }

    @Override // s2.m0
    public WindowInsetsCompat b(View view, WindowInsetsCompat windowInsetsCompat, n0 n0Var) {
        n0Var.d = windowInsetsCompat.getSystemWindowInsetBottom() + n0Var.d;
        boolean z10 = view.getLayoutDirection() == 1;
        int systemWindowInsetLeft = windowInsetsCompat.getSystemWindowInsetLeft();
        int systemWindowInsetRight = windowInsetsCompat.getSystemWindowInsetRight();
        int i10 = n0Var.f3222a + (z10 ? systemWindowInsetRight : systemWindowInsetLeft);
        n0Var.f3222a = i10;
        int i11 = n0Var.c;
        if (!z10) {
            systemWindowInsetLeft = systemWindowInsetRight;
        }
        int i12 = i11 + systemWindowInsetLeft;
        n0Var.c = i12;
        view.setPaddingRelative(i10, n0Var.b, i12, n0Var.d);
        return windowInsetsCompat;
    }

    @Override // g1.c
    public Object c() {
        switch (this.f887j) {
            case 16:
                return new h0();
            default:
                try {
                    return new n0.o(MessageDigest.getInstance("SHA-256"));
                } catch (NoSuchAlgorithmException e) {
                    throw new RuntimeException(e);
                }
        }
    }

    @Override // com.personal.sdk.MyCallback
    public void callbackCall() {
        int i10 = this.f887j;
    }

    @Override // g1.f
    public void d(Object obj) {
    }

    @Override // s0.r
    public void e() {
    }

    @Override // s0.r
    public void g(Bitmap bitmap, m0.d dVar) {
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
    }

    @Override // n3.e
    public void onConsentInfoUpdateFailure(n3.j jVar) {
        Log.e("TAG", "onConsentInfoUpdateFailure: " + jVar.f2699a);
    }

    @Override // k8.a
    public void run() {
    }

    @Override // k8.o
    public boolean test(Object obj) {
        switch (this.f887j) {
            case 18:
                throw null;
            case 21:
                return false;
            default:
                return true;
        }
    }

    public String toString() {
        switch (this.f887j) {
            case 19:
                return "EmptyAction";
            case 20:
                return "EmptyConsumer";
            case 21:
            default:
                return super.toString();
            case 22:
                return "IdentityFunction";
        }
    }

    public c(JSONObject jSONObject) {
        this.f887j = 8;
        jSONObject.optString("billingPeriod");
        jSONObject.optString("priceCurrencyCode");
        jSONObject.optString("formattedPrice");
        jSONObject.optLong("priceAmountMicros");
        jSONObject.optInt("recurrenceMode");
        jSONObject.optInt("billingCycleCount");
    }
}
