package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public class fgoq extends fgoo {
    public final fgms b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected fgoq(fgms fgmsVar, fgmu fgmuVar) {
        super(fgmuVar);
        if (fgmsVar == null) {
            throw new IllegalArgumentException("The field must not be null");
        }
        if (!fgmsVar.u()) {
            throw new IllegalArgumentException("The field must be supported");
        }
        this.b = fgmsVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgoo, defpackage.fgms
    public int a(long j) {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgoo, defpackage.fgms
    public int c() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgms
    public int d() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgoo, defpackage.fgms
    public long g(long j) {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgoo, defpackage.fgms
    public long h(long j, int i) {
        return this.b.h(j, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgoo, defpackage.fgms
    public fgna q() {
        return this.b.q();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgms
    public fgna s() {
        return this.b.s();
    }

    @Override // defpackage.fgms
    public final void v() {
    }
}
