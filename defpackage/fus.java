package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class fus implements fdat {
    final /* synthetic */ long a;
    final /* synthetic */ fdat b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fus(long j, fdat fdatVar) {
        this.a = j;
        this.b = fdatVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        hml hmlVar = (hml) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && hmlVar.I()) {
            hmlVar.s();
        } else {
            fuy.d(this.a, null, this.b, hmlVar, 0, 6);
        }
        return fctx.a;
    }
}
