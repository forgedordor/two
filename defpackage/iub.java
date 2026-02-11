package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final /* synthetic */ class iub extends fdbo implements fdat {
    public static final iub a = new iub();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public iub() {
        super(2, fdcu.class, "max", "max(II)I", 1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return Integer.valueOf(Math.max(((Number) obj).intValue(), ((Number) obj2).intValue()));
    }
}
