package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cogv {
    private static final ekgp a = ekgp.n(1L, cogu.SINGLE_COLOR_PALETTE, 2L, cogu.PASTEL_COLOR_PALETTE, 3L, cogu.OTHER_COLOR_PALETTE);
    private final fcsu b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cogv(fcsu fcsuVar) {
        this.b = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Long c() {
        return (Long) this.b.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final cogu a() {
        return (cogu) a.getOrDefault(c(), cogu.CONTROL);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean b() {
        return a.containsKey(c());
    }
}
