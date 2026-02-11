package defpackage;

import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class cbrd implements Supplier {
    final /* synthetic */ cbre a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cbrd(cbre cbreVar) {
        this.a = cbreVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.function.Supplier
    public final Object get() {
        cbre cbreVar = this.a;
        awjl awjlVar = cbreVar.b;
        if (awjlVar == null || awjlVar.equals(null)) {
            return null;
        }
        return awjm.b(cbreVar.b);
    }
}
