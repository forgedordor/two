package defpackage;

import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes5.dex */
public abstract class eosn {
    public final eosm a;
    private volatile Object b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eosn(eosm eosmVar) {
        this.a = eosmVar;
    }

    public abstract double a();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object b() {
        Object obj;
        Object obj2 = this.b;
        if (obj2 != null) {
            return obj2;
        }
        synchronized (this) {
            obj = this.b;
            if (obj == null) {
                obj = new Object();
                this.b = obj;
            }
        }
        return obj;
    }

    public abstract long c();

    public abstract long d(long j);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        double dA;
        Locale locale = Locale.ROOT;
        synchronized (b()) {
            dA = a();
        }
        return String.format(locale, "RateLimiter[stableRate=%3.1fqps]", Double.valueOf(dA));
    }
}
