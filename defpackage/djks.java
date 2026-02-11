package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class djks implements fdat {
    final /* synthetic */ djmj a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public djks(djmj djmjVar) {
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
            dtdi.e(djmjVar.g.c, null, false, null, null, null, hxe.d(334844704, new djkr(djmjVar), hmlVar), hmlVar, 805306368, 510);
        }
        return fctx.a;
    }
}
