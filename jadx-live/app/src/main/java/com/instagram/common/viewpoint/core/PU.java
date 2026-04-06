package com.instagram.common.viewpoint.core;

import android.view.View;
import android.widget.LinearLayout;
import java.util.Arrays;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
public final class PU extends AbstractC1525Yb {
    public static byte[] A03;
    public C1990gi A00;
    public InterfaceC1524Ya A01;
    public final ZM A02;

    static {
        A05();
    }

    public static String A02(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 75);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A03 = new byte[]{-75, -34, -31, -27, -41, -110, -77, -42};
    }

    public PU(C1990gi c1990gi, AbstractC2155jd abstractC2155jd, int i10) {
        super(c1990gi);
        this.A00 = c1990gi;
        setGravity(16);
        A04();
        this.A02 = new ZM(this.A00, abstractC2155jd, i10);
        A03();
    }

    private void A03() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        this.A02.setContentDescription(A02(0, 8, 39));
        this.A02.setActionClickListener(new ViewOnClickListenerC1541Yr(this));
        addView(this.A02, layoutParams);
    }

    private void A04() {
        View view = new View(this.A00);
        view.setLayoutParams(new LinearLayout.LayoutParams(0, 0, 1.0f));
        addView(view);
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC1525Yb
    public final void A09() {
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC1525Yb
    public final void A0A() {
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC1525Yb
    public final void A0B() {
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC1525Yb
    public final void A0C(float f, int i10) {
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC1525Yb
    public final void A0D(C1248Na c1248Na, boolean z10) {
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC1525Yb
    public final boolean A0E() {
        return false;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC1525Yb
    public int getToolbarActionMode() {
        return this.A02.getToolbarActionMode();
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC1525Yb
    public int getToolbarHeight() {
        return AbstractC1525Yb.A01;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC1525Yb
    public InterfaceC1524Ya getToolbarListener() {
        return null;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC1525Yb
    public void setAdReportingVisible(boolean z10) {
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC1525Yb
    public void setCTAClickListener(View.OnClickListener onClickListener) {
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC1525Yb
    public void setCTAClickListener(ViewOnClickListenerC1188Kr viewOnClickListenerC1188Kr) {
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC1525Yb
    public void setFullscreen(boolean z10) {
    }

    public void setInitialUnskippableSeconds(int i10) {
        this.A02.setInitialUnskippableSeconds(i10);
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC1525Yb
    public void setPageDetails(C1260Nm c1260Nm, String str, int i10, C1266Ns c1266Ns) {
        this.A02.setInitialUnskippableSeconds(i10);
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC1525Yb
    public void setPageDetailsVisible(boolean z10) {
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC1525Yb
    public void setProgress(float f) {
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC1525Yb
    public void setProgressClickListener(View.OnClickListener onClickListener) {
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC1525Yb
    public void setProgressImage(YM ym) {
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC1525Yb
    public void setProgressImmediate(float f) {
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC1525Yb
    public void setProgressSpinnerInvisible(boolean z10) {
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC1525Yb
    public void setToolbarActionMessage(String str) {
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC1525Yb
    public void setToolbarActionMode(int i10) {
        this.A02.setToolbarActionMode(i10);
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC1525Yb
    public void setToolbarListener(InterfaceC1524Ya interfaceC1524Ya) {
        this.A01 = interfaceC1524Ya;
    }
}
