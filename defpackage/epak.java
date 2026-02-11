package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class epak extends evsn implements evui {
    public static final epak a;
    private static volatile evuo f;
    public int b;
    public evtg c = emptyProtobufList();
    public String d = "";
    public epag e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        epak epakVar = new epak();
        a = epakVar;
        evsn.registerDefaultInstance(epak.class, epakVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private epak() {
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
            return newMessageInfo(a, "\u0004\u0003\u0000\u0001\u0002\u0005\u0003\u0000\u0001\u0000\u0002\u001b\u0003Ȉ\u0005ဉ\u0000", new Object[]{"b", "c", eowm.class, "d", "e"});
        }
        if (iOrdinal == 3) {
            return new epak();
        }
        if (iOrdinal == 4) {
            return new epaj();
        }
        if (iOrdinal == 5) {
            return a;
        }
        if (iOrdinal != 6) {
            throw null;
        }
        evuo evuoVar = f;
        if (evuoVar != null) {
            return evuoVar;
        }
        synchronized (epak.class) {
            evsgVar = f;
            if (evsgVar == null) {
                evsgVar = new evsg(a);
                f = evsgVar;
            }
        }
        return evsgVar;
    }
}
