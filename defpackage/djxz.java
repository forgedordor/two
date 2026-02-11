package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class djxz implements fdat {
    final /* synthetic */ djyr a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public djxz(djyr djyrVar) {
        this.a = djyrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        hml hmlVar = (hml) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && hmlVar.I()) {
            hmlVar.s();
        } else {
            dkqr.h(this.a.a, egq.k(ics.e, 40.0f), hmlVar, 48);
        }
        return fctx.a;
    }
}
