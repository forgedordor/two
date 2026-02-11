package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class zpz implements aalp {
    private final fcsu a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public zpz(fcsu fcsuVar) {
        fcsuVar.getClass();
        this.a = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aalp, java.lang.AutoCloseable
    public final void close() {
        awgn awgnVar = (awgn) this.a.b();
        if (awgnVar.f != null) {
            awgnVar.a();
            awgnVar.f = null;
        }
    }
}
