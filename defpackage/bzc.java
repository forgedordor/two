package defpackage;

import android.media.MediaFormat;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* compiled from: PG */
/* loaded from: classes.dex */
final class bzc implements bpu {
    final /* synthetic */ can a;
    final /* synthetic */ bzd b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bzc(bzd bzdVar, can canVar) {
        this.b = bzdVar;
        this.a = canVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // defpackage.bpu
    public final void a(Throwable th) {
        byz byzVar;
        Objects.toString(th);
        bbs.g("Recorder", "VideoEncoder Setup error: ".concat(th.toString()), th);
        bzd bzdVar = this.b;
        int i = bzdVar.d;
        if (i < bzdVar.b) {
            bzdVar.d = i + 1;
            bzdVar.e = bzf.h(new Runnable() { // from class: bzb
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    bzd bzdVar2 = this.a.b;
                    if (bzdVar2.c) {
                        return;
                    }
                    bbs.a("Recorder", "Retry setupVideo #" + bzdVar2.d);
                    bzdVar2.b(bzdVar2.a, bzdVar2.g);
                }
            }, bzdVar.f.h, bzf.e, TimeUnit.MILLISECONDS);
            return;
        }
        bzf bzfVar = bzdVar.f;
        synchronized (bzfVar.i) {
            byzVar = null;
            switch (bzfVar.l) {
                case CONFIGURING:
                    bzfVar.q(-1);
                    bzfVar.p(bze.ERROR);
                    break;
                case PENDING_RECORDING:
                case PENDING_PAUSED:
                    byz byzVar2 = bzfVar.o;
                    bzfVar.o = null;
                    byzVar = byzVar2;
                    bzfVar.q(-1);
                    bzfVar.p(bze.ERROR);
                    break;
                case IDLING:
                case RECORDING:
                case PAUSED:
                case STOPPING:
                case RESETTING:
                    throw new AssertionError("Encountered encoder setup error while in unexpected state " + bzfVar.l + ": " + th);
            }
        }
        if (byzVar != null) {
            bzfVar.j(byzVar, 7, th);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00dc A[Catch: all -> 0x011d, TryCatch #0 {, blocks: (B:22:0x008e, B:23:0x0094, B:47:0x00fc, B:26:0x009d, B:27:0x00a5, B:30:0x00aa, B:31:0x00b1, B:34:0x00b5, B:35:0x00bf, B:36:0x00d2, B:39:0x00d6, B:42:0x00dc, B:44:0x00e1, B:45:0x00eb, B:46:0x00f6), top: B:62:0x008e }] */
    @Override // defpackage.bpu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ void b(Object obj) {
        boolean z;
        Exception exc;
        byz byzVar;
        cef cefVar = (cef) obj;
        Objects.toString(cefVar);
        bbs.a("Recorder", "VideoEncoder is created. ".concat(String.valueOf(cefVar)));
        if (cefVar == null) {
            return;
        }
        bzd bzdVar = this.b;
        can canVar = this.a;
        bzf bzfVar = bzdVar.f;
        boolean z2 = false;
        lcg.c(bzfVar.V == canVar);
        lcg.c(bzfVar.D == null);
        cef cefVar2 = canVar.c;
        lcg.i(cefVar2);
        bzfVar.D = cefVar2;
        bzfVar.k.e(((cgt) ((cgh) bzfVar.D).g).c());
        MediaFormat mediaFormat = ((cgh) bzfVar.D).d;
        if (mediaFormat.containsKey("bitrate")) {
            mediaFormat.getInteger("bitrate");
        }
        int i = 4;
        byz byzVarD = null;
        bzfVar.z = canVar.l != 4 ? null : canVar.d;
        bzfVar.o(bzfVar.z);
        Executor executor = bzfVar.h;
        byf byfVar = new byf(bzfVar);
        canVar.f = executor;
        canVar.g = byfVar;
        bqk.i(bqk.d(canVar.j), new byi(bzfVar, canVar), executor);
        synchronized (bzfVar.i) {
            switch (bzfVar.l) {
                case CONFIGURING:
                    bzfVar.p(bze.IDLING);
                    z = false;
                    i = 0;
                    byzVar = null;
                    exc = null;
                    break;
                case PENDING_RECORDING:
                    z = false;
                    if (bzfVar.n == null) {
                        i = 0;
                        byzVar = null;
                        exc = null;
                        break;
                    } else if (bzfVar.ad == 3) {
                        byzVar = bzfVar.o;
                        bzfVar.o = null;
                        bzfVar.m();
                        exc = bzf.c;
                    } else {
                        i = 0;
                        exc = null;
                        byzVarD = bzfVar.d(bzfVar.l);
                        byzVar = null;
                    }
                case PENDING_PAUSED:
                    z = true;
                    if (bzfVar.n == null) {
                    }
                    break;
                case IDLING:
                case RESETTING:
                    throw new AssertionError("Incorrectly invoke onConfigured() in state " + bzfVar.l);
                case RECORDING:
                    z = false;
                    lcg.d(false, "Unexpectedly invoke onConfigured() when there's a non-persistent in-progress recording");
                    i = 0;
                    byzVar = null;
                    exc = null;
                    z2 = true;
                    break;
                case PAUSED:
                    z = true;
                    lcg.d(false, "Unexpectedly invoke onConfigured() when there's a non-persistent in-progress recording");
                    i = 0;
                    byzVar = null;
                    exc = null;
                    z2 = true;
                    break;
                case STOPPING:
                    if (!bzfVar.j) {
                        throw new AssertionError("Unexpectedly invoke onConfigured() in a STOPPING state when it's not waiting for a new surface.");
                    }
                    z = false;
                    i = 0;
                    byzVar = null;
                    exc = null;
                    break;
                case ERROR:
                    bbs.c("Recorder", "onConfigured() was invoked when the Recorder had encountered error");
                    z = false;
                    i = 0;
                    byzVar = null;
                    exc = null;
                    break;
                default:
                    z = false;
                    i = 0;
                    byzVar = null;
                    exc = null;
                    break;
            }
        }
        if (z2) {
            bzfVar.u(bzfVar.q, true);
            bzfVar.D.d();
            if (z) {
                bzfVar.D.a();
                return;
            }
            return;
        }
        if (byzVarD != null) {
            bzfVar.s(byzVarD, z);
        } else if (byzVar != null) {
            bzfVar.j(byzVar, i, exc);
        }
    }
}
