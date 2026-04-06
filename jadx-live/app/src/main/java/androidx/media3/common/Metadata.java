package androidx.media3.common;

import androidx.annotation.Nullable;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import java.util.Arrays;
import java.util.List;
import p3.p0;
import p3.q0;
import p3.s0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
@UnstableApi
public final class Metadata {
    private final Entry[] entries;
    public final long presentationTimeUs;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public interface Entry {
        @Nullable
        default byte[] getWrappedMetadataBytes() {
            return null;
        }

        @Nullable
        default Format getWrappedMetadataFormat() {
            return null;
        }

        default void populateMediaMetadata(MediaMetadata.Builder builder) {
        }
    }

    public Metadata(Entry... entryArr) {
        this(C.TIME_UNSET, entryArr);
    }

    @Nullable
    private <T extends Entry> T entryIfMatches(Entry entry, Class<T> cls, o3.o oVar) {
        if (!cls.isAssignableFrom(entry.getClass())) {
            return null;
        }
        T tCast = cls.cast(entry);
        if (oVar.apply(tCast)) {
            return tCast;
        }
        return null;
    }

    public Metadata copyWithAppendedEntries(Entry... entryArr) {
        return entryArr.length == 0 ? this : new Metadata(this.presentationTimeUs, (Entry[]) Util.nullSafeArrayConcatenation(this.entries, entryArr));
    }

    public Metadata copyWithAppendedEntriesFrom(@Nullable Metadata metadata) {
        return metadata == null ? this : copyWithAppendedEntries(metadata.entries);
    }

    public Metadata copyWithPresentationTimeUs(long j10) {
        return this.presentationTimeUs == j10 ? this : new Metadata(j10, this.entries);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && Metadata.class == obj.getClass()) {
            Metadata metadata = (Metadata) obj;
            if (Arrays.equals(this.entries, metadata.entries) && this.presentationTimeUs == metadata.presentationTimeUs) {
                return true;
            }
        }
        return false;
    }

    public Entry get(int i10) {
        return this.entries[i10];
    }

    public <T extends Entry> s0 getEntriesOfType(Class<T> cls) {
        q0 q0Var = s0.k;
        p0 p0Var = new p0();
        for (Entry entry : this.entries) {
            if (cls.isAssignableFrom(entry.getClass())) {
                p0Var.c(cls.cast(entry));
            }
        }
        return p0Var.g();
    }

    @Nullable
    public <T extends Entry> T getFirstEntryOfType(Class<T> cls) {
        return (T) getFirstMatchingEntry(cls, o3.u.f2744j);
    }

    @Nullable
    public <T extends Entry> T getFirstMatchingEntry(Class<T> cls, o3.o oVar) {
        for (Entry entry : this.entries) {
            T t2 = (T) entryIfMatches(entry, cls, oVar);
            if (t2 != null) {
                return t2;
            }
        }
        return null;
    }

    public <T extends Entry> s0 getMatchingEntries(Class<T> cls, o3.o oVar) {
        q0 q0Var = s0.k;
        p0 p0Var = new p0();
        for (Entry entry : this.entries) {
            Entry entryEntryIfMatches = entryIfMatches(entry, cls, oVar);
            if (entryEntryIfMatches != null) {
                p0Var.c(entryEntryIfMatches);
            }
        }
        return p0Var.g();
    }

    public int hashCode() {
        return pa.e.F(this.presentationTimeUs) + (Arrays.hashCode(this.entries) * 31);
    }

    public int length() {
        return this.entries.length;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder("entries=");
        sb.append(Arrays.toString(this.entries));
        if (this.presentationTimeUs == C.TIME_UNSET) {
            str = "";
        } else {
            str = ", presentationTimeUs=" + this.presentationTimeUs;
        }
        sb.append(str);
        return sb.toString();
    }

    public Metadata(long j10, Entry... entryArr) {
        this.presentationTimeUs = j10;
        this.entries = entryArr;
    }

    public Metadata(List<? extends Entry> list) {
        this((Entry[]) list.toArray(new Entry[0]));
    }

    public Metadata(long j10, List<? extends Entry> list) {
        this(j10, (Entry[]) list.toArray(new Entry[0]));
    }
}
