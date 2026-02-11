package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dizp implements fdat {
    final /* synthetic */ dkpi a;
    final /* synthetic */ dizu b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dizp(dkpi dkpiVar, dizu dizuVar) {
        this.a = dkpiVar;
        this.b = dizuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        hml hmlVar = (hml) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && hmlVar.I()) {
            hmlVar.s();
        } else {
            dizs.c(this.a, this.b.e.a, hmlVar, 0);
        }
        return fctx.a;
    }
}
