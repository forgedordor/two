package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dlcc implements fdau {
    final /* synthetic */ dlcn a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dlcc(dlcn dlcnVar) {
        this.a = dlcnVar;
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
            dlcm.d(hmlVar, 0);
            dlco dlcoVar = this.a.a;
            dlcm.h(dlcoVar.a, dlcoVar.c, dlcoVar.b, hmlVar, 0);
        }
        return fctx.a;
    }
}
