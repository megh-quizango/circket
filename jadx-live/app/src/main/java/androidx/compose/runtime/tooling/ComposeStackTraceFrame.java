package androidx.compose.runtime.tooling;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class ComposeStackTraceFrame {
    public static final int $stable = 8;
    private final Integer groupOffset;
    private final SourceInformation sourceInfo;

    public ComposeStackTraceFrame(SourceInformation sourceInformation, Integer num) {
        this.sourceInfo = sourceInformation;
        this.groupOffset = num;
    }

    public static /* synthetic */ ComposeStackTraceFrame copy$default(ComposeStackTraceFrame composeStackTraceFrame, SourceInformation sourceInformation, Integer num, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            sourceInformation = composeStackTraceFrame.sourceInfo;
        }
        if ((i10 & 2) != 0) {
            num = composeStackTraceFrame.groupOffset;
        }
        return composeStackTraceFrame.copy(sourceInformation, num);
    }

    public final SourceInformation component1() {
        return this.sourceInfo;
    }

    public final Integer component2() {
        return this.groupOffset;
    }

    public final ComposeStackTraceFrame copy(SourceInformation sourceInformation, Integer num) {
        return new ComposeStackTraceFrame(sourceInformation, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ComposeStackTraceFrame)) {
            return false;
        }
        ComposeStackTraceFrame composeStackTraceFrame = (ComposeStackTraceFrame) obj;
        return s.b(this.sourceInfo, composeStackTraceFrame.sourceInfo) && s.b(this.groupOffset, composeStackTraceFrame.groupOffset);
    }

    public final Integer getGroupOffset() {
        return this.groupOffset;
    }

    public final SourceInformation getSourceInfo() {
        return this.sourceInfo;
    }

    public int hashCode() {
        int iHashCode = this.sourceInfo.hashCode() * 31;
        Integer num = this.groupOffset;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        return "ComposeStackTraceFrame(sourceInfo=" + this.sourceInfo + ", groupOffset=" + this.groupOffset + ')';
    }
}
