package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class ctuf implements fdat {
    final /* synthetic */ ctte a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ctuf(ctte ctteVar) {
        this.a = ctteVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        hml hmlVar = (hml) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && hmlVar.I()) {
            hmlVar.s();
        } else {
            ctte ctteVar = this.a;
            dthx.b(ctteVar.h, null, glz.a(hmlVar).s, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, null, glz.d(hmlVar).k, hmlVar, 0, 3072, 57338);
        }
        return fctx.a;
    }
}
