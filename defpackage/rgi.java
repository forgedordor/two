package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class rgi extends RuntimeException {
    private static final long serialVersionUID = -7530898992688511851L;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public rgi(Throwable th) {
        super("Unexpected exception thrown by non-Glide code", th);
    }
}
