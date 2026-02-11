package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final /* synthetic */ class gtl extends fdbo implements fdat {
    public static final gtl a = new gtl();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public gtl() {
        super(2, fdcu.class, "min", "min(II)I", 1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return Integer.valueOf(Math.min(((Number) obj).intValue(), ((Number) obj2).intValue()));
    }
}
