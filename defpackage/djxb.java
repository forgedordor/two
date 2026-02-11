package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class djxb implements fdat {
    final /* synthetic */ String a;
    final /* synthetic */ djyj b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public djxb(String str, djyj djyjVar) {
        this.a = str;
        this.b = djyjVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        hml hmlVar = (hml) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && hmlVar.I()) {
            hmlVar.s();
        } else {
            djyg.k(this.a, this.b.e, null, hmlVar, 0, 4);
        }
        return fctx.a;
    }
}
