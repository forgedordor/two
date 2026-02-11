package defpackage;

import android.content.Context;
import android.os.SystemClock;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.TelemetryData;
import java.util.Arrays;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class dbme {
    public final AtomicLong a = new AtomicLong(-1);
    private final ejxr b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private dbme(final Context context) {
        final dcls dclsVar = new dcls("auth:gau");
        this.b = ejxx.a(new ejxr() { // from class: dbmc
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return new dcma(context, dclsVar);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dbme a(Context context) {
        dzzh.f(context);
        return new dbme(context);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x003d, code lost:
    
        if ((r2 - r0.get()) > java.util.concurrent.TimeUnit.MINUTES.toMillis(30)) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void b(int i, int i2, long j, long j2, long j3) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (new Random().nextFloat() <= fazt.a.get().a()) {
            AtomicLong atomicLong = this.a;
            if (atomicLong.get() != -1) {
            }
            ((dclr) this.b.get()).a(new TelemetryData(0, Arrays.asList(new MethodInvocation(i, i2, 0, j, j2, null, null, 0, (int) (SystemClock.elapsedRealtime() - j3))))).t(new defe() { // from class: dbmd
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.defe
                public final void d(Exception exc) {
                    this.a.a.set(jElapsedRealtime);
                }
            });
        }
    }
}
