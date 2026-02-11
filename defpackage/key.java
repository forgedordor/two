package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: PG */
@fcsv
/* loaded from: classes.dex */
public final class key {
    public final kep a;
    public final AtomicReference b = new AtomicReference(null);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public key(kep kepVar) {
        this.a = kepVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final kfl a() {
        return (kfl) this.b.get();
    }
}
