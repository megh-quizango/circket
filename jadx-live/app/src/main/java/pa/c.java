package pa;

import e9.c0;
import java.util.List;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends h {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f2894j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(List<String> missingFields, String str, Throwable th) {
        super(str, th);
        s.g(missingFields, "missingFields");
        this.f2894j = missingFields;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public c(List<String> missingFields, String serialName) {
        String strO;
        s.g(missingFields, "missingFields");
        s.g(serialName, "serialName");
        if (missingFields.size() == 1) {
            strO = androidx.compose.ui.graphics.vector.a.o(new StringBuilder("Field '"), missingFields.get(0), "' is required for type with serial name '", serialName, "', but it was missing");
        } else {
            strO = "Fields " + missingFields + " are required for type with serial name '" + serialName + "', but they were missing";
        }
        this(missingFields, strO, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(String missingField, String serialName) {
        this(c0.c(missingField), androidx.compose.ui.graphics.vector.a.l("Field '", missingField, "' is required for type with serial name '", serialName, "', but it was missing"), null);
        s.g(missingField, "missingField");
        s.g(serialName, "serialName");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(String missingField) {
        this(c0.c(missingField), a5.a.k("Field '", missingField, "' is required, but it was missing"), null);
        s.g(missingField, "missingField");
    }
}
