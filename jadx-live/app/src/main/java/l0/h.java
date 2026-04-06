package l0;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.google.android.gms.internal.consent_sdk.zza;
import com.google.android.gms.internal.consent_sdk.zzbq;
import com.google.android.gms.internal.consent_sdk.zzcz;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Activity.SquadsActivity;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Fragment.summary.FragmentSummary;
import com.livecricket.matchupdate.fastcricketscore.R;
import com.livecricket.matchupdate.fastcricketscore.SplashExit.OneStartActivity;
import com.livecricket.matchupdate.fastcricketscore.SplashExit.Privacy_Policy_Activity;
import com.personal.sdk.MyCallback;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import n3.d;
import n3.j;
import n4.g;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements MyCallback, k8.b, n3.f, OnCompleteListener, ViewBinding, r2.i {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2498j;
    public Object k;
    public Object l;
    public Object m;

    public /* synthetic */ h() {
        this.f2498j = 1;
    }

    public static h f(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.ipl_fragment_comments_sub, viewGroup, false);
        int i10 = R.id.progressBar_data_load;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewInflate, i10);
        if (imageView != null) {
            i10 = R.id.recyclerView_comments;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(viewInflate, i10);
            if (recyclerView != null) {
                return new h((ConstraintLayout) viewInflate, imageView, recyclerView, 11);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i10)));
    }

    public static h g(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.view_cmntry_overs, viewGroup, false);
        int i10 = R.id.recyclerView_balls;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(viewInflate, i10);
        if (recyclerView != null) {
            i10 = R.id.tv_over_header;
            TextView textView = (TextView) ViewBindings.findChildViewById(viewInflate, i10);
            if (textView != null) {
                return new h((LinearLayout) viewInflate, recyclerView, textView, 12);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i10)));
    }

    private final void h() {
    }

    private final void i() {
    }

    @Override // r2.i
    public int a() {
        return ((ExtendedFloatingActionButton) this.m).f1264b0;
    }

    @Override // k8.b
    public void accept(Object obj, Object obj2) {
        Map map = (Map) obj;
        Object objApply = ((k8.n) this.m).apply(obj2);
        Collection collection = (Collection) map.get(objApply);
        if (collection == null) {
            collection = (Collection) ((k8.n) this.k).apply(objApply);
            map.put(objApply, collection);
        }
        collection.add(((k8.n) this.l).apply(obj2));
    }

    @Override // r2.i
    public int b() {
        return ((ExtendedFloatingActionButton) this.m).f1263a0;
    }

    public Bitmap c(BitmapFactory.Options options) throws Throwable {
        switch (this.f2498j) {
            case 14:
                return s0.a0.b(new f1.a(f1.c.c((ByteBuffer) this.k)), options, this);
            case 15:
                s0.f0 f0Var = ((com.bumptech.glide.load.data.o) this.k).f1018j;
                f0Var.reset();
                return s0.a0.b(f0Var, options, this);
            default:
                FileDescriptor fileDescriptor = ((ParcelFileDescriptorRewinder) this.m).c().getFileDescriptor();
                Bitmap bitmapD = null;
                if (Build.VERSION.SDK_INT != 34 || !s0.a0.a(options) || !s0.a0.c(this)) {
                    return BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
                }
                f1.h.a(options.inPreferredConfig == Bitmap.Config.HARDWARE, "");
                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                try {
                    Bitmap bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
                    if (bitmapDecodeFileDescriptor == null) {
                        if (bitmapDecodeFileDescriptor != null) {
                        }
                        options.inPreferredConfig = Bitmap.Config.HARDWARE;
                        return bitmapD;
                    }
                    try {
                        bitmapD = s0.a0.d(bitmapDecodeFileDescriptor);
                    } catch (Throwable th) {
                        th = th;
                        bitmapD = bitmapDecodeFileDescriptor;
                        if (bitmapD != null) {
                            bitmapD.recycle();
                        }
                        options.inPreferredConfig = Bitmap.Config.HARDWARE;
                        throw th;
                    }
                    break;
                    bitmapDecodeFileDescriptor.recycle();
                    options.inPreferredConfig = Bitmap.Config.HARDWARE;
                    return bitmapD;
                } catch (Throwable th2) {
                    th = th2;
                }
                break;
        }
    }

    @Override // com.personal.sdk.MyCallback
    public void callbackCall() {
        FragmentSummary fragmentSummary = (FragmentSummary) this.m;
        fragmentSummary.startActivity(new Intent(fragmentSummary.getActivity(), (Class<?>) SquadsActivity.class).putExtra("HomeName", (String) this.k).putExtra("AwayName", (String) this.l).putExtra("HomeId", FragmentSummary.o.getFixture().getHomeTeamId().intValue()).putExtra("AwayId", FragmentSummary.o.getFixture().getAwayTeamId().intValue()).putExtra("PlayerList", FragmentSummary.o.getPlayers()));
    }

    public ImageHeaderParser$ImageType d() throws Throwable {
        switch (this.f2498j) {
            case 14:
                return ea.f0.C((List) this.l, f1.c.c((ByteBuffer) this.k));
            case 15:
                List list = (List) this.m;
                s0.f0 f0Var = ((com.bumptech.glide.load.data.o) this.k).f1018j;
                f0Var.reset();
                return ea.f0.B(list, f0Var, (m0.b) this.l);
            default:
                List list2 = (List) this.l;
                ParcelFileDescriptorRewinder parcelFileDescriptorRewinder = (ParcelFileDescriptorRewinder) this.m;
                m0.b bVar = (m0.b) this.k;
                int size = list2.size();
                for (int i10 = 0; i10 < size; i10++) {
                    j0.f fVar = (j0.f) list2.get(i10);
                    s0.f0 f0Var2 = null;
                    try {
                        s0.f0 f0Var3 = new s0.f0(new FileInputStream(parcelFileDescriptorRewinder.c().getFileDescriptor()), bVar);
                        try {
                            ImageHeaderParser$ImageType imageHeaderParser$ImageTypeF = fVar.f(f0Var3);
                            f0Var3.release();
                            parcelFileDescriptorRewinder.c();
                            if (imageHeaderParser$ImageTypeF != ImageHeaderParser$ImageType.UNKNOWN) {
                                return imageHeaderParser$ImageTypeF;
                            }
                        } catch (Throwable th) {
                            th = th;
                            f0Var2 = f0Var3;
                            if (f0Var2 != null) {
                                f0Var2.release();
                            }
                            parcelFileDescriptorRewinder.c();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                return ImageHeaderParser$ImageType.UNKNOWN;
        }
    }

    /* JADX WARN: Finally extract failed */
    public boolean e() throws Throwable {
        switch (this.f2498j) {
            case 14:
                List list = (List) this.l;
                ByteBuffer byteBufferC = f1.c.c((ByteBuffer) this.k);
                m0.b bVar = (m0.b) this.m;
                if (byteBufferC == null) {
                    return false;
                }
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    try {
                        if (((j0.f) list.get(i10)).b(byteBufferC, bVar)) {
                            return true;
                        }
                    } finally {
                    }
                }
                return false;
            case 15:
                List list2 = (List) this.m;
                s0.f0 f0Var = ((com.bumptech.glide.load.data.o) this.k).f1018j;
                f0Var.reset();
                m0.b bVar2 = (m0.b) this.l;
                f0Var.mark(5242880);
                int size2 = list2.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    try {
                        boolean zD = ((j0.f) list2.get(i11)).d(f0Var, bVar2);
                        f0Var.reset();
                        if (zD) {
                            return true;
                        }
                    } catch (Throwable th) {
                        f0Var.reset();
                        throw th;
                    }
                }
                return false;
            default:
                List list3 = (List) this.l;
                ParcelFileDescriptorRewinder parcelFileDescriptorRewinder = (ParcelFileDescriptorRewinder) this.m;
                m0.b bVar3 = (m0.b) this.k;
                int size3 = list3.size();
                for (int i12 = 0; i12 < size3; i12++) {
                    j0.f fVar = (j0.f) list3.get(i12);
                    s0.f0 f0Var2 = null;
                    try {
                        s0.f0 f0Var3 = new s0.f0(new FileInputStream(parcelFileDescriptorRewinder.c().getFileDescriptor()), bVar3);
                        try {
                            boolean zD2 = fVar.d(f0Var3, bVar3);
                            f0Var3.release();
                            parcelFileDescriptorRewinder.c();
                            if (zD2) {
                                return true;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            f0Var2 = f0Var3;
                            if (f0Var2 != null) {
                                f0Var2.release();
                            }
                            parcelFileDescriptorRewinder.c();
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                return false;
        }
    }

    @Override // r2.i
    public int getHeight() {
        int i10 = ((ExtendedFloatingActionButton) this.m).f1271i0;
        return i10 == -1 ? ((d0.c) this.k).getHeight() : (i10 == 0 || i10 == -2) ? ((r2.f) this.l).k.getMeasuredHeight() : i10;
    }

    @Override // r2.i
    public ViewGroup.LayoutParams getLayoutParams() {
        ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) this.m;
        int i10 = extendedFloatingActionButton.f1270h0;
        if (i10 == 0) {
            i10 = -2;
        }
        int i11 = extendedFloatingActionButton.f1271i0;
        return new ViewGroup.LayoutParams(i10, i11 != 0 ? i11 : -2);
    }

    @Override // androidx.viewbinding.ViewBinding
    public View getRoot() {
        switch (this.f2498j) {
            case 9:
                return (RelativeLayout) this.k;
            case 10:
                return (ConstraintLayout) this.k;
            case 11:
                return (ConstraintLayout) this.k;
            default:
                return (LinearLayout) this.k;
        }
    }

    @Override // r2.i
    public int getWidth() {
        int i10 = ((ExtendedFloatingActionButton) this.m).f1270h0;
        return i10 == -1 ? ((d0.c) this.k).getWidth() : (i10 == 0 || i10 == -2) ? ((r2.f) this.l).getWidth() : i10;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        d0.c cVar = (d0.c) this.k;
        OneStartActivity oneStartActivity = (OneStartActivity) this.l;
        a4.g gVar = (a4.g) this.m;
        if (task.isSuccessful()) {
            if (!cVar.l(oneStartActivity, (k3.b) task.getResult()).isComplete()) {
                cVar.l(oneStartActivity, (k3.b) task.getResult()).addOnCompleteListener(new b4.c(28));
                return;
            }
            OneStartActivity oneStartActivity2 = (OneStartActivity) gVar.k;
            int i10 = OneStartActivity.m;
            oneStartActivity2.s();
        }
    }

    @Override // n3.f
    public void onConsentInfoUpdateSuccess() {
        Log.e("TAG", "onConsentInfoUpdateSuccess: ");
        final Privacy_Policy_Activity privacy_Policy_Activity = (Privacy_Policy_Activity) this.k;
        final n4.g gVar = new n4.g(this);
        zza zzaVarZza = zza.zza(privacy_Policy_Activity);
        if (zzaVarZza.zzb().canRequestAds()) {
            gVar.a(null);
            return;
        }
        zzaVarZza.zzd().zzc();
        zzbq zzbqVarZzc = zzaVarZza.zzc();
        zzcz.zza();
        zzbqVarZzc.zzb(new n3.l() { // from class: com.google.android.gms.internal.consent_sdk.zzbo
            @Override // n3.l
            public final void onConsentFormLoadSuccess(d dVar) {
                dVar.show(privacy_Policy_Activity, gVar);
            }
        }, new n3.k() { // from class: com.google.android.gms.internal.consent_sdk.zzbp
            @Override // n3.k
            public final void onConsentFormLoadFailure(j jVar) {
                ((g) gVar).a(jVar);
            }
        }, true);
    }

    public String toString() {
        switch (this.f2498j) {
            case 7:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.k);
                sb.append('{');
                d0.c cVar = (d0.c) ((d0.c) this.l).l;
                String str = "";
                while (cVar != null) {
                    Object obj = cVar.k;
                    sb.append(str);
                    if (obj == null || !obj.getClass().isArray()) {
                        sb.append(obj);
                    } else {
                        String strDeepToString = Arrays.deepToString(new Object[]{obj});
                        sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    }
                    cVar = (d0.c) cVar.l;
                    str = ", ";
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ h(Object obj, Object obj2, Object obj3, int i10) {
        this.f2498j = i10;
        this.k = obj;
        this.l = obj2;
        this.m = obj3;
    }

    public /* synthetic */ h(Object obj, Object obj2, Object obj3, int i10, boolean z10) {
        this.f2498j = i10;
        this.m = obj;
        this.k = obj2;
        this.l = obj3;
    }

    public h(String str) {
        this.f2498j = 7;
        d0.c cVar = new d0.c(16, false);
        this.l = cVar;
        this.m = cVar;
        this.k = str;
    }

    public h(f1.n nVar, List list, m0.b bVar) {
        this.f2498j = 15;
        f1.h.c(bVar, "Argument must not be null");
        this.l = bVar;
        f1.h.c(list, "Argument must not be null");
        this.m = list;
        this.k = new com.bumptech.glide.load.data.o(nVar, bVar);
    }

    public h(ParcelFileDescriptor parcelFileDescriptor, List list, m0.b bVar) {
        this.f2498j = 16;
        f1.h.c(bVar, "Argument must not be null");
        this.k = bVar;
        f1.h.c(list, "Argument must not be null");
        this.l = list;
        this.m = new ParcelFileDescriptorRewinder(parcelFileDescriptor);
    }

    public h(u uVar, b1.h hVar, y yVar) {
        this.f2498j = 2;
        this.m = uVar;
        this.l = hVar;
        this.k = yVar;
    }
}
