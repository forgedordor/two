package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dloo implements fdau {
    final /* synthetic */ dloh a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dloo(dloh dlohVar) {
        this.a = dlohVar;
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
            dlnj.j(this.a.c, hmlVar, 0);
        }
        return fctx.a;
    }
}
