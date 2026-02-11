package defpackage;

import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class brfo implements Supplier {
    final /* synthetic */ brfq a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public brfo(brfq brfqVar) {
        this.a = brfqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.function.Supplier
    public final Object get() {
        brfq brfqVar = this.a;
        bash bashVar = brfqVar.a;
        if (bashVar == null || bashVar.equals(bash.a)) {
            return null;
        }
        return Long.valueOf(bash.a(brfqVar.a));
    }
}
