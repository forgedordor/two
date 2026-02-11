package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class djkp implements fdat {
    final /* synthetic */ djmj a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public djkp(djmj djmjVar) {
        this.a = djmjVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        hml hmlVar = (hml) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && hmlVar.I()) {
            hmlVar.s();
        } else {
            fjm.b(null, hxe.d(1590823813, new djko(this.a), hmlVar), hmlVar, 48);
        }
        return fctx.a;
    }
}
