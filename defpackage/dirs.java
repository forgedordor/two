package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dirs implements fdau {
    final /* synthetic */ diql a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dirs(diql diqlVar) {
        this.a = diqlVar;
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
            dirw.h(this.a.a, hmlVar, 0);
        }
        return fctx.a;
    }
}
