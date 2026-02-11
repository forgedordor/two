package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class djzs implements fdat {
    final /* synthetic */ djzw a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public djzs(djzw djzwVar) {
        this.a = djzwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        hml hmlVar = (hml) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && hmlVar.I()) {
            hmlVar.s();
        } else {
            djzw djzwVar = this.a;
            dtgo.a(djzwVar.d, djzwVar.e, null, false, null, null, hmlVar, 0, 60);
        }
        return fctx.a;
    }
}
