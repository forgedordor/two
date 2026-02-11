package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class thv implements fdat {
    final /* synthetic */ tip a;
    final /* synthetic */ ftn b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public thv(tip tipVar, ftn ftnVar) {
        this.a = tipVar;
        this.b = ftnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        hml hmlVar = (hml) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && hmlVar.I()) {
            hmlVar.s();
        } else {
            tht.b((tio) hro.a(this.a.a, hmlVar).a(), this.b, hmlVar, 48);
        }
        return fctx.a;
    }
}
