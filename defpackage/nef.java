package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class nef implements nel, nek {
    public final nen a;
    public final long b;
    public nep c;
    public nel d;
    public long e = -9223372036854775807L;
    private nek f;
    private final niu g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public nef(nen nenVar, niu niuVar, long j) {
        this.a = nenVar;
        this.g = niuVar;
        this.b = j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final long p(long j) {
        long j2 = this.e;
        return j2 != -9223372036854775807L ? j2 : j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nel
    public final long a(long j, mtq mtqVar) {
        nel nelVar = this.d;
        String str = mgb.a;
        return nelVar.a(j, mtqVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ngd
    public final /* bridge */ /* synthetic */ void b(nge ngeVar) {
        nek nekVar = this.f;
        String str = mgb.a;
        nekVar.b(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nel, defpackage.nge
    public final long c() {
        nel nelVar = this.d;
        String str = mgb.a;
        return nelVar.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nek
    public final void d(nel nelVar) {
        nek nekVar = this.f;
        String str = mgb.a;
        nekVar.d(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nel, defpackage.nge
    public final long e() {
        nel nelVar = this.d;
        String str = mgb.a;
        return nelVar.e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nel
    public final long f() {
        nel nelVar = this.d;
        String str = mgb.a;
        return nelVar.f();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nel
    public final long g(long j) {
        nel nelVar = this.d;
        String str = mgb.a;
        return nelVar.g(j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nel
    public final long h(nif[] nifVarArr, boolean[] zArr, ngc[] ngcVarArr, boolean[] zArr2, long j) {
        long j2 = this.e;
        long j3 = (j2 == -9223372036854775807L || j != this.b) ? j : j2;
        this.e = -9223372036854775807L;
        nel nelVar = this.d;
        String str = mgb.a;
        return nelVar.h(nifVarArr, zArr, ngcVarArr, zArr2, j3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nel
    public final ngo i() {
        nel nelVar = this.d;
        String str = mgb.a;
        return nelVar.i();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nel
    public final void j() {
        nel nelVar = this.d;
        if (nelVar != null) {
            nelVar.j();
            return;
        }
        nep nepVar = this.c;
        if (nepVar != null) {
            nepVar.t();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nel
    public final void k(nek nekVar, long j) {
        this.f = nekVar;
        nel nelVar = this.d;
        if (nelVar != null) {
            nelVar.k(this, p(this.b));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nel, defpackage.nge
    public final void l(long j) {
        nel nelVar = this.d;
        String str = mgb.a;
        nelVar.l(j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void m(nen nenVar) {
        long jP = p(this.b);
        nep nepVar = this.c;
        mee.f(nepVar);
        nel nelVarW = nepVar.w(nenVar, this.g, jP);
        this.d = nelVarW;
        if (this.f != null) {
            nelVarW.k(this, jP);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nel, defpackage.nge
    public final boolean n(msd msdVar) {
        nel nelVar = this.d;
        return nelVar != null && nelVar.n(msdVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nel, defpackage.nge
    public final boolean o() {
        nel nelVar = this.d;
        return nelVar != null && nelVar.o();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nel
    public final void q(long j) {
        nel nelVar = this.d;
        String str = mgb.a;
        nelVar.q(j);
    }
}
