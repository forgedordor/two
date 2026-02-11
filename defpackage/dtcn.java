package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dtcn implements fdat {
    final /* synthetic */ fdat a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dtcn(fdat fdatVar) {
        this.a = fdatVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        hml hmlVar = (hml) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && hmlVar.I()) {
            hmlVar.s();
        } else {
            fdat fdatVar = this.a;
            if (fdatVar != null) {
                fdatVar.a(hmlVar, 0);
            }
        }
        return fctx.a;
    }
}
