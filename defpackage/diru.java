package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class diru implements fdau {
    final /* synthetic */ diqo a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public diru(diqo diqoVar) {
        this.a = diqoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdau
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
        hml hmlVar = (hml) obj2;
        int iIntValue = ((Number) obj3).intValue();
        ((ede) obj).getClass();
        if ((iIntValue & 17) == 16 && hmlVar.I()) {
            hmlVar.s();
        } else {
            dirw.i(this.a.a, hmlVar, 0);
        }
        return fctx.a;
    }
}
