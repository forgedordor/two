package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class djzf implements fdat {
    final /* synthetic */ djzh a;
    final /* synthetic */ jyq b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public djzf(djzh djzhVar, jyq jyqVar) {
        this.a = djzhVar;
        this.b = jyqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        hml hmlVar = (hml) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && hmlVar.I()) {
            hmlVar.s();
        } else {
            djzg.c(this.a, this.b, hmlVar, 0);
        }
        return fctx.a;
    }
}
