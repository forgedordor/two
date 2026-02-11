package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class erw implements ept {
    final /* synthetic */ etv a;
    final /* synthetic */ boolean b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public erw(etv etvVar, boolean z) {
        this.a = etvVar;
        this.b = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ept
    public final float a() {
        etv etvVar = this.a;
        return eua.a(etvVar.x(), etvVar.b());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ept
    public final float b() {
        return etg.a(this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ept
    public final int c() {
        etv etvVar = this.a;
        return etvVar.x().a() + etvVar.x().d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ept
    public final int d() {
        etv etvVar = this.a;
        return (int) (etvVar.x().e == dwm.a ? etvVar.x().b() & 4294967295L : etvVar.x().b() >> 32);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ept
    public final jro e() {
        return this.b ? new jro(this.a.b(), 1) : new jro(1, this.a.b());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ept
    public final Object f(int i, fcxy fcxyVar) {
        etv etvVar = this.a;
        Object objE = etvVar.e(dod.a, new etu(etvVar, i, null), fcxyVar);
        fcyl fcylVar = fcyl.a;
        if (objE != fcylVar) {
            objE = fctx.a;
        }
        return objE == fcylVar ? objE : fctx.a;
    }
}
