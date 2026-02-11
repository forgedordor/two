package defpackage;

import android.telephony.PhoneStateListener;
import android.telephony.TelephonyManager;
import androidx.car.app.hardware.info.EnergyProfile;
import com.google.android.ims.rcsservice.businessinfo.BasePaymentResult;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cqgu implements cqgm {
    public static final eksp a = eksp.c("BugleConnectivity");
    public final eosc b;
    public final eigp c;
    public final Consumer d;
    public final cqho e;
    public final int f;
    public PhoneStateListener h;
    public final AtomicReference i;
    public final AtomicReference j;
    private final egpm k;
    private final TelephonyManager l;
    public final Object g = new Object();
    private int m = 1;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cqgu(crot crotVar, eosc eoscVar, egpm egpmVar, eigp eigpVar, cqho cqhoVar, Consumer consumer, int i) {
        cqgl cqglVar = cqgl.UNKNOWN;
        this.i = new AtomicReference(cqglVar);
        this.j = new AtomicReference(cqglVar);
        this.l = crotVar.a(i);
        this.b = eoscVar;
        this.k = egpmVar;
        this.c = eigpVar;
        this.e = cqhoVar;
        this.d = consumer;
        this.f = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cqgm
    public final cqgl a() {
        return (cqgl) this.i.get();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cqgm
    public final void b() {
        synchronized (this.g) {
            int i = this.m;
            int i2 = i - 1;
            if (i == 0) {
                throw null;
            }
            if (i2 == 0) {
                this.m = 2;
                if (craf.c) {
                    this.h = new cqgr(this, this.b, new cqgp(this));
                    d();
                } else {
                    this.k.post(new Runnable() { // from class: cqgq
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.lang.Runnable
                        public final void run() {
                            cqgu cqguVar = this.a;
                            synchronized (cqguVar.g) {
                                cqguVar.h = new cqgt(cqguVar, new cqgp(cqguVar));
                                cqguVar.d();
                            }
                        }
                    });
                }
            } else if (i2 == 1) {
                ((eksl) a.n().h("com/google/android/apps/messaging/shared/util/connectivity/NetworkStateMonitorLThroughRServiceState", "startMonitoring", EnergyProfile.EVCONNECTOR_TYPE_OTHER, "NetworkStateMonitorLThroughRServiceState.java")).r("NetworkStateMonitorLThroughRServiceState is being registered asynchronously for subId %d.", this.f);
            } else if (i2 == 2) {
                ((eksl) a.n().h("com/google/android/apps/messaging/shared/util/connectivity/NetworkStateMonitorLThroughRServiceState", "startMonitoring", 107, "NetworkStateMonitorLThroughRServiceState.java")).r("NetworkStateMonitorLThroughRServiceState has already been registered for subId %d.", this.f);
            } else if (i2 == 3) {
                d();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0026 A[Catch: all -> 0x0043, TryCatch #0 {, blocks: (B:4:0x0005, B:17:0x003f, B:14:0x0017, B:15:0x001b, B:16:0x0026, B:20:0x0042), top: B:24:0x0005 }] */
    @Override // defpackage.cqgm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c() {
        synchronized (this.g) {
            int i = this.m;
            int i2 = i - 1;
            if (i == 0) {
                throw null;
            }
            if (i2 == 0) {
                ((eksl) a.n().h("com/google/android/apps/messaging/shared/util/connectivity/NetworkStateMonitorLThroughRServiceState", "stopMonitoring", 172, "NetworkStateMonitorLThroughRServiceState.java")).r("NetworkStateMonitorLThroughRServiceState isn't registered for subId %d.", this.f);
            } else if (i2 == 1) {
                this.k.post(new Runnable() { // from class: cqgo
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        cqgu cqguVar = this.a;
                        synchronized (cqguVar.g) {
                            cqguVar.e();
                        }
                    }
                });
            } else if (i2 == 2) {
                e();
            } else if (i2 != 3) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d() {
        this.l.listen(this.h, 1);
        this.m = 3;
        ((eksl) a.n().h("com/google/android/apps/messaging/shared/util/connectivity/NetworkStateMonitorLThroughRServiceState", "registerPhoneStateListener", 194, "NetworkStateMonitorLThroughRServiceState.java")).r("NetworkStateMonitorLThroughRServiceState registered for subId %d.", this.f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e() {
        this.l.listen(this.h, 0);
        this.m = 4;
        this.i.set(cqgl.UNKNOWN);
        ((eksl) a.n().h("com/google/android/apps/messaging/shared/util/connectivity/NetworkStateMonitorLThroughRServiceState", "unregisterPhoneStateListener", BasePaymentResult.ERROR_BOT_DOMAIN_NOT_WHITELISTED, "NetworkStateMonitorLThroughRServiceState.java")).r("NetworkStateMonitorLThroughRServiceState unregistered for subId %d.", this.f);
    }
}
