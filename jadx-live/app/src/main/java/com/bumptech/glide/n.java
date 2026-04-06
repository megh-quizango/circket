package com.bumptech.glide;

import androidx.customview.widget.ViewDragHelper;
import com.facebook.ads.MediaView;
import com.facebook.ads.internal.api.AdNativeComponentView;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import s8.m9;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class n implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1021j;
    public final /* synthetic */ Object k;

    public /* synthetic */ n(Object obj, int i10) {
        this.f1021j = i10;
        this.k = obj;
    }

    /* JADX INFO: Infinite loop detected, blocks: 8, insns: 0 */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1021j) {
            case 0:
                p pVar = (p) this.k;
                pVar.l.f(pVar);
                break;
            case 1:
                MediaView mediaView = (MediaView) this.k;
                mediaView.removeAllViews();
                ((AdNativeComponentView) mediaView).mAdComponentViewApi = null;
                mediaView.mMediaViewApi = DynamicLoaderFactory.makeLoader(mediaView.mConstructorParams.getContext()).createMediaViewApi();
                mediaView.attachAdComponentViewApi(mediaView.mMediaViewApi);
                mediaView.mMediaViewApi.initialize(mediaView.mConstructorParams, mediaView);
                break;
            case 2:
                c3.d dVar = (c3.d) this.k;
                dVar.c = false;
                ViewDragHelper viewDragHelper = ((BottomSheetBehavior) dVar.e).X;
                if (viewDragHelper != null && viewDragHelper.continueSettling(true)) {
                    dVar.a(dVar.b);
                } else {
                    BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) dVar.e;
                    if (bottomSheetBehavior.W == 2) {
                        bottomSheetBehavior.r(dVar.b);
                    }
                }
                break;
            case 3:
                CheckableImageButton checkableImageButton = ((TextInputLayout) this.k).l.p;
                checkableImageButton.performClick();
                checkableImageButton.jumpDrawablesToCurrentState();
                break;
            case 4:
                l0.d dVar2 = (l0.d) this.k;
                dVar2.getClass();
                while (true) {
                    try {
                        dVar2.b((l0.c) dVar2.d.remove());
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
                break;
            default:
                ((m9) this.k).l.dispose();
                break;
        }
    }
}
