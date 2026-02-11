package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dkqe implements fdat {
    final /* synthetic */ dkri a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dkqe(dkri dkriVar) {
        this.a = dkriVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        hml hmlVar = (hml) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && hmlVar.I()) {
            hmlVar.s();
        } else {
            dkqr.a((dkpi) this.a.c().get(1), null, hmlVar, 48);
        }
        return fctx.a;
    }
}
