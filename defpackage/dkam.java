package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dkam implements fdat {
    final /* synthetic */ dkao a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dkam(dkao dkaoVar) {
        this.a = dkaoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        hml hmlVar = (hml) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && hmlVar.I()) {
            hmlVar.s();
        } else {
            dthx.b(((djzx) this.a.c).a, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, glz.d(hmlVar).g, hmlVar, 0, 0, 65534);
        }
        return fctx.a;
    }
}
