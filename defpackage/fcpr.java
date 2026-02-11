package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fcpr implements fcmv {
    public final ffez a;
    private int b;
    private int c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fcpr(ffez ffezVar, int i) {
        this.a = ffezVar;
        this.b = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcmv
    public final int a() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcmv
    public final int b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcmv
    public final void c(byte b) {
        this.a.P(b);
        this.b--;
        this.c++;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcmv
    public final void d(byte[] bArr, int i, int i2) {
        this.a.N(bArr, i, i2);
        this.b -= i2;
        this.c += i2;
    }
}
