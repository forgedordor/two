package defpackage;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.util.Log;
import android.view.Surface;
import java.io.IOException;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class euya extends euxz {
    private static final String p = "euya";
    public Surface n;
    public boolean o;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public euya(euxy euxyVar, int i, int i2, int i3) {
        super(euxyVar, 100000L, 500000L, 33333L);
        this.o = false;
        try {
            a(euxyVar.d, i, i2, i3);
        } catch (MediaCodec.CodecException | NullPointerException unused) {
            throw new RuntimeException("Unable to create video encoder");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x013b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a(MediaMuxer mediaMuxer, int i, int i2, int i3) throws IOException {
        String name;
        MediaCodec mediaCodecCreateByCodecName;
        mediaMuxer.getClass();
        int i4 = 0;
        ejwl.a(i > 0);
        ejwl.a(i2 > 0);
        ejwl.a(true);
        this.i = new MediaCodec.BufferInfo();
        MediaCodecInfo[] codecInfos = new MediaCodecList(0).getCodecInfos();
        int length = codecInfos.length;
        int i5 = 0;
        loop0: while (true) {
            if (i5 >= length) {
                name = null;
                break;
            }
            MediaCodecInfo mediaCodecInfo = codecInfos[i5];
            if (mediaCodecInfo.isEncoder()) {
                String str = p;
                Log.i(str, "Codec: ".concat(String.valueOf(mediaCodecInfo.getName())));
                String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
                int length2 = supportedTypes.length;
                int i6 = i4;
                while (i6 < length2) {
                    if (supportedTypes[i6].equalsIgnoreCase("video/avc")) {
                        int[] iArr = mediaCodecInfo.getCapabilitiesForType("video/avc").colorFormats;
                        int length3 = iArr.length;
                        int i7 = 0;
                        while (i7 < length3) {
                            MediaCodecInfo[] mediaCodecInfoArr = codecInfos;
                            if (iArr[i7] == 2130708361) {
                                Log.i(str, "Valid codec: ".concat(String.valueOf(mediaCodecInfo.getName())));
                                name = mediaCodecInfo.getName();
                                break loop0;
                            } else {
                                i7++;
                                codecInfos = mediaCodecInfoArr;
                            }
                        }
                    }
                    i6++;
                    codecInfos = codecInfos;
                }
            }
            i5++;
            codecInfos = codecInfos;
            i4 = 0;
        }
        if (name != null) {
            try {
                Log.i(p, a.v(name, "Using codec: "));
                mediaCodecCreateByCodecName = MediaCodec.createByCodecName(name);
            } catch (IOException | IllegalArgumentException | NullPointerException e) {
                Log.e(p, "Failed to create codec: ".concat(String.valueOf(e.getMessage())));
            }
            this.g = mediaCodecCreateByCodecName;
            if (this.g != null) {
                throw new NullPointerException("Encoder was null");
            }
            MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat("video/avc", i, i2);
            mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
            mediaFormatCreateVideoFormat.setInteger("bitrate", 24000000);
            mediaFormatCreateVideoFormat.setInteger("frame-rate", 30);
            mediaFormatCreateVideoFormat.setInteger("i-frame-interval", 1);
            mediaFormatCreateVideoFormat.setInteger("level", 32);
            try {
                this.g.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
                this.n = this.g.createInputSurface();
                this.g.start();
                mediaMuxer.setOrientationHint(i3);
                this.h = -1;
                this.j = true;
                this.k = false;
                this.l = false;
                this.o = true;
                Log.d(p, "Set up Surface encoder to write video!");
                return;
            } catch (MediaCodec.CodecException e2) {
                Surface surface = this.n;
                if (surface != null) {
                    surface.release();
                    this.n = null;
                }
                throw e2;
            }
        }
        Log.e(p, "Unable to find suitable codec.");
        mediaCodecCreateByCodecName = null;
        this.g = mediaCodecCreateByCodecName;
        if (this.g != null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.euxz
    public final void c() {
        ejwl.a(this.j);
        ejwl.a(!this.l);
        if (this.o) {
            this.g.signalEndOfInputStream();
        } else {
            super.c();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.euxz
    public final void d() {
        super.d();
        Surface surface = this.n;
        if (surface != null) {
            surface.release();
            this.n = null;
        }
    }
}
