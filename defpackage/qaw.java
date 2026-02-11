package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class qaw extends qaz {
    private final Throwable a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public qaw(Throwable th) {
        this.a = th;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "FAILURE (" + this.a.getMessage() + ")";
    }
}
