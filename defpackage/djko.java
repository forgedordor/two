package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class djko implements fdat {
    final /* synthetic */ djmj a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public djko(djmj djmjVar) {
        this.a = djmjVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        hml hmlVar = (hml) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && hmlVar.I()) {
            hmlVar.s();
        } else {
            djmj djmjVar = this.a;
            djmd.h(djmjVar.a, djmjVar.b, null, hmlVar, 0, 12);
        }
        return fctx.a;
    }
}
