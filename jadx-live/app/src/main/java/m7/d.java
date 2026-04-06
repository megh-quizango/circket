package m7;

import kotlin.jvm.internal.k;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d {
    private static final /* synthetic */ l9.a $ENTRIES;
    private static final /* synthetic */ d[] $VALUES;
    public static final a Companion;
    public static final d DIRECT = new d("DIRECT", 0);
    public static final d INDIRECT = new d("INDIRECT", 1);
    public static final d UNATTRIBUTED = new d("UNATTRIBUTED", 2);
    public static final d DISABLED = new d("DISABLED", 3);

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x0023 A[RETURN] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final m7.d fromString(java.lang.String r5) {
            /*
                r4 = this;
                if (r5 == 0) goto L24
                m7.d[] r0 = m7.d.values()
                int r1 = r0.length
                int r1 = r1 + (-1)
                if (r1 < 0) goto L1f
            Lb:
                int r2 = r1 + (-1)
                r1 = r0[r1]
                java.lang.String r3 = r1.name()
                boolean r3 = ba.y.l(r3, r5)
                if (r3 == 0) goto L1a
                goto L20
            L1a:
                if (r2 >= 0) goto L1d
                goto L1f
            L1d:
                r1 = r2
                goto Lb
            L1f:
                r1 = 0
            L20:
                if (r1 != 0) goto L23
                goto L24
            L23:
                return r1
            L24:
                m7.d r5 = m7.d.UNATTRIBUTED
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: m7.d.a.fromString(java.lang.String):m7.d");
        }

        private a() {
        }
    }

    private static final /* synthetic */ d[] $values() {
        return new d[]{DIRECT, INDIRECT, UNATTRIBUTED, DISABLED};
    }

    static {
        d[] dVarArr$values = $values();
        $VALUES = dVarArr$values;
        $ENTRIES = com.bumptech.glide.d.E(dVarArr$values);
        Companion = new a(null);
    }

    private d(String str, int i10) {
    }

    public static final d fromString(String str) {
        return Companion.fromString(str);
    }

    public static l9.a getEntries() {
        return $ENTRIES;
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) $VALUES.clone();
    }

    public final boolean isAttributed() {
        return isDirect() || isIndirect();
    }

    public final boolean isDirect() {
        return this == DIRECT;
    }

    public final boolean isDisabled() {
        return this == DISABLED;
    }

    public final boolean isIndirect() {
        return this == INDIRECT;
    }

    public final boolean isUnattributed() {
        return this == UNATTRIBUTED;
    }
}
