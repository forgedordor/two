package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class fdz implements kel {
    private final kel a;
    private final int b;
    private final int c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdz(kel kelVar, int i, int i2) {
        this.a = kelVar;
        this.b = i;
        this.c = i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kel
    public final int a(int i) {
        int iA = this.a.a(i);
        if (i >= 0 && i <= this.b) {
            fea.b(iA, this.c, i);
        }
        return iA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kel
    public final int b(int i) {
        int iB = this.a.b(i);
        if (i >= 0 && i <= this.c) {
            fea.c(iB, this.b, i);
        }
        return iB;
    }
}
