package androidx.compose.ui.text.android.selection;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class WordBoundary_androidKt {
    public static final int getWordEnd(WordIterator wordIterator, int i10) {
        int punctuationEnd = wordIterator.isAfterPunctuation(wordIterator.nextBoundary(i10)) ? wordIterator.getPunctuationEnd(i10) : wordIterator.getNextWordEndOnTwoWordBoundary(i10);
        return punctuationEnd == -1 ? i10 : punctuationEnd;
    }

    public static final int getWordStart(WordIterator wordIterator, int i10) {
        int punctuationBeginning = wordIterator.isOnPunctuation(wordIterator.prevBoundary(i10)) ? wordIterator.getPunctuationBeginning(i10) : wordIterator.getPrevWordBeginningOnTwoWordsBoundary(i10);
        return punctuationBeginning == -1 ? i10 : punctuationBeginning;
    }
}
