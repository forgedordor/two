package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class bzcz extends fcyv {
    /* synthetic */ Object a;
    final /* synthetic */ bzda b;
    int c;
    eqjv d;
    bzbz e;
    bzda f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bzcz(bzda bzdaVar, fcxy fcxyVar) {
        super(fcxyVar);
        this.b = bzdaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final Object b(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        Object objE = this.b.c(null, null, null, this);
        return objE == fcyl.a ? objE : new fctk(objE);
    }
}
