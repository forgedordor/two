package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cdmo {
    private final AtomicInteger a = new AtomicInteger(cdmn.a.ordinal());

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final cdmn a() {
        return (cdmn) cdmn.d.get(this.a.get());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(cdmn cdmnVar) {
        cdmnVar.getClass();
        this.a.set(cdmnVar.ordinal());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean c() {
        return a() != cdmn.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean d() {
        return a() == cdmn.c && c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean e() {
        if (c()) {
            return a() == cdmn.b;
        }
        throw new IllegalStateException("TrustedContactsInMemory cache is not initialized. Cannot be used to determine the supervision status.");
    }
}
