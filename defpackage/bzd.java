package defpackage;

import android.util.Range;
import android.util.Size;
import android.view.Surface;
import androidx.camera.video.internal.compat.quirk.MediaCodecDefaultDataSpaceQuirk;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;

/* compiled from: PG */
/* loaded from: classes.dex */
final class bzd {
    public final bdp a;
    public final int b;
    public boolean c = false;
    public int d = 0;
    public ScheduledFuture e = null;
    final /* synthetic */ bzf f;
    public final int g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bzd(bzf bzfVar, bdp bdpVar, int i, boolean z, int i2) {
        this.f = bzfVar;
        this.a = bdpVar;
        this.g = i;
        bzfVar.aa = z;
        this.b = i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void a() {
        if (this.c) {
            return;
        }
        this.c = true;
        ScheduledFuture scheduledFuture = this.e;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            this.e = null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(final bdp bdpVar, final int i) {
        bzf bzfVar = this.f;
        bzfVar.g().b(new Runnable() { // from class: bza
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Code restructure failed: missing block: B:19:0x0047, code lost:
            
                if (r4.e == r2) goto L41;
             */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                final can canVar;
                lcj cdlVar;
                ListenableFuture listenableFutureD;
                bzd bzdVar = this.a;
                final bdp bdpVar2 = bdpVar;
                if (!bdpVar2.d()) {
                    bzf bzfVar2 = bzdVar.f;
                    can canVar2 = bzfVar2.V;
                    int i2 = canVar2.l;
                    int i3 = i2 - 1;
                    if (i2 == 0) {
                        throw null;
                    }
                    if (i3 != 0) {
                        if (i3 != 1) {
                            if (i3 != 2) {
                                if (i3 != 3) {
                                    if (i3 != 4) {
                                        throw new IllegalStateException("State " + ((Object) cam.a(canVar2.l)) + " is not handled");
                                    }
                                }
                            }
                        }
                    }
                    int i4 = i;
                    Executor executor = bzfVar2.h;
                    can canVar3 = new can(executor, bzfVar2.g);
                    bxh bxhVar = (bxh) bzf.F(bzfVar2.B);
                    azv azvVar = bdpVar2.d;
                    cdn cdnVarC = cdk.c(bxhVar, azvVar, bzfVar2.t);
                    cax caxVarC = bxhVar.c();
                    Size size = bdpVar2.c;
                    Range range = bdpVar2.e;
                    cdf cdfVar = (cdf) cdnVarC;
                    bki bkiVar = cdfVar.b;
                    if (bkiVar != null) {
                        canVar = canVar3;
                        cdlVar = new cdm(cdfVar.a, i4, caxVarC, size, bkiVar, azvVar, range);
                    } else {
                        canVar = canVar3;
                        cdlVar = new cdl(cdfVar.a, i4, caxVarC, size, azvVar, range);
                    }
                    final cgp cgpVarA = (cgp) cdlVar.a();
                    boolean z = bzfVar2.aa;
                    if (cgpVarA.l() == cgq.a) {
                        MediaCodecDefaultDataSpaceQuirk mediaCodecDefaultDataSpaceQuirk = (MediaCodecDefaultDataSpaceQuirk) ccu.a(MediaCodecDefaultDataSpaceQuirk.class);
                        if (z && mediaCodecDefaultDataSpaceQuirk != null) {
                            cgq cgqVar = cgq.c;
                            cgo cgoVarK = cgpVarA.k();
                            ((cdt) cgoVarK).b = cgqVar;
                            cgpVarA = cgoVarK.a();
                        }
                    }
                    bzfVar2.W = cgpVarA;
                    int i5 = canVar.l;
                    int i6 = i5 - 1;
                    if (i5 == 0) {
                        throw null;
                    }
                    if (i6 != 0) {
                        int i7 = canVar.l;
                        Objects.toString(cam.a(i7));
                        listenableFutureD = new bql(new IllegalStateException("configure() shouldn't be called in ".concat(cam.a(i7))));
                    } else {
                        canVar.l = 2;
                        canVar.e = bdpVar2;
                        canVar.toString();
                        bbs.a("VideoEncoderSession", "Create VideoEncoderSession: ".concat(canVar.toString()));
                        canVar.h = kol.a(new koi() { // from class: cag
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.koi
                            public final Object a(kog kogVar) {
                                can canVar4 = canVar;
                                canVar4.i = kogVar;
                                Objects.toString(canVar4);
                                return "ReleasedFuture ".concat(canVar4.toString());
                            }
                        });
                        canVar.j = kol.a(new koi() { // from class: cah
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.koi
                            public final Object a(kog kogVar) {
                                can canVar4 = canVar;
                                canVar4.k = kogVar;
                                Objects.toString(canVar4);
                                return "ReadyToReleaseFuture ".concat(canVar4.toString());
                            }
                        });
                        ListenableFuture listenableFutureA = kol.a(new koi() { // from class: cai
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.koi
                            public final Object a(kog kogVar) {
                                Surface surface;
                                cgp cgpVar = cgpVarA;
                                bdp bdpVar3 = bdpVar2;
                                can canVar4 = canVar;
                                try {
                                    canVar4.c = new cgh(canVar4.a, cgpVar, bdpVar3.h);
                                    ced cedVar = ((cgh) canVar4.c).f;
                                    if (cedVar instanceof cgg) {
                                        cgg cggVar = (cgg) cedVar;
                                        Executor executor2 = canVar4.b;
                                        cae caeVar = new cae(canVar4, kogVar, bdpVar3);
                                        synchronized (cggVar.a) {
                                            cggVar.d = caeVar;
                                            cggVar.e = executor2;
                                            surface = cggVar.b;
                                        }
                                        if (surface != null) {
                                            cggVar.a(executor2, caeVar, surface);
                                        }
                                    } else {
                                        kogVar.c(new AssertionError("The EncoderInput of video isn't a SurfaceInput."));
                                    }
                                } catch (cgm e) {
                                    bbs.d("VideoEncoderSession", "Unable to initialize video encoder.", e);
                                    kogVar.c(e);
                                }
                                Objects.toString(canVar4);
                                return "ConfigureVideoEncoderFuture ".concat(canVar4.toString());
                            }
                        });
                        bqk.i(listenableFutureA, new cal(canVar), canVar.b);
                        listenableFutureD = bqk.d(listenableFutureA);
                    }
                    bzfVar2.V = canVar;
                    bqk.i(listenableFutureD, new bzc(bzdVar, canVar), executor);
                    return;
                }
                bbs.f("Recorder", "Ignore the SurfaceRequest " + bdpVar2 + " isServiced: " + bdpVar2.d() + " VideoEncoderSession: " + bzdVar.f.V + " has been configured with a persistent in-progress recording.");
            }
        }, bzfVar.h);
    }
}
