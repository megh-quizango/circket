package com.airbnb.lottie;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatImageView;
import b0.g;
import com.airbnb.lottie.LottieAnimationView;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import f0.c;
import java.io.ByteArrayInputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import r.a0;
import r.b0;
import r.d;
import r.d0;
import r.e;
import r.e0;
import r.f0;
import r.g0;
import r.h;
import r.h0;
import r.i;
import r.j;
import r.m;
import r.q;
import r.u;
import r.w;
import r.x;
import r.z;
import x.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class LottieAnimationView extends AppCompatImageView {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final e f978w = new e();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b f979j;
    public final a k;
    public z l;
    public int m;
    public final w n;
    public String o;
    public int p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f980q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f981r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f982s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final HashSet f983t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final HashSet f984u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public d0 f985v;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class a implements z {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference f986a;

        public a(LottieAnimationView lottieAnimationView) {
            this.f986a = new WeakReference(lottieAnimationView);
        }

        @Override // r.z
        public final void onResult(Object obj) {
            Throwable th = (Throwable) obj;
            LottieAnimationView lottieAnimationView = (LottieAnimationView) this.f986a.get();
            if (lottieAnimationView == null) {
                return;
            }
            int i10 = lottieAnimationView.m;
            if (i10 != 0) {
                lottieAnimationView.setImageResource(i10);
            }
            z zVar = lottieAnimationView.l;
            if (zVar == null) {
                zVar = LottieAnimationView.f978w;
            }
            zVar.onResult(th);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class b implements z {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference f987a;

        public b(LottieAnimationView lottieAnimationView) {
            this.f987a = new WeakReference(lottieAnimationView);
        }

        @Override // r.z
        public final void onResult(Object obj) {
            i iVar = (i) obj;
            LottieAnimationView lottieAnimationView = (LottieAnimationView) this.f987a.get();
            if (lottieAnimationView == null) {
                return;
            }
            lottieAnimationView.setComposition(iVar);
        }
    }

    public LottieAnimationView(Context context) {
        super(context);
        this.f979j = new b(this);
        this.k = new a(this);
        this.m = 0;
        this.n = new w();
        this.f980q = false;
        this.f981r = false;
        this.f982s = true;
        this.f983t = new HashSet();
        this.f984u = new HashSet();
        b(null, R$attr.lottieAnimationViewStyle);
    }

    private void setCompositionTask(d0 d0Var) {
        b0 b0Var = d0Var.d;
        w wVar = this.n;
        if (b0Var != null && wVar == getDrawable() && wVar.f3028j == b0Var.f2998a) {
            return;
        }
        this.f983t.add(h.f3006j);
        this.n.d();
        a();
        d0Var.b(this.f979j);
        d0Var.a(this.k);
        this.f985v = d0Var;
    }

    public final void a() {
        d0 d0Var = this.f985v;
        if (d0Var != null) {
            b bVar = this.f979j;
            synchronized (d0Var) {
                d0Var.f3001a.remove(bVar);
            }
            d0 d0Var2 = this.f985v;
            a aVar = this.k;
            synchronized (d0Var2) {
                d0Var2.b.remove(aVar);
            }
        }
    }

    public final void b(AttributeSet attributeSet, int i10) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.LottieAnimationView, i10, 0);
        this.f982s = typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_cacheComposition, true);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_rawRes);
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_fileName);
        boolean zHasValue3 = typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_url);
        if (zHasValue && zHasValue2) {
            throw new IllegalArgumentException("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
        }
        if (zHasValue) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.LottieAnimationView_lottie_rawRes, 0);
            if (resourceId != 0) {
                setAnimation(resourceId);
            }
        } else if (zHasValue2) {
            String string2 = typedArrayObtainStyledAttributes.getString(R$styleable.LottieAnimationView_lottie_fileName);
            if (string2 != null) {
                setAnimation(string2);
            }
        } else if (zHasValue3 && (string = typedArrayObtainStyledAttributes.getString(R$styleable.LottieAnimationView_lottie_url)) != null) {
            setAnimationFromUrl(string);
        }
        setFallbackResource(typedArrayObtainStyledAttributes.getResourceId(R$styleable.LottieAnimationView_lottie_fallbackRes, 0));
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_autoPlay, false)) {
            this.f981r = true;
        }
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_loop, false);
        w wVar = this.n;
        if (z10) {
            wVar.k.setRepeatCount(-1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_repeatMode)) {
            setRepeatMode(typedArrayObtainStyledAttributes.getInt(R$styleable.LottieAnimationView_lottie_repeatMode, 1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_repeatCount)) {
            setRepeatCount(typedArrayObtainStyledAttributes.getInt(R$styleable.LottieAnimationView_lottie_repeatCount, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_speed)) {
            setSpeed(typedArrayObtainStyledAttributes.getFloat(R$styleable.LottieAnimationView_lottie_speed, 1.0f));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_clipToCompositionBounds)) {
            setClipToCompositionBounds(typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_clipToCompositionBounds, true));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_clipTextToBoundingBox)) {
            setClipTextToBoundingBox(typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_clipTextToBoundingBox, false));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_defaultFontFileExtension)) {
            setDefaultFontFileExtension(typedArrayObtainStyledAttributes.getString(R$styleable.LottieAnimationView_lottie_defaultFontFileExtension));
        }
        setImageAssetsFolder(typedArrayObtainStyledAttributes.getString(R$styleable.LottieAnimationView_lottie_imageAssetsFolder));
        boolean zHasValue4 = typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_progress);
        float f = typedArrayObtainStyledAttributes.getFloat(R$styleable.LottieAnimationView_lottie_progress, 0.0f);
        if (zHasValue4) {
            this.f983t.add(h.k);
        }
        wVar.u(f);
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_enableMergePathsForKitKatAndAbove, false);
        HashSet hashSet = (HashSet) wVar.f3035w.k;
        x xVar = x.f3039j;
        boolean zAdd = z11 ? hashSet.add(xVar) : hashSet.remove(xVar);
        if (wVar.f3028j != null && zAdd) {
            wVar.c();
        }
        setApplyingOpacityToLayersEnabled(typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_applyOpacityToLayers, false));
        setApplyingShadowToLayersEnabled(typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_applyShadowToLayers, true));
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_colorFilter)) {
            wVar.a(new f("**"), a0.I, new c(new g0(AppCompatResources.getColorStateList(getContext(), typedArrayObtainStyledAttributes.getResourceId(R$styleable.LottieAnimationView_lottie_colorFilter, -1)).getDefaultColor())));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_renderMode)) {
            int i11 = typedArrayObtainStyledAttributes.getInt(R$styleable.LottieAnimationView_lottie_renderMode, 0);
            if (i11 >= f0.values().length) {
                i11 = 0;
            }
            setRenderMode(f0.values()[i11]);
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_asyncUpdates)) {
            int i12 = typedArrayObtainStyledAttributes.getInt(R$styleable.LottieAnimationView_lottie_asyncUpdates, 0);
            if (i12 >= f0.values().length) {
                i12 = 0;
            }
            setAsyncUpdates(r.a.values()[i12]);
        }
        setIgnoreDisabledSystemAnimations(typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_ignoreDisabledSystemAnimations, false));
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_useCompositionFrameRate)) {
            setUseCompositionFrameRate(typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_useCompositionFrameRate, false));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public r.a getAsyncUpdates() {
        r.a aVar = this.n.W;
        if (aVar != null) {
            return aVar;
        }
        g gVar = d.f3000a;
        return r.a.f2984j;
    }

    public boolean getAsyncUpdatesEnabled() {
        r.a aVar = this.n.W;
        if (aVar == null) {
            g gVar = d.f3000a;
            aVar = r.a.f2984j;
        }
        return aVar == r.a.k;
    }

    public boolean getClipTextToBoundingBox() {
        return this.n.F;
    }

    public boolean getClipToCompositionBounds() {
        return this.n.f3037y;
    }

    @Nullable
    public i getComposition() {
        Drawable drawable = getDrawable();
        w wVar = this.n;
        if (drawable == wVar) {
            return wVar.f3028j;
        }
        return null;
    }

    public long getDuration() {
        i composition = getComposition();
        if (composition != null) {
            return (long) composition.b();
        }
        return 0L;
    }

    public int getFrame() {
        return (int) this.n.k.f1857q;
    }

    @Nullable
    public String getImageAssetsFolder() {
        return this.n.f3029q;
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.n.f3036x;
    }

    public float getMaxFrame() {
        return this.n.k.d();
    }

    public float getMinFrame() {
        return this.n.k.e();
    }

    @Nullable
    public e0 getPerformanceTracker() {
        i iVar = this.n.f3028j;
        if (iVar != null) {
            return iVar.f3008a;
        }
        return null;
    }

    @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d)
    public float getProgress() {
        return this.n.k.c();
    }

    public f0 getRenderMode() {
        return this.n.H ? f0.l : f0.k;
    }

    public int getRepeatCount() {
        return this.n.k.getRepeatCount();
    }

    public int getRepeatMode() {
        return this.n.k.getRepeatMode();
    }

    public float getSpeed() {
        return this.n.k.m;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        Drawable drawable = getDrawable();
        if (drawable instanceof w) {
            boolean z10 = ((w) drawable).H;
            f0 f0Var = f0.l;
            if ((z10 ? f0Var : f0.k) == f0Var) {
                this.n.invalidateSelf();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable drawable2 = getDrawable();
        w wVar = this.n;
        if (drawable2 == wVar) {
            super.invalidateDrawable(wVar);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode() || !this.f981r) {
            return;
        }
        this.n.l();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        int i10;
        if (!(parcelable instanceof r.g)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        r.g gVar = (r.g) parcelable;
        super.onRestoreInstanceState(gVar.getSuperState());
        this.o = gVar.f3005j;
        HashSet hashSet = this.f983t;
        h hVar = h.f3006j;
        if (!hashSet.contains(hVar) && !TextUtils.isEmpty(this.o)) {
            setAnimation(this.o);
        }
        this.p = gVar.k;
        if (!hashSet.contains(hVar) && (i10 = this.p) != 0) {
            setAnimation(i10);
        }
        boolean zContains = hashSet.contains(h.k);
        w wVar = this.n;
        if (!zContains) {
            wVar.u(gVar.l);
        }
        h hVar2 = h.o;
        if (!hashSet.contains(hVar2) && gVar.m) {
            hashSet.add(hVar2);
            wVar.l();
        }
        if (!hashSet.contains(h.n)) {
            setImageAssetsFolder(gVar.n);
        }
        if (!hashSet.contains(h.l)) {
            setRepeatMode(gVar.o);
        }
        if (hashSet.contains(h.m)) {
            return;
        }
        setRepeatCount(gVar.p);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        boolean z10;
        r.g gVar = new r.g(super.onSaveInstanceState());
        gVar.f3005j = this.o;
        gVar.k = this.p;
        w wVar = this.n;
        e0.g gVar2 = wVar.k;
        e0.g gVar3 = wVar.k;
        gVar.l = gVar2.c();
        if (wVar.isVisible()) {
            z10 = gVar3.f1862v;
        } else {
            int i10 = wVar.f3027c0;
            z10 = i10 == 2 || i10 == 3;
        }
        gVar.m = z10;
        gVar.n = wVar.f3029q;
        gVar.o = gVar3.getRepeatMode();
        gVar.p = gVar3.getRepeatCount();
        return gVar;
    }

    public void setAnimation(@RawRes final int i10) {
        d0 d0VarA;
        this.p = i10;
        final String str = null;
        this.o = null;
        if (isInEditMode()) {
            d0VarA = new d0(new Callable() { // from class: r.f
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    LottieAnimationView lottieAnimationView = this.f3003j;
                    boolean z10 = lottieAnimationView.f982s;
                    int i11 = i10;
                    if (!z10) {
                        return m.f(lottieAnimationView.getContext(), i11, null);
                    }
                    Context context = lottieAnimationView.getContext();
                    return m.f(context, i11, m.k(context, i11));
                }
            }, true);
        } else if (this.f982s) {
            Context context = getContext();
            final String strK = m.k(context, i10);
            final WeakReference weakReference = new WeakReference(context);
            final Context applicationContext = context.getApplicationContext();
            d0VarA = m.a(strK, new Callable() { // from class: r.l
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Context context2 = (Context) weakReference.get();
                    if (context2 == null) {
                        context2 = applicationContext;
                    }
                    return m.f(context2, i10, strK);
                }
            }, null);
        } else {
            Context context2 = getContext();
            HashMap map = m.f3014a;
            final WeakReference weakReference2 = new WeakReference(context2);
            final Context applicationContext2 = context2.getApplicationContext();
            d0VarA = m.a(null, new Callable() { // from class: r.l
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Context context22 = (Context) weakReference2.get();
                    if (context22 == null) {
                        context22 = applicationContext2;
                    }
                    return m.f(context22, i10, str);
                }
            }, null);
        }
        setCompositionTask(d0VarA);
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(str.getBytes());
        setCompositionTask(m.a(null, new androidx.webkit.internal.b(byteArrayInputStream, 6), new q.a(byteArrayInputStream, 1)));
    }

    public void setAnimationFromUrl(String str) {
        d0 d0VarA;
        int i10 = 0;
        String str2 = null;
        if (this.f982s) {
            Context context = getContext();
            HashMap map = m.f3014a;
            String strJ = a5.a.j("url_", str);
            d0VarA = m.a(strJ, new j(context, i10, str, strJ), null);
        } else {
            d0VarA = m.a(null, new j(getContext(), i10, str, str2), null);
        }
        setCompositionTask(d0VarA);
    }

    public void setApplyingOpacityToLayersEnabled(boolean z10) {
        this.n.D = z10;
    }

    public void setApplyingShadowToLayersEnabled(boolean z10) {
        this.n.E = z10;
    }

    public void setAsyncUpdates(r.a aVar) {
        this.n.W = aVar;
    }

    public void setCacheComposition(boolean z10) {
        this.f982s = z10;
    }

    public void setClipTextToBoundingBox(boolean z10) {
        w wVar = this.n;
        if (z10 != wVar.F) {
            wVar.F = z10;
            wVar.invalidateSelf();
        }
    }

    public void setClipToCompositionBounds(boolean z10) {
        w wVar = this.n;
        if (z10 != wVar.f3037y) {
            wVar.f3037y = z10;
            a0.b bVar = wVar.f3038z;
            if (bVar != null) {
                bVar.L = z10;
            }
            wVar.invalidateSelf();
        }
    }

    public void setComposition(@NonNull i iVar) {
        g gVar = d.f3000a;
        w wVar = this.n;
        wVar.setCallback(this);
        boolean z10 = true;
        this.f980q = true;
        ArrayList arrayList = wVar.o;
        e0.g gVar2 = wVar.k;
        if (wVar.f3028j == iVar) {
            z10 = false;
        } else {
            wVar.V = true;
            wVar.d();
            wVar.f3028j = iVar;
            wVar.c();
            boolean z11 = gVar2.f1861u == null;
            gVar2.f1861u = iVar;
            if (z11) {
                gVar2.i(Math.max(gVar2.f1859s, iVar.l), Math.min(gVar2.f1860t, iVar.m));
            } else {
                gVar2.i((int) iVar.l, (int) iVar.m);
            }
            float f = gVar2.f1857q;
            gVar2.f1857q = 0.0f;
            gVar2.p = 0.0f;
            gVar2.h((int) f);
            gVar2.b();
            wVar.u(gVar2.getAnimatedFraction());
            Iterator it = new ArrayList(arrayList).iterator();
            while (it.hasNext()) {
                u uVar = (u) it.next();
                if (uVar != null) {
                    uVar.run();
                }
                it.remove();
            }
            arrayList.clear();
            iVar.f3008a.f3002a = wVar.B;
            wVar.e();
            Drawable.Callback callback = wVar.getCallback();
            if (callback instanceof ImageView) {
                ImageView imageView = (ImageView) callback;
                imageView.setImageDrawable(null);
                imageView.setImageDrawable(wVar);
            }
        }
        if (this.f981r) {
            wVar.l();
        }
        this.f980q = false;
        if (getDrawable() != wVar || z10) {
            if (!z10) {
                boolean z12 = gVar2 != null ? gVar2.f1862v : false;
                setImageDrawable(null);
                setImageDrawable(wVar);
                if (z12) {
                    wVar.n();
                }
            }
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator it2 = this.f984u.iterator();
            if (it2.hasNext()) {
                it2.next().getClass();
                throw new ClassCastException();
            }
        }
    }

    public void setDefaultFontFileExtension(String str) {
        w wVar = this.n;
        wVar.f3032t = str;
        w.a aVarI = wVar.i();
        if (aVarI != null) {
            aVarI.e = str;
        }
    }

    public void setFailureListener(@Nullable z zVar) {
        this.l = zVar;
    }

    public void setFallbackResource(@DrawableRes int i10) {
        this.m = i10;
    }

    public void setFontAssetDelegate(r.b bVar) {
        this.n.f3033u = bVar;
    }

    public void setFontMap(@Nullable Map<String, Typeface> map) {
        w wVar = this.n;
        if (map == wVar.f3031s) {
            return;
        }
        wVar.f3031s = map;
        wVar.invalidateSelf();
    }

    public void setFrame(int i10) {
        this.n.o(i10);
    }

    @Deprecated
    public void setIgnoreDisabledSystemAnimations(boolean z10) {
        this.n.m = z10;
    }

    public void setImageAssetDelegate(r.c cVar) {
        w.b bVar = this.n.p;
    }

    public void setImageAssetsFolder(String str) {
        this.n.f3029q = str;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.p = 0;
        this.o = null;
        a();
        super.setImageBitmap(bitmap);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        this.p = 0;
        this.o = null;
        a();
        super.setImageDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i10) {
        this.p = 0;
        this.o = null;
        a();
        super.setImageResource(i10);
    }

    public void setMaintainOriginalImageBounds(boolean z10) {
        this.n.f3036x = z10;
    }

    public void setMaxFrame(int i10) {
        this.n.p(i10);
    }

    public void setMaxProgress(@FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f) {
        w wVar = this.n;
        i iVar = wVar.f3028j;
        if (iVar == null) {
            wVar.o.add(new q(wVar, f, 0));
            return;
        }
        e0.g gVar = wVar.k;
        gVar.i(gVar.f1859s, e0.i.f(iVar.l, iVar.m, f));
    }

    public void setMinAndMaxFrame(String str) {
        this.n.r(str);
    }

    public void setMinFrame(int i10) {
        this.n.s(i10);
    }

    public void setMinProgress(float f) {
        w wVar = this.n;
        i iVar = wVar.f3028j;
        if (iVar == null) {
            wVar.o.add(new q(wVar, f, 1));
        } else {
            wVar.s((int) e0.i.f(iVar.l, iVar.m, f));
        }
    }

    public void setOutlineMasksAndMattes(boolean z10) {
        w wVar = this.n;
        if (wVar.C == z10) {
            return;
        }
        wVar.C = z10;
        a0.b bVar = wVar.f3038z;
        if (bVar != null) {
            bVar.p(z10);
        }
    }

    public void setPerformanceTrackingEnabled(boolean z10) {
        w wVar = this.n;
        wVar.B = z10;
        i iVar = wVar.f3028j;
        if (iVar != null) {
            iVar.f3008a.f3002a = z10;
        }
    }

    public void setProgress(@FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f) {
        this.f983t.add(h.k);
        this.n.u(f);
    }

    public void setRenderMode(f0 f0Var) {
        w wVar = this.n;
        wVar.G = f0Var;
        wVar.e();
    }

    public void setRepeatCount(int i10) {
        this.f983t.add(h.m);
        this.n.k.setRepeatCount(i10);
    }

    public void setRepeatMode(int i10) {
        this.f983t.add(h.l);
        this.n.k.setRepeatMode(i10);
    }

    public void setSafeMode(boolean z10) {
        this.n.n = z10;
    }

    public void setSpeed(float f) {
        this.n.k.m = f;
    }

    public void setTextDelegate(h0 h0Var) {
        this.n.f3034v = h0Var;
    }

    public void setUseCompositionFrameRate(boolean z10) {
        this.n.k.f1863w = z10;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0019  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void unscheduleDrawable(android.graphics.drawable.Drawable r5) {
        /*
            r4 = this;
            boolean r0 = r4.f980q
            r1 = 0
            if (r0 != 0) goto L19
            r.w r2 = r4.n
            if (r5 != r2) goto L19
            e0.g r3 = r2.k
            if (r3 != 0) goto Lf
            r3 = r1
            goto L11
        Lf:
            boolean r3 = r3.f1862v
        L11:
            if (r3 == 0) goto L19
            r4.f981r = r1
            r2.k()
            goto L2e
        L19:
            if (r0 != 0) goto L2e
            boolean r0 = r5 instanceof r.w
            if (r0 == 0) goto L2e
            r0 = r5
            r.w r0 = (r.w) r0
            e0.g r2 = r0.k
            if (r2 != 0) goto L27
            goto L29
        L27:
            boolean r1 = r2.f1862v
        L29:
            if (r1 == 0) goto L2e
            r0.k()
        L2e:
            super.unscheduleDrawable(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.LottieAnimationView.unscheduleDrawable(android.graphics.drawable.Drawable):void");
    }

    public void setMaxFrame(String str) {
        this.n.q(str);
    }

    public void setMinFrame(String str) {
        this.n.t(str);
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f979j = new b(this);
        this.k = new a(this);
        this.m = 0;
        this.n = new w();
        this.f980q = false;
        this.f981r = false;
        this.f982s = true;
        this.f983t = new HashSet();
        this.f984u = new HashSet();
        b(attributeSet, R$attr.lottieAnimationViewStyle);
    }

    public void setAnimation(String str) {
        d0 d0VarA;
        this.o = str;
        this.p = 0;
        int i10 = 1;
        if (isInEditMode()) {
            d0VarA = new d0(new androidx.media3.datasource.b(5, this, str), true);
        } else {
            String str2 = null;
            if (this.f982s) {
                Context context = getContext();
                HashMap map = m.f3014a;
                String strJ = a5.a.j("asset_", str);
                d0VarA = m.a(strJ, new j(context.getApplicationContext(), i10, str, strJ), null);
            } else {
                Context context2 = getContext();
                HashMap map2 = m.f3014a;
                d0VarA = m.a(null, new j(context2.getApplicationContext(), i10, str, str2), null);
            }
        }
        setCompositionTask(d0VarA);
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f979j = new b(this);
        this.k = new a(this);
        this.m = 0;
        this.n = new w();
        this.f980q = false;
        this.f981r = false;
        this.f982s = true;
        this.f983t = new HashSet();
        this.f984u = new HashSet();
        b(attributeSet, i10);
    }
}
