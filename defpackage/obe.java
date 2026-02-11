package defpackage;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Trace;
import android.view.Surface;
import j$.util.Objects;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class obe implements oaw {
    public final mau a;
    public final MediaCodec b;
    public final Surface c;
    public final int d;
    public final boolean e;
    public final AtomicBoolean f;
    private final MediaCodec.BufferInfo g;
    private final MediaFormat h;
    private final boolean i;
    private mau j;
    private ByteBuffer k;
    private int l;
    private int m;
    private boolean n;
    private boolean o;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public obe(Context context, mau mauVar, MediaFormat mediaFormat, String str, boolean z, Surface surface) throws IOException, ocp {
        Exception exc;
        MediaCodec mediaCodecCreateByCodecName;
        this.a = mauVar;
        this.h = mediaFormat;
        this.e = z;
        String str2 = mauVar.o;
        mee.f(str2);
        boolean zL = mbw.l(str2);
        this.i = zL;
        this.g = new MediaCodec.BufferInfo();
        this.l = -1;
        this.m = -1;
        this.f = new AtomicBoolean();
        int i = mjr.a;
        boolean zN = n(mediaFormat);
        Surface surfaceCreateInputSurface = null;
        try {
            mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            try {
                Trace.beginSection("configureCodec");
                mediaCodecCreateByCodecName.configure(mediaFormat, surface, (MediaCrypto) null, !z ? 1 : 0);
                Trace.endSection();
                if (zN) {
                    mee.b(n(mediaCodecCreateByCodecName.getInputFormat()), "Tone-mapping requested but not supported by the decoder.");
                }
                if (zL && !z) {
                    surfaceCreateInputSurface = mediaCodecCreateByCodecName.createInputSurface();
                }
                Trace.beginSection("startCodec");
                mediaCodecCreateByCodecName.start();
                Trace.endSection();
                this.b = mediaCodecCreateByCodecName;
                this.c = surfaceCreateInputSurface;
                this.d = mgb.m(context);
            } catch (Exception e) {
                exc = e;
                mff.h(exc);
                if (surfaceCreateInputSurface != null) {
                    surfaceCreateInputSurface.release();
                }
                if (mediaCodecCreateByCodecName != null) {
                    mediaCodecCreateByCodecName.release();
                }
                throw m(mediaFormat, this.i, z, exc, ((exc instanceof IOException) || (exc instanceof MediaCodec.CodecException)) ? true != z ? 4001 : 3001 : exc instanceof IllegalArgumentException ? true != z ? 4003 : 3003 : 1001, str);
            }
        } catch (Exception e2) {
            exc = e2;
            mediaCodecCreateByCodecName = null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02a4 A[LOOP:0: B:129:0x025d->B:143:0x02a4, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0269 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static mau j(MediaFormat mediaFormat, boolean z, mbt mbtVar) {
        String string;
        int i;
        int i2;
        float integer;
        byte[] bArr;
        boolean z2;
        boolean z3;
        boolean z4;
        int i3;
        int i4;
        int i5;
        mag magVar;
        ekfw ekfwVar;
        ByteBuffer byteBuffer;
        mat matVar = new mat();
        matVar.c(mediaFormat.getString("mime"));
        matVar.d = mediaFormat.getString("language");
        matVar.i = mfi.a(mediaFormat, "max-bitrate", -1);
        matVar.h = mfi.a(mediaFormat, "bitrate", -1);
        int i6 = 0;
        if (Objects.equals(mediaFormat.getString("mime"), "video/3gpp") && mediaFormat.containsKey("profile") && mediaFormat.containsKey("level")) {
            int integer2 = mediaFormat.getInteger("profile");
            int integer3 = mediaFormat.getInteger("level");
            byte[] bArr2 = mek.a;
            string = mgb.I("s263.%d.%d", Integer.valueOf(integer2), Integer.valueOf(integer3));
        } else if (Objects.equals(mediaFormat.getString("mime"), "video/dolby-vision") && mediaFormat.containsKey("profile") && mediaFormat.containsKey("level")) {
            int integer4 = mediaFormat.getInteger("profile");
            byte[] bArr3 = mek.a;
            if (integer4 == 1) {
                i = 0;
            } else if (integer4 == 2) {
                i = 1;
            } else if (integer4 == 4) {
                i = 2;
            } else if (integer4 == 8) {
                i = 3;
            } else if (integer4 == 16) {
                i = 4;
            } else if (integer4 == 32) {
                i = 5;
            } else if (integer4 == 64) {
                i = 6;
            } else if (integer4 == 128) {
                i = 7;
            } else if (integer4 == 256) {
                i = 8;
            } else if (integer4 == 512) {
                i = 9;
            } else {
                if (integer4 != 1024) {
                    throw new IllegalArgumentException("Unknown Dolby Vision profile: " + integer4);
                }
                i = 10;
            }
            int integer5 = mediaFormat.getInteger("level");
            if (integer5 == 1) {
                i2 = 1;
            } else if (integer5 != 2) {
                switch (integer5) {
                    case 4:
                        i2 = 3;
                        break;
                    case 8:
                        i2 = 4;
                        break;
                    case 16:
                        i2 = 5;
                        break;
                    case 32:
                        i2 = 6;
                        break;
                    case 64:
                        i2 = 7;
                        break;
                    case 128:
                        i2 = 8;
                        break;
                    case 256:
                        i2 = 9;
                        break;
                    case 512:
                        i2 = 10;
                        break;
                    case 1024:
                        i2 = 11;
                        break;
                    case 2048:
                        i2 = 12;
                        break;
                    case 4096:
                        i2 = 13;
                        break;
                    default:
                        throw new IllegalArgumentException(a.g(integer5, "Unknown Dolby Vision level: "));
                }
            } else {
                i2 = 2;
            }
            string = i > 9 ? mgb.I("dvh1.%02d.%02d", 10, Integer.valueOf(i2)) : i > 8 ? mgb.I("dvav.%02d.%02d", 9, Integer.valueOf(i2)) : mgb.I("dvhe.%02d.%02d", Integer.valueOf(i), Integer.valueOf(i2));
        } else {
            string = mediaFormat.containsKey("codecs-string") ? mediaFormat.getString("codecs-string") : null;
        }
        matVar.j = string;
        if (mediaFormat.containsKey("frame-rate")) {
            try {
                integer = mediaFormat.getFloat("frame-rate");
            } catch (ClassCastException unused) {
                integer = mediaFormat.getInteger("frame-rate");
            }
        } else {
            integer = -1.0f;
        }
        matVar.x = integer;
        matVar.t = mfi.a(mediaFormat, "width", -1);
        matVar.u = mfi.a(mediaFormat, "height", -1);
        float integer6 = 1.0f;
        if (mediaFormat.containsKey("sar-width") && mediaFormat.containsKey("sar-height")) {
            integer6 = mediaFormat.getInteger("sar-width") / mediaFormat.getInteger("sar-height");
        }
        matVar.z = integer6;
        matVar.n = mfi.a(mediaFormat, "max-input-size", -1);
        matVar.y = mfi.a(mediaFormat, "rotation-degrees", 0);
        int iA = mfi.a(mediaFormat, "color-standard", -1);
        int iA2 = mfi.a(mediaFormat, "color-range", -1);
        int iA3 = mfi.a(mediaFormat, "color-transfer", -1);
        ByteBuffer byteBuffer2 = mediaFormat.getByteBuffer("hdr-static-info");
        if (byteBuffer2 != null) {
            byte[] bArr4 = new byte[byteBuffer2.remaining()];
            byteBuffer2.get(bArr4);
            bArr = bArr4;
        } else {
            bArr = null;
        }
        if (iA == 2 || iA == 1 || iA == 6) {
            z2 = true;
        } else if (iA == -1) {
            iA = -1;
            z2 = true;
        } else {
            z2 = false;
        }
        if (true != z2) {
            iA = -1;
        }
        if (iA2 == 2 || iA2 == 1) {
            z3 = true;
        } else if (iA2 == -1) {
            iA2 = -1;
            z3 = true;
        } else {
            z3 = false;
        }
        if (true != z3) {
            iA2 = -1;
        }
        if (iA3 == 1 || iA3 == 3 || iA3 == 6 || iA3 == 7) {
            z4 = true;
        } else if (iA3 == -1) {
            iA3 = -1;
            z4 = true;
        } else {
            z4 = false;
        }
        if (true != z4) {
            iA3 = -1;
        }
        if (iA != -1) {
            i3 = iA;
            i4 = iA2;
        } else if (iA2 != -1) {
            i4 = iA2;
            i3 = -1;
        } else if (iA3 != -1) {
            i3 = -1;
            i4 = -1;
        } else if (bArr != null) {
            i3 = -1;
            i4 = -1;
            i5 = -1;
            magVar = new mag(i3, i4, i5, bArr, -1, -1);
            matVar.C = magVar;
            matVar.F = mfi.a(mediaFormat, "sample-rate", -1);
            matVar.E = mfi.a(mediaFormat, "channel-count", -1);
            matVar.G = mfi.a(mediaFormat, "pcm-encoding", -1);
            ekfwVar = new ekfw();
            while (true) {
                byteBuffer = mediaFormat.getByteBuffer(a.g(i6, "csd-"));
                if (byteBuffer == null) {
                    matVar.p = ekfwVar.g();
                    if (mediaFormat.containsKey("track-id")) {
                        matVar.b(mediaFormat.getInteger("track-id"));
                    }
                    mau mauVar = new mau(matVar);
                    mat matVar2 = new mat(mauVar);
                    matVar2.k = mbtVar;
                    if (z && mauVar.I == -1 && Objects.equals(mauVar.o, "audio/raw")) {
                        matVar2.G = 2;
                    }
                    return new mau(matVar2);
                }
                byte[] bArr5 = new byte[byteBuffer.remaining()];
                byteBuffer.get(bArr5);
                byteBuffer.rewind();
                ekfwVar.h(bArr5);
                i6++;
            }
        } else {
            magVar = null;
            matVar.C = magVar;
            matVar.F = mfi.a(mediaFormat, "sample-rate", -1);
            matVar.E = mfi.a(mediaFormat, "channel-count", -1);
            matVar.G = mfi.a(mediaFormat, "pcm-encoding", -1);
            ekfwVar = new ekfw();
            while (true) {
                byteBuffer = mediaFormat.getByteBuffer(a.g(i6, "csd-"));
                if (byteBuffer == null) {
                }
                byte[] bArr52 = new byte[byteBuffer.remaining()];
                byteBuffer.get(bArr52);
                byteBuffer.rewind();
                ekfwVar.h(bArr52);
                i6++;
            }
        }
        i5 = iA3;
        magVar = new mag(i3, i4, i5, bArr, -1, -1);
        matVar.C = magVar;
        matVar.F = mfi.a(mediaFormat, "sample-rate", -1);
        matVar.E = mfi.a(mediaFormat, "channel-count", -1);
        matVar.G = mfi.a(mediaFormat, "pcm-encoding", -1);
        ekfwVar = new ekfw();
        while (true) {
            byteBuffer = mediaFormat.getByteBuffer(a.g(i6, "csd-"));
            if (byteBuffer == null) {
            }
            byte[] bArr522 = new byte[byteBuffer.remaining()];
            byteBuffer.get(bArr522);
            byteBuffer.rewind();
            ekfwVar.h(bArr522);
            i6++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static ocp m(MediaFormat mediaFormat, boolean z, boolean z2, Exception exc, int i, String str) {
        return ocp.b(exc, i, new oco(mediaFormat.toString(), z, z2, str));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean n(MediaFormat mediaFormat) {
        return Build.VERSION.SDK_INT >= 31 && mfi.a(mediaFormat, "color-transfer-request", 0) == 3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean o(boolean z) throws ocp {
        if (this.m >= 0) {
            return true;
        }
        if (this.o) {
            return false;
        }
        try {
            int iDequeueOutputBuffer = this.b.dequeueOutputBuffer(this.g, 0L);
            this.m = iDequeueOutputBuffer;
            if (iDequeueOutputBuffer < 0) {
                if (iDequeueOutputBuffer == -2) {
                    MediaCodec mediaCodec = this.b;
                    boolean z2 = this.e;
                    mau mauVar = this.a;
                    this.j = j(mediaCodec.getOutputFormat(), z2, mauVar.l);
                    if (z2) {
                        if (Objects.equals(mauVar.o, "audio/raw")) {
                            mat matVar = new mat(this.j);
                            matVar.E = mauVar.G;
                            matVar.G = mauVar.I;
                            this.j = new mau(matVar);
                        }
                    } else if (this.i) {
                        this.f.set(true);
                    }
                    long j = this.g.presentationTimeUs;
                    int i = mjr.a;
                }
                return false;
            }
            MediaCodec.BufferInfo bufferInfo = this.g;
            if ((bufferInfo.flags & 4) != 0) {
                this.o = true;
                int i2 = mjr.a;
                if (bufferInfo.size == 0) {
                    i();
                    return false;
                }
                bufferInfo.flags &= -5;
            }
            if ((bufferInfo.flags & 2) != 0) {
                i();
                return false;
            }
            if (z) {
                try {
                    ByteBuffer outputBuffer = this.b.getOutputBuffer(this.m);
                    mee.f(outputBuffer);
                    this.k = outputBuffer;
                    MediaCodec.BufferInfo bufferInfo2 = this.g;
                    outputBuffer.position(bufferInfo2.offset);
                    this.k.limit(bufferInfo2.offset + bufferInfo2.size);
                } catch (RuntimeException e) {
                    mff.h(e);
                    throw k(e);
                }
            }
            return true;
        } catch (RuntimeException e2) {
            mff.h(e2);
            throw k(e2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.oaw
    public final MediaCodec.BufferInfo a() {
        if (o(false)) {
            return this.g;
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.oaw
    public final mau b() throws ocp {
        o(false);
        return this.j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.oaw
    public final String c() {
        return Build.VERSION.SDK_INT >= 29 ? this.b.getCanonicalName() : this.b.getName();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.oaw
    public final ByteBuffer d() {
        if (!o(true)) {
            return null;
        }
        MediaCodec.BufferInfo bufferInfo = this.g;
        long j = bufferInfo.presentationTimeUs;
        int i = bufferInfo.size;
        int i2 = mjr.a;
        return this.k;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.oaw
    public final void e(mix mixVar) throws MediaCodec.CryptoException, ocp {
        int iPosition;
        int iRemaining;
        int i;
        int i2;
        int i3;
        long j;
        boolean z = true;
        mee.d(!this.n, "Input buffer can not be queued after the input stream has ended.");
        ByteBuffer byteBuffer = mixVar.d;
        if (byteBuffer == null || !byteBuffer.hasRemaining()) {
            iPosition = 0;
            iRemaining = 0;
        } else {
            iPosition = mixVar.d.position();
            iRemaining = mixVar.d.remaining();
        }
        long j2 = mixVar.f;
        if (mixVar.eS()) {
            this.n = true;
            int i4 = mjr.a;
            if (this.e) {
                ByteBuffer byteBuffer2 = mixVar.d;
                if (byteBuffer2 != null && byteBuffer2.hasRemaining()) {
                    z = false;
                }
                mee.c(z);
                j2 = 0;
                i = 0;
                i3 = 0;
            } else {
                i = iPosition;
                i3 = iRemaining;
            }
            j = j2;
            i2 = 4;
        } else {
            i = iPosition;
            i2 = 0;
            i3 = iRemaining;
            j = j2;
        }
        try {
            this.b.queueInputBuffer(this.l, i, i3, j, i2);
            int i5 = mjr.a;
            this.l = -1;
            mixVar.d = null;
        } catch (RuntimeException e) {
            mff.h(e);
            throw k(e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.oaw
    public final void f() {
        this.k = null;
        Surface surface = this.c;
        if (surface != null) {
            surface.release();
        }
        this.b.release();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.oaw
    public final boolean g() {
        return this.o && this.m == -1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.oaw
    public final boolean h(mix mixVar) throws ocp {
        if (this.n) {
            return false;
        }
        if (this.l < 0) {
            try {
                int iDequeueInputBuffer = this.b.dequeueInputBuffer(0L);
                this.l = iDequeueInputBuffer;
                if (iDequeueInputBuffer < 0) {
                    return false;
                }
                try {
                    mixVar.d = this.b.getInputBuffer(iDequeueInputBuffer);
                    mixVar.eP();
                } catch (RuntimeException e) {
                    mff.h(e);
                    throw k(e);
                }
            } catch (RuntimeException e2) {
                mff.h(e2);
                throw k(e2);
            }
        }
        mee.f(mixVar.d);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.oaw
    public final void i() throws ocp {
        l(false, this.g.presentationTimeUs);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ocp k(Exception exc) {
        boolean z = this.e;
        return m(this.h, this.i, z, exc, true != z ? 4002 : 3002, c());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final void l(boolean z, long j) throws ocp {
        this.k = null;
        try {
            if (z) {
                this.b.releaseOutputBuffer(this.m, j * 1000);
                int i = mjr.a;
            } else {
                this.b.releaseOutputBuffer(this.m, false);
            }
            this.m = -1;
        } catch (RuntimeException e) {
            mff.h(e);
            throw k(e);
        }
    }
}
