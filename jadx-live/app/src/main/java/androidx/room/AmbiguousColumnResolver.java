package androidx.room;

import androidx.annotation.RestrictTo;
import d9.r0;
import e9.c0;
import e9.e0;
import e9.i0;
import e9.i1;
import e9.m0;
import e9.p0;
import f9.b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l0;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class AmbiguousColumnResolver {
    public static final AmbiguousColumnResolver INSTANCE = new AmbiguousColumnResolver();

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Match {
        private final List<Integer> resultIndices;
        private final y9.f resultRange;

        public Match(y9.f resultRange, List<Integer> resultIndices) {
            s.g(resultRange, "resultRange");
            s.g(resultIndices, "resultIndices");
            this.resultRange = resultRange;
            this.resultIndices = resultIndices;
        }

        public final List<Integer> getResultIndices() {
            return this.resultIndices;
        }

        public final y9.f getResultRange() {
            return this.resultRange;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class ResultColumn {
        private final int index;
        private final String name;

        public ResultColumn(String name, int i10) {
            s.g(name, "name");
            this.name = name;
            this.index = i10;
        }

        public static /* synthetic */ ResultColumn copy$default(ResultColumn resultColumn, String str, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = resultColumn.name;
            }
            if ((i11 & 2) != 0) {
                i10 = resultColumn.index;
            }
            return resultColumn.copy(str, i10);
        }

        public final String component1() {
            return this.name;
        }

        public final int component2() {
            return this.index;
        }

        public final ResultColumn copy(String name, int i10) {
            s.g(name, "name");
            return new ResultColumn(name, i10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ResultColumn)) {
                return false;
            }
            ResultColumn resultColumn = (ResultColumn) obj;
            return s.b(this.name, resultColumn.name) && this.index == resultColumn.index;
        }

        public final int getIndex() {
            return this.index;
        }

        public final String getName() {
            return this.name;
        }

        public int hashCode() {
            return Integer.hashCode(this.index) + (this.name.hashCode() * 31);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("ResultColumn(name=");
            sb.append(this.name);
            sb.append(", index=");
            return a5.a.m(sb, this.index, ')');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Solution implements Comparable<Solution> {
        public static final Companion Companion = new Companion(null);
        private static final Solution NO_SOLUTION = new Solution(p0.f1915j, Integer.MAX_VALUE, Integer.MAX_VALUE);
        private final int coverageOffset;
        private final List<Match> matches;
        private final int overlaps;

        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        public static final class Companion {
            public /* synthetic */ Companion(k kVar) {
                this();
            }

            public final Solution build(List<Match> matches) {
                s.g(matches, "matches");
                int i10 = 0;
                int size = 0;
                for (Match match : matches) {
                    size += ((match.getResultRange().k - match.getResultRange().f4030j) + 1) - match.getResultIndices().size();
                }
                Iterator<T> it = matches.iterator();
                if (!it.hasNext()) {
                    throw new NoSuchElementException();
                }
                int i11 = ((Match) it.next()).getResultRange().f4030j;
                while (it.hasNext()) {
                    int i12 = ((Match) it.next()).getResultRange().f4030j;
                    if (i11 > i12) {
                        i11 = i12;
                    }
                }
                Iterator<T> it2 = matches.iterator();
                if (!it2.hasNext()) {
                    throw new NoSuchElementException();
                }
                int i13 = ((Match) it2.next()).getResultRange().k;
                while (it2.hasNext()) {
                    int i14 = ((Match) it2.next()).getResultRange().k;
                    if (i13 < i14) {
                        i13 = i14;
                    }
                }
                Iterable fVar = new y9.f(i11, i13);
                if (!(fVar instanceof Collection) || !((Collection) fVar).isEmpty()) {
                    y9.e it3 = fVar.iterator();
                    int i15 = 0;
                    while (it3.l) {
                        int iNextInt = it3.nextInt();
                        Iterator<T> it4 = matches.iterator();
                        int i16 = 0;
                        while (true) {
                            if (!it4.hasNext()) {
                                break;
                            }
                            if (((Match) it4.next()).getResultRange().b(iNextInt)) {
                                i16++;
                            }
                            if (i16 > 1) {
                                i15++;
                                if (i15 < 0) {
                                    throw new ArithmeticException("Count overflow has happened.");
                                }
                            }
                        }
                    }
                    i10 = i15;
                }
                return new Solution(matches, size, i10);
            }

            public final Solution getNO_SOLUTION() {
                return Solution.NO_SOLUTION;
            }

            private Companion() {
            }
        }

        public Solution(List<Match> matches, int i10, int i11) {
            s.g(matches, "matches");
            this.matches = matches;
            this.coverageOffset = i10;
            this.overlaps = i11;
        }

        public final int getCoverageOffset() {
            return this.coverageOffset;
        }

        public final List<Match> getMatches() {
            return this.matches;
        }

        public final int getOverlaps() {
            return this.overlaps;
        }

        @Override // java.lang.Comparable
        public int compareTo(Solution other) {
            s.g(other, "other");
            int i10 = s.i(this.overlaps, other.overlaps);
            return i10 != 0 ? i10 : s.i(this.coverageOffset, other.coverageOffset);
        }
    }

    /* JADX INFO: renamed from: androidx.room.AmbiguousColumnResolver$resolve$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass4 extends t implements s9.c {
        final /* synthetic */ l0 $bestSolution;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(l0 l0Var) {
            super(1);
            this.$bestSolution = l0Var;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((List<Match>) obj);
            return r0.f1833a;
        }

        public final void invoke(List<Match> it) {
            s.g(it, "it");
            Solution solutionBuild = Solution.Companion.build(it);
            if (solutionBuild.compareTo((Solution) this.$bestSolution.f2480j) < 0) {
                this.$bestSolution.f2480j = solutionBuild;
            }
        }
    }

    private AmbiguousColumnResolver() {
    }

    private final <T> void dfs(List<? extends List<? extends T>> list, List<T> list2, int i10, s9.c cVar) {
        if (i10 == list.size()) {
            cVar.invoke(m0.S(list2));
            return;
        }
        Iterator<T> it = list.get(i10).iterator();
        while (it.hasNext()) {
            list2.add(it.next());
            INSTANCE.dfs(list, list2, i10 + 1, cVar);
            i0.y(list2);
        }
    }

    public static /* synthetic */ void dfs$default(AmbiguousColumnResolver ambiguousColumnResolver, List list, List list2, int i10, s9.c cVar, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            list2 = new ArrayList();
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        ambiguousColumnResolver.dfs(list, list2, i10, cVar);
    }

    private final void rabinKarpSearch(List<ResultColumn> list, String[] strArr, s9.f fVar) {
        int i10 = 0;
        int iHashCode = 0;
        for (String str : strArr) {
            iHashCode += str.hashCode();
        }
        int length = strArr.length;
        Iterator<T> it = list.subList(0, length).iterator();
        int iHashCode2 = 0;
        while (it.hasNext()) {
            iHashCode2 += ((ResultColumn) it.next()).getName().hashCode();
        }
        while (true) {
            if (iHashCode == iHashCode2) {
                fVar.invoke(Integer.valueOf(i10), Integer.valueOf(length), list.subList(i10, length));
            }
            int i11 = i10 + 1;
            int i12 = length + 1;
            if (i12 > list.size()) {
                return;
            }
            iHashCode2 = (iHashCode2 - list.get(i10).getName().hashCode()) + list.get(length).getName().hashCode();
            i10 = i11;
            length = i12;
        }
    }

    public static final int[][] resolve(String[] resultColumns, String[][] mappings) {
        s.g(resultColumns, "resultColumns");
        s.g(mappings, "mappings");
        int length = resultColumns.length;
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            String strSubstring = resultColumns[i11];
            if (strSubstring.charAt(0) == '`' && strSubstring.charAt(strSubstring.length() - 1) == '`') {
                strSubstring = strSubstring.substring(1, strSubstring.length() - 1);
                s.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            }
            Locale US = Locale.US;
            s.f(US, "US");
            String lowerCase = strSubstring.toLowerCase(US);
            s.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            resultColumns[i11] = lowerCase;
        }
        int length2 = mappings.length;
        for (int i12 = 0; i12 < length2; i12++) {
            int length3 = mappings[i12].length;
            for (int i13 = 0; i13 < length3; i13++) {
                String[] strArr = mappings[i12];
                String str = strArr[i13];
                Locale US2 = Locale.US;
                s.f(US2, "US");
                String lowerCase2 = str.toLowerCase(US2);
                s.f(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
                strArr[i13] = lowerCase2;
            }
        }
        f9.g gVar = new f9.g();
        for (String[] strArr2 : mappings) {
            i0.s(gVar, strArr2);
        }
        f9.g gVarA = i1.a(gVar);
        f9.b bVarB = c0.b();
        int length4 = resultColumns.length;
        int i14 = 0;
        int i15 = 0;
        while (i14 < length4) {
            String str2 = resultColumns[i14];
            int i16 = i15 + 1;
            if (gVarA.f2039j.containsKey(str2)) {
                bVarB.add(new ResultColumn(str2, i15));
            }
            i14++;
            i15 = i16;
        }
        f9.b bVarA = c0.a(bVarB);
        int length5 = mappings.length;
        ArrayList arrayList = new ArrayList(length5);
        for (int i17 = 0; i17 < length5; i17++) {
            arrayList.add(new ArrayList());
        }
        int length6 = mappings.length;
        int i18 = 0;
        int i19 = 0;
        while (i18 < length6) {
            String[] strArr3 = mappings[i18];
            int i20 = i19 + 1;
            INSTANCE.rabinKarpSearch(bVarA, strArr3, new AmbiguousColumnResolver$resolve$1$1(strArr3, arrayList, i19));
            if (((List) arrayList.get(i19)).isEmpty()) {
                ArrayList arrayList2 = new ArrayList(strArr3.length);
                int length7 = strArr3.length;
                int i21 = i10;
                while (i21 < length7) {
                    String str3 = strArr3[i21];
                    f9.b bVarB2 = c0.b();
                    ListIterator listIterator = bVarA.listIterator(i10);
                    while (true) {
                        b.c cVar = (b.c) listIterator;
                        if (!cVar.hasNext()) {
                            break;
                        }
                        ResultColumn resultColumn = (ResultColumn) cVar.next();
                        if (s.b(str3, resultColumn.getName())) {
                            bVarB2.add(Integer.valueOf(resultColumn.getIndex()));
                        }
                    }
                    f9.b bVarA2 = c0.a(bVarB2);
                    if (bVarA2.isEmpty()) {
                        throw new IllegalStateException(a5.a.k("Column ", str3, " not found in result").toString());
                    }
                    arrayList2.add(bVarA2);
                    i21++;
                    i10 = 0;
                }
                dfs$default(INSTANCE, arrayList2, null, 0, new AmbiguousColumnResolver$resolve$1$2(arrayList, i19), 6, null);
            }
            i18++;
            i19 = i20;
            i10 = 0;
        }
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i22 = 0;
            while (i22 < size) {
                Object obj = arrayList.get(i22);
                i22++;
                if (((List) obj).isEmpty()) {
                    throw new IllegalStateException("Failed to find matches for all mappings");
                }
            }
        }
        l0 l0Var = new l0();
        l0Var.f2480j = Solution.Companion.getNO_SOLUTION();
        dfs$default(INSTANCE, arrayList, null, 0, new AnonymousClass4(l0Var), 6, null);
        List<Match> matches = ((Solution) l0Var.f2480j).getMatches();
        ArrayList arrayList3 = new ArrayList(e0.n(matches, 10));
        Iterator<T> it = matches.iterator();
        while (it.hasNext()) {
            arrayList3.add(m0.R(((Match) it.next()).getResultIndices()));
        }
        Object[] array = arrayList3.toArray(new int[0][]);
        s.e(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        return (int[][]) array;
    }
}
