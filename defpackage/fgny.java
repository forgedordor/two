package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fgny extends fgoz {
    private final fgnt b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fgny(fgnt fgntVar, fgna fgnaVar) {
        super(fgmu.l, fgnaVar);
        this.b = fgntVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgoo, defpackage.fgms
    public final int a(long j) {
        return this.b.U(j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgoo, defpackage.fgms
    public final int c() {
        return 53;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgoz, defpackage.fgms
    public final int d() {
        return 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgoz, defpackage.fgoo, defpackage.fgms
    public final long f(long j) {
        return super.f(j + 259200000);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgoz, defpackage.fgoo, defpackage.fgms
    public final long g(long j) {
        return super.g(j + 259200000) - 259200000;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgms
    public final fgna s() {
        return this.b.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgoo
    public final int w(long j) {
        fgnt fgntVar = this.b;
        return fgntVar.W(fgntVar.X(j));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgoz
    protected final int x(long j, int i) {
        if (i > 52) {
            return w(j);
        }
        return 52;
    }
}
