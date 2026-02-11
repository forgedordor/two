package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class gwi implements fdau {
    final /* synthetic */ fdat a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public gwi(fdat fdatVar) {
        this.a = fdatVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdau
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
        hml hmlVar = (hml) obj2;
        int iIntValue = ((Number) obj3).intValue();
        int i = iIntValue & 17;
        if (hmlVar.J(i != 16, iIntValue & 1)) {
            gwo.d(this.a, hmlVar, 0);
        } else {
            hmlVar.s();
        }
        return fctx.a;
    }
}
