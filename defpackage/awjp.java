package defpackage;

import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class awjp implements Supplier {
    final /* synthetic */ awjq a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public awjp(awjq awjqVar) {
        this.a = awjqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.function.Supplier
    public final Object get() {
        awjq awjqVar = this.a;
        awjl awjlVar = awjqVar.a;
        if (awjlVar == null || awjlVar.equals(null)) {
            return null;
        }
        return awjm.b(awjqVar.a);
    }
}
