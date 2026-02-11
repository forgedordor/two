package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dlds implements fdau {
    final /* synthetic */ dlfr a;
    final /* synthetic */ hox b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dlds(dlfr dlfrVar, hox hoxVar) {
        this.a = dlfrVar;
        this.b = hoxVar;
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
            dldw.f(this.a, this.b, hmlVar, 48, 0);
        }
        return fctx.a;
    }
}
