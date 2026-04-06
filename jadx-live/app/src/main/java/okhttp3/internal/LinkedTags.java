package okhttp3.internal;

import aa.g;
import aa.n;
import aa.t;
import e9.m0;
import kotlin.jvm.internal.s;
import pa.e;
import z9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
final class LinkedTags<K> extends Tags {
    private final c key;
    private final Tags next;
    private final K value;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkedTags(c key, K value, Tags next) {
        super(null);
        s.g(key, "key");
        s.g(value, "value");
        s.g(next, "next");
        this.key = key;
        this.value = value;
        this.next = next;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LinkedTags toString$lambda$0(LinkedTags it) {
        s.g(it, "it");
        Tags tags = it.next;
        if (tags instanceof LinkedTags) {
            return (LinkedTags) tags;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence toString$lambda$1(LinkedTags it) {
        s.g(it, "it");
        StringBuilder sb = new StringBuilder();
        sb.append(it.key);
        sb.append('=');
        sb.append(it.value);
        return sb.toString();
    }

    @Override // okhttp3.internal.Tags
    public <T> T get(c key) {
        s.g(key, "key");
        return key.equals(this.key) ? (T) e.C(key).cast(this.value) : (T) this.next.get(key);
    }

    @Override // okhttp3.internal.Tags
    public <T> Tags plus(c key, T t2) {
        Tags linkedTags;
        s.g(key, "key");
        if (key.equals(this.key)) {
            linkedTags = this.next;
        } else {
            Tags tagsPlus = this.next.plus(key, null);
            linkedTags = tagsPlus == this.next ? this : new LinkedTags(this.key, this.value, tagsPlus);
        }
        return t2 != null ? new LinkedTags(key, t2, linkedTags) : linkedTags;
    }

    public String toString() {
        final int i10 = 0;
        final int i11 = 1;
        return m0.G(m0.M(t.c(new g(new n(this, 0), new s9.c() { // from class: okhttp3.internal.a
            @Override // s9.c
            public final Object invoke(Object obj) {
                LinkedTags linkedTags = (LinkedTags) obj;
                switch (i10) {
                    case 0:
                        return LinkedTags.toString$lambda$0(linkedTags);
                    default:
                        return LinkedTags.toString$lambda$1(linkedTags);
                }
            }
        }))), null, "{", "}", new s9.c() { // from class: okhttp3.internal.a
            @Override // s9.c
            public final Object invoke(Object obj) {
                LinkedTags linkedTags = (LinkedTags) obj;
                switch (i11) {
                    case 0:
                        return LinkedTags.toString$lambda$0(linkedTags);
                    default:
                        return LinkedTags.toString$lambda$1(linkedTags);
                }
            }
        }, 25);
    }
}
