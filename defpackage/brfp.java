package defpackage;

import j$.time.Instant;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class brfp implements Supplier {
    final /* synthetic */ brfq a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public brfp(brfq brfqVar) {
        this.a = brfqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.function.Supplier
    public final Object get() {
        brfq brfqVar = this.a;
        Instant instant = brfqVar.b;
        if (instant == null || instant.equals(Instant.EPOCH)) {
            return null;
        }
        return Long.valueOf(barq.a(brfqVar.b));
    }
}
