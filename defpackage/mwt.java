package defpackage;

import android.content.Context;
import android.media.DeniedByServerException;
import android.media.MediaCodec;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.media.metrics.NetworkEvent;
import android.media.metrics.PlaybackErrorEvent;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.PlaybackStateEvent;
import android.media.metrics.TrackChangeEvent;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.util.Pair;
import j$.util.Objects;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.UUID;
import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class mwt implements mtx, mwu {
    private boolean A;
    public final PlaybackSession a;
    public String b;
    public PlaybackMetrics.Builder c;
    private final Context d;
    private final mwv f;
    private int l;
    private mbz o;
    private mws p;
    private mws q;
    private mws r;
    private mau s;
    private mau t;
    private mau u;
    private boolean v;
    private boolean w;
    private int x;
    private int y;
    private int z;
    private final Executor e = mef.a();
    private final mck h = new mck();
    private final mcj i = new mcj();
    private final HashMap k = new HashMap();
    private final HashMap j = new HashMap();
    private final long g = SystemClock.elapsedRealtime();
    private int m = 0;
    private int n = 0;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public mwt(Context context, PlaybackSession playbackSession) {
        this.d = context.getApplicationContext();
        this.a = playbackSession;
        mwm mwmVar = new mwm();
        this.f = mwmVar;
        mwmVar.c = this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int m(int i) {
        switch (mgb.k(i)) {
            case 6002:
                return 24;
            case 6003:
                return 28;
            case 6004:
                return 25;
            case 6005:
                return 26;
            default:
                return 27;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void n(int i, long j, mau mauVar, int i2) {
        TrackChangeEvent.Builder timeSinceCreatedMillis = new TrackChangeEvent.Builder(i).setTimeSinceCreatedMillis(j - this.g);
        if (mauVar != null) {
            timeSinceCreatedMillis.setTrackState(1);
            timeSinceCreatedMillis.setTrackChangeReason(i2 != 1 ? 1 : 2);
            String str = mauVar.n;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = mauVar.o;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = mauVar.k;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i3 = mauVar.j;
            if (i3 != -1) {
                timeSinceCreatedMillis.setBitrate(i3);
            }
            int i4 = mauVar.v;
            if (i4 != -1) {
                timeSinceCreatedMillis.setWidth(i4);
            }
            int i5 = mauVar.w;
            if (i5 != -1) {
                timeSinceCreatedMillis.setHeight(i5);
            }
            int i6 = mauVar.G;
            if (i6 != -1) {
                timeSinceCreatedMillis.setChannelCount(i6);
            }
            int i7 = mauVar.H;
            if (i7 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i7);
            }
            String str4 = mauVar.d;
            if (str4 != null) {
                String[] strArrAh = mgb.ah(str4, "-");
                Pair pairCreate = Pair.create(strArrAh[0], strArrAh.length >= 2 ? strArrAh[1] : null);
                timeSinceCreatedMillis.setLanguage((String) pairCreate.first);
                if (pairCreate.second != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) pairCreate.second);
                }
            }
            float f = mauVar.z;
            if (f != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.A = true;
        final TrackChangeEvent trackChangeEventBuild = timeSinceCreatedMillis.build();
        this.e.execute(new Runnable() { // from class: mwn
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                this.a.a.reportTrackChangeEvent(trackChangeEventBuild);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean o(mws mwsVar) {
        if (mwsVar != null) {
            return mwsVar.c.equals(this.f.c());
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void p(long j, mau mauVar) {
        if (Objects.equals(this.t, mauVar)) {
            return;
        }
        int i = this.t == null ? 1 : 0;
        this.t = mauVar;
        n(0, j, mauVar, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void q(long j, mau mauVar) {
        if (Objects.equals(this.u, mauVar)) {
            return;
        }
        int i = this.u == null ? 1 : 0;
        this.u = mauVar;
        n(2, j, mauVar, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void r(long j, mau mauVar) {
        if (Objects.equals(this.s, mauVar)) {
            return;
        }
        int i = this.s == null ? 1 : 0;
        this.s = mauVar;
        n(1, j, mauVar, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mtx
    public final void a(mtv mtvVar, nej nejVar) {
        nen nenVar = mtvVar.d;
        if (nenVar == null) {
            return;
        }
        mau mauVar = nejVar.b;
        mee.f(mauVar);
        mws mwsVar = new mws(mauVar, this.f.d(mtvVar.b, nenVar));
        int i = nejVar.a;
        if (i != 0) {
            if (i == 1) {
                this.q = mwsVar;
                return;
            } else if (i != 2) {
                if (i != 3) {
                    return;
                }
                this.r = mwsVar;
                return;
            }
        }
        this.p = mwsVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r14v13, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0299  */
    @Override // defpackage.mtx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(mcg mcgVar, mtw mtwVar) throws NumberFormatException {
        int i;
        int i2;
        int iM;
        int i3;
        int errorCode;
        int iL;
        mao maoVar;
        int i4;
        int i5;
        if (mtwVar.a() == 0) {
            return;
        }
        for (int i6 = 0; i6 < mtwVar.a(); i6++) {
            int iA = mtwVar.a.a(i6);
            mtv mtvVarB = mtwVar.b(iA);
            if (iA == 0) {
                this.f.h(mtvVarB);
            } else if (iA == 11) {
                this.f.g(mtvVarB, this.l);
            } else {
                this.f.f(mtvVarB);
            }
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (mtwVar.c(0)) {
            mtv mtvVarB2 = mtwVar.b(0);
            if (this.c != null) {
                k(mtvVarB2.b, mtvVarB2.d);
            }
        }
        if (mtwVar.c(2) && this.c != null) {
            ekgb ekgbVar = mcgVar.J().b;
            int size = ekgbVar.size();
            int i7 = 0;
            loop1: while (true) {
                if (i7 >= size) {
                    maoVar = null;
                    break;
                }
                mcr mcrVar = (mcr) ekgbVar.get(i7);
                int i8 = 0;
                while (true) {
                    i5 = i7 + 1;
                    if (i8 < mcrVar.a) {
                        if (mcrVar.c(i8) && (maoVar = mcrVar.b(i8).s) != null) {
                            break loop1;
                        } else {
                            i8++;
                        }
                    }
                }
                i7 = i5;
            }
            if (maoVar != null) {
                PlaybackMetrics.Builder builder = this.c;
                String str = mgb.a;
                int i9 = 0;
                while (true) {
                    if (i9 >= maoVar.b) {
                        i4 = 1;
                        break;
                    }
                    UUID uuid = maoVar.a(i9).a;
                    if (uuid.equals(maf.d)) {
                        i4 = 3;
                        break;
                    } else if (uuid.equals(maf.e)) {
                        i4 = 2;
                        break;
                    } else {
                        if (uuid.equals(maf.c)) {
                            i4 = 6;
                            break;
                        }
                        i9++;
                    }
                }
                builder.setDrmType(i4);
            }
        }
        if (mtwVar.c(1011)) {
            this.z++;
        }
        mbz mbzVar = this.o;
        if (mbzVar != null) {
            Context context = this.d;
            int i10 = mbzVar.a;
            if (i10 == 1001) {
                i3 = 20;
            } else {
                mpn mpnVar = (mpn) mbzVar;
                boolean z = mpnVar.c == 1;
                int i11 = mpnVar.g;
                Throwable cause = mbzVar.getCause();
                mee.f(cause);
                if (cause instanceof IOException) {
                    if (cause instanceof mih) {
                        iL = ((mih) cause).c;
                        i3 = 5;
                    } else if ((cause instanceof mig) || (cause instanceof mby)) {
                        iL = 0;
                        i3 = 11;
                    } else {
                        boolean z2 = cause instanceof mif;
                        if (z2 || (cause instanceof mio)) {
                            if (mfp.b(context).a() == 1) {
                                iL = 0;
                                i3 = 3;
                            } else {
                                Throwable cause2 = cause.getCause();
                                if (cause2 instanceof UnknownHostException) {
                                    iL = 0;
                                    i3 = 6;
                                } else if (cause2 instanceof SocketTimeoutException) {
                                    iL = 0;
                                    i3 = 7;
                                } else if (z2 && ((mif) cause).b == 1) {
                                    iL = 0;
                                    i3 = 4;
                                } else {
                                    iL = 0;
                                    i3 = 8;
                                }
                            }
                        } else if (i10 == 1002) {
                            i3 = 21;
                        } else if (cause instanceof nac) {
                            Throwable cause3 = cause.getCause();
                            mee.f(cause3);
                            if (cause3 instanceof MediaDrm.MediaDrmStateException) {
                                errorCode = mgb.l(((MediaDrm.MediaDrmStateException) cause3).getDiagnosticInfo());
                                iM = m(errorCode);
                                int i12 = iM;
                                iL = errorCode;
                                i3 = i12;
                            } else if (cause3 instanceof MediaDrmResetException) {
                                i3 = 27;
                            } else if (cause3 instanceof NotProvisionedException) {
                                i3 = 24;
                            } else if (cause3 instanceof DeniedByServerException) {
                                i3 = 29;
                            } else {
                                if (!(cause3 instanceof nbc)) {
                                    i3 = cause3 instanceof mzs ? 28 : 30;
                                }
                                iL = 0;
                                i3 = 23;
                            }
                        } else if ((cause instanceof mic) && (cause.getCause() instanceof FileNotFoundException)) {
                            Throwable cause4 = cause.getCause();
                            mee.f(cause4);
                            Throwable cause5 = cause4.getCause();
                            if ((cause5 instanceof ErrnoException) && ((ErrnoException) cause5).errno == OsConstants.EACCES) {
                                i3 = 32;
                            } else {
                                iL = 0;
                                i3 = 31;
                            }
                        } else {
                            iL = 0;
                            i3 = 9;
                        }
                    }
                    final PlaybackErrorEvent playbackErrorEventBuild = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(jElapsedRealtime - this.g).setErrorCode(i3).setSubErrorCode(iL).setException(mbzVar).build();
                    this.e.execute(new Runnable() { // from class: mwp
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.a.reportPlaybackErrorEvent(playbackErrorEventBuild);
                        }
                    });
                    this.A = true;
                    this.o = null;
                } else if (z) {
                    i3 = 35;
                    if (i11 != 0 && i11 != 1) {
                        if (z && i11 == 3) {
                            i3 = 15;
                        } else {
                            if (z && i11 == 2) {
                                iL = 0;
                                i3 = 23;
                            } else if (cause instanceof ncl) {
                                iL = mgb.l(((ncl) cause).d);
                                i3 = 13;
                            } else {
                                iM = 14;
                                if (cause instanceof nch) {
                                    errorCode = ((nch) cause).a;
                                } else if (cause instanceof OutOfMemoryError) {
                                    i3 = 14;
                                } else if (cause instanceof mxw) {
                                    errorCode = ((mxw) cause).a;
                                    iM = 17;
                                } else if (cause instanceof mxy) {
                                    errorCode = ((mxy) cause).a;
                                    iM = 18;
                                } else if (cause instanceof MediaCodec.CryptoException) {
                                    errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                                    iM = m(errorCode);
                                } else {
                                    i3 = 22;
                                }
                                int i122 = iM;
                                iL = errorCode;
                                i3 = i122;
                            }
                            final PlaybackErrorEvent playbackErrorEventBuild2 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(jElapsedRealtime - this.g).setErrorCode(i3).setSubErrorCode(iL).setException(mbzVar).build();
                            this.e.execute(new Runnable() { // from class: mwp
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.a.a.reportPlaybackErrorEvent(playbackErrorEventBuild2);
                                }
                            });
                            this.A = true;
                            this.o = null;
                        }
                    }
                }
            }
            iL = 0;
            final PlaybackErrorEvent playbackErrorEventBuild22 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(jElapsedRealtime - this.g).setErrorCode(i3).setSubErrorCode(iL).setException(mbzVar).build();
            this.e.execute(new Runnable() { // from class: mwp
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.a.reportPlaybackErrorEvent(playbackErrorEventBuild22);
                }
            });
            this.A = true;
            this.o = null;
        }
        if (mtwVar.c(2)) {
            mcs mcsVarJ = mcgVar.J();
            boolean zB = mcsVarJ.b(2);
            boolean zB2 = mcsVarJ.b(1);
            boolean zB3 = mcsVarJ.b(3);
            if (zB || zB2) {
                if (!zB) {
                    r(jElapsedRealtime, null);
                }
                if (!zB2) {
                    p(jElapsedRealtime, null);
                }
                if (!zB3) {
                    q(jElapsedRealtime, null);
                }
            } else if (zB3) {
                zB3 = true;
                if (!zB) {
                }
                if (!zB2) {
                }
                if (!zB3) {
                }
            }
        }
        if (o(this.p)) {
            mws mwsVar = this.p;
            mau mauVar = mwsVar.a;
            if (mauVar.w != -1) {
                int i13 = mwsVar.b;
                r(jElapsedRealtime, mauVar);
                this.p = null;
            }
        }
        if (o(this.q)) {
            mws mwsVar2 = this.q;
            mau mauVar2 = mwsVar2.a;
            int i14 = mwsVar2.b;
            p(jElapsedRealtime, mauVar2);
            this.q = null;
        }
        if (o(this.r)) {
            mws mwsVar3 = this.r;
            mau mauVar3 = mwsVar3.a;
            int i15 = mwsVar3.b;
            q(jElapsedRealtime, mauVar3);
            this.r = null;
        }
        switch (mfp.b(this.d).a()) {
            case 0:
                i = 0;
                break;
            case 1:
                i = 9;
                break;
            case 2:
                i = 2;
                break;
            case 3:
                i = 4;
                break;
            case 4:
                i = 5;
                break;
            case 5:
                i = 6;
                break;
            case 6:
            case 8:
            default:
                i = 1;
                break;
            case 7:
                i = 3;
                break;
            case 9:
                i = 8;
                break;
            case 10:
                i = 7;
                break;
        }
        if (i != this.n) {
            this.n = i;
            final NetworkEvent networkEventBuild = new NetworkEvent.Builder().setNetworkType(i).setTimeSinceCreatedMillis(jElapsedRealtime - this.g).build();
            this.e.execute(new Runnable() { // from class: mwo
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.a.reportNetworkEvent(networkEventBuild);
                }
            });
        }
        if (mcgVar.t() != 2) {
            this.v = false;
        }
        if (((mrn) mcgVar).ad() == null) {
            this.w = false;
        } else if (mtwVar.c(10)) {
            this.w = true;
        }
        int iT = mcgVar.t();
        if (this.v) {
            i2 = 5;
        } else if (this.w) {
            i2 = 13;
        } else {
            i2 = 4;
            if (iT == 4) {
                i2 = 11;
            } else if (iT == 2) {
                int i16 = this.m;
                i2 = (i16 == 0 || i16 == 2 || i16 == 12) ? 2 : !mcgVar.W() ? 7 : mcgVar.u() != 0 ? 10 : 6;
            } else if (iT != 3) {
                i2 = (iT != 1 || this.m == 0) ? this.m : 12;
            } else if (mcgVar.W()) {
                i2 = mcgVar.u() != 0 ? 9 : 3;
            }
        }
        if (this.m != i2) {
            this.m = i2;
            this.A = true;
            final PlaybackStateEvent playbackStateEventBuild = new PlaybackStateEvent.Builder().setState(this.m).setTimeSinceCreatedMillis(jElapsedRealtime - this.g).build();
            this.e.execute(new Runnable() { // from class: mwr
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.a.reportPlaybackStateEvent(playbackStateEventBuild);
                }
            });
        }
        if (mtwVar.c(1028)) {
            this.f.e(mtwVar.b(1028));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mtx
    public final void d(mtv mtvVar, int i, long j) {
        nen nenVar = mtvVar.d;
        if (nenVar != null) {
            mwv mwvVar = this.f;
            mcl mclVar = mtvVar.b;
            HashMap map = this.k;
            String strD = mwvVar.d(mclVar, nenVar);
            Long l = (Long) map.get(strD);
            HashMap map2 = this.j;
            Long l2 = (Long) map2.get(strD);
            map.put(strD, Long.valueOf((l == null ? 0L : l.longValue()) + j));
            map2.put(strD, Long.valueOf((l2 != null ? l2.longValue() : 0L) + i));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mtx
    public final void e(mbz mbzVar) {
        this.o = mbzVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mtx
    public final void f(int i) {
        if (i == 1) {
            this.v = true;
            i = 1;
        }
        this.l = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mtx
    public final void g(mpd mpdVar) {
        this.x += mpdVar.g;
        this.y += mpdVar.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mtx
    public final void h(mde mdeVar) {
        mws mwsVar = this.p;
        if (mwsVar != null) {
            mau mauVar = mwsVar.a;
            if (mauVar.w == -1) {
                mat matVar = new mat(mauVar);
                matVar.t = mdeVar.b;
                matVar.u = mdeVar.c;
                this.p = new mws(new mau(matVar), mwsVar.c);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void j() {
        PlaybackMetrics.Builder builder = this.c;
        if (builder != null && this.A) {
            builder.setAudioUnderrunCount(this.z);
            this.c.setVideoFramesDropped(this.x);
            this.c.setVideoFramesPlayed(this.y);
            Long l = (Long) this.j.get(this.b);
            this.c.setNetworkTransferDurationMillis(l == null ? 0L : l.longValue());
            Long l2 = (Long) this.k.get(this.b);
            this.c.setNetworkBytesRead(l2 == null ? 0L : l2.longValue());
            this.c.setStreamSource((l2 == null || l2.longValue() <= 0) ? 0 : 1);
            final PlaybackMetrics playbackMetricsBuild = this.c.build();
            this.e.execute(new Runnable() { // from class: mwq
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.a.reportPlaybackMetrics(playbackMetricsBuild);
                }
            });
        }
        this.c = null;
        this.b = null;
        this.z = 0;
        this.x = 0;
        this.y = 0;
        this.s = null;
        this.t = null;
        this.u = null;
        this.A = false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void k(mcl mclVar, nen nenVar) {
        int iA;
        int i;
        PlaybackMetrics.Builder builder = this.c;
        if (nenVar == null || (iA = mclVar.a(nenVar.a)) == -1) {
            return;
        }
        mcj mcjVar = this.i;
        mclVar.n(iA, mcjVar);
        mck mckVar = this.h;
        mclVar.p(mcjVar.c, mckVar);
        mbl mblVar = mckVar.d.b;
        if (mblVar == null) {
            i = 0;
        } else {
            int iP = mgb.p(mblVar.a, mblVar.b);
            i = iP != 0 ? iP != 1 ? iP != 2 ? 1 : 4 : 5 : 3;
        }
        builder.setStreamType(i);
        if (mckVar.m != -9223372036854775807L && !mckVar.k && !mckVar.i && !mckVar.c()) {
            builder.setMediaDurationMillis(mckVar.b());
        }
        builder.setPlaybackType(true != mckVar.c() ? 1 : 2);
        this.A = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mwu
    public final void l(mtv mtvVar, String str) {
        nen nenVar = mtvVar.d;
        if ((nenVar == null || !nenVar.b()) && str.equals(this.b)) {
            j();
        }
        this.j.remove(str);
        this.k.remove(str);
    }

    @Override // defpackage.mtx
    public final void i(boolean z) {
    }

    @Override // defpackage.mtx
    public final /* synthetic */ void c(mtv mtvVar, boolean z) {
    }
}
