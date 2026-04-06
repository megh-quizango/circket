package com.google.firebase.database.core.utilities;

import a5.a;
import androidx.compose.foundation.b;
import com.google.firebase.database.snapshot.ChildKey;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class TreeNode<T> {
    public Map<ChildKey, TreeNode<T>> children = new HashMap();
    public T value;

    public String toString(String str) {
        StringBuilder sbT = a.t(str, "<value>: ");
        sbT.append(this.value);
        sbT.append("\n");
        String string = sbT.toString();
        if (this.children.isEmpty()) {
            return b.t(string, str, "<empty>");
        }
        for (Map.Entry<ChildKey, TreeNode<T>> entry : this.children.entrySet()) {
            StringBuilder sbT2 = a.t(string, str);
            sbT2.append(entry.getKey());
            sbT2.append(":\n");
            sbT2.append(entry.getValue().toString(str + "\t"));
            sbT2.append("\n");
            string = sbT2.toString();
        }
        return string;
    }
}
