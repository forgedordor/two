package defpackage;

import j$.time.Duration;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cbjx {
    public final Set a;
    public final Duration b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cbjx(Set set, Duration duration) {
        this.a = set;
        this.b = duration;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cbjx)) {
            return false;
        }
        cbjx cbjxVar = (cbjx) obj;
        return fdbq.f(this.a, cbjxVar.a) && fdbq.f(this.b, cbjxVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "JanitorStepResult(affectedQueues=" + this.a + ", queryDuration=" + this.b + ")";
    }
}
