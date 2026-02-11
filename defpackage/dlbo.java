package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dlbo implements fdat {
    final /* synthetic */ dlbr a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dlbo(dlbr dlbrVar) {
        this.a = dlbrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        hml hmlVar = (hml) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && hmlVar.I()) {
            hmlVar.s();
        } else {
            dlbr dlbrVar = this.a;
            dlbp.d(dlbrVar.c != null, hxe.d(885371034, new dlbn(dlbrVar), hmlVar), hmlVar, 48);
        }
        return fctx.a;
    }
}
