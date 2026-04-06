package com.instagram.common.viewpoint.core;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.i9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public final class C2076i9 implements InterfaceC1294Ou {
    private C1295Ov A00(InterfaceC1293Ot interfaceC1293Ot) {
        return (C1295Ov) interfaceC1293Ot.A7E();
    }

    public final void A01(InterfaceC1293Ot interfaceC1293Ot) {
        if (!interfaceC1293Ot.A9R()) {
            interfaceC1293Ot.AJl(0, 0, 0, 0);
            return;
        }
        float fA8S = A8S(interfaceC1293Ot);
        float fA8r = A8r(interfaceC1293Ot);
        float elevation = AbstractC1297Ox.A00(fA8S, fA8r, interfaceC1293Ot.A8q());
        int vPadding = (int) Math.ceil(elevation);
        float elevation2 = AbstractC1297Ox.A01(fA8S, fA8r, interfaceC1293Ot.A8q());
        int iCeil = (int) Math.ceil(elevation2);
        interfaceC1293Ot.AJl(vPadding, iCeil, vPadding, iCeil);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1294Ou
    public final ColorStateList A71(InterfaceC1293Ot interfaceC1293Ot) {
        return A00(interfaceC1293Ot).A05();
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1294Ou
    public final float A7v(InterfaceC1293Ot interfaceC1293Ot) {
        return interfaceC1293Ot.A7F().getElevation();
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1294Ou
    public final float A8S(InterfaceC1293Ot interfaceC1293Ot) {
        return A00(interfaceC1293Ot).A03();
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1294Ou
    public final float A8X(InterfaceC1293Ot interfaceC1293Ot) {
        return A8r(interfaceC1293Ot) * 2.0f;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1294Ou
    public final float A8Y(InterfaceC1293Ot interfaceC1293Ot) {
        return A8r(interfaceC1293Ot) * 2.0f;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1294Ou
    public final float A8r(InterfaceC1293Ot interfaceC1293Ot) {
        return A00(interfaceC1293Ot).A04();
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1294Ou
    public final void AAE() {
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1294Ou
    public final void AAG(InterfaceC1293Ot interfaceC1293Ot, Context context, ColorStateList colorStateList, float f, float f8, float f10) {
        C1295Ov background = new C1295Ov(colorStateList, f);
        interfaceC1293Ot.AJK(background);
        View view = interfaceC1293Ot.A7F();
        view.setClipToOutline(true);
        view.setElevation(f8);
        AJX(interfaceC1293Ot, f10);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1294Ou
    public final void ADP(InterfaceC1293Ot interfaceC1293Ot) {
        AJX(interfaceC1293Ot, A8S(interfaceC1293Ot));
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1294Ou
    public final void AFT(InterfaceC1293Ot interfaceC1293Ot) {
        AJX(interfaceC1293Ot, A8S(interfaceC1293Ot));
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1294Ou
    public final void AJJ(InterfaceC1293Ot interfaceC1293Ot, ColorStateList colorStateList) {
        A00(interfaceC1293Ot).A08(colorStateList);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1294Ou
    public final void AJP(InterfaceC1293Ot interfaceC1293Ot, float f) {
        interfaceC1293Ot.A7F().setElevation(f);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1294Ou
    public final void AJX(InterfaceC1293Ot interfaceC1293Ot, float f) {
        A00(interfaceC1293Ot).A07(f, interfaceC1293Ot.A9R(), interfaceC1293Ot.A8q());
        A01(interfaceC1293Ot);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1294Ou
    public final void AJj(InterfaceC1293Ot interfaceC1293Ot, float f) {
        A00(interfaceC1293Ot).A06(f);
    }
}
