package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class izr extends fdbr implements fdat {
    final /* synthetic */ izs[] a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public izr(izs[] izsVarArr) {
        super(2);
        this.a = izsVarArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return Float.valueOf(iyx.a((iyk) obj, false, this.a, ((Number) obj2).floatValue()));
    }
}
