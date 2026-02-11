package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class edyc implements fdat {
    final /* synthetic */ inz a;
    final /* synthetic */ long b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public edyc(inz inzVar, long j) {
        this.a = inzVar;
        this.b = j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        hml hmlVar = (hml) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && hmlVar.I()) {
            hmlVar.s();
        } else {
            dtfn.a(this.a, null, null, this.b, hmlVar, 48, 4);
        }
        return fctx.a;
    }
}
