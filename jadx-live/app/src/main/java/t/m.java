package t;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import u.w;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class m implements n, k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f3620a = new Path();
    public final Path b = new Path();
    public final Path c = new Path();
    public final ArrayList d = new ArrayList();
    public final z.l e;

    public m(z.l lVar) {
        lVar.getClass();
        this.e = lVar;
    }

    public final void a(Path.Op op) {
        Path path = this.b;
        path.reset();
        Path path2 = this.f3620a;
        path2.reset();
        ArrayList arrayList = this.d;
        for (int size = arrayList.size() - 1; size >= 1; size--) {
            n nVar = (n) arrayList.get(size);
            if (nVar instanceof e) {
                e eVar = (e) nVar;
                ArrayList arrayList2 = (ArrayList) eVar.g();
                for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                    Path path3 = ((n) arrayList2.get(size2)).getPath();
                    Matrix matrixE = eVar.d;
                    w wVar = eVar.l;
                    if (wVar != null) {
                        matrixE = wVar.e();
                    } else {
                        matrixE.reset();
                    }
                    path3.transform(matrixE);
                    path.addPath(path3);
                }
            } else {
                path.addPath(nVar.getPath());
            }
        }
        int i10 = 0;
        n nVar2 = (n) arrayList.get(0);
        if (nVar2 instanceof e) {
            e eVar2 = (e) nVar2;
            List listG = eVar2.g();
            while (true) {
                ArrayList arrayList3 = (ArrayList) listG;
                if (i10 >= arrayList3.size()) {
                    break;
                }
                Path path4 = ((n) arrayList3.get(i10)).getPath();
                Matrix matrixE2 = eVar2.d;
                w wVar2 = eVar2.l;
                if (wVar2 != null) {
                    matrixE2 = wVar2.e();
                } else {
                    matrixE2.reset();
                }
                path4.transform(matrixE2);
                path2.addPath(path4);
                i10++;
            }
        } else {
            path2.set(nVar2.getPath());
        }
        this.c.op(path2, path, op);
    }

    @Override // t.d
    public final void b(List list, List list2) {
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i10 >= arrayList.size()) {
                return;
            }
            ((n) arrayList.get(i10)).b(list, list2);
            i10++;
        }
    }

    @Override // t.k
    public final void g(ListIterator listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            d dVar = (d) listIterator.previous();
            if (dVar instanceof n) {
                this.d.add((n) dVar);
                listIterator.remove();
            }
        }
    }

    @Override // t.n
    public final Path getPath() {
        Path path = this.c;
        path.reset();
        z.l lVar = this.e;
        if (!lVar.b) {
            int iOrdinal = lVar.f4046a.ordinal();
            if (iOrdinal == 0) {
                int i10 = 0;
                while (true) {
                    ArrayList arrayList = this.d;
                    if (i10 >= arrayList.size()) {
                        break;
                    }
                    path.addPath(((n) arrayList.get(i10)).getPath());
                    i10++;
                }
            } else {
                if (iOrdinal == 1) {
                    a(Path.Op.UNION);
                    return path;
                }
                if (iOrdinal == 2) {
                    a(Path.Op.REVERSE_DIFFERENCE);
                    return path;
                }
                if (iOrdinal == 3) {
                    a(Path.Op.INTERSECT);
                    return path;
                }
                if (iOrdinal == 4) {
                    a(Path.Op.XOR);
                    return path;
                }
            }
        }
        return path;
    }
}
