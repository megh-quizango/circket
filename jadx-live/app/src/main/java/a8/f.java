package a8;

import kotlin.jvm.internal.k;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class f {
    private static final /* synthetic */ l9.a $ENTRIES;
    private static final /* synthetic */ f[] $VALUES;
    public static final a Companion;
    private final int value;
    public static final f SUBSCRIBED = new f("SUBSCRIBED", 0, 1);
    public static final f NO_PERMISSION = new f("NO_PERMISSION", 1, 0);
    public static final f UNSUBSCRIBE = new f("UNSUBSCRIBE", 2, -2);
    public static final f MISSING_JETPACK_LIBRARY = new f("MISSING_JETPACK_LIBRARY", 3, -3);
    public static final f MISSING_FIREBASE_FCM_LIBRARY = new f("MISSING_FIREBASE_FCM_LIBRARY", 4, -4);
    public static final f OUTDATED_JETPACK_LIBRARY = new f("OUTDATED_JETPACK_LIBRARY", 5, -5);
    public static final f INVALID_FCM_SENDER_ID = new f("INVALID_FCM_SENDER_ID", 6, -6);
    public static final f OUTDATED_GOOGLE_PLAY_SERVICES_APP = new f("OUTDATED_GOOGLE_PLAY_SERVICES_APP", 7, -7);
    public static final f FIREBASE_FCM_INIT_ERROR = new f("FIREBASE_FCM_INIT_ERROR", 8, -8);
    public static final f FIREBASE_FCM_ERROR_IOEXCEPTION_SERVICE_NOT_AVAILABLE = new f("FIREBASE_FCM_ERROR_IOEXCEPTION_SERVICE_NOT_AVAILABLE", 9, -9);
    public static final f FIREBASE_FCM_ERROR_IOEXCEPTION_OTHER = new f("FIREBASE_FCM_ERROR_IOEXCEPTION_OTHER", 10, -11);
    public static final f FIREBASE_FCM_ERROR_MISC_EXCEPTION = new f("FIREBASE_FCM_ERROR_MISC_EXCEPTION", 11, -12);
    public static final f HMS_TOKEN_TIMEOUT = new f("HMS_TOKEN_TIMEOUT", 12, -25);
    public static final f HMS_ARGUMENTS_INVALID = new f("HMS_ARGUMENTS_INVALID", 13, -26);
    public static final f HMS_API_EXCEPTION_OTHER = new f("HMS_API_EXCEPTION_OTHER", 14, -27);
    public static final f MISSING_HMS_PUSHKIT_LIBRARY = new f("MISSING_HMS_PUSHKIT_LIBRARY", 15, -28);
    public static final f FIREBASE_FCM_ERROR_IOEXCEPTION_AUTHENTICATION_FAILED = new f("FIREBASE_FCM_ERROR_IOEXCEPTION_AUTHENTICATION_FAILED", 16, -29);
    public static final f DISABLED_FROM_REST_API_DEFAULT_REASON = new f("DISABLED_FROM_REST_API_DEFAULT_REASON", 17, -30);
    public static final f ERROR = new f("ERROR", 18, 9999);

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final f fromInt(int i10) {
            for (f fVar : f.values()) {
                if (fVar.getValue() == i10) {
                    return fVar;
                }
            }
            return null;
        }

        private a() {
        }
    }

    private static final /* synthetic */ f[] $values() {
        return new f[]{SUBSCRIBED, NO_PERMISSION, UNSUBSCRIBE, MISSING_JETPACK_LIBRARY, MISSING_FIREBASE_FCM_LIBRARY, OUTDATED_JETPACK_LIBRARY, INVALID_FCM_SENDER_ID, OUTDATED_GOOGLE_PLAY_SERVICES_APP, FIREBASE_FCM_INIT_ERROR, FIREBASE_FCM_ERROR_IOEXCEPTION_SERVICE_NOT_AVAILABLE, FIREBASE_FCM_ERROR_IOEXCEPTION_OTHER, FIREBASE_FCM_ERROR_MISC_EXCEPTION, HMS_TOKEN_TIMEOUT, HMS_ARGUMENTS_INVALID, HMS_API_EXCEPTION_OTHER, MISSING_HMS_PUSHKIT_LIBRARY, FIREBASE_FCM_ERROR_IOEXCEPTION_AUTHENTICATION_FAILED, DISABLED_FROM_REST_API_DEFAULT_REASON, ERROR};
    }

    static {
        f[] fVarArr$values = $values();
        $VALUES = fVarArr$values;
        $ENTRIES = com.bumptech.glide.d.E(fVarArr$values);
        Companion = new a(null);
    }

    private f(String str, int i10, int i11) {
        this.value = i11;
    }

    public static l9.a getEntries() {
        return $ENTRIES;
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
