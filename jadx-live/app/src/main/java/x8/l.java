package x8;

import g8.r;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class l {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final l f3995j;
    public static final /* synthetic */ l[] k;

    static {
        l lVar = new l("COMPLETE", 0);
        f3995j = lVar;
        k = new l[]{lVar};
    }

    public static boolean a(r rVar, Object obj) {
        if (obj == f3995j) {
            rVar.onComplete();
            return true;
        }
        if (obj instanceof k) {
            rVar.onError(((k) obj).f3994j);
            return true;
        }
        if (obj instanceof j) {
            rVar.onSubscribe(((j) obj).f3993j);
            return false;
        }
        rVar.onNext(obj);
        return false;
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) k.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "NotificationLite.Complete";
    }
}
