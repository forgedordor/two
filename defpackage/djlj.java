package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class djlj implements fdau {
    final /* synthetic */ ghy a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public djlj(ghy ghyVar) {
        this.a = ghyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdau
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
        hml hmlVar = (hml) obj2;
        int iIntValue = ((Number) obj3).intValue();
        ((edp) obj).getClass();
        if ((iIntValue & 17) == 16 && hmlVar.I()) {
            hmlVar.s();
        } else {
            dter.a(this.a, null, null, null, null, null, false, hmlVar, 0);
        }
        return fctx.a;
    }
}
