package defpackage;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class qpn implements qpi, qpq {
    private final boolean b;
    private final qof c;
    private final qqi d;
    private boolean e;
    private final Path a = new Path();
    private final qox f = new qox();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public qpn(qof qofVar, quh quhVar, qub qubVar) {
        this.b = qubVar.b;
        this.c = qofVar;
        qqi qqiVarA = qubVar.a.a();
        this.d = qqiVarA;
        quhVar.k(qqiVarA);
        qqiVarA.h(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qpq
    public final void d() {
        this.e = false;
        this.c.invalidateSelf();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    @Override // defpackage.qoy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(List list, List list2) {
        ArrayList arrayList = null;
        for (int i = 0; i < list.size(); i++) {
            qoy qoyVar = (qoy) list.get(i);
            if (qoyVar instanceof qpp) {
                qpp qppVar = (qpp) qoyVar;
                if (qppVar.e == 1) {
                    this.f.a(qppVar);
                    qppVar.a(this);
                } else if (qoyVar instanceof qpm) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add((qpm) qoyVar);
                }
            }
        }
        this.d.e = arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qoy
    public final String g() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qpi
    public final Path i() {
        if (this.e) {
            return this.a;
        }
        Path path = this.a;
        path.reset();
        if (this.b) {
            this.e = true;
            return path;
        }
        Path path2 = (Path) this.d.e();
        if (path2 == null) {
            return path;
        }
        path.set(path2);
        path.setFillType(Path.FillType.EVEN_ODD);
        this.f.b(path);
        this.e = true;
        return path;
    }
}
