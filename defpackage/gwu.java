package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class gwu implements fdat {
    final /* synthetic */ fdau a;
    final /* synthetic */ gwy b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public gwu(fdau fdauVar, gwy gwyVar) {
        this.a = fdauVar;
        this.b = gwyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        hml hmlVar = (hml) obj;
        int iIntValue = ((Number) obj2).intValue();
        int i = iIntValue & 3;
        if (hmlVar.J(i != 2, iIntValue & 1)) {
            this.a.a(this.b, hmlVar, 6);
        } else {
            hmlVar.s();
        }
        return fctx.a;
    }
}
