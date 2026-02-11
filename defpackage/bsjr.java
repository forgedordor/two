package defpackage;

import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class bsjr implements Supplier {
    final /* synthetic */ bsjs a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bsjr(bsjs bsjsVar) {
        this.a = bsjsVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.function.Supplier
    public final Object get() {
        bsjs bsjsVar = this.a;
        basd basdVar = bsjsVar.a;
        if (basdVar == null || basdVar.equals(basd.a)) {
            return null;
        }
        return basd.d(bsjsVar.a);
    }
}
