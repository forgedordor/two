package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class vdj implements fdat {
    final /* synthetic */ zxa a;
    final /* synthetic */ aagu b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vdj(zxa zxaVar, aagu aaguVar) {
        this.a = zxaVar;
        this.b = aaguVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        hml hmlVar = (hml) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && hmlVar.I()) {
            hmlVar.s();
        } else {
            zya.i(this.a, this.b.c, hmlVar, 0);
        }
        return fctx.a;
    }
}
