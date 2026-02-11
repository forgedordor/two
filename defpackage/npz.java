package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
abstract class npz {
    protected final nox d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected npz(nox noxVar) {
        this.d = noxVar;
    }

    protected abstract boolean a(mfr mfrVar);

    protected abstract boolean b(mfr mfrVar, long j);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean c(mfr mfrVar, long j) {
        return a(mfrVar) && b(mfrVar, j);
    }
}
