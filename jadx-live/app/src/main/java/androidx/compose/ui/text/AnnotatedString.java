package androidx.compose.ui.text;

import androidx.collection.IntListKt;
import androidx.collection.MutableIntList;
import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.LinkAnnotation;
import androidx.compose.ui.text.internal.InlineClassHelperKt;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.unit.TextUnitType;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import d9.q;
import e9.d0;
import e9.i0;
import e9.m0;
import e9.p0;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
@Immutable
public final class AnnotatedString implements CharSequence {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);
    private static final Saver<AnnotatedString, ?> Saver = SaversKt.getAnnotatedStringSaver();
    private final List<Range<? extends Annotation>> annotations;
    private final List<Range<ParagraphStyle>> paragraphStylesOrNull;
    private final List<Range<SpanStyle>> spanStylesOrNull;
    private final String text;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public interface Annotation {
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @StabilityInferred(parameters = 0)
    public static final class Builder implements Appendable {
        public static final int $stable = 8;
        private final List<MutableRange<? extends Annotation>> annotations;
        private final BulletScope bulletScope;
        private final List<MutableRange<? extends Object>> styleStack;
        private final StringBuilder text;

        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        @StabilityInferred(parameters = 0)
        public static final class BulletScope {
            public static final int $stable = 8;
            private final Builder builder;
            private final List<q> bulletListSettingStack = new ArrayList();

            public BulletScope(Builder builder) {
                this.builder = builder;
            }

            public final Builder getBuilder$ui_text() {
                return this.builder;
            }

            public final List<q> getBulletListSettingStack$ui_text() {
                return this.bulletListSettingStack;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        public static final class MutableRange<T> {
            public static final Companion Companion = new Companion(null);
            private int end;
            private final T item;
            private final int start;
            private final String tag;

            /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
            public static final class Companion {
                public /* synthetic */ Companion(k kVar) {
                    this();
                }

                public final <T> MutableRange<T> fromRange(Range<T> range) {
                    return new MutableRange<>(range.getItem(), range.getStart(), range.getEnd(), range.getTag());
                }

                private Companion() {
                }
            }

            public MutableRange(T t2, int i10, int i11, String str) {
                this.item = t2;
                this.start = i10;
                this.end = i11;
                this.tag = str;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ MutableRange copy$default(MutableRange mutableRange, Object obj, int i10, int i11, String str, int i12, Object obj2) {
                if ((i12 & 1) != 0) {
                    obj = mutableRange.item;
                }
                if ((i12 & 2) != 0) {
                    i10 = mutableRange.start;
                }
                if ((i12 & 4) != 0) {
                    i11 = mutableRange.end;
                }
                if ((i12 & 8) != 0) {
                    str = mutableRange.tag;
                }
                return mutableRange.copy(obj, i10, i11, str);
            }

            public static /* synthetic */ Range toRange$default(MutableRange mutableRange, int i10, int i11, Object obj) {
                if ((i11 & 1) != 0) {
                    i10 = Integer.MIN_VALUE;
                }
                return mutableRange.toRange(i10);
            }

            public final T component1() {
                return this.item;
            }

            public final int component2() {
                return this.start;
            }

            public final int component3() {
                return this.end;
            }

            public final String component4() {
                return this.tag;
            }

            public final MutableRange<T> copy(T t2, int i10, int i11, String str) {
                return new MutableRange<>(t2, i10, i11, str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof MutableRange)) {
                    return false;
                }
                MutableRange mutableRange = (MutableRange) obj;
                return s.b(this.item, mutableRange.item) && this.start == mutableRange.start && this.end == mutableRange.end && s.b(this.tag, mutableRange.tag);
            }

            public final int getEnd() {
                return this.end;
            }

            public final T getItem() {
                return this.item;
            }

            public final int getStart() {
                return this.start;
            }

            public final String getTag() {
                return this.tag;
            }

            public int hashCode() {
                T t2 = this.item;
                return this.tag.hashCode() + androidx.compose.foundation.b.c(this.end, androidx.compose.foundation.b.c(this.start, (t2 == null ? 0 : t2.hashCode()) * 31, 31), 31);
            }

            public final void setEnd(int i10) {
                this.end = i10;
            }

            public final Range<T> toRange(int i10) {
                int i11 = this.end;
                if (i11 != Integer.MIN_VALUE) {
                    i10 = i11;
                }
                if (!(i10 != Integer.MIN_VALUE)) {
                    InlineClassHelperKt.throwIllegalStateException("Item.end should be set first");
                }
                return new Range<>(this.item, this.start, i10, this.tag);
            }

            public String toString() {
                StringBuilder sb = new StringBuilder("MutableRange(item=");
                sb.append(this.item);
                sb.append(", start=");
                sb.append(this.start);
                sb.append(", end=");
                sb.append(this.end);
                sb.append(", tag=");
                return androidx.compose.foundation.b.n(')', this.tag, sb);
            }

            public static /* synthetic */ Range toRange$default(MutableRange mutableRange, s9.c cVar, int i10, int i11, Object obj) {
                if ((i11 & 2) != 0) {
                    i10 = Integer.MIN_VALUE;
                }
                return mutableRange.toRange(cVar, i10);
            }

            public final <R> Range<R> toRange(s9.c cVar, int i10) {
                int i11 = this.end;
                if (i11 != Integer.MIN_VALUE) {
                    i10 = i11;
                }
                if (!(i10 != Integer.MIN_VALUE)) {
                    InlineClassHelperKt.throwIllegalStateException("Item.end should be set first");
                }
                return new Range<>(cVar.invoke(this.item), this.start, i10, this.tag);
            }

            public /* synthetic */ MutableRange(Object obj, int i10, int i11, String str, int i12, k kVar) {
                this(obj, i10, (i12 & 4) != 0 ? Integer.MIN_VALUE : i11, (i12 & 8) != 0 ? "" : str);
            }
        }

        public Builder() {
            this(0, 1, null);
        }

        /* JADX INFO: renamed from: withBulletList-o2QH7mI$default, reason: not valid java name */
        public static /* synthetic */ Object m6142withBulletListo2QH7mI$default(Builder builder, long j10, Bullet bullet, s9.c cVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                j10 = Bullet.Companion.m6150getDefaultIndentationXSAIIZE();
            }
            if ((i10 & 2) != 0) {
                bullet = Bullet.Companion.getDefault();
            }
            return builder.m6144withBulletListo2QH7mI(j10, bullet, cVar);
        }

        public static /* synthetic */ Object withBulletListItem$default(Builder builder, BulletScope bulletScope, Bullet bullet, s9.c cVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                bullet = null;
            }
            return builder.withBulletListItem(bulletScope, bullet, cVar);
        }

        public final void addBullet(Bullet bullet, int i10, int i11) {
            this.annotations.add(new MutableRange<>(bullet, i10, i11, null, 8, null));
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: addBullet-r9BaKPg, reason: not valid java name */
        public final void m6143addBulletr9BaKPg(Bullet bullet, long j10, int i10, int i11) {
            Object[] objArr = 0 == true ? 1 : 0;
            this.annotations.add(new MutableRange<>(new ParagraphStyle(0, 0, 0L, new TextIndent(j10, j10, null), (PlatformParagraphStyle) objArr, (LineHeightStyle) null, 0, 0, (TextMotion) null, TypedValues.PositionType.TYPE_PERCENT_WIDTH, (k) null), i10, i11, null, 8, 0 == true ? 1 : 0));
            this.annotations.add(new MutableRange<>(bullet, i10, i11, 0 == true ? 1 : 0, 8, null));
        }

        public final void addLink(LinkAnnotation.Url url, int i10, int i11) {
            this.annotations.add(new MutableRange<>(url, i10, i11, null, 8, null));
        }

        public final void addStringAnnotation(String str, String str2, int i10, int i11) {
            this.annotations.add(new MutableRange<>(StringAnnotation.m6254boximpl(StringAnnotation.m6255constructorimpl(str2)), i10, i11, str));
        }

        public final void addStyle(SpanStyle spanStyle, int i10, int i11) {
            this.annotations.add(new MutableRange<>(spanStyle, i10, i11, null, 8, null));
        }

        public final void addTtsAnnotation(TtsAnnotation ttsAnnotation, int i10, int i11) {
            this.annotations.add(new MutableRange<>(ttsAnnotation, i10, i11, null, 8, null));
        }

        @d9.e
        @ExperimentalTextApi
        public final void addUrlAnnotation(UrlAnnotation urlAnnotation, int i10, int i11) {
            this.annotations.add(new MutableRange<>(urlAnnotation, i10, i11, null, 8, null));
        }

        public final void flatMapAnnotations$ui_text(s9.c cVar) {
            List<MutableRange<? extends Annotation>> list = this.annotations;
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                List list2 = (List) cVar.invoke(MutableRange.toRange$default(list.get(i10), 0, 1, null));
                ArrayList arrayList2 = new ArrayList(list2.size());
                int size2 = list2.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    arrayList2.add(MutableRange.Companion.fromRange((Range) list2.get(i11)));
                }
                i0.r(arrayList2, arrayList);
            }
            this.annotations.clear();
            this.annotations.addAll(arrayList);
        }

        public final int getLength() {
            return this.text.length();
        }

        public final void mapAnnotations$ui_text(s9.c cVar) {
            int size = this.annotations.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.annotations.set(i10, MutableRange.Companion.fromRange((Range) cVar.invoke(MutableRange.toRange$default(this.annotations.get(i10), 0, 1, null))));
            }
        }

        public final void pop() {
            if (this.styleStack.isEmpty()) {
                InlineClassHelperKt.throwIllegalStateException("Nothing to pop.");
            }
            this.styleStack.remove(r0.size() - 1).setEnd(this.text.length());
        }

        public final int pushBullet(Bullet bullet) {
            MutableRange<? extends Annotation> mutableRange = new MutableRange<>(bullet, this.text.length(), 0, null, 12, null);
            this.styleStack.add(mutableRange);
            this.annotations.add(mutableRange);
            return this.styleStack.size() - 1;
        }

        public final int pushLink(LinkAnnotation linkAnnotation) {
            MutableRange<? extends Annotation> mutableRange = new MutableRange<>(linkAnnotation, this.text.length(), 0, null, 12, null);
            this.styleStack.add(mutableRange);
            this.annotations.add(mutableRange);
            return this.styleStack.size() - 1;
        }

        public final int pushStringAnnotation(String str, String str2) {
            MutableRange<? extends Annotation> mutableRange = new MutableRange<>(StringAnnotation.m6254boximpl(StringAnnotation.m6255constructorimpl(str2)), this.text.length(), 0, str, 4, null);
            this.styleStack.add(mutableRange);
            this.annotations.add(mutableRange);
            return this.styleStack.size() - 1;
        }

        public final int pushStyle(SpanStyle spanStyle) {
            MutableRange<? extends Annotation> mutableRange = new MutableRange<>(spanStyle, this.text.length(), 0, null, 12, null);
            this.styleStack.add(mutableRange);
            this.annotations.add(mutableRange);
            return this.styleStack.size() - 1;
        }

        public final int pushTtsAnnotation(TtsAnnotation ttsAnnotation) {
            MutableRange<? extends Annotation> mutableRange = new MutableRange<>(ttsAnnotation, this.text.length(), 0, null, 12, null);
            this.styleStack.add(mutableRange);
            this.annotations.add(mutableRange);
            return this.styleStack.size() - 1;
        }

        @d9.e
        @ExperimentalTextApi
        public final int pushUrlAnnotation(UrlAnnotation urlAnnotation) {
            MutableRange<? extends Annotation> mutableRange = new MutableRange<>(urlAnnotation, this.text.length(), 0, null, 12, null);
            this.styleStack.add(mutableRange);
            this.annotations.add(mutableRange);
            return this.styleStack.size() - 1;
        }

        public final AnnotatedString toAnnotatedString() {
            String string = this.text.toString();
            List<MutableRange<? extends Annotation>> list = this.annotations;
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                arrayList.add(list.get(i10).toRange(this.text.length()));
            }
            return new AnnotatedString(string, arrayList);
        }

        /* JADX INFO: renamed from: withBulletList-o2QH7mI, reason: not valid java name */
        public final <R> R m6144withBulletListo2QH7mI(long j10, Bullet bullet, s9.c cVar) {
            long j11;
            long em;
            q qVar = (q) m0.I(this.bulletScope.getBulletListSettingStack$ui_text());
            if (qVar != null) {
                long jM7042unboximpl = ((TextUnit) qVar.f1832j).m7042unboximpl();
                if (!TextUnitType.m7061equalsimpl0(TextUnit.m7032getTypeUIouoOA(jM7042unboximpl), TextUnit.m7032getTypeUIouoOA(j10))) {
                    InlineClassHelperKt.throwIllegalStateException("Indentation unit types of nested bullet lists must match. Current " + ((Object) TextUnit.m7040toStringimpl(jM7042unboximpl)) + " and previous is " + ((Object) TextUnit.m7040toStringimpl(j10)));
                }
                long jM7032getTypeUIouoOA = TextUnit.m7032getTypeUIouoOA(j10);
                TextUnitType.Companion companion = TextUnitType.Companion;
                if (TextUnitType.m7061equalsimpl0(jM7032getTypeUIouoOA, companion.m7066getSpUIouoOA())) {
                    em = TextUnitKt.getSp(TextUnit.m7033getValueimpl(jM7042unboximpl) + TextUnit.m7033getValueimpl(j10));
                } else if (TextUnitType.m7061equalsimpl0(jM7032getTypeUIouoOA, companion.m7065getEmUIouoOA())) {
                    em = TextUnitKt.getEm(TextUnit.m7033getValueimpl(jM7042unboximpl) + TextUnit.m7033getValueimpl(j10));
                } else {
                    em = j10;
                }
                j11 = em;
            } else {
                j11 = j10;
            }
            int iPushStyle = pushStyle(new ParagraphStyle(0, 0, 0L, new TextIndent(j11, j11, null), null, null, 0, 0, null, TypedValues.PositionType.TYPE_PERCENT_WIDTH, (k) null));
            this.bulletScope.getBulletListSettingStack$ui_text().add(new q(TextUnit.m7023boximpl(j11), bullet));
            try {
                return (R) cVar.invoke(this.bulletScope);
            } finally {
                if (!this.bulletScope.getBulletListSettingStack$ui_text().isEmpty()) {
                    this.bulletScope.getBulletListSettingStack$ui_text().remove(d0.h(this.bulletScope.getBulletListSettingStack$ui_text()));
                }
                pop(iPushStyle);
            }
        }

        public final <R> R withBulletListItem(BulletScope bulletScope, Bullet bullet, s9.c cVar) {
            Bullet bullet2;
            q qVar = (q) m0.I(bulletScope.getBulletListSettingStack$ui_text());
            long jM7042unboximpl = qVar != null ? ((TextUnit) qVar.f1832j).m7042unboximpl() : Bullet.Companion.m6150getDefaultIndentationXSAIIZE();
            if (bullet != null) {
                bullet2 = bullet;
            } else if (qVar == null || (bullet2 = (Bullet) qVar.k) == null) {
                bullet2 = Bullet.Companion.getDefault();
            }
            int iPushStyle = bulletScope.getBuilder$ui_text().pushStyle(new ParagraphStyle(0, 0, 0L, new TextIndent(jM7042unboximpl, jM7042unboximpl, null), (PlatformParagraphStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, TypedValues.PositionType.TYPE_PERCENT_WIDTH, (k) null));
            int iPushBullet = bulletScope.getBuilder$ui_text().pushBullet(bullet2);
            try {
                return (R) cVar.invoke(bulletScope.getBuilder$ui_text());
            } finally {
                bulletScope.getBuilder$ui_text().pop(iPushBullet);
                bulletScope.getBuilder$ui_text().pop(iPushStyle);
            }
        }

        public Builder(int i10) {
            this.text = new StringBuilder(i10);
            this.styleStack = new ArrayList();
            this.annotations = new ArrayList();
            this.bulletScope = new BulletScope(this);
        }

        public final void addLink(LinkAnnotation.Clickable clickable, int i10, int i11) {
            this.annotations.add(new MutableRange<>(clickable, i10, i11, null, 8, null));
        }

        public final void addStyle(ParagraphStyle paragraphStyle, int i10, int i11) {
            this.annotations.add(new MutableRange<>(paragraphStyle, i10, i11, null, 8, null));
        }

        public final void append(String str) {
            this.text.append(str);
        }

        public final void pop(int i10) {
            if (!(i10 < this.styleStack.size())) {
                InlineClassHelperKt.throwIllegalStateException(i10 + " should be less than " + this.styleStack.size());
            }
            while (this.styleStack.size() - 1 >= i10) {
                pop();
            }
        }

        public final int pushStyle(ParagraphStyle paragraphStyle) {
            MutableRange<? extends Annotation> mutableRange = new MutableRange<>(paragraphStyle, this.text.length(), 0, null, 12, null);
            this.styleStack.add(mutableRange);
            this.annotations.add(mutableRange);
            return this.styleStack.size() - 1;
        }

        @Override // java.lang.Appendable
        public Builder append(CharSequence charSequence) {
            if (charSequence instanceof AnnotatedString) {
                append((AnnotatedString) charSequence);
                return this;
            }
            this.text.append(charSequence);
            return this;
        }

        public /* synthetic */ Builder(int i10, int i11, k kVar) {
            this((i11 & 1) != 0 ? 16 : i10);
        }

        public Builder(String str) {
            this(0, 1, null);
            append(str);
        }

        @Override // java.lang.Appendable
        public Builder append(CharSequence charSequence, int i10, int i11) {
            if (charSequence instanceof AnnotatedString) {
                append((AnnotatedString) charSequence, i10, i11);
                return this;
            }
            this.text.append(charSequence, i10, i11);
            return this;
        }

        public Builder(AnnotatedString annotatedString) {
            this(0, 1, null);
            append(annotatedString);
        }

        @Override // java.lang.Appendable
        public Builder append(char c) {
            this.text.append(c);
            return this;
        }

        public final void append(AnnotatedString annotatedString) {
            int length = this.text.length();
            this.text.append(annotatedString.getText());
            List<Range<? extends Annotation>> annotations$ui_text = annotatedString.getAnnotations$ui_text();
            if (annotations$ui_text != null) {
                int size = annotations$ui_text.size();
                for (int i10 = 0; i10 < size; i10++) {
                    Range<? extends Annotation> range = annotations$ui_text.get(i10);
                    this.annotations.add(new MutableRange<>(range.getItem(), range.getStart() + length, range.getEnd() + length, range.getTag()));
                }
            }
        }

        public final void append(AnnotatedString annotatedString, int i10, int i11) {
            int length = this.text.length();
            this.text.append((CharSequence) annotatedString.getText(), i10, i11);
            List localAnnotations$default = AnnotatedStringKt.getLocalAnnotations$default(annotatedString, i10, i11, null, 4, null);
            if (localAnnotations$default != null) {
                int size = localAnnotations$default.size();
                for (int i12 = 0; i12 < size; i12++) {
                    Range range = (Range) localAnnotations$default.get(i12);
                    this.annotations.add(new MutableRange<>(range.getItem(), range.getStart() + length, range.getEnd() + length, range.getTag()));
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        public final Saver<AnnotatedString, ?> getSaver() {
            return AnnotatedString.Saver;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class ExhaustiveAnnotation implements Annotation {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AnnotatedString(List<? extends Range<? extends Annotation>> list, String str) {
        ArrayList arrayList;
        ArrayList arrayList2;
        this.annotations = list;
        this.text = str;
        if (list != 0) {
            int size = list.size();
            arrayList = null;
            arrayList2 = null;
            for (int i10 = 0; i10 < size; i10++) {
                Range<SpanStyle> range = (Range) list.get(i10);
                if (range.getItem() instanceof SpanStyle) {
                    arrayList = arrayList == null ? new ArrayList() : arrayList;
                    arrayList.add(range);
                } else if (range.getItem() instanceof ParagraphStyle) {
                    arrayList2 = arrayList2 == null ? new ArrayList() : arrayList2;
                    arrayList2.add(range);
                }
            }
        } else {
            arrayList = null;
            arrayList2 = null;
        }
        this.spanStylesOrNull = arrayList;
        this.paragraphStylesOrNull = arrayList2;
        List listP = arrayList2 != null ? m0.P(arrayList2, new Comparator() { // from class: androidx.compose.ui.text.AnnotatedString$special$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t2, T t10) {
                return g9.a.a(Integer.valueOf(((AnnotatedString.Range) t2).getStart()), Integer.valueOf(((AnnotatedString.Range) t10).getStart()));
            }
        }) : null;
        if (listP == null || listP.isEmpty()) {
            return;
        }
        MutableIntList mutableIntListMutableIntListOf = IntListKt.mutableIntListOf(((Range) m0.B(listP)).getEnd());
        int size2 = listP.size();
        for (int i11 = 1; i11 < size2; i11++) {
            Range range2 = (Range) listP.get(i11);
            while (true) {
                if (mutableIntListMutableIntListOf._size == 0) {
                    break;
                }
                int iLast = mutableIntListMutableIntListOf.last();
                if (range2.getStart() >= iLast) {
                    mutableIntListMutableIntListOf.removeAt(mutableIntListMutableIntListOf._size - 1);
                } else if (range2.getEnd() > iLast) {
                    InlineClassHelperKt.throwIllegalArgumentException("Paragraph overlap not allowed, end " + range2.getEnd() + " should be less than or equal to " + iLast);
                }
            }
            mutableIntListMutableIntListOf.add(range2.getEnd());
        }
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ char charAt(int i10) {
        return get(i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnnotatedString)) {
            return false;
        }
        AnnotatedString annotatedString = (AnnotatedString) obj;
        return s.b(this.text, annotatedString.text) && s.b(this.annotations, annotatedString.annotations);
    }

    public final AnnotatedString flatMapAnnotations(s9.c cVar) {
        Builder builder = new Builder(this);
        builder.flatMapAnnotations$ui_text(cVar);
        return builder.toAnnotatedString();
    }

    public char get(int i10) {
        return this.text.charAt(i10);
    }

    public final List<Range<? extends Annotation>> getAnnotations$ui_text() {
        return this.annotations;
    }

    public int getLength() {
        return this.text.length();
    }

    public final List<Range<LinkAnnotation>> getLinkAnnotations(int i10, int i11) {
        List<Range<? extends Annotation>> list = this.annotations;
        if (list == null) {
            return p0.f1915j;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i12 = 0; i12 < size; i12++) {
            Range<? extends Annotation> range = list.get(i12);
            Range<? extends Annotation> range2 = range;
            if ((range2.getItem() instanceof LinkAnnotation) && AnnotatedStringKt.intersect(i10, i11, range2.getStart(), range2.getEnd())) {
                arrayList.add(range);
            }
        }
        return arrayList;
    }

    public final List<Range<ParagraphStyle>> getParagraphStyles() {
        List<Range<ParagraphStyle>> list = this.paragraphStylesOrNull;
        return list == null ? p0.f1915j : list;
    }

    public final List<Range<ParagraphStyle>> getParagraphStylesOrNull$ui_text() {
        return this.paragraphStylesOrNull;
    }

    public final List<Range<SpanStyle>> getSpanStyles() {
        List<Range<SpanStyle>> list = this.spanStylesOrNull;
        return list == null ? p0.f1915j : list;
    }

    public final List<Range<SpanStyle>> getSpanStylesOrNull$ui_text() {
        return this.spanStylesOrNull;
    }

    public final List<Range<String>> getStringAnnotations(String str, int i10, int i11) {
        List<Range<? extends Annotation>> list = this.annotations;
        if (list == null) {
            return p0.f1915j;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i12 = 0; i12 < size; i12++) {
            Range<? extends Annotation> range = list.get(i12);
            if ((range.getItem() instanceof StringAnnotation) && s.b(str, range.getTag()) && AnnotatedStringKt.intersect(i10, i11, range.getStart(), range.getEnd())) {
                arrayList.add(StringAnnotationKt.unbox(range));
            }
        }
        return arrayList;
    }

    public final String getText() {
        return this.text;
    }

    public final List<Range<TtsAnnotation>> getTtsAnnotations(int i10, int i11) {
        List<Range<? extends Annotation>> list = this.annotations;
        if (list == null) {
            return p0.f1915j;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i12 = 0; i12 < size; i12++) {
            Range<? extends Annotation> range = list.get(i12);
            Range<? extends Annotation> range2 = range;
            if ((range2.getItem() instanceof TtsAnnotation) && AnnotatedStringKt.intersect(i10, i11, range2.getStart(), range2.getEnd())) {
                arrayList.add(range);
            }
        }
        return arrayList;
    }

    @d9.e
    @ExperimentalTextApi
    public final List<Range<UrlAnnotation>> getUrlAnnotations(int i10, int i11) {
        List<Range<? extends Annotation>> list = this.annotations;
        if (list == null) {
            return p0.f1915j;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i12 = 0; i12 < size; i12++) {
            Range<? extends Annotation> range = list.get(i12);
            Range<? extends Annotation> range2 = range;
            if ((range2.getItem() instanceof UrlAnnotation) && AnnotatedStringKt.intersect(i10, i11, range2.getStart(), range2.getEnd())) {
                arrayList.add(range);
            }
        }
        return arrayList;
    }

    public final boolean hasEqualAnnotations(AnnotatedString annotatedString) {
        return s.b(this.annotations, annotatedString.annotations);
    }

    public final boolean hasLinkAnnotations(int i10, int i11) {
        List<Range<? extends Annotation>> list = this.annotations;
        if (list != null) {
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                Range<? extends Annotation> range = list.get(i12);
                if ((range.getItem() instanceof LinkAnnotation) && AnnotatedStringKt.intersect(i10, i11, range.getStart(), range.getEnd())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean hasStringAnnotations(String str, int i10, int i11) {
        List<Range<? extends Annotation>> list = this.annotations;
        if (list != null) {
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                Range<? extends Annotation> range = list.get(i12);
                if ((range.getItem() instanceof StringAnnotation) && s.b(str, range.getTag()) && AnnotatedStringKt.intersect(i10, i11, range.getStart(), range.getEnd())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        List<Range<? extends Annotation>> list = this.annotations;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ int length() {
        return getLength();
    }

    public final AnnotatedString mapAnnotations(s9.c cVar) {
        Builder builder = new Builder(this);
        builder.mapAnnotations$ui_text(cVar);
        return builder.toAnnotatedString();
    }

    @Stable
    public final AnnotatedString plus(AnnotatedString annotatedString) {
        Builder builder = new Builder(this);
        builder.append(annotatedString);
        return builder.toAnnotatedString();
    }

    /* JADX INFO: renamed from: subSequence-5zc-tL8, reason: not valid java name */
    public final AnnotatedString m6141subSequence5zctL8(long j10) {
        return subSequence(TextRange.m6304getMinimpl(j10), TextRange.m6303getMaximpl(j10));
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.text;
    }

    @Override // java.lang.CharSequence
    public AnnotatedString subSequence(int i10, int i11) {
        if (!(i10 <= i11)) {
            InlineClassHelperKt.throwIllegalArgumentException("start (" + i10 + ") should be less or equal to end (" + i11 + ')');
        }
        if (i10 == 0 && i11 == this.text.length()) {
            return this;
        }
        String strSubstring = this.text.substring(i10, i11);
        s.f(strSubstring, "substring(...)");
        return new AnnotatedString((List<? extends Range<? extends Annotation>>) AnnotatedStringKt.filterRanges(this.annotations, i10, i11), strSubstring);
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @Immutable
    public static final class Range<T> {
        public static final int $stable = 0;
        private final int end;
        private final T item;
        private final int start;
        private final String tag;

        public Range(T t2, int i10, int i11, String str) {
            this.item = t2;
            this.start = i10;
            this.end = i11;
            this.tag = str;
            if (i10 <= i11) {
                return;
            }
            InlineClassHelperKt.throwIllegalArgumentException("Reversed range is not supported");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Range copy$default(Range range, Object obj, int i10, int i11, String str, int i12, Object obj2) {
            if ((i12 & 1) != 0) {
                obj = range.item;
            }
            if ((i12 & 2) != 0) {
                i10 = range.start;
            }
            if ((i12 & 4) != 0) {
                i11 = range.end;
            }
            if ((i12 & 8) != 0) {
                str = range.tag;
            }
            return range.copy(obj, i10, i11, str);
        }

        public final T component1() {
            return this.item;
        }

        public final int component2() {
            return this.start;
        }

        public final int component3() {
            return this.end;
        }

        public final String component4() {
            return this.tag;
        }

        public final Range<T> copy(T t2, int i10, int i11, String str) {
            return new Range<>(t2, i10, i11, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Range)) {
                return false;
            }
            Range range = (Range) obj;
            return s.b(this.item, range.item) && this.start == range.start && this.end == range.end && s.b(this.tag, range.tag);
        }

        public final int getEnd() {
            return this.end;
        }

        public final T getItem() {
            return this.item;
        }

        public final int getStart() {
            return this.start;
        }

        public final String getTag() {
            return this.tag;
        }

        public int hashCode() {
            T t2 = this.item;
            return this.tag.hashCode() + androidx.compose.foundation.b.c(this.end, androidx.compose.foundation.b.c(this.start, (t2 == null ? 0 : t2.hashCode()) * 31, 31), 31);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("Range(item=");
            sb.append(this.item);
            sb.append(", start=");
            sb.append(this.start);
            sb.append(", end=");
            sb.append(this.end);
            sb.append(", tag=");
            return androidx.compose.foundation.b.n(')', this.tag, sb);
        }

        public Range(T t2, int i10, int i11) {
            this(t2, i10, i11, "");
        }
    }

    public final List<Range<String>> getStringAnnotations(int i10, int i11) {
        List<Range<? extends Annotation>> list = this.annotations;
        if (list != null) {
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                Range<? extends Annotation> range = list.get(i12);
                if ((range.getItem() instanceof StringAnnotation) && AnnotatedStringKt.intersect(i10, i11, range.getStart(), range.getEnd())) {
                    arrayList.add(StringAnnotationKt.unbox(range));
                }
            }
            return arrayList;
        }
        return p0.f1915j;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AnnotatedString(String str, List list, List list2, int i10, k kVar) {
        int i11 = i10 & 2;
        p0 p0Var = p0.f1915j;
        this(str, i11 != 0 ? p0Var : list, (i10 & 4) != 0 ? p0Var : list2);
    }

    public AnnotatedString(String str, List<Range<SpanStyle>> list, List<Range<ParagraphStyle>> list2) {
        this((List<? extends Range<? extends Annotation>>) AnnotatedStringKt.constructAnnotationsFromSpansAndParagraphs(list, list2), str);
    }

    public /* synthetic */ AnnotatedString(String str, List list, int i10, k kVar) {
        this(str, (List<? extends Range<? extends Annotation>>) ((i10 & 2) != 0 ? p0.f1915j : list));
    }

    public AnnotatedString(String str, List<? extends Range<? extends Annotation>> list) {
        this(list.isEmpty() ? null : list, str);
    }
}
