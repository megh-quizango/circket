package okhttp3.internal.publicsuffix;

import aa.d;
import aa.h;
import aa.t;
import androidx.compose.foundation.b;
import androidx.webkit.ProxyConfig;
import ba.a0;
import ba.c;
import e9.c0;
import e9.d0;
import e9.l0;
import e9.m0;
import e9.p0;
import java.net.IDN;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;
import okhttp3.internal._UtilCommonKt;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class PublicSuffixDatabase {
    private static final char EXCEPTION_MARKER = '!';
    private final PublicSuffixList publicSuffixList;
    public static final Companion Companion = new Companion(null);
    private static final ByteString WILDCARD_LABEL = ByteString.Companion.of(42);
    private static final List<String> PREVAILING_RULE = c0.c(ProxyConfig.MATCH_ALL_SCHEMES);
    private static PublicSuffixDatabase instance = new PublicSuffixDatabase(PublicSuffixList_androidKt.getDefault(PublicSuffixList.Companion));

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String binarySearch(ByteString byteString, ByteString[] byteStringArr, int i10) {
            int i11;
            int iAnd;
            boolean z10;
            int iAnd2;
            int size = byteString.size();
            int i12 = 0;
            while (i12 < size) {
                int i13 = (i12 + size) / 2;
                while (i13 > -1 && byteString.getByte(i13) != 10) {
                    i13--;
                }
                int i14 = i13 + 1;
                int i15 = 1;
                while (true) {
                    i11 = i14 + i15;
                    if (byteString.getByte(i11) == 10) {
                        break;
                    }
                    i15++;
                }
                int i16 = i11 - i14;
                int i17 = i10;
                boolean z11 = false;
                int i18 = 0;
                int i19 = 0;
                while (true) {
                    if (z11) {
                        iAnd = 46;
                        z10 = false;
                    } else {
                        boolean z12 = z11;
                        iAnd = _UtilCommonKt.and(byteStringArr[i17].getByte(i18), 255);
                        z10 = z12;
                    }
                    iAnd2 = iAnd - _UtilCommonKt.and(byteString.getByte(i14 + i19), 255);
                    if (iAnd2 != 0) {
                        break;
                    }
                    i19++;
                    i18++;
                    if (i19 == i16) {
                        break;
                    }
                    if (byteStringArr[i17].size() != i18) {
                        z11 = z10;
                    } else {
                        if (i17 == byteStringArr.length - 1) {
                            break;
                        }
                        i17++;
                        z11 = true;
                        i18 = -1;
                    }
                }
                if (iAnd2 >= 0) {
                    if (iAnd2 <= 0) {
                        int i20 = i16 - i19;
                        int size2 = byteStringArr[i17].size() - i18;
                        int length = byteStringArr.length;
                        for (int i21 = i17 + 1; i21 < length; i21++) {
                            size2 += byteStringArr[i21].size();
                        }
                        if (size2 >= i20) {
                            if (size2 <= i20) {
                                return byteString.substring(i14, i16 + i14).string(c.f904a);
                            }
                        }
                    }
                    i12 = i11 + 1;
                }
                size = i13;
            }
            return null;
        }

        public final PublicSuffixDatabase get() {
            return PublicSuffixDatabase.instance;
        }

        public final void resetForTests$okhttp() {
            PublicSuffixDatabase.instance = new PublicSuffixDatabase(PublicSuffixList_androidKt.getDefault(PublicSuffixList.Companion));
        }

        private Companion() {
        }
    }

    public PublicSuffixDatabase(PublicSuffixList publicSuffixList) {
        s.g(publicSuffixList, "publicSuffixList");
        this.publicSuffixList = publicSuffixList;
    }

    private final List<String> findMatchingRule(List<String> list) {
        String str;
        String strBinarySearch;
        String strBinarySearch2;
        this.publicSuffixList.ensureLoaded();
        int size = list.size();
        ByteString[] byteStringArr = new ByteString[size];
        for (int i10 = 0; i10 < size; i10++) {
            byteStringArr[i10] = ByteString.Companion.encodeUtf8(list.get(i10));
        }
        int i11 = 0;
        while (true) {
            str = null;
            if (i11 >= size) {
                strBinarySearch = null;
                break;
            }
            strBinarySearch = Companion.binarySearch(this.publicSuffixList.getBytes(), byteStringArr, i11);
            if (strBinarySearch != null) {
                break;
            }
            i11++;
        }
        if (size > 1) {
            ByteString[] byteStringArr2 = (ByteString[]) byteStringArr.clone();
            int length = byteStringArr2.length - 1;
            for (int i12 = 0; i12 < length; i12++) {
                byteStringArr2[i12] = WILDCARD_LABEL;
                strBinarySearch2 = Companion.binarySearch(this.publicSuffixList.getBytes(), byteStringArr2, i12);
                if (strBinarySearch2 != null) {
                    break;
                }
            }
            strBinarySearch2 = null;
        } else {
            strBinarySearch2 = null;
        }
        if (strBinarySearch2 != null) {
            int i13 = size - 1;
            int i14 = 0;
            while (true) {
                if (i14 >= i13) {
                    break;
                }
                String strBinarySearch3 = Companion.binarySearch(this.publicSuffixList.getExceptionBytes(), byteStringArr, i14);
                if (strBinarySearch3 != null) {
                    str = strBinarySearch3;
                    break;
                }
                i14++;
            }
        }
        if (str != null) {
            return a0.N("!".concat(str), new char[]{'.'});
        }
        if (strBinarySearch == null && strBinarySearch2 == null) {
            return PREVAILING_RULE;
        }
        List<String> listN = p0.f1915j;
        List<String> listN2 = strBinarySearch != null ? a0.N(strBinarySearch, new char[]{'.'}) : listN;
        if (strBinarySearch2 != null) {
            listN = a0.N(strBinarySearch2, new char[]{'.'});
        }
        return listN2.size() > listN.size() ? listN2 : listN;
    }

    private final List<String> splitDomain(String str) {
        int i10 = 0;
        List<String> listN = a0.N(str, new char[]{'.'});
        if (!s.b(m0.H(listN), "")) {
            return listN;
        }
        int size = listN.size() - 1;
        if (size < 0) {
            size = 0;
        }
        if (size < 0) {
            throw new IllegalArgumentException(b.p(size, "Requested element count ", " is less than zero.").toString());
        }
        if (size == 0) {
            return p0.f1915j;
        }
        if (size >= listN.size()) {
            return m0.S(listN);
        }
        if (size == 1) {
            return c0.c(m0.B(listN));
        }
        ArrayList arrayList = new ArrayList(size);
        Iterator<T> it = listN.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
            i10++;
            if (i10 == size) {
                break;
            }
        }
        return d0.k(arrayList);
    }

    public final String getEffectiveTldPlusOne(String domain) {
        int size;
        int size2;
        s.g(domain, "domain");
        String unicode = IDN.toUnicode(domain);
        s.d(unicode);
        List<String> listSplitDomain = splitDomain(unicode);
        List<String> listFindMatchingRule = findMatchingRule(listSplitDomain);
        if (listSplitDomain.size() == listFindMatchingRule.size() && listFindMatchingRule.get(0).charAt(0) != '!') {
            return null;
        }
        if (listFindMatchingRule.get(0).charAt(0) == '!') {
            size = listSplitDomain.size();
            size2 = listFindMatchingRule.size();
        } else {
            size = listSplitDomain.size();
            size2 = listFindMatchingRule.size() + 1;
        }
        int i10 = size - size2;
        List<String> listSplitDomain2 = splitDomain(domain);
        s.g(listSplitDomain2, "<this>");
        h l0Var = new l0(listSplitDomain2);
        if (i10 < 0) {
            throw new IllegalArgumentException(b.p(i10, "Requested element count ", " is less than zero.").toString());
        }
        if (i10 != 0) {
            l0Var = l0Var instanceof d ? ((d) l0Var).a(i10) : new aa.c(l0Var, i10);
        }
        return t.b(l0Var, ".");
    }
}
