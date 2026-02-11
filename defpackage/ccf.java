package defpackage;

import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioManager$AudioRecordingCallback;
import android.media.AudioRecord;
import android.media.AudioTimestamp;
import android.os.Build;
import androidx.camera.video.internal.compat.quirk.AudioTimestampFramePositionIncorrectQuirk;
import j$.util.Objects;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ccf implements ccc {
    public static final /* synthetic */ int l = 0;
    private static final long m = TimeUnit.MILLISECONDS.toNanos(500);
    public AudioRecord a;
    public final cbi b;
    public final int f;
    public Executor g;
    public long h;
    public AudioManager$AudioRecordingCallback i;
    public cbw k;
    private final int n;
    public final AtomicBoolean c = new AtomicBoolean(false);
    public final AtomicBoolean d = new AtomicBoolean(false);
    public final AtomicReference e = new AtomicReference(null);
    public boolean j = false;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ccf(cbi cbiVar, Context context) throws cca, IllegalArgumentException {
        if (!h(cbiVar.d(), cbiVar.e(), cbiVar.a())) {
            throw new UnsupportedOperationException(String.format("The combination of sample rate %d, channel count %d and audio format %d is not supported.", Integer.valueOf(cbiVar.d()), Integer.valueOf(cbiVar.e()), Integer.valueOf(cbiVar.a())));
        }
        this.b = cbiVar;
        this.n = cbiVar.c();
        int i = i(cbiVar.d(), cbiVar.e(), cbiVar.a());
        lcg.c(i > 0);
        int i2 = i + i;
        this.f = i2;
        AudioRecord audioRecordC = c(i2, cbiVar, context);
        this.a = audioRecordC;
        d(audioRecordC);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static AudioRecord c(int i, cbi cbiVar, Context context) throws IllegalArgumentException {
        AudioFormat audioFormatJ = j(cbiVar.d(), cbiVar.e(), cbiVar.a());
        AudioRecord.Builder builder = new AudioRecord.Builder();
        if (Build.VERSION.SDK_INT >= 31 && context != null) {
            builder.setContext(context);
        }
        builder.setAudioSource(cbiVar.b());
        builder.setAudioFormat(audioFormatJ);
        builder.setBufferSizeInBytes(i);
        try {
            return builder.build();
        } catch (UnsupportedOperationException e) {
            throw new IllegalArgumentException(e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void d(AudioRecord audioRecord) throws cca {
        if (audioRecord.getState() == 1) {
            return;
        }
        audioRecord.release();
        throw new cca("Unable to initialize AudioRecord");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean g() {
        return ccu.a(AudioTimestampFramePositionIncorrectQuirk.class) != null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean h(int i, int i2, int i3) {
        if (i <= 0 || i2 <= 0 || i(i, i2, i3) <= 0) {
            return false;
        }
        try {
            j(i, i2, i3);
            return true;
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int i(int i, int i2, int i3) {
        return AudioRecord.getMinBufferSize(i, i2 == 1 ? 16 : 12, i3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static AudioFormat j(int i, int i2, int i3) {
        return new AudioFormat.Builder().setSampleRate(i).setChannelMask(i2 == 1 ? 16 : 12).setEncoding(i3).build();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0080  */
    @Override // defpackage.ccc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ccb a(ByteBuffer byteBuffer) {
        e();
        lcg.d(this.d.get(), "AudioStream has not been started.");
        int i = this.a.read(byteBuffer, this.f);
        if (i > 0) {
            byteBuffer.limit(i);
            if (this.j) {
                jNanoTime = -1;
                if (jNanoTime == -1) {
                }
                this.h += ccg.b(i, this.n);
            } else {
                AudioTimestamp audioTimestamp = new AudioTimestamp();
                if (this.a.getTimestamp(audioTimestamp, 0) == 0) {
                    int iD = this.b.d();
                    long j = this.h;
                    lcg.b(((long) iD) > 0, "sampleRate must be greater than 0.");
                    lcg.b(j >= 0, "framePosition must be no less than 0.");
                    long jA = audioTimestamp.nanoTime + ccg.a(j - audioTimestamp.framePosition, iD);
                    jNanoTime = jA >= 0 ? jA : 0L;
                    if (Math.abs(jNanoTime - System.nanoTime()) > m) {
                        this.j = true;
                    }
                    if (jNanoTime == -1) {
                        jNanoTime = System.nanoTime();
                    }
                    this.h += ccg.b(i, this.n);
                } else {
                    bbs.f("AudioStreamImpl", "Unable to get audio timestamp");
                }
                jNanoTime = -1;
                if (jNanoTime == -1) {
                }
                this.h += ccg.b(i, this.n);
            }
        }
        return new ccj(i, jNanoTime);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ccc
    public final void b() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e() {
        lcg.d(!this.c.get(), "AudioStream has been released.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void f(final boolean z) {
        Executor executor = this.g;
        final cbw cbwVar = this.k;
        if (executor == null || cbwVar == null) {
            return;
        }
        AtomicReference atomicReference = this.e;
        Boolean boolValueOf = Boolean.valueOf(z);
        if (Objects.equals(atomicReference.getAndSet(boolValueOf), boolValueOf)) {
            return;
        }
        executor.execute(new Runnable() { // from class: ccd
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                int i = ccf.l;
                cby cbyVar = cbwVar.a;
                cbyVar.m = z;
                if (cbyVar.s == 2) {
                    cbyVar.b();
                }
            }
        });
    }
}
