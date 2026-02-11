package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* compiled from: PG */
/* loaded from: classes.dex */
final class apj {
    public final Executor a;
    public int b = 1;
    private final amb c;
    private final axv d;
    private final boolean e;
    private final bly f;
    private final ScheduledExecutorService g;
    private final boolean h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public apj(amb ambVar, final auy auyVar, bly blyVar, Executor executor, ScheduledExecutorService scheduledExecutorService) {
        this.c = ambVar;
        Integer num = (Integer) auyVar.c(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        this.h = num != null && num.intValue() == 2;
        this.a = executor;
        this.g = scheduledExecutorService;
        this.f = blyVar;
        this.d = new axv(blyVar);
        auyVar.getClass();
        this.e = axb.a(new awx() { // from class: ans
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.awx
            public final Object a(CameraCharacteristics.Key key) {
                return auyVar.c(key);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static ListenableFuture b(final amb ambVar, aom aomVar) {
        final aon aonVar = new aon(aomVar);
        ambVar.n(aonVar);
        ListenableFuture listenableFuture = aonVar.b;
        listenableFuture.b(new Runnable() { // from class: anr
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                ambVar.y(aonVar);
            }
        }, ambVar.b);
        return listenableFuture;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static ListenableFuture c(long j, ScheduledExecutorService scheduledExecutorService, amb ambVar, aom aomVar) {
        return bqk.k(TimeUnit.NANOSECONDS.toMillis(j), scheduledExecutorService, b(ambVar, aomVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static boolean d(TotalCaptureResult totalCaptureResult, boolean z) {
        char c;
        if (totalCaptureResult == null) {
            return false;
        }
        alj aljVar = new alj(bmx.a, totalCaptureResult);
        Set set = bjt.a;
        boolean z2 = aljVar.h() == 2 || aljVar.h() == 1 || bjt.a.contains(aljVar.d());
        CaptureResult captureResult = aljVar.a;
        Integer num = (Integer) captureResult.get(CaptureResult.CONTROL_AE_MODE);
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue != 0) {
                c = 3;
                if (iIntValue != 1) {
                    c = iIntValue != 2 ? iIntValue != 3 ? iIntValue != 4 ? (iIntValue == 5 && Build.VERSION.SDK_INT >= 28) ? (char) 7 : (char) 1 : (char) 6 : (char) 5 : (char) 4;
                }
            } else {
                c = 2;
            }
        }
        boolean z3 = !z ? !(c == 2 || bjt.c.contains(aljVar.c())) : !(c == 2 || bjt.d.contains(aljVar.c()));
        Integer num2 = (Integer) captureResult.get(CaptureResult.CONTROL_AWB_MODE);
        boolean z4 = (num2 != null && num2.intValue() == 0) || bjt.b.contains(aljVar.e());
        bbs.a("ConvergenceUtils", "checkCaptureResult, AE=" + aljVar.c() + " AF =" + aljVar.d() + " AWB=" + aljVar.e());
        return z2 && z3 && z4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static boolean e(int i, TotalCaptureResult totalCaptureResult) {
        bbs.a("Camera2CapturePipeline", a.g(i, "isFlashRequired: flashMode = "));
        if (i == 0) {
            Integer num = totalCaptureResult != null ? (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_STATE) : null;
            Objects.toString(num);
            bbs.a("Camera2CapturePipeline", "isFlashRequired: aeState = ".concat(String.valueOf(num)));
            return num != null && num.intValue() == 4;
        }
        if (i != 1) {
            if (i == 2) {
                return false;
            }
            if (i != 3) {
                throw new AssertionError(i);
            }
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final aoj a(int i, int i2, int i3) {
        bly blyVar = this.f;
        axh axhVar = new axh(blyVar);
        int i4 = this.b;
        amb ambVar = this.c;
        Executor executor = this.a;
        ScheduledExecutorService scheduledExecutorService = this.g;
        aoj aojVar = new aoj(i4, executor, scheduledExecutorService, ambVar, this.h, axhVar);
        boolean z = false;
        if (i == 0) {
            aojVar.b(new anw(ambVar));
            i = 0;
        }
        if (i2 == 3) {
            aojVar.b(new apc(ambVar, executor, scheduledExecutorService, new axu(blyVar)));
        } else if (this.e) {
            boolean z2 = this.d.a;
            if (z2 || this.b == 3 || i3 == 1) {
                if (!z2) {
                    int i5 = ambVar.i.b.get();
                    bbs.a("Camera2CameraControlImp", a.g(i5, "isInVideoUsage: mVideoUsageControl value = "));
                    if (i5 <= 0) {
                        z = true;
                    }
                }
                aojVar.b(new api(ambVar, i2, executor, scheduledExecutorService, z));
            } else {
                aojVar.b(new anv(ambVar, i2, axhVar));
            }
        }
        bbs.a("Camera2CapturePipeline", "createPipeline: captureMode = " + i + ", flashMode = " + i2 + ", flashType = " + i3 + ", pipeline tasks = " + aojVar.i);
        return aojVar;
    }
}
