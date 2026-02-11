package defpackage;

import android.media.AudioTimestamp;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import java.lang.reflect.Method;

/* compiled from: PG */
/* loaded from: classes.dex */
final class myc {
    private Method A;
    private long B;
    private int C;
    private int D;
    private long E;
    private long F;
    public AudioTrack a;
    public int b;
    public myb c;
    public int d;
    public boolean e;
    public long f;
    public float g;
    public long h;
    public int i;
    public long j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public long o;
    public long p;
    public long q;
    public long r;
    public long s;
    public boolean t;
    public long u;
    public mej v;
    public final myt w;
    private final long[] x;
    private long y;
    private long z;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public myc(myt mytVar) {
        this.w = mytVar;
        try {
            this.A = AudioTrack.class.getMethod("getLatency", null);
        } catch (NoSuchMethodException unused) {
        }
        this.x = new long[10];
        this.F = -9223372036854775807L;
        this.E = -9223372036854775807L;
        this.v = mej.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final long e(long j) {
        long jMax = Math.max(0L, (this.D == 0 ? this.p != -9223372036854775807L ? mgb.x(f(), this.d) : c() : mgb.u(j + this.y, this.g)) - this.j);
        return this.p != -9223372036854775807L ? Math.min(mgb.x(this.s, this.d), jMax) : jMax;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final long f() {
        AudioTrack audioTrack = this.a;
        mee.f(audioTrack);
        if (audioTrack.getPlayState() == 2) {
            return this.r;
        }
        return this.r + mgb.t(mgb.u(mgb.w(SystemClock.elapsedRealtime()) - this.p, this.g), this.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long a() {
        AudioTrack audioTrack;
        long j;
        long j2;
        final mxt mxtVar;
        Handler handler;
        int i;
        long j3;
        long j4;
        myb mybVar;
        float f;
        long j5;
        mya myaVar;
        long j6;
        float f2;
        boolean z;
        long j7;
        long j8;
        Method method;
        AudioTrack audioTrack2 = this.a;
        mee.f(audioTrack2);
        long j9 = 1000;
        if (audioTrack2.getPlayState() == 3) {
            long jNanoTime = System.nanoTime() / 1000;
            if (jNanoTime - this.z >= 30000) {
                long jC = c();
                if (jC != 0) {
                    long[] jArr = this.x;
                    jArr[this.C] = mgb.v(jC, this.g) - jNanoTime;
                    this.C = (this.C + 1) % 10;
                    int i2 = this.D;
                    if (i2 < 10) {
                        this.D = i2 + 1;
                    }
                    this.z = jNanoTime;
                    this.y = 0L;
                    int i3 = 0;
                    while (true) {
                        int i4 = this.D;
                        if (i3 >= i4) {
                            break;
                        }
                        this.y += jArr[i3] / i4;
                        i3++;
                        j9 = j9;
                    }
                }
                audioTrack = audioTrack2;
                j = 1000;
                j2 = 0;
            }
            j = j9;
            if (!this.k || (method = this.A) == null) {
                j3 = 500000;
            } else {
                j3 = 500000;
                if (jNanoTime - this.l >= 500000) {
                    try {
                        AudioTrack audioTrack3 = this.a;
                        mee.f(audioTrack3);
                        Integer num = (Integer) method.invoke(audioTrack3, null);
                        String str = mgb.a;
                        j4 = 5000000;
                        try {
                            long jIntValue = (num.intValue() * j) - this.f;
                            this.j = jIntValue;
                            long jMax = Math.max(jIntValue, 0L);
                            this.j = jMax;
                            if (jMax > 5000000) {
                                mff.f("DefaultAudioSink", a.u(jMax, "Ignoring impossibly large audio latency: "));
                                this.j = 0L;
                            }
                        } catch (Exception unused) {
                            this.A = null;
                            this.l = jNanoTime;
                            mybVar = this.c;
                            mee.f(mybVar);
                            float f3 = this.g;
                            long jE = e(jNanoTime);
                            j2 = 0;
                            if (jNanoTime - mybVar.e >= mybVar.d) {
                            }
                            long jNanoTime2 = System.nanoTime() / j;
                            myb mybVar2 = this.c;
                            mee.f(mybVar2);
                            if (mybVar2.b != 2) {
                            }
                            long jA = !z ? mybVar2.a(jNanoTime2, this.g) : e(jNanoTime2);
                            if (audioTrack.getPlayState() == 3) {
                            }
                            return jA;
                        }
                    } catch (Exception unused2) {
                        j4 = 5000000;
                    }
                    this.l = jNanoTime;
                }
                mybVar = this.c;
                mee.f(mybVar);
                float f32 = this.g;
                long jE2 = e(jNanoTime);
                j2 = 0;
                if (jNanoTime - mybVar.e >= mybVar.d) {
                    mybVar.e = jNanoTime;
                    mya myaVar2 = mybVar.a;
                    AudioTrack audioTrack4 = myaVar2.a;
                    AudioTimestamp audioTimestamp = myaVar2.b;
                    boolean timestamp = audioTrack4.getTimestamp(audioTimestamp);
                    if (timestamp) {
                        j5 = jE2;
                        long j10 = audioTimestamp.framePosition;
                        f = f32;
                        if (myaVar2.d > j10) {
                            myaVar2.c++;
                        }
                        myaVar2.d = j10;
                        myaVar2.e = j10 + myaVar2.f + (myaVar2.c << 32);
                    } else {
                        f = f32;
                        j5 = jE2;
                    }
                    if (timestamp) {
                        long jA2 = myaVar2.a();
                        float f4 = f;
                        long jA3 = mybVar.a(jNanoTime, f4);
                        if (Math.abs(jA2 - jNanoTime) > j4) {
                            myt mytVar = mybVar.h;
                            z = timestamp;
                            long j11 = myaVar2.e;
                            myx myxVar = mytVar.a;
                            long jH = myxVar.h();
                            long jI = myxVar.i();
                            j6 = j3;
                            StringBuilder sb = new StringBuilder("Spurious audio timestamp (system clock mismatch): ");
                            sb.append(j11);
                            sb.append(", ");
                            sb.append(jA2);
                            sb.append(", ");
                            j7 = jNanoTime;
                            sb.append(j7);
                            sb.append(", ");
                            sb.append(j5);
                            sb.append(", ");
                            sb.append(jH);
                            sb.append(", ");
                            sb.append(jI);
                            mff.f("DefaultAudioSink", sb.toString());
                            mybVar = mybVar;
                            mybVar.d(4);
                            audioTrack = audioTrack2;
                            myaVar = myaVar2;
                            f2 = f4;
                        } else {
                            z = timestamp;
                            j7 = jNanoTime;
                            j6 = j3;
                            long j12 = j5;
                            if (Math.abs(jA3 - j12) > j4) {
                                myt mytVar2 = mybVar.h;
                                long j13 = myaVar2.e;
                                myx myxVar2 = mytVar2.a;
                                myaVar = myaVar2;
                                audioTrack = audioTrack2;
                                f2 = f4;
                                mff.f("DefaultAudioSink", "Spurious audio timestamp (frame position mismatch): " + j13 + ", " + jA2 + ", " + j7 + ", " + j12 + ", " + myxVar2.h() + ", " + myxVar2.i());
                                mybVar = mybVar;
                                mybVar.d(4);
                            } else {
                                audioTrack = audioTrack2;
                                myaVar = myaVar2;
                                f2 = f4;
                                if (mybVar.b == 4) {
                                    mybVar.c();
                                }
                            }
                        }
                    } else {
                        audioTrack = audioTrack2;
                        myaVar = myaVar2;
                        j6 = j3;
                        f2 = f;
                        z = timestamp;
                        j7 = jNanoTime;
                    }
                    int i5 = mybVar.b;
                    if (i5 == 0) {
                        long j14 = j7;
                        mya myaVar3 = myaVar;
                        if (z) {
                            if (myaVar3.a() >= mybVar.c) {
                                mybVar.f = myaVar3.e;
                                mybVar.g = myaVar3.a();
                                mybVar.d(1);
                            }
                        } else if (j14 - mybVar.c > j6) {
                            mybVar.d(3);
                        }
                    } else if (i5 == 1) {
                        long j15 = j7;
                        if (z) {
                            mya myaVar4 = myaVar;
                            long j16 = myaVar4.e;
                            long j17 = mybVar.f;
                            if (j16 <= j17) {
                                j8 = j15;
                            } else {
                                float f5 = f2;
                                j8 = j15;
                                if (Math.abs(mybVar.a(j8, f5) - mybVar.b(j17, mybVar.g, j15, f5)) < j) {
                                    mybVar.d(2);
                                }
                            }
                            if (j8 - mybVar.c > 2000000) {
                                mybVar.d(3);
                            } else {
                                mybVar.f = myaVar4.e;
                                mybVar.g = myaVar4.a();
                            }
                        } else {
                            mybVar.c();
                        }
                    } else if (i5 != 2) {
                        if (i5 == 3 && z) {
                            mybVar.c();
                        }
                    } else if (!z) {
                        mybVar.c();
                    }
                } else {
                    audioTrack = audioTrack2;
                }
            }
            j4 = 5000000;
            mybVar = this.c;
            mee.f(mybVar);
            float f322 = this.g;
            long jE22 = e(jNanoTime);
            j2 = 0;
            if (jNanoTime - mybVar.e >= mybVar.d) {
            }
        } else {
            audioTrack = audioTrack2;
            j = 1000;
            j2 = 0;
        }
        long jNanoTime22 = System.nanoTime() / j;
        myb mybVar22 = this.c;
        mee.f(mybVar22);
        boolean z2 = mybVar22.b != 2;
        long jA4 = !z2 ? mybVar22.a(jNanoTime22, this.g) : e(jNanoTime22);
        if (audioTrack.getPlayState() == 3) {
            long j18 = this.h;
            if (j18 != -9223372036854775807L && jA4 >= j18 && (z2 || ((i = mybVar22.b) != 0 && i != 1))) {
                final long jCurrentTimeMillis = System.currentTimeMillis() - mgb.B(mgb.v(jA4 - j18, this.g));
                this.h = -9223372036854775807L;
                mza mzaVar = this.w.a.W;
                if (mzaVar != null && (handler = (mxtVar = mzaVar.a.j).a) != null) {
                    handler.post(new Runnable() { // from class: mxj
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.lang.Runnable
                        public final void run() {
                            String str2 = mgb.a;
                            mwk mwkVar = (mwk) mxtVar.b.a.j;
                            mwkVar.J(mwkVar.I(), 1010, new mez() { // from class: muq
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.mez
                                public final void a(Object obj) {
                                }
                            });
                        }
                    });
                }
            }
            long j19 = this.F;
            if (j19 != -9223372036854775807L) {
                long j20 = jA4 - this.E;
                long jU = mgb.u(jNanoTime22 - j19, this.g);
                long j21 = this.E + jU;
                long jAbs = Math.abs(j21 - jA4);
                if (j20 != j2 && jAbs < 1000000) {
                    long j22 = (jU * 10) / 100;
                    jA4 = mgb.s(jA4, j21 - j22, j21 + j22);
                }
            }
            this.F = jNanoTime22;
            this.E = jA4;
        }
        return jA4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long b() {
        if (this.p != -9223372036854775807L) {
            return Math.min(this.s, f());
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - this.B >= 5) {
            AudioTrack audioTrack = this.a;
            mee.f(audioTrack);
            int playState = audioTrack.getPlayState();
            if (playState != 1) {
                long playbackHeadPosition = audioTrack.getPlaybackHeadPosition() & 4294967295L;
                if (Build.VERSION.SDK_INT > 29) {
                    if (this.m > playbackHeadPosition) {
                        this.n++;
                    }
                    this.m = playbackHeadPosition;
                } else {
                    if (playbackHeadPosition == 0) {
                        if (this.m <= 0 || playState != 3) {
                            playbackHeadPosition = 0;
                        } else if (this.q == -9223372036854775807L) {
                            this.q = jElapsedRealtime;
                        }
                    }
                    this.q = -9223372036854775807L;
                    if (this.m > playbackHeadPosition) {
                    }
                    this.m = playbackHeadPosition;
                }
            }
            this.B = jElapsedRealtime;
        }
        return this.m + this.u + (this.n << 32);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long c() {
        return mgb.x(b(), this.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d() {
        this.y = 0L;
        this.D = 0;
        this.C = 0;
        this.z = 0L;
        this.E = -9223372036854775807L;
        this.F = -9223372036854775807L;
    }
}
