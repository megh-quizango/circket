package l0;

import android.util.Log;
import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class e0 extends Exception {
    public static final StackTraceElement[] o = new StackTraceElement[0];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f2493j;
    public j0.g k;
    public j0.a l;
    public Class m;
    public final String n;

    public e0(String str) {
        this(str, (List<Throwable>) Collections.EMPTY_LIST);
    }

    public static void a(Throwable th, ArrayList arrayList) {
        if (th instanceof e0) {
            Iterator it = ((e0) th).f2493j.iterator();
            while (it.hasNext()) {
                a((Throwable) it.next(), arrayList);
            }
        } else if (th != null) {
            arrayList.add(th);
        }
    }

    public static void b(List list, d0 d0Var) throws IOException {
        int size = list.size();
        int i10 = 0;
        while (i10 < size) {
            d0Var.append("Cause (");
            int i11 = i10 + 1;
            d0Var.append(String.valueOf(i11));
            d0Var.append(" of ");
            d0Var.append(String.valueOf(size));
            d0Var.append("): ");
            Throwable th = (Throwable) list.get(i10);
            if (th instanceof e0) {
                ((e0) th).e(d0Var);
            } else {
                c(th, d0Var);
            }
            i10 = i11;
        }
    }

    public static void c(Throwable th, Appendable appendable) {
        try {
            appendable.append(th.getClass().toString()).append(": ").append(th.getMessage()).append('\n');
        } catch (IOException unused) {
            throw new RuntimeException(th);
        }
    }

    public final void d() {
        ArrayList arrayList = new ArrayList();
        a(this, arrayList);
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            StringBuilder sb = new StringBuilder("Root cause (");
            int i11 = i10 + 1;
            sb.append(i11);
            sb.append(" of ");
            sb.append(size);
            sb.append(")");
            Log.i("Glide", sb.toString(), (Throwable) arrayList.get(i10));
            i10 = i11;
        }
    }

    public final void e(Appendable appendable) {
        c(this, appendable);
        try {
            b(this.f2493j, new d0(appendable));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        return this;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder(71);
        sb.append(this.n);
        String str3 = "";
        if (this.m != null) {
            str = ", " + this.m;
        } else {
            str = "";
        }
        sb.append(str);
        if (this.l != null) {
            str2 = ", " + this.l;
        } else {
            str2 = "";
        }
        sb.append(str2);
        if (this.k != null) {
            str3 = ", " + this.k;
        }
        sb.append(str3);
        ArrayList arrayList = new ArrayList();
        a(this, arrayList);
        if (arrayList.isEmpty()) {
            return sb.toString();
        }
        if (arrayList.size() == 1) {
            sb.append("\nThere was 1 root cause:");
        } else {
            sb.append("\nThere were ");
            sb.append(arrayList.size());
            sb.append(" root causes:");
        }
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            Throwable th = (Throwable) obj;
            sb.append('\n');
            sb.append(th.getClass().getName());
            sb.append('(');
            sb.append(th.getMessage());
            sb.append(')');
        }
        sb.append("\n call GlideException#logRootCauses(String) for more detail");
        return sb.toString();
    }

    @Override // java.lang.Throwable
    public final void printStackTrace() {
        e(System.err);
    }

    public e0(String str, Throwable th) {
        this(str, (List<Throwable>) Collections.singletonList(th));
    }

    public e0(String str, List<Throwable> list) {
        this.n = str;
        setStackTrace(o);
        this.f2493j = list;
    }

    @Override // java.lang.Throwable
    public final void printStackTrace(PrintStream printStream) {
        e(printStream);
    }

    @Override // java.lang.Throwable
    public final void printStackTrace(PrintWriter printWriter) {
        e(printWriter);
    }
}
