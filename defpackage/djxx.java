package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class djxx implements fdat {
    final /* synthetic */ djyr a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public djxx(djyr djyrVar) {
        this.a = djyrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        hml hmlVar = (hml) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && hmlVar.I()) {
            hmlVar.s();
        } else {
            djyr djyrVar = this.a;
            djyg.m(djyrVar.b, djyrVar.d, null, hmlVar, 0, 4);
        }
        return fctx.a;
    }
}
