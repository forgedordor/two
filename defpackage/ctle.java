package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class ctle implements fdau {
    final /* synthetic */ ctlz a;
    final /* synthetic */ ctju b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ctle(ctlz ctlzVar, ctju ctjuVar) {
        this.a = ctlzVar;
        this.b = ctjuVar;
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
            ctlw.c(this.a.b, this.b.b, hmlVar, 0);
        }
        return fctx.a;
    }
}
