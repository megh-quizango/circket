package androidx.compose.ui.text.style;

import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.Stable;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
@Immutable
public final class LineBreak {
    public static final Companion Companion = new Companion(null);
    private static final int Heading;
    private static final int Paragraph;
    private static final int Simple;
    private static final int Unspecified;
    private final int mask;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        @Stable
        /* JADX INFO: renamed from: getHeading-rAG3T2k$annotations, reason: not valid java name */
        public static /* synthetic */ void m6637getHeadingrAG3T2k$annotations() {
        }

        @Stable
        /* JADX INFO: renamed from: getParagraph-rAG3T2k$annotations, reason: not valid java name */
        public static /* synthetic */ void m6638getParagraphrAG3T2k$annotations() {
        }

        @Stable
        /* JADX INFO: renamed from: getSimple-rAG3T2k$annotations, reason: not valid java name */
        public static /* synthetic */ void m6639getSimplerAG3T2k$annotations() {
        }

        @Stable
        /* JADX INFO: renamed from: getUnspecified-rAG3T2k$annotations, reason: not valid java name */
        public static /* synthetic */ void m6640getUnspecifiedrAG3T2k$annotations() {
        }

        /* JADX INFO: renamed from: getHeading-rAG3T2k, reason: not valid java name */
        public final int m6641getHeadingrAG3T2k() {
            return LineBreak.Heading;
        }

        /* JADX INFO: renamed from: getParagraph-rAG3T2k, reason: not valid java name */
        public final int m6642getParagraphrAG3T2k() {
            return LineBreak.Paragraph;
        }

        /* JADX INFO: renamed from: getSimple-rAG3T2k, reason: not valid java name */
        public final int m6643getSimplerAG3T2k() {
            return LineBreak.Simple;
        }

        /* JADX INFO: renamed from: getUnspecified-rAG3T2k, reason: not valid java name */
        public final int m6644getUnspecifiedrAG3T2k() {
            return LineBreak.Unspecified;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Strategy {
        private final int value;
        public static final Companion Companion = new Companion(null);
        private static final int Simple = m6646constructorimpl(1);
        private static final int HighQuality = m6646constructorimpl(2);
        private static final int Balanced = m6646constructorimpl(3);
        private static final int Unspecified = m6646constructorimpl(0);

        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        public static final class Companion {
            public /* synthetic */ Companion(k kVar) {
                this();
            }

            /* JADX INFO: renamed from: getBalanced-fcGXIks, reason: not valid java name */
            public final int m6652getBalancedfcGXIks() {
                return Strategy.Balanced;
            }

            /* JADX INFO: renamed from: getHighQuality-fcGXIks, reason: not valid java name */
            public final int m6653getHighQualityfcGXIks() {
                return Strategy.HighQuality;
            }

            /* JADX INFO: renamed from: getSimple-fcGXIks, reason: not valid java name */
            public final int m6654getSimplefcGXIks() {
                return Strategy.Simple;
            }

            /* JADX INFO: renamed from: getUnspecified-fcGXIks, reason: not valid java name */
            public final int m6655getUnspecifiedfcGXIks() {
                return Strategy.Unspecified;
            }

            private Companion() {
            }
        }

        private /* synthetic */ Strategy(int i10) {
            this.value = i10;
        }

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ Strategy m6645boximpl(int i10) {
            return new Strategy(i10);
        }

        /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
        public static int m6646constructorimpl(int i10) {
            return i10;
        }

        /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
        public static boolean m6647equalsimpl(int i10, Object obj) {
            return (obj instanceof Strategy) && i10 == ((Strategy) obj).m6651unboximpl();
        }

        /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m6648equalsimpl0(int i10, int i11) {
            return i10 == i11;
        }

        /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
        public static int m6649hashCodeimpl(int i10) {
            return Integer.hashCode(i10);
        }

        /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
        public static String m6650toStringimpl(int i10) {
            return m6648equalsimpl0(i10, Simple) ? "Strategy.Simple" : m6648equalsimpl0(i10, HighQuality) ? "Strategy.HighQuality" : m6648equalsimpl0(i10, Balanced) ? "Strategy.Balanced" : m6648equalsimpl0(i10, Unspecified) ? "Strategy.Unspecified" : "Invalid";
        }

        public boolean equals(Object obj) {
            return m6647equalsimpl(this.value, obj);
        }

        public int hashCode() {
            return m6649hashCodeimpl(this.value);
        }

        public String toString() {
            return m6650toStringimpl(this.value);
        }

        /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ int m6651unboximpl() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Strictness {
        public static final Companion Companion = new Companion(null);
        private static final int Default = m6657constructorimpl(1);
        private static final int Loose = m6657constructorimpl(2);
        private static final int Normal = m6657constructorimpl(3);
        private static final int Strict = m6657constructorimpl(4);
        private static final int Unspecified = m6657constructorimpl(0);
        private final int value;

        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        public static final class Companion {
            public /* synthetic */ Companion(k kVar) {
                this();
            }

            /* JADX INFO: renamed from: getDefault-usljTpc, reason: not valid java name */
            public final int m6663getDefaultusljTpc() {
                return Strictness.Default;
            }

            /* JADX INFO: renamed from: getLoose-usljTpc, reason: not valid java name */
            public final int m6664getLooseusljTpc() {
                return Strictness.Loose;
            }

            /* JADX INFO: renamed from: getNormal-usljTpc, reason: not valid java name */
            public final int m6665getNormalusljTpc() {
                return Strictness.Normal;
            }

            /* JADX INFO: renamed from: getStrict-usljTpc, reason: not valid java name */
            public final int m6666getStrictusljTpc() {
                return Strictness.Strict;
            }

            /* JADX INFO: renamed from: getUnspecified-usljTpc, reason: not valid java name */
            public final int m6667getUnspecifiedusljTpc() {
                return Strictness.Unspecified;
            }

            private Companion() {
            }
        }

        private /* synthetic */ Strictness(int i10) {
            this.value = i10;
        }

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ Strictness m6656boximpl(int i10) {
            return new Strictness(i10);
        }

        /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
        public static int m6657constructorimpl(int i10) {
            return i10;
        }

        /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
        public static boolean m6658equalsimpl(int i10, Object obj) {
            return (obj instanceof Strictness) && i10 == ((Strictness) obj).m6662unboximpl();
        }

        /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m6659equalsimpl0(int i10, int i11) {
            return i10 == i11;
        }

        /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
        public static int m6660hashCodeimpl(int i10) {
            return Integer.hashCode(i10);
        }

        /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
        public static String m6661toStringimpl(int i10) {
            return m6659equalsimpl0(i10, Default) ? "Strictness.None" : m6659equalsimpl0(i10, Loose) ? "Strictness.Loose" : m6659equalsimpl0(i10, Normal) ? "Strictness.Normal" : m6659equalsimpl0(i10, Strict) ? "Strictness.Strict" : m6659equalsimpl0(i10, Unspecified) ? "Strictness.Unspecified" : "Invalid";
        }

        public boolean equals(Object obj) {
            return m6658equalsimpl(this.value, obj);
        }

        public int hashCode() {
            return m6660hashCodeimpl(this.value);
        }

        public String toString() {
            return m6661toStringimpl(this.value);
        }

        /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ int m6662unboximpl() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class WordBreak {
        public static final Companion Companion = new Companion(null);
        private static final int Default = m6669constructorimpl(1);
        private static final int Phrase = m6669constructorimpl(2);
        private static final int Unspecified = m6669constructorimpl(0);
        private final int value;

        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        public static final class Companion {
            public /* synthetic */ Companion(k kVar) {
                this();
            }

            /* JADX INFO: renamed from: getDefault-jp8hJ3c, reason: not valid java name */
            public final int m6675getDefaultjp8hJ3c() {
                return WordBreak.Default;
            }

            /* JADX INFO: renamed from: getPhrase-jp8hJ3c, reason: not valid java name */
            public final int m6676getPhrasejp8hJ3c() {
                return WordBreak.Phrase;
            }

            /* JADX INFO: renamed from: getUnspecified-jp8hJ3c, reason: not valid java name */
            public final int m6677getUnspecifiedjp8hJ3c() {
                return WordBreak.Unspecified;
            }

            private Companion() {
            }
        }

        private /* synthetic */ WordBreak(int i10) {
            this.value = i10;
        }

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ WordBreak m6668boximpl(int i10) {
            return new WordBreak(i10);
        }

        /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
        public static int m6669constructorimpl(int i10) {
            return i10;
        }

        /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
        public static boolean m6670equalsimpl(int i10, Object obj) {
            return (obj instanceof WordBreak) && i10 == ((WordBreak) obj).m6674unboximpl();
        }

        /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m6671equalsimpl0(int i10, int i11) {
            return i10 == i11;
        }

        /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
        public static int m6672hashCodeimpl(int i10) {
            return Integer.hashCode(i10);
        }

        /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
        public static String m6673toStringimpl(int i10) {
            return m6671equalsimpl0(i10, Default) ? "WordBreak.None" : m6671equalsimpl0(i10, Phrase) ? "WordBreak.Phrase" : m6671equalsimpl0(i10, Unspecified) ? "WordBreak.Unspecified" : "Invalid";
        }

        public boolean equals(Object obj) {
            return m6670equalsimpl(this.value, obj);
        }

        public int hashCode() {
            return m6672hashCodeimpl(this.value);
        }

        public String toString() {
            return m6673toStringimpl(this.value);
        }

        /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ int m6674unboximpl() {
            return this.value;
        }
    }

    static {
        Strategy.Companion companion = Strategy.Companion;
        int iM6654getSimplefcGXIks = companion.m6654getSimplefcGXIks();
        Strictness.Companion companion2 = Strictness.Companion;
        int iM6665getNormalusljTpc = companion2.m6665getNormalusljTpc();
        WordBreak.Companion companion3 = WordBreak.Companion;
        Simple = m6625constructorimpl(LineBreak_androidKt.packBytes(iM6654getSimplefcGXIks, iM6665getNormalusljTpc, companion3.m6675getDefaultjp8hJ3c()));
        Heading = m6625constructorimpl(LineBreak_androidKt.packBytes(companion.m6652getBalancedfcGXIks(), companion2.m6664getLooseusljTpc(), companion3.m6676getPhrasejp8hJ3c()));
        Paragraph = m6625constructorimpl(LineBreak_androidKt.packBytes(companion.m6653getHighQualityfcGXIks(), companion2.m6666getStrictusljTpc(), companion3.m6675getDefaultjp8hJ3c()));
        Unspecified = m6625constructorimpl(0);
    }

    private /* synthetic */ LineBreak(int i10) {
        this.mask = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ LineBreak m6624boximpl(int i10) {
        return new LineBreak(i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m6625constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: copy-gijOMQM, reason: not valid java name */
    public static final int m6627copygijOMQM(int i10, int i11, int i12, int i13) {
        return m6626constructorimpl(i11, i12, i13);
    }

    /* JADX INFO: renamed from: copy-gijOMQM$default, reason: not valid java name */
    public static /* synthetic */ int m6628copygijOMQM$default(int i10, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i11 = m6631getStrategyfcGXIks(i10);
        }
        if ((i14 & 2) != 0) {
            i12 = m6632getStrictnessusljTpc(i10);
        }
        if ((i14 & 4) != 0) {
            i13 = m6633getWordBreakjp8hJ3c(i10);
        }
        return m6627copygijOMQM(i10, i11, i12, i13);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m6629equalsimpl(int i10, Object obj) {
        return (obj instanceof LineBreak) && i10 == ((LineBreak) obj).m6636unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m6630equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: getStrategy-fcGXIks, reason: not valid java name */
    public static final int m6631getStrategyfcGXIks(int i10) {
        return Strategy.m6646constructorimpl(LineBreak_androidKt.unpackByte1(i10));
    }

    /* JADX INFO: renamed from: getStrictness-usljTpc, reason: not valid java name */
    public static final int m6632getStrictnessusljTpc(int i10) {
        return Strictness.m6657constructorimpl(LineBreak_androidKt.unpackByte2(i10));
    }

    /* JADX INFO: renamed from: getWordBreak-jp8hJ3c, reason: not valid java name */
    public static final int m6633getWordBreakjp8hJ3c(int i10) {
        return WordBreak.m6669constructorimpl(LineBreak_androidKt.unpackByte3(i10));
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m6634hashCodeimpl(int i10) {
        return Integer.hashCode(i10);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m6635toStringimpl(int i10) {
        return "LineBreak(strategy=" + ((Object) Strategy.m6650toStringimpl(m6631getStrategyfcGXIks(i10))) + ", strictness=" + ((Object) Strictness.m6661toStringimpl(m6632getStrictnessusljTpc(i10))) + ", wordBreak=" + ((Object) WordBreak.m6673toStringimpl(m6633getWordBreakjp8hJ3c(i10))) + ')';
    }

    public boolean equals(Object obj) {
        return m6629equalsimpl(this.mask, obj);
    }

    public int hashCode() {
        return m6634hashCodeimpl(this.mask);
    }

    public String toString() {
        return m6635toStringimpl(this.mask);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m6636unboximpl() {
        return this.mask;
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m6626constructorimpl(int i10, int i11, int i12) {
        return m6625constructorimpl(LineBreak_androidKt.packBytes(i10, i11, i12));
    }
}
