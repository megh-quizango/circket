package androidx.compose.runtime.tooling;

import androidx.compose.runtime.Anchor;
import androidx.compose.runtime.GroupSourceInformation;
import androidx.compose.runtime.internal.StabilityInferred;
import ba.y;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public abstract class ComposeStackTraceBuilder {
    public static final int $stable = 8;
    private final List<ComposeStackTraceFrame> _trace = new ArrayList();

    private final void appendTraceFrame(GroupSourceInformation groupSourceInformation, Object obj) {
        ComposeStackTraceFrame composeStackTraceFrameExtractTraceFrame = extractTraceFrame(groupSourceInformation, obj);
        if (composeStackTraceFrameExtractTraceFrame != null) {
            this._trace.add(composeStackTraceFrameExtractTraceFrame);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final androidx.compose.runtime.tooling.ComposeStackTraceFrame extractTraceFrame(androidx.compose.runtime.GroupSourceInformation r12, java.lang.Object r13) {
        /*
            r11 = this;
            java.lang.String r0 = r12.getSourceInformation()
            r1 = 0
            if (r0 == 0) goto Lc
            androidx.compose.runtime.tooling.SourceInformation r0 = androidx.compose.runtime.tooling.SourceInformationKt.parseSourceInformation(r0)
            goto Ld
        Lc:
            r0 = r1
        Ld:
            if (r0 == 0) goto L97
            if (r13 != 0) goto L17
            androidx.compose.runtime.tooling.ComposeStackTraceFrame r12 = new androidx.compose.runtime.tooling.ComposeStackTraceFrame
            r12.<init>(r0, r1)
            return r12
        L17:
            java.util.ArrayList r12 = r12.getGroups()
            r2 = 0
            if (r12 == 0) goto L8d
            int r3 = r12.size()
            r4 = r2
            r5 = r4
        L24:
            if (r4 >= r3) goto L8c
            java.lang.Object r6 = r12.get(r4)
            boolean r7 = kotlin.jvm.internal.s.b(r6, r13)
            if (r7 != 0) goto L8c
            androidx.compose.runtime.GroupSourceInformation r7 = r11.sourceInformationOf(r6)
            r8 = 1
            if (r7 == 0) goto L7f
            int r9 = r7.getKey()
            r10 = -127(0xffffffffffffff81, float:NaN)
            if (r9 == r10) goto L51
            int r9 = r7.getKey()
            if (r9 != 0) goto L7f
            boolean r9 = r6 instanceof androidx.compose.runtime.Anchor
            if (r9 == 0) goto L7f
            androidx.compose.runtime.Anchor r6 = (androidx.compose.runtime.Anchor) r6
            int r6 = r11.groupKeyOf(r6)
            if (r6 != r10) goto L7f
        L51:
            if (r7 == 0) goto L58
            java.lang.String r6 = r7.getSourceInformation()
            goto L59
        L58:
            r6 = r1
        L59:
            if (r6 != 0) goto L7f
            if (r7 == 0) goto L89
            java.util.ArrayList r6 = r7.getGroups()
            if (r6 == 0) goto L89
            int r7 = r6.size()
            r9 = r2
        L68:
            if (r9 >= r7) goto L89
            java.lang.Object r10 = r6.get(r9)
            androidx.compose.runtime.GroupSourceInformation r10 = r11.sourceInformationOf(r10)
            if (r10 == 0) goto L7c
            boolean r10 = r11.isCall(r10)
            if (r10 != r8) goto L7c
            int r5 = r5 + 1
        L7c:
            int r9 = r9 + 1
            goto L68
        L7f:
            if (r7 == 0) goto L89
            boolean r6 = r11.isCall(r7)
            if (r6 != r8) goto L89
            int r5 = r5 + 1
        L89:
            int r4 = r4 + 1
            goto L24
        L8c:
            r2 = r5
        L8d:
            androidx.compose.runtime.tooling.ComposeStackTraceFrame r12 = new androidx.compose.runtime.tooling.ComposeStackTraceFrame
            java.lang.Integer r13 = java.lang.Integer.valueOf(r2)
            r12.<init>(r0, r13)
            return r12
        L97:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.tooling.ComposeStackTraceBuilder.extractTraceFrame(androidx.compose.runtime.GroupSourceInformation, java.lang.Object):androidx.compose.runtime.tooling.ComposeStackTraceFrame");
    }

    private final boolean findInGroupSourceInformation(GroupSourceInformation groupSourceInformation, Object obj) {
        ArrayList<Object> groups = groupSourceInformation.getGroups();
        boolean z10 = false;
        if (groups == null) {
            if (!groupSourceInformation.getClosed()) {
                appendTraceFrame(groupSourceInformation, null);
                return true;
            }
            int dataStartOffset = groupSourceInformation.getDataStartOffset();
            int dataEndOffset = groupSourceInformation.getDataEndOffset();
            if (obj instanceof Integer) {
                Number number = (Number) obj;
                int iIntValue = number.intValue();
                if ((dataStartOffset <= iIntValue && iIntValue < dataEndOffset) || (dataStartOffset == dataEndOffset && dataStartOffset == number.intValue())) {
                    z10 = true;
                }
                if (z10) {
                    appendTraceFrame(groupSourceInformation, null);
                }
            }
            return z10;
        }
        int size = groups.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj2 = groups.get(i10);
            if (obj2 instanceof Anchor) {
                if (obj2.equals(obj)) {
                    appendTraceFrame(groupSourceInformation, obj2);
                    return true;
                }
            } else {
                if (!(obj2 instanceof GroupSourceInformation)) {
                    throw new IllegalStateException(("Unexpected child source info " + obj2).toString());
                }
                if (findInGroupSourceInformation((GroupSourceInformation) obj2, obj)) {
                    appendTraceFrame(groupSourceInformation, obj2);
                    return true;
                }
            }
        }
        return false;
    }

    private final boolean isCall(GroupSourceInformation groupSourceInformation) {
        String sourceInformation = groupSourceInformation.getSourceInformation();
        return sourceInformation != null && y.s(sourceInformation, "C", false);
    }

    private final GroupSourceInformation sourceInformationOf(Object obj) {
        if (obj instanceof Anchor) {
            return sourceInformationOf((Anchor) obj);
        }
        if (obj instanceof GroupSourceInformation) {
            return (GroupSourceInformation) obj;
        }
        throw new IllegalStateException(("Unexpected child source info " + obj).toString());
    }

    public abstract int groupKeyOf(Anchor anchor);

    public final void processEdge(GroupSourceInformation groupSourceInformation, Object obj) {
        if (groupSourceInformation != null) {
            if (obj == null) {
                appendTraceFrame(groupSourceInformation, null);
            } else {
                if (findInGroupSourceInformation(groupSourceInformation, obj) || groupSourceInformation.getClosed()) {
                    return;
                }
                appendTraceFrame(groupSourceInformation, null);
            }
        }
    }

    public abstract GroupSourceInformation sourceInformationOf(Anchor anchor);

    public final List<ComposeStackTraceFrame> trace() {
        return this._trace;
    }
}
