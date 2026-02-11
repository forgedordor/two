package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ibc extends hzg {
    public fdap a;
    public final long b;
    private final hzg c;
    private final boolean d;
    private final boolean e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ibc(hzg hzgVar, fdap fdapVar, boolean z, boolean z2) {
        fdap fdapVarK;
        super(0L, hzn.a);
        fdap fdapVar2 = hzt.a;
        this.c = hzgVar;
        this.d = z;
        this.e = z2;
        this.a = hzt.p(fdapVar, (hzgVar == null || (fdapVarK = hzgVar.k()) == null) ? hzt.i.a : fdapVarK, z);
        this.b = hxr.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final hzg a() {
        hzg hzgVar = this.c;
        return hzgVar == null ? hzt.i : hzgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hzg
    public final hzg b(fdap fdapVar) {
        fdap fdapVarP = hzt.p(fdapVar, this.a, true);
        return !this.d ? hzt.a(a().b(null), fdapVarP, true) : a().b(fdapVarP);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hzg
    public final void d() {
        hzg hzgVar;
        D();
        if (!this.e || (hzgVar = this.c) == null) {
            return;
        }
        hzgVar.d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hzg
    public final void e() {
        a().e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hzg
    public final /* bridge */ /* synthetic */ void f() {
        iag.a();
        throw new fcta();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hzg
    public final /* bridge */ /* synthetic */ void g() {
        iag.a();
        throw new fcta();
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
        a().p(iawVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hzg
    public final boolean u() {
        return a().u();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hzg
    public final long v() {
        return a().v();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hzg
    public final hzn x() {
        return a().x();
    }
}
