package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class hzd extends hzg {
    private final fdap a;
    private int b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public hzd(long j, hzn hznVar, fdap fdapVar) {
        super(j, hznVar);
        this.a = fdapVar;
        this.b = 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hzg
    public final hzg b(fdap fdapVar) {
        hzt.w(this);
        return new hzc(this.i, this.h, hzt.p(fdapVar, this.a, true), this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hzg
    public final void d() {
        if (this.j) {
            return;
        }
        g();
        super.d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hzg
    public final void f() {
        this.b++;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hzg
    public final void g() {
        int i = this.b - 1;
        this.b = i;
        if (i == 0) {
            y();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hzg
    public final /* synthetic */ fdap k() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hzg
    public final fdap m() {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hzg
    public final void p(iaw iawVar) {
        hzt.A();
        throw new fcta();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hzg
    public final boolean u() {
        return true;
    }

    @Override // defpackage.hzg
    public final void e() {
    }
}
