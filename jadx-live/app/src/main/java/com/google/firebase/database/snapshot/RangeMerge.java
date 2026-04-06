package com.google.firebase.database.snapshot;

import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.utilities.Utilities;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class RangeMerge {
    private final Path optExclusiveStart;
    private final Path optInclusiveEnd;
    private final Node snap;

    public RangeMerge(Path path, Path path2, Node node) {
        this.optExclusiveStart = path;
        this.optInclusiveEnd = path2;
        this.snap = node;
    }

    private Node updateRangeInNode(Path path, Node node, Node node2) {
        Path path2 = this.optExclusiveStart;
        boolean z10 = true;
        int iCompareTo = path2 == null ? 1 : path.compareTo(path2);
        Path path3 = this.optInclusiveEnd;
        int iCompareTo2 = path3 == null ? -1 : path.compareTo(path3);
        Path path4 = this.optExclusiveStart;
        int i10 = 0;
        boolean z11 = path4 != null && path.contains(path4);
        Path path5 = this.optInclusiveEnd;
        boolean z12 = path5 != null && path.contains(path5);
        if (iCompareTo > 0 && iCompareTo2 < 0 && !z12) {
            return node2;
        }
        if (iCompareTo > 0 && z12 && node2.isLeafNode()) {
            return node2;
        }
        if (iCompareTo > 0 && iCompareTo2 == 0) {
            Utilities.hardAssert(z12);
            Utilities.hardAssert(!node2.isLeafNode());
            return node.isLeafNode() ? EmptyNode.Empty() : node;
        }
        if (!z11 && !z12) {
            if (iCompareTo2 <= 0 && iCompareTo > 0) {
                z10 = false;
            }
            Utilities.hardAssert(z10);
            return node;
        }
        HashSet hashSet = new HashSet();
        Iterator<NamedNode> it = node.iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().getName());
        }
        Iterator<NamedNode> it2 = node2.iterator();
        while (it2.hasNext()) {
            hashSet.add(it2.next().getName());
        }
        ArrayList arrayList = new ArrayList(hashSet.size() + 1);
        arrayList.addAll(hashSet);
        if (!node2.getPriority().isEmpty() || !node.getPriority().isEmpty()) {
            arrayList.add(ChildKey.getPriorityKey());
        }
        int size = arrayList.size();
        Node nodeUpdateImmediateChild = node;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            ChildKey childKey = (ChildKey) obj;
            Node immediateChild = node.getImmediateChild(childKey);
            Node nodeUpdateRangeInNode = updateRangeInNode(path.child(childKey), node.getImmediateChild(childKey), node2.getImmediateChild(childKey));
            if (nodeUpdateRangeInNode != immediateChild) {
                nodeUpdateImmediateChild = nodeUpdateImmediateChild.updateImmediateChild(childKey, nodeUpdateRangeInNode);
            }
        }
        return nodeUpdateImmediateChild;
    }

    public Node applyTo(Node node) {
        return updateRangeInNode(Path.getEmptyPath(), node, this.snap);
    }

    public Path getEnd() {
        return this.optInclusiveEnd;
    }

    public Path getStart() {
        return this.optExclusiveStart;
    }

    public String toString() {
        return "RangeMerge{optExclusiveStart=" + this.optExclusiveStart + ", optInclusiveEnd=" + this.optInclusiveEnd + ", snap=" + this.snap + '}';
    }

    public RangeMerge(com.google.firebase.database.connection.RangeMerge rangeMerge) {
        List<String> optExclusiveStart = rangeMerge.getOptExclusiveStart();
        this.optExclusiveStart = optExclusiveStart != null ? new Path(optExclusiveStart) : null;
        List<String> optInclusiveEnd = rangeMerge.getOptInclusiveEnd();
        this.optInclusiveEnd = optInclusiveEnd != null ? new Path(optInclusiveEnd) : null;
        this.snap = NodeUtilities.NodeFromJSON(rangeMerge.getSnap());
    }
}
