package androidx.compose.runtime.tooling;

import a5.a;
import ba.a0;
import ba.x;
import d9.i;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
final class SourceInfoParserState {
    private final String data;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f389i;

    public SourceInfoParserState(String str) {
        this.data = str;
    }

    public static /* synthetic */ void advance$default(SourceInfoParserState sourceInfoParserState, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 1;
        }
        sourceInfoParserState.advance(i10);
    }

    public final void advance(int i10) {
        this.f389i += i10;
    }

    public final boolean atEnd() {
        return this.f389i >= this.data.length();
    }

    public final char current() {
        return this.data.charAt(this.f389i);
    }

    public final void expect(char c) throws ParseException {
        if (matches(c)) {
            return;
        }
        throwParseError("expected " + c);
        throw new i();
    }

    public final String getData() {
        return this.data;
    }

    public final int getI() {
        return this.f389i;
    }

    public final boolean matches(char c) {
        return this.f389i < this.data.length() && this.data.charAt(this.f389i) == c;
    }

    public final void setI(int i10) {
        this.f389i = i10;
    }

    public final void skipUntil(String str) {
        while (this.f389i < this.data.length() && !a0.u(str, this.data.charAt(this.f389i))) {
            this.f389i++;
        }
    }

    public final int takeIntUntil(String str) throws ParseException {
        Integer numF = x.f(takeUntil(str));
        if (numF != null) {
            return numF.intValue();
        }
        throwParseError("expected int");
        throw new i();
    }

    public final String takeUntil(String str) {
        int i10 = this.f389i;
        skipUntil(str);
        int i11 = this.f389i;
        if (i11 <= i10) {
            return "";
        }
        String strSubstring = this.data.substring(i10, i11);
        s.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final String takeUntilEnd() {
        String str = this.data;
        String strSubstring = str.substring(this.f389i, str.length());
        s.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final Void throwParseError(String str) throws ParseException {
        int iMin = Math.min(this.f389i, this.data.length());
        StringBuilder sbU = a.u("Error while parsing source information: ", str, " at ");
        String strSubstring = this.data.substring(0, iMin);
        s.f(strSubstring, "substring(...)");
        sbU.append(strSubstring);
        sbU.append('|');
        String strSubstring2 = this.data.substring(iMin);
        s.f(strSubstring2, "substring(...)");
        sbU.append(strSubstring2);
        throw new ParseException(sbU.toString());
    }
}
