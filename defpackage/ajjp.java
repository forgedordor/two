package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ajjp {
    private static final cqce a = cqce.g("BugleUsageStatistics", "UsageStatisticsStatus");
    private final fcsu b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ajjp(fcsu fcsuVar) {
        this.b = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a() {
        a.m("Clearcut loggings are disabled.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean b() {
        return ((cqpz) this.b.b()).i("bugle_enable_analytics", true);
    }
}
