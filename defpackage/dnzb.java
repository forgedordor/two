package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dnzb extends evsn implements evui {
    public static final dnzb a;
    private static volatile evuo d;
    public int b;
    public doaz c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        dnzb dnzbVar = new dnzb();
        a = dnzbVar;
        evsn.registerDefaultInstance(dnzb.class, dnzbVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private dnzb() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evsn
    protected final Object dynamicMethod(evsm evsmVar, Object obj, Object obj2) {
        evuo evsgVar;
        int iOrdinal = evsmVar.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return newMessageInfo(a, "\u0004\u0001\u0000\u0001ee\u0001\u0000\u0000\u0000eဉ\u0000", new Object[]{"b", "c"});
        }
        if (iOrdinal == 3) {
            return new dnzb();
        }
        if (iOrdinal == 4) {
            return new dnza();
        }
        if (iOrdinal == 5) {
            return a;
        }
        if (iOrdinal != 6) {
            throw null;
        }
        evuo evuoVar = d;
        if (evuoVar != null) {
            return evuoVar;
        }
        synchronized (dnzb.class) {
            evsgVar = d;
            if (evsgVar == null) {
                evsgVar = new evsg(a);
                d = evsgVar;
            }
        }
        return evsgVar;
    }
}
