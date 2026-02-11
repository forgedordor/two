package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dldv implements fdau {
    final /* synthetic */ dlfr a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dldv(dlfr dlfrVar) {
        this.a = dlfrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdau
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
        hml hmlVar = (hml) obj2;
        int iIntValue = ((Number) obj3).intValue();
        ((ego) obj).getClass();
        if ((iIntValue & 17) == 16 && hmlVar.I()) {
            hmlVar.s();
        } else {
            dldw.f(this.a, null, hmlVar, 0, 2);
        }
        return fctx.a;
    }
}
