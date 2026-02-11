package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class eagu implements eagw {
    public final eagt a;
    private final ConcurrentMap b = new ConcurrentHashMap();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private eagu(eagt eagtVar) {
        this.a = eagtVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eagu c() {
        return new eagu(new eags());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eagu d() {
        return new eagu(new eagr());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eagw
    public final void a(eagd eagdVar) {
        this.b.put(this.a.a(eagdVar), eagdVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eagd b(Object obj) {
        if (obj != null) {
            return (eagd) this.b.get(obj);
        }
        return null;
    }
}
