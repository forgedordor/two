package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class ftu implements fdat {
    final /* synthetic */ ftl a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ftu(ftl ftlVar) {
        this.a = ftlVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* synthetic */ Object a(Object obj, Object obj2) {
        hml hmlVar = (hml) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && hmlVar.I()) {
            hmlVar.s();
        } else {
            fvx.b(this.a.a, null, 0L, 0L, 0L, 0L, 0, false, 0, 0, null, null, hmlVar, 0, 0, 131070);
        }
        return fctx.a;
    }
}
