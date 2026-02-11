package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class uze implements fdat {
    final /* synthetic */ uzk a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public uze(uzk uzkVar) {
        this.a = uzkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        hml hmlVar = (hml) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && hmlVar.I()) {
            hmlVar.s();
        } else {
            this.a.b(hmlVar, 0);
        }
        return fctx.a;
    }
}
