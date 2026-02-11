package defpackage;

import android.content.Context;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: PG */
/* loaded from: classes2.dex */
public class abws extends cmwg {
    public static final cqce a = cqce.g("BugleNetwork", "FirebaseRegistrationStartupTask");
    static final AtomicBoolean b = new AtomicBoolean();
    final Context c;
    final eosc d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public abws(Context context, fcsu fcsuVar, eosc eoscVar) {
        this.c = context;
        fcsuVar.getClass();
        this.d = eoscVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cohg
    public eieu a() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmwg
    public final eiju b() {
        return eijx.f(new Runnable() { // from class: abwr
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                if (!abws.b.compareAndSet(false, true)) {
                    throw new AssertionError("FirebaseRegistrationStartupTask is provided more than once");
                }
                abws abwsVar = this.a;
                abws.a.p("Enabling Firebase component");
                abwsVar.d();
            }
        }, this.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmwz
    public boolean c() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected void d() {
        throw null;
    }
}
