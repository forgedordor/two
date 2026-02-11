package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class pha implements AutoCloseable {
    public final phb a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public pha(phb phbVar) {
        this.a = phbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.AutoCloseable
    public final void close() {
        this.a.a.close();
    }
}
