package m7;

import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c {
    private static final /* synthetic */ l9.a $ENTRIES;
    private static final /* synthetic */ c[] $VALUES;
    public static final a Companion;
    public static final c IAM = new c("IAM", 0, "iam");
    public static final c NOTIFICATION = new c("NOTIFICATION", 1, "notification");
    private final String nameValue;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x001f A[RETURN] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final m7.c fromString(java.lang.String r5) {
            /*
                r4 = this;
                if (r5 == 0) goto L20
                m7.c[] r0 = m7.c.values()
                int r1 = r0.length
                int r1 = r1 + (-1)
                if (r1 < 0) goto L1b
            Lb:
                int r2 = r1 + (-1)
                r1 = r0[r1]
                boolean r3 = r1.equalsName(r5)
                if (r3 == 0) goto L16
                goto L1c
            L16:
                if (r2 >= 0) goto L19
                goto L1b
            L19:
                r1 = r2
                goto Lb
            L1b:
                r1 = 0
            L1c:
                if (r1 != 0) goto L1f
                goto L20
            L1f:
                return r1
            L20:
                m7.c r5 = m7.c.NOTIFICATION
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: m7.c.a.fromString(java.lang.String):m7.c");
        }

        private a() {
        }
    }

    private static final /* synthetic */ c[] $values() {
        return new c[]{IAM, NOTIFICATION};
    }

    static {
        c[] cVarArr$values = $values();
        $VALUES = cVarArr$values;
        $ENTRIES = com.bumptech.glide.d.E(cVarArr$values);
        Companion = new a(null);
    }

    private c(String str, int i10, String str2) {
        this.nameValue = str2;
    }

    public static final c fromString(String str) {
        return Companion.fromString(str);
    }

    public static l9.a getEntries() {
        return $ENTRIES;
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) $VALUES.clone();
    }

    public final boolean equalsName(String otherName) {
        s.g(otherName, "otherName");
        return s.b(this.nameValue, otherName);
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.nameValue;
    }
}
