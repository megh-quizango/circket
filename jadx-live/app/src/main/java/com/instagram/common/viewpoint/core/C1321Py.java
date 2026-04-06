package com.instagram.common.viewpoint.core;

import android.view.WindowInsets;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Py, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public final class C1321Py {
    public final Object A00;

    public C1321Py(Object obj) {
        this.A00 = obj;
    }

    public static C1321Py A00(Object obj) {
        if (obj == null) {
            return null;
        }
        return new C1321Py(obj);
    }

    public static Object A01(C1321Py c1321Py) {
        if (c1321Py == null) {
            return null;
        }
        return c1321Py.A00;
    }

    public final int A02() {
        return ((WindowInsets) this.A00).getSystemWindowInsetBottom();
    }

    public final int A03() {
        return ((WindowInsets) this.A00).getSystemWindowInsetLeft();
    }

    public final int A04() {
        return ((WindowInsets) this.A00).getSystemWindowInsetRight();
    }

    public final int A05() {
        return ((WindowInsets) this.A00).getSystemWindowInsetTop();
    }

    public final C1321Py A06(int i10, int i11, int i12, int i13) {
        return new C1321Py(((WindowInsets) this.A00).replaceSystemWindowInsets(i10, i11, i12, i13));
    }

    public final boolean A07() {
        return ((WindowInsets) this.A00).isConsumed();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1321Py c1321Py = (C1321Py) obj;
        return this.A00 == null ? c1321Py.A00 == null : this.A00.equals(c1321Py.A00);
    }

    public final int hashCode() {
        if (this.A00 == null) {
            return 0;
        }
        return this.A00.hashCode();
    }
}
