package s7;

import ba.y;
import d9.o;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class j {
    private static final /* synthetic */ l9.a $ENTRIES;
    private static final /* synthetic */ j[] $VALUES;
    public static final a Companion;
    private final String value;
    public static final j IOS_PUSH = new j("IOS_PUSH", 0, "iOSPush");
    public static final j ANDROID_PUSH = new j("ANDROID_PUSH", 1, "AndroidPush");
    public static final j FIREOS_PUSH = new j("FIREOS_PUSH", 2, "FireOSPush");
    public static final j CHROME_EXTENSION = new j("CHROME_EXTENSION", 3, "ChromeExtensionPush");
    public static final j CHROME_PUSH = new j("CHROME_PUSH", 4, "ChromePush");
    public static final j WINDOWS_PUSH = new j("WINDOWS_PUSH", 5, "WindowsPush");
    public static final j SAFARI_PUSH = new j("SAFARI_PUSH", 6, "SafariPush");
    public static final j SAFARI_PUSH_LEGACY = new j("SAFARI_PUSH_LEGACY", 7, "SafariLegacyPush");
    public static final j FIREFOX_PUSH = new j("FIREFOX_PUSH", 8, "FirefoxPush");
    public static final j MACOS_PUSH = new j("MACOS_PUSH", 9, "macOSPush");
    public static final j EMAIL = new j("EMAIL", 10, "Email");
    public static final j HUAWEI_PUSH = new j("HUAWEI_PUSH", 11, "HuaweiPush");
    public static final j SMS = new j("SMS", 12, "SMS");

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final j fromDeviceType(h5.a type) {
            s.g(type, "type");
            int i10 = i.$EnumSwitchMapping$0[type.ordinal()];
            if (i10 == 1) {
                return j.ANDROID_PUSH;
            }
            if (i10 == 2) {
                return j.FIREOS_PUSH;
            }
            if (i10 == 3) {
                return j.HUAWEI_PUSH;
            }
            throw new o();
        }

        public final j fromString(String type) {
            s.g(type, "type");
            for (j jVar : j.values()) {
                if (y.l(jVar.getValue(), type)) {
                    return jVar;
                }
            }
            return null;
        }

        private a() {
        }
    }

    private static final /* synthetic */ j[] $values() {
        return new j[]{IOS_PUSH, ANDROID_PUSH, FIREOS_PUSH, CHROME_EXTENSION, CHROME_PUSH, WINDOWS_PUSH, SAFARI_PUSH, SAFARI_PUSH_LEGACY, FIREFOX_PUSH, MACOS_PUSH, EMAIL, HUAWEI_PUSH, SMS};
    }

    static {
        j[] jVarArr$values = $values();
        $VALUES = jVarArr$values;
        $ENTRIES = com.bumptech.glide.d.E(jVarArr$values);
        Companion = new a(null);
    }

    private j(String str, int i10, String str2) {
        this.value = str2;
    }

    public static l9.a getEntries() {
        return $ENTRIES;
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) $VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}
