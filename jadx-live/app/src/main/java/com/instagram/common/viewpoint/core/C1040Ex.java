package com.instagram.common.viewpoint.core;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ex, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public final class C1040Ex {
    public static String[] A05 = {"LpJTwMN2G", "VgMO4aUKUhad1vQS8qeWccWG6TZwybQB", "ACcLkDhyx", "Vz4L8Yk2qa8xi00BpA99exXw347yn2OW", "M93qmyVYUpuFuHp", "Ixo", "WCFkueysi57ip8GEP7BFiSRGMX4T5ofH", "LFY6A3GYQmBEHARGrOHSwwc2jPi1aXj0"};
    public final int A00;
    public final C2505pY A01;
    public final Object A02;
    public final C08727s[] A03;
    public final InterfaceC2362nE[] A04;

    public C1040Ex(C08727s[] c08727sArr, InterfaceC2362nE[] interfaceC2362nEArr, C2505pY c2505pY, Object obj) {
        this.A03 = c08727sArr;
        this.A04 = (InterfaceC2362nE[]) interfaceC2362nEArr.clone();
        this.A01 = c2505pY;
        this.A02 = obj;
        this.A00 = c08727sArr.length;
    }

    public final boolean A00(int i10) {
        return this.A03[i10] != null;
    }

    public final boolean A01(C1040Ex c1040Ex, int i10) {
        if (c1040Ex == null) {
            return false;
        }
        C08727s[] c08727sArr = this.A03;
        if (A05[5].length() == 3) {
            A05[1] = "2a41zxf8OUQisEdMYeAN8aC4JNcLEgEy";
            if (!C5C.A1E(c08727sArr[i10], c1040Ex.A03[i10])) {
                return false;
            }
            InterfaceC2362nE interfaceC2362nE = this.A04[i10];
            InterfaceC2362nE interfaceC2362nE2 = c1040Ex.A04[i10];
            String[] strArr = A05;
            if (strArr[2].length() == strArr[0].length()) {
                A05[4] = "ShAZgc6gkhlm9OR";
                return C5C.A1E(interfaceC2362nE, interfaceC2362nE2);
            }
        }
        throw new RuntimeException();
    }
}
