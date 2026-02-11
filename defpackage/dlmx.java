package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dlmx implements fdat {
    final /* synthetic */ djrr a;
    final /* synthetic */ dihq b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dlmx(djrr djrrVar, dihq dihqVar) {
        this.a = djrrVar;
        this.b = dihqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        hml hmlVar = (hml) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && hmlVar.I()) {
            hmlVar.s();
        } else {
            inz inzVarB = djrs.b(this.a, hmlVar);
            dihq dihqVar = this.b;
            hmlVar.v(-1725588090);
            long j = dihqVar.i ? ((ije) hmlVar.e(gea.a)).i : ije.h;
            String str = dihqVar.a;
            hmlVar.o();
            dtfn.a(inzVarB, str, null, j, hmlVar, 0, 4);
        }
        return fctx.a;
    }
}
