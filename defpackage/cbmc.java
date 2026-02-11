package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class cbmc extends fcyv {
    Object a;
    Object b;
    /* synthetic */ Object c;
    final /* synthetic */ cbmh d;
    int e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cbmc(cbmh cbmhVar, fcxy fcxyVar) {
        super(fcxyVar);
        this.d = cbmhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final Object b(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.f(null, null, this);
    }
}
