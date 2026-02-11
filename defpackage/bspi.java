package defpackage;

import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class bspi implements Supplier {
    final /* synthetic */ bspj a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bspi(bspj bspjVar) {
        this.a = bspjVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.function.Supplier
    public final Object get() {
        bspj bspjVar = this.a;
        cgzx cgzxVar = bspjVar.a;
        if (cgzxVar == null || cgzxVar.equals(null)) {
            return null;
        }
        return chbt.b(bspjVar.a);
    }
}
