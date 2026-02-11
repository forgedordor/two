package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cyhs implements fdat {
    final /* synthetic */ cyhz a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cyhs(cyhz cyhzVar) {
        this.a = cyhzVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        hml hmlVar = (hml) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && hmlVar.I()) {
            hmlVar.s();
        } else {
            this.a.a(egq.c(ics.e, 1.0f), hmlVar, 6);
        }
        return fctx.a;
    }
}
