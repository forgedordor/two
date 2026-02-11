package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class gdo implements fdat {
    public static final gdo a = new gdo();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        hml hmlVar = (hml) obj;
        int iIntValue = ((Number) obj2).intValue();
        int i = iIntValue & 3;
        if (!hmlVar.J(i != 2, iIntValue & 1)) {
            hmlVar.s();
        }
        return fctx.a;
    }
}
