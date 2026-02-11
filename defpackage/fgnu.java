package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fgnu extends fgoz {
    private final fgnt b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fgnu(fgnt fgntVar, fgna fgnaVar) {
        super(fgmu.i, fgnaVar);
        this.b = fgntVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgoo, defpackage.fgms
    public final int a(long j) {
        fgnt fgntVar = this.b;
        int iY = fgntVar.Y(j);
        return fgntVar.N(j, iY, fgntVar.T(j, iY));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgoo, defpackage.fgms
    public final int c() {
        return 31;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgoz, defpackage.fgms
    public final int d() {
        return 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgms
    public final fgna s() {
        return this.b.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgoo, defpackage.fgms
    public final boolean t(long j) {
        return this.b.af(j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgoo
    public final int w(long j) {
        return this.b.Q(j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgoz
    protected final int x(long j, int i) {
        if (i > 28 || i <= 0) {
            return this.b.Q(j);
        }
        return 28;
    }
}
