package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class obs implements oag {
    public static final String a = ocw.a;
    public final oag b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public obs(oag oagVar) {
        this.b = oagVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.oag, java.lang.AutoCloseable
    public final void close() {
        this.b.close();
    }
}
