package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dlnc implements fdat {
    final /* synthetic */ djrr a;
    final /* synthetic */ dihq b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dlnc(djrr djrrVar, dihq dihqVar) {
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
            dtfn.a(djrs.b(this.a, hmlVar), this.b.a, null, 0L, hmlVar, 0, 12);
        }
        return fctx.a;
    }
}
