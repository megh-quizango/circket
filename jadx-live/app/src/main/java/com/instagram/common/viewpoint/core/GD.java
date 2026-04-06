package com.instagram.common.viewpoint.core;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
public class GD implements InterfaceC1821dy {
    public final /* synthetic */ GB A00;

    public GD(GB gb) {
        this.A00 = gb;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1821dy
    public final void AIY() {
        this.A00.A0B();
        if (!this.A00.A0E || this.A00.A01 == null) {
            if (this.A00.A07 == null) {
                this.A00.A0C.A4j(this.A00.A0D.A81());
                this.A00.A0C.A4j(this.A00.A0D.A7w());
                return;
            }
            this.A00.A04 = this.A00.A05(this.A00.A0D, this.A00.A07, Boolean.valueOf(this.A00.A05.A1n()));
            if (this.A00.A02 != null && this.A00.A00 != null) {
                this.A00.A04.AAu(this.A00.A02, this.A00.A03, this.A00.A00);
                return;
            }
            return;
        }
        if (this.A00.A01 instanceof MW) {
            this.A00.A04 = this.A00.A01;
            ((MW) this.A00.A04).A0b();
        }
    }
}
