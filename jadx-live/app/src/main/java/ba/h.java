package ba;

import ea.f0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class h {
    public static final b d = new b(null);
    public static final h e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f908a;
    public final a b;
    public final c c;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a {
        public static final C0134a g = new C0134a(null);
        public static final a h = new a(Integer.MAX_VALUE, Integer.MAX_VALUE, "  ", "", "", "");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f909a;
        public final int b;
        public final String c;
        public final String d;
        public final String e;
        public final String f;

        /* JADX INFO: renamed from: ba.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        public static final class C0134a {
            public C0134a(kotlin.jvm.internal.k kVar) {
            }
        }

        public a(int i10, int i11, String groupSeparator, String byteSeparator, String bytePrefix, String byteSuffix) {
            kotlin.jvm.internal.s.g(groupSeparator, "groupSeparator");
            kotlin.jvm.internal.s.g(byteSeparator, "byteSeparator");
            kotlin.jvm.internal.s.g(bytePrefix, "bytePrefix");
            kotlin.jvm.internal.s.g(byteSuffix, "byteSuffix");
            this.f909a = i10;
            this.b = i11;
            this.c = groupSeparator;
            this.d = byteSeparator;
            this.e = bytePrefix;
            this.f = byteSuffix;
            if (bytePrefix.length() == 0 && byteSuffix.length() == 0) {
                byteSeparator.length();
            }
            if (f0.d(groupSeparator) || f0.d(byteSeparator) || f0.d(bytePrefix)) {
                return;
            }
            f0.d(byteSuffix);
        }

        public final void a(StringBuilder sb, String str) {
            sb.append(str);
            sb.append("bytesPerLine = ");
            sb.append(this.f909a);
            sb.append(",");
            sb.append('\n');
            sb.append(str);
            sb.append("bytesPerGroup = ");
            sb.append(this.b);
            sb.append(",");
            sb.append('\n');
            sb.append(str);
            sb.append("groupSeparator = \"");
            sb.append(this.c);
            sb.append("\",");
            sb.append('\n');
            sb.append(str);
            sb.append("byteSeparator = \"");
            sb.append(this.d);
            sb.append("\",");
            sb.append('\n');
            sb.append(str);
            sb.append("bytePrefix = \"");
            sb.append(this.e);
            sb.append("\",");
            sb.append('\n');
            sb.append(str);
            sb.append("byteSuffix = \"");
            sb.append(this.f);
            sb.append("\"");
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("BytesHexFormat(\n");
            a(sb, "    ");
            sb.append('\n');
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class b {
        public b(kotlin.jvm.internal.k kVar) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class c {
        public static final a g = new a(null);
        public static final c h = new c("", "", false, 1);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f910a;
        public final String b;
        public final boolean c;
        public final int d;
        public final boolean e;
        public final boolean f;

        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        public static final class a {
            public a(kotlin.jvm.internal.k kVar) {
            }
        }

        public c(String prefix, String suffix, boolean z10, int i10) {
            kotlin.jvm.internal.s.g(prefix, "prefix");
            kotlin.jvm.internal.s.g(suffix, "suffix");
            this.f910a = prefix;
            this.b = suffix;
            this.c = z10;
            this.d = i10;
            this.e = prefix.length() == 0 && suffix.length() == 0;
            this.f = f0.d(prefix) || f0.d(suffix);
        }

        public final void a(StringBuilder sb, String str) {
            sb.append(str);
            sb.append("prefix = \"");
            sb.append(this.f910a);
            sb.append("\",");
            sb.append('\n');
            sb.append(str);
            sb.append("suffix = \"");
            sb.append(this.b);
            sb.append("\",");
            sb.append('\n');
            sb.append(str);
            sb.append("removeLeadingZeros = ");
            sb.append(this.c);
            sb.append(',');
            sb.append('\n');
            sb.append(str);
            sb.append("minLength = ");
            sb.append(this.d);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("NumberHexFormat(\n");
            a(sb, "    ");
            sb.append('\n');
            sb.append(")");
            return sb.toString();
        }
    }

    static {
        a.C0134a c0134a = a.g;
        c0134a.getClass();
        a aVar = a.h;
        c.a aVar2 = c.g;
        aVar2.getClass();
        c cVar = c.h;
        e = new h(false, aVar, cVar);
        c0134a.getClass();
        aVar2.getClass();
        new h(true, aVar, cVar);
    }

    public h(boolean z10, a bytes, c number) {
        kotlin.jvm.internal.s.g(bytes, "bytes");
        kotlin.jvm.internal.s.g(number, "number");
        this.f908a = z10;
        this.b = bytes;
        this.c = number;
    }

    public final String toString() {
        StringBuilder sbY = androidx.compose.foundation.b.y("HexFormat(\n    upperCase = ");
        sbY.append(this.f908a);
        sbY.append(",\n    bytes = BytesHexFormat(\n");
        this.b.a(sbY, "        ");
        sbY.append('\n');
        sbY.append("    ),");
        sbY.append('\n');
        sbY.append("    number = NumberHexFormat(");
        sbY.append('\n');
        this.c.a(sbY, "        ");
        sbY.append('\n');
        sbY.append("    )");
        sbY.append('\n');
        sbY.append(")");
        return sbY.toString();
    }
}
