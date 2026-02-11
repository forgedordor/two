package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class ctpp implements fdat {
    final /* synthetic */ hsf a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ctpp(hsf hsfVar) {
        this.a = hsfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        hml hmlVar = (hml) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && hmlVar.I()) {
            hmlVar.s();
        } else {
            gvk.c(null, dtcj.c(hmlVar), dtcj.a(hmlVar), 0L, 6.0f, 0.0f, null, hxe.d(-726784736, new ctpo(this.a), hmlVar), hmlVar, 105);
        }
        return fctx.a;
    }
}
