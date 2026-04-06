package androidx.compose.runtime.tooling;

import d9.g;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.s;
import m9.c;
import s9.a;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ComposeStackTraceKt {
    private static final boolean IncludeDebugInfo = false;
    private static final String RuntimePackageHash = "9igjgp";

    /* JADX WARN: Removed duplicated region for block: B:13:0x003a A[PHI: r10
  0x003a: PHI (r10v1 java.lang.String) = (r10v0 java.lang.String), (r10v17 java.lang.String) binds: [B:5:0x0027, B:10:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void appendStackTrace(java.lang.StringBuilder r13, java.util.List<androidx.compose.runtime.tooling.ComposeStackTraceFrame> r14) {
        /*
            Method dump skipped, instruction units count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.tooling.ComposeStackTraceKt.appendStackTrace(java.lang.StringBuilder, java.util.List):void");
    }

    public static final Throwable attachComposeStackTrace(Throwable th, a aVar) {
        tryAttachComposeStackTrace(th, aVar);
        return th;
    }

    public static final boolean tryAttachComposeStackTrace(Throwable th, a aVar) {
        DiagnosticComposeException diagnosticComposeException;
        s.g(th, "<this>");
        List listB = c.f2651a.b(th);
        boolean z10 = false;
        if (!listB.isEmpty()) {
            Iterator it = listB.iterator();
            while (it.hasNext()) {
                if (((Throwable) it.next()) instanceof DiagnosticComposeException) {
                    return false;
                }
            }
        }
        try {
            List list = (List) aVar.invoke();
            boolean zIsEmpty = list.isEmpty();
            z10 = !zIsEmpty;
            diagnosticComposeException = !zIsEmpty ? new DiagnosticComposeException(list) : null;
        } catch (Throwable th2) {
            diagnosticComposeException = th2;
        }
        if (diagnosticComposeException != null) {
            g.a(th, diagnosticComposeException);
        }
        return z10;
    }
}
