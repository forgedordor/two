package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ejqw extends evsn implements evui {
    public static final ejqw a;
    private static volatile evuo e;
    public int b;
    public evtg c = emptyProtobufList();
    public evtg d = evsn.emptyProtobufList();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        ejqw ejqwVar = new ejqw();
        a = ejqwVar;
        evsn.registerDefaultInstance(ejqw.class, ejqwVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private ejqw() {
        emptyIntList();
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
            return newMessageInfo(a, "\u0000\u0003\u0000\u0000\u0002\u0004\u0003\u0000\u0002\u0000\u0002\u000b\u0003\u001b\u0004Ț", new Object[]{"b", "c", ejrz.class, "d"});
        }
        if (iOrdinal == 3) {
            return new ejqw();
        }
        if (iOrdinal == 4) {
            return new ejqv();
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
        synchronized (ejqw.class) {
            evsgVar = e;
            if (evsgVar == null) {
                evsgVar = new evsg(a);
                e = evsgVar;
            }
        }
        return evsgVar;
    }
}
