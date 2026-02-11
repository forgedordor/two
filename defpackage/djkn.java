package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class djkn implements fdat {
    final /* synthetic */ String a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public djkn(String str) {
        this.a = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        hml hmlVar = (hml) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && hmlVar.I()) {
            hmlVar.s();
        } else {
            fjm.b(null, hxe.d(2017082452, new djkm(this.a), hmlVar), hmlVar, 48);
        }
        return fctx.a;
    }
}
