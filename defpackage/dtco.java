package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dtco implements fdat {
    final /* synthetic */ jyq a;
    final /* synthetic */ fdat b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dtco(jyq jyqVar, fdat fdatVar) {
        this.a = jyqVar;
        this.b = fdatVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        hml hmlVar = (hml) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && hmlVar.I()) {
            hmlVar.s();
        } else {
            hnj.b(new hpu[]{gea.a.c(new ije(dtdu.c(26, hmlVar))), gyj.a.c(this.a)}, hxe.d(1879444447, new dtcn(this.b), hmlVar), hmlVar, 56);
        }
        return fctx.a;
    }
}
