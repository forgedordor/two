package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class nfv {
    public long a;
    public long b;
    public nio c;
    public nfv d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public nfv(long j) {
        c(j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int a(long j) {
        long j2 = j - this.a;
        int i = this.c.b;
        return (int) j2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final nfv b() {
        this.c = null;
        nfv nfvVar = this.d;
        this.d = null;
        return nfvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(long j) {
        mee.c(this.c == null);
        this.a = j;
        this.b = j + 65536;
    }
}
