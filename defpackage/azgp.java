package defpackage;

import j$.util.Optional;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class azgp implements Supplier {
    final /* synthetic */ azgs a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public azgp(azgs azgsVar) {
        this.a = azgsVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.function.Supplier
    public final Object get() {
        azgs azgsVar = this.a;
        Optional optional = azgsVar.b;
        if (optional == null || optional.equals(basg.a)) {
            return null;
        }
        return basg.b(azgsVar.b);
    }
}
