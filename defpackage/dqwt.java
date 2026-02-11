package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dqwt extends Exception {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dqwt() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public dqwt(byte[] bArr) {
        super("Cannot set query for invalid data source.");
    }

    public dqwt(Throwable th) {
        super("db query cancelled", th);
    }
}
