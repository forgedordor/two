package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cmty extends Exception {
    private static final long serialVersionUID = 1;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cmty() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public cmty(String str) {
        super(str);
    }

    public cmty(Throwable th) {
        super("caught exception in sending ", th);
    }
}
