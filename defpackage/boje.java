package defpackage;

import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class boje implements Supplier {
    final /* synthetic */ bojh a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boje(bojh bojhVar) {
        this.a = bojhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.function.Supplier
    public final Object get() {
        bojh bojhVar = this.a;
        awjl awjlVar = bojhVar.C;
        if (awjlVar == null || awjlVar.equals(null)) {
            return null;
        }
        return awjm.b(bojhVar.C);
    }
}
