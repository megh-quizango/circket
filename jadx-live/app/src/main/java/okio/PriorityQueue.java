package okio;

import e9.t;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class PriorityQueue {
    public AsyncTimeout[] array = new AsyncTimeout[8];
    public int size;

    private final int compareTo(AsyncTimeout asyncTimeout, AsyncTimeout asyncTimeout2) {
        s.g(asyncTimeout, "<this>");
        return s.j(0L, asyncTimeout2.getTimeoutAt$okio() - asyncTimeout.getTimeoutAt$okio());
    }

    private final void heapifyDown(int i10, AsyncTimeout asyncTimeout) {
        AsyncTimeout asyncTimeout2;
        while (true) {
            int i11 = i10 << 1;
            int i12 = i11 + 1;
            int i13 = this.size;
            if (i12 > i13) {
                if (i11 > i13) {
                    break;
                }
                asyncTimeout2 = this.array[i11];
                s.d(asyncTimeout2);
            } else {
                asyncTimeout2 = this.array[i11];
                s.d(asyncTimeout2);
                AsyncTimeout asyncTimeout3 = this.array[i12];
                s.d(asyncTimeout3);
                if (s.j(0L, asyncTimeout3.getTimeoutAt$okio() - asyncTimeout2.getTimeoutAt$okio()) >= 0) {
                    asyncTimeout2 = asyncTimeout3;
                }
            }
            if (s.j(0L, asyncTimeout2.getTimeoutAt$okio() - asyncTimeout.getTimeoutAt$okio()) <= 0) {
                break;
            }
            int i14 = asyncTimeout2.index;
            asyncTimeout2.index = i10;
            this.array[i10] = asyncTimeout2;
            i10 = i14;
        }
        this.array[i10] = asyncTimeout;
        asyncTimeout.index = i10;
    }

    private final void heapifyUp(int i10, AsyncTimeout asyncTimeout) {
        while (true) {
            int i11 = i10 >> 1;
            if (i11 == 0) {
                break;
            }
            AsyncTimeout asyncTimeout2 = this.array[i11];
            s.d(asyncTimeout2);
            if (s.j(0L, asyncTimeout.getTimeoutAt$okio() - asyncTimeout2.getTimeoutAt$okio()) <= 0) {
                break;
            }
            asyncTimeout2.index = i10;
            this.array[i10] = asyncTimeout2;
            i10 = i11;
        }
        this.array[i10] = asyncTimeout;
        asyncTimeout.index = i10;
    }

    public final void add(AsyncTimeout node) {
        s.g(node, "node");
        int i10 = this.size + 1;
        this.size = i10;
        AsyncTimeout[] asyncTimeoutArr = this.array;
        if (i10 == asyncTimeoutArr.length) {
            AsyncTimeout[] asyncTimeoutArr2 = new AsyncTimeout[i10 * 2];
            t.o(asyncTimeoutArr, asyncTimeoutArr2, 0, 0, 0, 14);
            this.array = asyncTimeoutArr2;
        }
        heapifyUp(i10, node);
    }

    public final AsyncTimeout first() {
        return this.array[1];
    }

    public final void remove(AsyncTimeout node) {
        s.g(node, "node");
        int i10 = node.index;
        if (i10 == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        int i11 = this.size;
        AsyncTimeout asyncTimeout = this.array[i11];
        s.d(asyncTimeout);
        node.index = -1;
        this.array[i11] = null;
        this.size = i11 - 1;
        if (node == asyncTimeout) {
            return;
        }
        int iJ = s.j(0L, asyncTimeout.getTimeoutAt$okio() - node.getTimeoutAt$okio());
        if (iJ == 0) {
            this.array[i10] = asyncTimeout;
            asyncTimeout.index = i10;
        } else if (iJ < 0) {
            heapifyDown(i10, asyncTimeout);
        } else {
            heapifyUp(i10, asyncTimeout);
        }
    }
}
