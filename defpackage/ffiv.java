package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ffiv extends ffip implements ffil {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ffiv() {
        super(128);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ffip, defpackage.ffil
    public final int a(byte[] bArr, int i) {
        int iB = b();
        l(bArr, i, iB);
        return iB;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ffip, defpackage.ffil
    public final int b() {
        return this.e >> 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ffip, defpackage.ffil
    public final String c() {
        return "SHAKE" + this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ffip
    protected final void k() {
        c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void l(byte[] bArr, int i, int i2) {
        if (!this.f) {
            h(15, 4);
        }
        j(bArr, i, i2 * 8);
        i();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ffiv(int i) {
        super(i);
        if (i != 128 && i != 256) {
            throw new IllegalArgumentException(a.e(i, "'bitStrength' ", " not supported for SHAKE"));
        }
    }
}
