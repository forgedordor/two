package defpackage;

import j$.time.Duration;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cbjw {
    public final Map a;
    public final Duration b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cbjw(Map map, Duration duration) {
        map.getClass();
        this.a = map;
        this.b = duration;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cbjw)) {
            return false;
        }
        cbjw cbjwVar = (cbjw) obj;
        return fdbq.f(this.a, cbjwVar.a) && fdbq.f(this.b, cbjwVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "JanitorResult(steps=" + this.a + ", rescheduleDuration=" + this.b + ")";
    }
}
