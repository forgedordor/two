package defpackage;

import android.os.SystemClock;
import j$.time.Instant;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class deip implements degs {
    private final degs a;
    private final deiz b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public deip(degs degsVar, deiz deizVar) {
        this.a = degsVar;
        this.b = deizVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.degs
    public final Instant a() {
        degs degsVar = this.a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Instant instantA = degsVar.a();
        this.b.a(instantA != null ? 2 : 1, jCurrentTimeMillis, System.currentTimeMillis(), (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
        return instantA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        deiz deizVar = this.b;
        return "TelemetryTrustedTimeClientImpl{delegate=" + this.a.toString() + ", trustedTimeTelemetryLogger=" + deizVar.toString() + "}";
    }
}
