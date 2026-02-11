package defpackage;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import android.os.SystemClock;
import android.util.Range;
import androidx.camera.video.internal.compat.quirk.AudioEncoderIgnoresInputTimestampQuirk;
import androidx.camera.video.internal.compat.quirk.CameraUseInconsistentTimebaseQuirk;
import androidx.camera.video.internal.compat.quirk.CodecStuckOnFlushQuirk;
import androidx.camera.video.internal.compat.quirk.PrematureEndOfStreamVideoQuirk;
import androidx.camera.video.internal.compat.quirk.VideoEncoderSuspendDoesNotIncludeSuspendTimeQuirk;
import java.util.Deque;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class cge extends MediaCodec.Callback {
    public static final /* synthetic */ int c = 0;
    final /* synthetic */ cgh b;
    private final chf d;
    private boolean e;
    private boolean m;
    private boolean f = false;
    private boolean g = false;
    private boolean h = false;
    private long i = 0;
    private long j = 0;
    private boolean k = false;
    private boolean l = false;
    public boolean a = false;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cge(cgh cghVar) {
        this.b = cghVar;
        this.e = true;
        this.m = cghVar.c;
        if (cghVar.c) {
            this.d = new chf(cghVar.D, cghVar.B, (CameraUseInconsistentTimebaseQuirk) ccu.a(CameraUseInconsistentTimebaseQuirk.class));
        } else {
            this.d = null;
        }
        if (((CodecStuckOnFlushQuirk) ccu.a(CodecStuckOnFlushQuirk.class)) == null || !"video/mp4v-es".equals(cghVar.d.getString("mime"))) {
            return;
        }
        this.e = false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void e(final ceb cebVar, final ceh cehVar, Executor executor) {
        cgh cghVar = this.b;
        cghVar.m.add(cebVar);
        bqk.i(cebVar.f(), new cgd(this, cebVar), cghVar.h);
        try {
            executor.execute(new Runnable() { // from class: cfy
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    int i = cge.c;
                    cehVar.c(cebVar);
                }
            });
        } catch (RejectedExecutionException e) {
            bbs.d(this.b.a, "Unable to post to the supplied executor.", e);
            cebVar.close();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02b1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:233:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final /* synthetic */ void a(MediaCodec.BufferInfo bufferInfo, MediaCodec mediaCodec, int i) throws Throwable {
        ceh cehVar;
        Executor executor;
        Deque<Range> deque;
        boolean z;
        boolean z2;
        MediaCodec.BufferInfo bufferInfo2;
        Executor executor2;
        ceh cehVar2;
        Throwable th;
        boolean z3;
        int i2;
        if (this.a) {
            bbs.f(this.b.a, "Receives frame after codec is reset.");
            return;
        }
        cgh cghVar = this.b;
        int i3 = cghVar.C;
        int i4 = i3 - 1;
        if (i3 == 0) {
            throw null;
        }
        switch (i4) {
            case 0:
            case 7:
            case 8:
                return;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                synchronized (cghVar.b) {
                    cehVar = cghVar.q;
                    executor = cghVar.r;
                }
                if (!this.f) {
                    this.f = true;
                    try {
                        cehVar.getClass();
                        executor.execute(new Runnable() { // from class: cfw
                            @Override // java.lang.Runnable
                            public final void run() {
                            }
                        });
                    } catch (RejectedExecutionException e) {
                        bbs.d(this.b.a, "Unable to post to the supplied executor.", e);
                    }
                }
                try {
                    if (this.h) {
                        bbs.a(this.b.a, "Drop buffer by already reach end of stream.");
                    } else if (bufferInfo.size <= 0) {
                        bbs.a(this.b.a, "Drop buffer by invalid buffer size.");
                    } else if ((bufferInfo.flags & 2) != 0) {
                        bbs.a(this.b.a, "Drop buffer by codec config.");
                    } else {
                        chf chfVar = this.d;
                        if (chfVar != null) {
                            long j = bufferInfo.presentationTimeUs;
                            int i5 = chfVar.d;
                            if (i5 == 0) {
                                if (chfVar.a != null) {
                                    bbs.f("VideoTimebaseConverter", "CameraUseInconsistentTimebaseQuirk is enabled");
                                    z3 = false;
                                } else {
                                    cff cffVar = chfVar.e;
                                    if (cffVar.a() - cffVar.b() > 3000000) {
                                        z3 = true;
                                    } else {
                                        th = null;
                                        i5 = chfVar.c;
                                        chfVar.d = i5;
                                    }
                                }
                                cff cffVar2 = chfVar.e;
                                int i6 = Math.abs(j - cffVar2.a()) < Math.abs(j - cffVar2.b()) ? 2 : 1;
                                if (!z3 || i6 == (i2 = chfVar.c)) {
                                    th = null;
                                    Objects.toString(bmy.a(i6));
                                    bbs.a("VideoTimebaseConverter", "Detect input timebase = ".concat(bmy.a(i6)));
                                } else {
                                    th = null;
                                    bbs.c("VideoTimebaseConverter", String.format("Detected camera timebase inconsistent. Please file an issue at https://issuetracker.google.com/issues/new?component=618491&template=1257717 with this error message [Manufacturer: %s, Model: %s, Hardware: %s, API Level: %d%s].\nCamera timebase is inconsistent. The timebase reported by the camera is %s, but the actual timebase contained in the frame is detected as %s.", Build.MANUFACTURER, Build.MODEL, Build.HARDWARE, Integer.valueOf(Build.VERSION.SDK_INT), Build.VERSION.SDK_INT >= 31 ? ", SOC: ".concat(String.valueOf(Build.SOC_MODEL)) : "", bmy.a(i2), bmy.a(i6)));
                                }
                                i5 = i6;
                                chfVar.d = i5;
                            } else {
                                th = null;
                            }
                            int i7 = i5 - 1;
                            if (i5 == 0) {
                                throw th;
                            }
                            if (i7 != 0) {
                                if (i7 != 1) {
                                    int i8 = chfVar.d;
                                    Objects.toString(bmy.a(i8));
                                    throw new AssertionError("Unknown timebase: ".concat(bmy.a(i8)));
                                }
                                if (chfVar.b == -1) {
                                    long j2 = Long.MAX_VALUE;
                                    long j3 = 0;
                                    for (int i9 = 0; i9 < 3; i9++) {
                                        cff cffVar3 = chfVar.e;
                                        long jB = cffVar3.b();
                                        long jA = cffVar3.a();
                                        long jB2 = cffVar3.b();
                                        long j4 = jB2 - jB;
                                        if (i9 == 0 || j4 < j2) {
                                            j3 = jA - ((jB + jB2) >> 1);
                                            j2 = j4;
                                        }
                                    }
                                    chfVar.b = Math.max(0L, j3);
                                    bbs.a("VideoTimebaseConverter", "mUptimeToRealtimeOffsetUs = " + chfVar.b);
                                }
                                j -= chfVar.b;
                            }
                            bufferInfo.presentationTimeUs = j;
                        }
                        if (bufferInfo.presentationTimeUs <= this.i) {
                            bbs.a(this.b.a, "Drop buffer by out of order buffer from MediaCodec.");
                        } else {
                            this.i = bufferInfo.presentationTimeUs;
                            cgh cghVar2 = this.b;
                            if (cghVar2.s.contains((Range) Long.valueOf(bufferInfo.presentationTimeUs))) {
                                long j5 = bufferInfo.presentationTimeUs;
                                while (true) {
                                    deque = cghVar2.n;
                                    if (!deque.isEmpty()) {
                                        Range range = (Range) deque.getFirst();
                                        if (j5 > ((Long) range.getUpper()).longValue()) {
                                            deque.removeFirst();
                                            long jLongValue = cghVar2.t + (((Long) range.getUpper()).longValue() - ((Long) range.getLower()).longValue());
                                            cghVar2.t = jLongValue;
                                            bbs.a(cghVar2.a, "Total paused duration = ".concat(String.valueOf(cbd.a(jLongValue))));
                                        }
                                    }
                                }
                                long j6 = bufferInfo.presentationTimeUs;
                                for (Range range2 : deque) {
                                    if (range2.contains((Range) Long.valueOf(j6))) {
                                        z = true;
                                        z2 = this.k;
                                        if (!z2 && z) {
                                            bbs.a(cghVar2.a, "Switch to pause state");
                                            this.k = true;
                                            synchronized (cghVar2.b) {
                                                executor2 = cghVar2.r;
                                                cehVar2 = cghVar2.q;
                                            }
                                            cehVar2.getClass();
                                            executor2.execute(new Runnable() { // from class: cgb
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                }
                                            });
                                            cgh cghVar3 = this.b;
                                            if (cghVar3.C == 3 && (cghVar3.c ? ccu.a(VideoEncoderSuspendDoesNotIncludeSuspendTimeQuirk.class) == null : ccu.a(AudioEncoderIgnoresInputTimestampQuirk.class) == null)) {
                                                ced cedVar = cghVar3.f;
                                                if (cedVar instanceof cfq) {
                                                    ((cfq) cedVar).f(false);
                                                }
                                                cghVar3.q(true);
                                            }
                                            cghVar3.v = Long.valueOf(bufferInfo.presentationTimeUs);
                                            if (cghVar3.u) {
                                                Future future = cghVar3.w;
                                                if (future != null) {
                                                    future.cancel(true);
                                                }
                                                cghVar3.r();
                                                cghVar3.u = false;
                                            }
                                        } else if (z2 && !z) {
                                            bbs.a(cghVar2.a, "Switch to resume state");
                                            this.k = false;
                                            if (cghVar2.c && !cgh.t(bufferInfo)) {
                                                this.l = true;
                                            }
                                        }
                                        if (this.k) {
                                            cgh cghVar4 = this.b;
                                            if (cghVar4.g(bufferInfo) > this.j) {
                                                if (!this.g && !this.l && cghVar4.c) {
                                                    this.l = true;
                                                }
                                                if (this.l) {
                                                    if (cgh.t(bufferInfo)) {
                                                        this.l = false;
                                                    } else {
                                                        bbs.a(cghVar4.a, "Drop buffer by not a key frame.");
                                                        cghVar4.o();
                                                    }
                                                }
                                                if (!this.g) {
                                                    this.g = true;
                                                    bbs.a(cghVar4.a, "data timestampUs = " + bufferInfo.presentationTimeUs + ", data timebase = " + ((Object) bmy.a(cghVar4.B)) + ", current system uptimeMs = " + SystemClock.uptimeMillis() + ", current system realtimeMs = " + SystemClock.elapsedRealtime());
                                                }
                                                long jG = cghVar4.g(bufferInfo);
                                                if (bufferInfo.presentationTimeUs == jG) {
                                                    bufferInfo2 = bufferInfo;
                                                } else {
                                                    lcg.c(jG > this.j);
                                                    bufferInfo2 = new MediaCodec.BufferInfo();
                                                    bufferInfo2.set(bufferInfo.offset, bufferInfo.size, jG, bufferInfo.flags);
                                                }
                                                this.j = bufferInfo2.presentationTimeUs;
                                                try {
                                                    e(new ceb(mediaCodec, i, bufferInfo2), cehVar, executor);
                                                    if (!this.h) {
                                                        if ((bufferInfo.flags & 4) == 0 || (this.m && ccu.a(PrematureEndOfStreamVideoQuirk.class) != null)) {
                                                            if (this.e) {
                                                                cgh cghVar5 = this.b;
                                                                if (cghVar5.z && bufferInfo.presentationTimeUs > ((Long) cghVar5.s.getUpper()).longValue()) {
                                                                    d();
                                                                }
                                                            }
                                                        }
                                                    }
                                                    if (this.m) {
                                                        this.m = false;
                                                        return;
                                                    }
                                                    return;
                                                } catch (MediaCodec.CodecException e2) {
                                                    this.b.j(e2);
                                                    return;
                                                }
                                            }
                                            bbs.a(cghVar4.a, "Drop buffer by adjusted time is less than the last sent time.");
                                            if (cghVar4.c && cgh.t(bufferInfo)) {
                                                this.l = true;
                                            }
                                        } else {
                                            bbs.a(this.b.a, "Drop buffer by pause.");
                                        }
                                    } else if (j6 < ((Long) range2.getLower()).longValue()) {
                                        z = false;
                                        z2 = this.k;
                                        if (!z2) {
                                            if (z2) {
                                                bbs.a(cghVar2.a, "Switch to resume state");
                                                this.k = false;
                                                if (cghVar2.c) {
                                                    this.l = true;
                                                }
                                            }
                                            if (this.k) {
                                            }
                                        }
                                        if (!this.h) {
                                        }
                                        if (this.m) {
                                        }
                                    }
                                }
                                z = false;
                                z2 = this.k;
                                if (!z2) {
                                }
                                if (!this.h) {
                                }
                                if (this.m) {
                                }
                            } else {
                                cgh cghVar6 = this.b;
                                bbs.a(cghVar6.a, "Drop buffer by not in start-stop range.");
                                if (cghVar6.u && bufferInfo.presentationTimeUs >= ((Long) cghVar6.s.getUpper()).longValue()) {
                                    Future future2 = cghVar6.w;
                                    if (future2 != null) {
                                        future2.cancel(true);
                                    }
                                    cghVar6.v = Long.valueOf(bufferInfo.presentationTimeUs);
                                    cghVar6.r();
                                    cghVar6.u = false;
                                }
                            }
                        }
                        this.b.e.releaseOutputBuffer(i, false);
                        if (!this.h) {
                        }
                        if (this.m) {
                        }
                    }
                    this.b.e.releaseOutputBuffer(i, false);
                    if (!this.h) {
                    }
                    if (this.m) {
                    }
                } catch (MediaCodec.CodecException e3) {
                    this.b.j(e3);
                    return;
                }
                break;
            default:
                int i10 = this.b.C;
                Objects.toString(cfr.a(i10));
                throw new IllegalStateException("Unknown state: ".concat(cfr.a(i10)));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final /* synthetic */ void b(final MediaFormat mediaFormat) {
        final ceh cehVar;
        Executor executor;
        if (this.a) {
            bbs.f(this.b.a, "Receives onOutputFormatChanged after codec is reset.");
            return;
        }
        cgh cghVar = this.b;
        int i = cghVar.C;
        int i2 = i - 1;
        if (i == 0) {
            throw null;
        }
        switch (i2) {
            case 0:
            case 7:
            case 8:
                return;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                if (cghVar.c && !cgh.v(cghVar.o)) {
                    mediaFormat.setInteger("time-lapse-enable", 1);
                    mediaFormat.setInteger("time-lapse-fps", cghVar.d.getInteger("capture-rate"));
                }
                synchronized (cghVar.b) {
                    cehVar = cghVar.q;
                    executor = cghVar.r;
                }
                try {
                    executor.execute(new Runnable() { // from class: cga
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i3 = cge.c;
                            cehVar.d(new cfz(mediaFormat));
                        }
                    });
                    return;
                } catch (RejectedExecutionException e) {
                    bbs.d(this.b.a, "Unable to post to the supplied executor.", e);
                    return;
                }
            default:
                int i3 = this.b.C;
                Objects.toString(cfr.a(i3));
                throw new IllegalStateException("Unknown state: ".concat(cfr.a(i3)));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final /* synthetic */ void c(Executor executor, final ceh cehVar) {
        if (this.b.C == 8) {
            return;
        }
        try {
            cehVar.getClass();
            executor.execute(new Runnable() { // from class: cfv
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    cehVar.b();
                }
            });
        } catch (RejectedExecutionException e) {
            bbs.d(this.b.a, "Unable to post to the supplied executor.", e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void d() {
        final ceh cehVar;
        final Executor executor;
        if (this.h) {
            return;
        }
        this.h = true;
        cgh cghVar = this.b;
        Future future = cghVar.A;
        if (future != null) {
            future.cancel(false);
            cghVar.A = null;
        }
        synchronized (cghVar.b) {
            cehVar = cghVar.q;
            executor = cghVar.r;
        }
        this.b.s(new Runnable() { // from class: cfx
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                this.a.c(executor, cehVar);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.media.MediaCodec.Callback
    public final void onError(MediaCodec mediaCodec, final MediaCodec.CodecException codecException) {
        this.b.h.execute(new Runnable() { // from class: cgc
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                cgh cghVar = this.a.b;
                int i = cghVar.C;
                int i2 = i - 1;
                if (i == 0) {
                    throw null;
                }
                switch (i2) {
                    case 0:
                    case 7:
                    case 8:
                        return;
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        cghVar.j(codecException);
                        return;
                    default:
                        int i3 = cghVar.C;
                        Objects.toString(cfr.a(i3));
                        throw new IllegalStateException("Unknown state: ".concat(cfr.a(i3)));
                }
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.media.MediaCodec.Callback
    public final void onInputBufferAvailable(MediaCodec mediaCodec, final int i) {
        this.b.h.execute(new Runnable() { // from class: cfs
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                cge cgeVar = this.a;
                boolean z = cgeVar.a;
                cgh cghVar = cgeVar.b;
                if (z) {
                    bbs.f(cghVar.a, "Receives input frame after codec is reset.");
                    return;
                }
                int i2 = cghVar.C;
                int i3 = i2 - 1;
                if (i2 == 0) {
                    throw null;
                }
                switch (i3) {
                    case 0:
                    case 7:
                    case 8:
                        return;
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        cghVar.j.offer(Integer.valueOf(i));
                        cghVar.m();
                        return;
                    default:
                        int i4 = cghVar.C;
                        Objects.toString(cfr.a(i4));
                        throw new IllegalStateException("Unknown state: ".concat(cfr.a(i4)));
                }
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.media.MediaCodec.Callback
    public final void onOutputBufferAvailable(final MediaCodec mediaCodec, final int i, final MediaCodec.BufferInfo bufferInfo) {
        this.b.h.execute(new Runnable() { // from class: cfu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                this.a.a(bufferInfo, mediaCodec, i);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.media.MediaCodec.Callback
    public final void onOutputFormatChanged(MediaCodec mediaCodec, final MediaFormat mediaFormat) {
        Objects.toString(mediaFormat);
        String strValueOf = String.valueOf(mediaFormat);
        cgh cghVar = this.b;
        bbs.a(cghVar.a, "onOutputFormatChanged = ".concat(strValueOf));
        cghVar.h.execute(new Runnable() { // from class: cft
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                this.a.b(mediaFormat);
            }
        });
    }
}
