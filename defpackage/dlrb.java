package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dlrb implements fdat {
    final /* synthetic */ djrr a;
    final /* synthetic */ String b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dlrb(djrr djrrVar, String str) {
        this.a = djrrVar;
        this.b = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        hml hmlVar = (hml) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && hmlVar.I()) {
            hmlVar.s();
        } else {
            dlrc.b(this.a, this.b, hmlVar, 0);
        }
        return fctx.a;
    }
}
