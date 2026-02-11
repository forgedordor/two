package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cwup implements fdau {
    final /* synthetic */ juo a;
    final /* synthetic */ jyq b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cwup(juo juoVar, jyq jyqVar) {
        this.a = juoVar;
        this.b = jyqVar;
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
            exb.b(this.a, null, this.b, null, 0, false, 0, 0, null, null, hmlVar, 0, 0, 2042);
        }
        return fctx.a;
    }
}
