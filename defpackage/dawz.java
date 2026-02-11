package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class dawz implements fdat {
    final /* synthetic */ fcsu a;
    final /* synthetic */ daxa b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dawz(fcsu fcsuVar, daxa daxaVar) {
        this.a = fcsuVar;
        this.b = daxaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        hml hmlVar = (hml) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && hmlVar.I()) {
            hmlVar.s();
        } else {
            cuit.a(null, null, false, null, false, hxe.d(693832398, new dawy(this.a, this.b), hmlVar), hmlVar, 196608, 31);
        }
        return fctx.a;
    }
}
