package defpackage;

import android.os.SystemClock;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ejsz {
    public static final ejya a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        ejya ejsyVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            ejsyVar = new ejsx();
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            ejsyVar = new ejsy();
        }
        a = ejsyVar;
    }
}
