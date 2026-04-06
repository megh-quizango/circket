package ja;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f2439a = 0;

    static {
        Object objD;
        Object objD2;
        new a.a();
        Exception exc = new Exception();
        String simpleName = a.b.class.getSimpleName();
        StackTraceElement stackTraceElement = exc.getStackTrace()[0];
        new StackTraceElement("_COROUTINE.".concat(simpleName), "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
        try {
            int i10 = d9.u.f1836j;
            objD = k9.a.class.getCanonicalName();
        } catch (Throwable th) {
            int i11 = d9.u.f1836j;
            objD = com.bumptech.glide.d.D(th);
        }
        if (d9.u.a(objD) != null) {
            objD = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        try {
            objD2 = w.class.getCanonicalName();
        } catch (Throwable th2) {
            int i12 = d9.u.f1836j;
            objD2 = com.bumptech.glide.d.D(th2);
        }
        if (d9.u.a(objD2) != null) {
            objD2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
    }
}
