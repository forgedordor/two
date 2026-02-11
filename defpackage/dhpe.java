package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dhpe implements dhoz {
    public final dhpd a;
    private final dhoz b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dhpe(dhpd dhpdVar, dhoz dhozVar) {
        this.a = dhpdVar;
        this.b = dhozVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dhoz
    public final dhpa a(dhuu dhuuVar) {
        return this.b.a(dhuuVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.b.close();
    }
}
