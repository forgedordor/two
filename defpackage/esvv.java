package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class esvv extends Exception {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public esvv(Throwable th) {
        super(th);
        setStackTrace(ekwq.b(ekrn.class, -1, 2));
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        return this;
    }
}
