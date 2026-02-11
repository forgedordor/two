package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class abrq extends RuntimeException {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public abrq() {
        super("Received a failed response from Ditto");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public abrq(Throwable th) {
        super("Could not parse conversation reply payload", th);
    }
}
