package com.onesignal.common;

import androidx.constraintlayout.core.motion.utils.TypedValues;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class g {
    public static final g INSTANCE = new g();
    private static int maxNetworkRequestAttemptCount = 3;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a {
        private static final /* synthetic */ l9.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a INVALID = new a("INVALID", 0);
        public static final a RETRYABLE = new a("RETRYABLE", 1);
        public static final a UNAUTHORIZED = new a("UNAUTHORIZED", 2);
        public static final a MISSING = new a("MISSING", 3);
        public static final a CONFLICT = new a("CONFLICT", 4);

        private static final /* synthetic */ a[] $values() {
            return new a[]{INVALID, RETRYABLE, UNAUTHORIZED, MISSING, CONFLICT};
        }

        static {
            a[] aVarArr$values = $values();
            $VALUES = aVarArr$values;
            $ENTRIES = com.bumptech.glide.d.E(aVarArr$values);
        }

        private a(String str, int i10) {
        }

        public static l9.a getEntries() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    private g() {
    }

    public final int getMaxNetworkRequestAttemptCount() {
        return maxNetworkRequestAttemptCount;
    }

    public final a getResponseStatusType(int i10) {
        if (i10 == 409) {
            return a.CONFLICT;
        }
        if (i10 != 410) {
            if (i10 == 429) {
                return a.RETRYABLE;
            }
            switch (i10) {
                case 400:
                case TypedValues.CycleType.TYPE_VISIBILITY /* 402 */:
                    return a.INVALID;
                case TypedValues.CycleType.TYPE_CURVE_FIT /* 401 */:
                case TypedValues.CycleType.TYPE_ALPHA /* 403 */:
                    return a.UNAUTHORIZED;
                case 404:
                    break;
                default:
                    return a.RETRYABLE;
            }
        }
        return a.MISSING;
    }

    public final void setMaxNetworkRequestAttemptCount(int i10) {
        maxNetworkRequestAttemptCount = i10;
    }
}
