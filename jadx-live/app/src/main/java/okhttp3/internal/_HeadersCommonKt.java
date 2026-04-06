package okhttp3.internal;

import ba.a0;
import d9.q;
import e9.i0;
import e9.p0;
import ea.f0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.s;
import okhttp3.Headers;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class _HeadersCommonKt {
    private static final String charCode(char c) {
        ba.a.a(16);
        String string = Integer.toString(c, 16);
        s.f(string, "toString(...)");
        return string.length() < 2 ? "0".concat(string) : string;
    }

    public static final Headers.Builder commonAdd(Headers.Builder builder, String name, String value) {
        s.g(builder, "<this>");
        s.g(name, "name");
        s.g(value, "value");
        headersCheckName(name);
        headersCheckValue(value, name);
        commonAddLenient(builder, name, value);
        return builder;
    }

    public static final Headers.Builder commonAddAll(Headers.Builder builder, Headers headers) {
        s.g(builder, "<this>");
        s.g(headers, "headers");
        int size = headers.size();
        for (int i10 = 0; i10 < size; i10++) {
            commonAddLenient(builder, headers.name(i10), headers.value(i10));
        }
        return builder;
    }

    public static final Headers.Builder commonAddLenient(Headers.Builder builder, String name, String value) {
        s.g(builder, "<this>");
        s.g(name, "name");
        s.g(value, "value");
        builder.getNamesAndValues$okhttp().add(name);
        builder.getNamesAndValues$okhttp().add(a0.S(value).toString());
        return builder;
    }

    public static final Headers commonBuild(Headers.Builder builder) {
        s.g(builder, "<this>");
        return new Headers((String[]) builder.getNamesAndValues$okhttp().toArray(new String[0]));
    }

    public static final boolean commonEquals(Headers headers, Object obj) {
        s.g(headers, "<this>");
        return (obj instanceof Headers) && Arrays.equals(headers.getNamesAndValues$okhttp(), ((Headers) obj).getNamesAndValues$okhttp());
    }

    public static final String commonGet(Headers.Builder builder, String name) {
        s.g(builder, "<this>");
        s.g(name, "name");
        int size = builder.getNamesAndValues$okhttp().size() - 2;
        int iZ = f0.z(size, 0, -2);
        if (iZ > size) {
            return null;
        }
        while (!name.equalsIgnoreCase(builder.getNamesAndValues$okhttp().get(size))) {
            if (size == iZ) {
                return null;
            }
            size -= 2;
        }
        return builder.getNamesAndValues$okhttp().get(size + 1);
    }

    public static final int commonHashCode(Headers headers) {
        s.g(headers, "<this>");
        return Arrays.hashCode(headers.getNamesAndValues$okhttp());
    }

    public static final String commonHeadersGet(String[] namesAndValues, String name) {
        s.g(namesAndValues, "namesAndValues");
        s.g(name, "name");
        int length = namesAndValues.length - 2;
        int iZ = f0.z(length, 0, -2);
        if (iZ > length) {
            return null;
        }
        while (!name.equalsIgnoreCase(namesAndValues[length])) {
            if (length == iZ) {
                return null;
            }
            length -= 2;
        }
        return namesAndValues[length + 1];
    }

    public static final Headers commonHeadersOf(String... inputNamesAndValues) {
        s.g(inputNamesAndValues, "inputNamesAndValues");
        if (inputNamesAndValues.length % 2 != 0) {
            throw new IllegalArgumentException("Expected alternating header names and values");
        }
        String[] strArr = (String[]) Arrays.copyOf(inputNamesAndValues, inputNamesAndValues.length);
        int length = strArr.length;
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            if (strArr[i11] == null) {
                throw new IllegalArgumentException("Headers cannot be null");
            }
            strArr[i11] = a0.S(inputNamesAndValues[i11]).toString();
        }
        int iZ = f0.z(0, strArr.length - 1, 2);
        if (iZ >= 0) {
            while (true) {
                String str = strArr[i10];
                String str2 = strArr[i10 + 1];
                headersCheckName(str);
                headersCheckValue(str2, str);
                if (i10 == iZ) {
                    break;
                }
                i10 += 2;
            }
        }
        return new Headers(strArr);
    }

    public static final Iterator<q> commonIterator(Headers headers) {
        s.g(headers, "<this>");
        int size = headers.size();
        q[] qVarArr = new q[size];
        for (int i10 = 0; i10 < size; i10++) {
            qVarArr[i10] = new q(headers.name(i10), headers.value(i10));
        }
        return s.l(qVarArr);
    }

    public static final String commonName(Headers headers, int i10) {
        s.g(headers, "<this>");
        String str = (String) e9.a0.E(i10 * 2, headers.getNamesAndValues$okhttp());
        if (str != null) {
            return str;
        }
        throw new IndexOutOfBoundsException(a5.a.i("name[", i10, ']'));
    }

    public static final Headers.Builder commonNewBuilder(Headers headers) {
        s.g(headers, "<this>");
        Headers.Builder builder = new Headers.Builder();
        i0.s(builder.getNamesAndValues$okhttp(), headers.getNamesAndValues$okhttp());
        return builder;
    }

    public static final Headers.Builder commonRemoveAll(Headers.Builder builder, String name) {
        s.g(builder, "<this>");
        s.g(name, "name");
        int i10 = 0;
        while (i10 < builder.getNamesAndValues$okhttp().size()) {
            if (name.equalsIgnoreCase(builder.getNamesAndValues$okhttp().get(i10))) {
                builder.getNamesAndValues$okhttp().remove(i10);
                builder.getNamesAndValues$okhttp().remove(i10);
                i10 -= 2;
            }
            i10 += 2;
        }
        return builder;
    }

    public static final Headers.Builder commonSet(Headers.Builder builder, String name, String value) {
        s.g(builder, "<this>");
        s.g(name, "name");
        s.g(value, "value");
        headersCheckName(name);
        headersCheckValue(value, name);
        builder.removeAll(name);
        commonAddLenient(builder, name, value);
        return builder;
    }

    public static final Headers commonToHeaders(Map<String, String> map) {
        s.g(map, "<this>");
        String[] strArr = new String[map.size() * 2];
        int i10 = 0;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            String string = a0.S(key).toString();
            String string2 = a0.S(value).toString();
            headersCheckName(string);
            headersCheckValue(string2, string);
            strArr[i10] = string;
            strArr[i10 + 1] = string2;
            i10 += 2;
        }
        return new Headers(strArr);
    }

    public static final String commonToString(Headers headers) {
        s.g(headers, "<this>");
        StringBuilder sb = new StringBuilder();
        int size = headers.size();
        for (int i10 = 0; i10 < size; i10++) {
            String strName = headers.name(i10);
            String strValue = headers.value(i10);
            sb.append(strName);
            sb.append(": ");
            if (_UtilCommonKt.isSensitiveHeader(strName)) {
                strValue = "██";
            }
            sb.append(strValue);
            sb.append("\n");
        }
        return sb.toString();
    }

    public static final String commonValue(Headers headers, int i10) {
        s.g(headers, "<this>");
        String str = (String) e9.a0.E((i10 * 2) + 1, headers.getNamesAndValues$okhttp());
        if (str != null) {
            return str;
        }
        throw new IndexOutOfBoundsException(a5.a.i("value[", i10, ']'));
    }

    public static final List<String> commonValues(Headers headers, String name) {
        s.g(headers, "<this>");
        s.g(name, "name");
        int size = headers.size();
        List<String> listUnmodifiableList = null;
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < size; i10++) {
            if (name.equalsIgnoreCase(headers.name(i10))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(headers.value(i10));
            }
        }
        if (arrayList != null) {
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
            s.f(listUnmodifiableList, "unmodifiableList(...)");
        }
        return listUnmodifiableList == null ? p0.f1915j : listUnmodifiableList;
    }

    public static final void headersCheckName(String name) {
        s.g(name, "name");
        if (name.length() <= 0) {
            throw new IllegalArgumentException("name is empty");
        }
        int length = name.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = name.charAt(i10);
            if ('!' > cCharAt || cCharAt >= 127) {
                throw new IllegalArgumentException(("Unexpected char 0x" + charCode(cCharAt) + " at " + i10 + " in header name: " + name).toString());
            }
        }
    }

    public static final void headersCheckValue(String value, String name) {
        s.g(value, "value");
        s.g(name, "name");
        int length = value.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = value.charAt(i10);
            if (cCharAt != '\t' && (' ' > cCharAt || cCharAt >= 127)) {
                StringBuilder sb = new StringBuilder("Unexpected char 0x");
                sb.append(charCode(cCharAt));
                sb.append(" at ");
                sb.append(i10);
                sb.append(" in ");
                sb.append(name);
                sb.append(" value");
                sb.append(_UtilCommonKt.isSensitiveHeader(name) ? "" : ": ".concat(value));
                throw new IllegalArgumentException(sb.toString().toString());
            }
        }
    }
}
