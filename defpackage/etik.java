package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class etik extends evsn implements evui {
    public static final etik a;
    private static volatile evuo e;
    public int b;
    public evtg c = emptyProtobufList();
    public String d = "";

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        etik etikVar = new etik();
        a = etikVar;
        evsn.registerDefaultInstance(etik.class, etikVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private etik() {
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
            return newMessageInfo(a, "\u0004\u0002\u0000\u0001\u0004\u0006\u0002\u0000\u0001\u0000\u0004\u001b\u0006ဈ\u0004", new Object[]{"b", "c", etir.class, "d"});
        }
        if (iOrdinal == 3) {
            return new etik();
        }
        if (iOrdinal == 4) {
            return new etij();
        }
        if (iOrdinal == 5) {
            return a;
        }
        if (iOrdinal != 6) {
            throw null;
        }
        evuo evuoVar = e;
        if (evuoVar != null) {
            return evuoVar;
        }
        synchronized (etik.class) {
            evsgVar = e;
            if (evsgVar == null) {
                evsgVar = new evsg(a);
                e = evsgVar;
            }
        }
        return evsgVar;
    }
}
