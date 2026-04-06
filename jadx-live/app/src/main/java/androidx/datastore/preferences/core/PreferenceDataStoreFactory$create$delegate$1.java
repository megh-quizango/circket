package androidx.datastore.preferences.core;

import ba.a0;
import java.io.File;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import s9.a;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class PreferenceDataStoreFactory$create$delegate$1 extends t implements a {
    final /* synthetic */ a $produceFile;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreferenceDataStoreFactory$create$delegate$1(a aVar) {
        super(0);
        this.$produceFile = aVar;
    }

    @Override // s9.a
    public final File invoke() {
        String strSubstring;
        File file = (File) this.$produceFile.invoke();
        s.g(file, "<this>");
        String name = file.getName();
        s.f(name, "getName(...)");
        int iE = a0.E(name, '.', 0, 6);
        if (iE == -1) {
            strSubstring = "";
        } else {
            strSubstring = name.substring(iE + 1, name.length());
            s.f(strSubstring, "substring(...)");
        }
        if (strSubstring.equals("preferences_pb")) {
            File absoluteFile = file.getAbsoluteFile();
            s.f(absoluteFile, "file.absoluteFile");
            return absoluteFile;
        }
        throw new IllegalStateException(("File extension for file: " + file + " does not match required extension for Preferences file: preferences_pb").toString());
    }
}
