package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class ctzn implements fdau {
    final /* synthetic */ ctye a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ctzn(ctye ctyeVar) {
        this.a = ctyeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdau
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
        hml hmlVar = (hml) obj2;
        int iIntValue = ((Number) obj3).intValue();
        ((eih) obj).getClass();
        if ((iIntValue & 17) == 16 && hmlVar.I()) {
            hmlVar.s();
        } else {
            ctra.j(this.a.e, null, hmlVar, 0);
        }
        return fctx.a;
    }
}
