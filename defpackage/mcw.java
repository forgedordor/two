package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class mcw extends Exception {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public mcw(String str) {
        super(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static mcw a(Exception exc) {
        return exc instanceof mcw ? (mcw) exc : new mcw(exc, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public mcw(Throwable th) {
        super(th);
    }

    public mcw(Throwable th, byte[] bArr) {
        super(th);
    }
}
