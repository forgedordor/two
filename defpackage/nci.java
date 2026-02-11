package defpackage;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.os.Build;
import android.util.Pair;
import android.util.Range;
import j$.util.Objects;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class nci {
    public final String a;
    public final String b;
    public final String c;
    public final MediaCodecInfo.CodecCapabilities d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    private final boolean i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public nci(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3, boolean z4) {
        mee.f(str);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = codecCapabilities;
        this.g = z;
        this.e = z2;
        this.f = z3;
        this.h = z4;
        this.i = mbw.l(str2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Point a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        return new Point(mgb.c(i, widthAlignment) * widthAlignment, mgb.c(i2, heightAlignment) * heightAlignment);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void j(String str) {
        mff.b("MediaCodecInfo", "NoSupport [" + str + "] [" + this.a + ", " + this.b + "] [" + mgb.a + "]");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean k(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        Point pointA = a(videoCapabilities, i, i2);
        int i3 = pointA.x;
        int i4 = pointA.y;
        if (d == -1.0d || d < 1.0d) {
            return videoCapabilities.isSizeSupported(i3, i4);
        }
        double dFloor = Math.floor(d);
        if (!videoCapabilities.areSizeAndRateSupported(i3, i4, dFloor)) {
            return false;
        }
        Range<Double> achievableFrameRatesFor = videoCapabilities.getAchievableFrameRatesFor(i3, i4);
        return achievableFrameRatesFor == null || dFloor <= ((Double) achievableFrameRatesFor.getUpper()).doubleValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final mpe b(mau mauVar, mau mauVar2) throws NumberFormatException {
        mau mauVar3;
        mau mauVar4;
        int i;
        int i2 = true != Objects.equals(mauVar.o, mauVar2.o) ? 8 : 0;
        if (this.i) {
            if (mauVar.A != mauVar2.A) {
                i2 |= 1024;
            }
            boolean z = (mauVar.v == mauVar2.v && mauVar.w == mauVar2.w) ? false : true;
            if (!this.e && z) {
                i2 |= 512;
            }
            mag magVar = mauVar.E;
            if ((!mag.h(magVar) || !mag.h(mauVar2.E)) && !Objects.equals(magVar, mauVar2.E)) {
                i2 |= 2048;
            }
            String str = this.a;
            if (Build.MODEL.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(str) && !mauVar.d(mauVar2)) {
                i2 |= 2;
            }
            int i3 = mauVar.x;
            if (i3 != -1 && (i = mauVar.y) != -1 && i3 == mauVar2.x && i == mauVar2.y && z) {
                i2 |= 2;
            }
            if (i2 == 0) {
                return new mpe(str, mauVar, mauVar2, true != mauVar.d(mauVar2) ? 2 : 3, 0);
            }
            mauVar3 = mauVar;
            mauVar4 = mauVar2;
        } else {
            mauVar3 = mauVar;
            mauVar4 = mauVar2;
            if (mauVar3.G != mauVar4.G) {
                i2 |= 4096;
            }
            if (mauVar3.H != mauVar4.H) {
                i2 |= 8192;
            }
            if (mauVar3.I != mauVar4.I) {
                i2 |= 16384;
            }
            if (i2 == 0 && "audio/mp4a-latm".equals(this.b)) {
                int i4 = ncy.a;
                Pair pairA = mek.a(mauVar3);
                Pair pairA2 = mek.a(mauVar4);
                if (pairA != null && pairA2 != null) {
                    int iIntValue = ((Integer) pairA.first).intValue();
                    int iIntValue2 = ((Integer) pairA2.first).intValue();
                    if (iIntValue == 42 && iIntValue2 == 42) {
                        return new mpe(this.a, mauVar3, mauVar4, 3, 0);
                    }
                }
            }
            if (!mauVar3.d(mauVar4)) {
                i2 |= 32;
            }
            if ("audio/opus".equals(this.b)) {
                i2 |= 2;
            }
            if (i2 == 0) {
                return new mpe(this.a, mauVar3, mauVar4, 1, 0);
            }
        }
        return new mpe(this.a, mauVar3, mauVar4, 0, i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Type inference failed for r14v5. Raw type applied. Possible types: E */
    /* JADX DEBUG: Type inference failed for r15v1. Raw type applied. Possible types: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0137  */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [int] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(mau mauVar, boolean z) throws NumberFormatException {
        boolean z2;
        ?? r3;
        String strE;
        int i = ncy.a;
        Pair pairA = mek.a(mauVar);
        String str = mauVar.o;
        if (str == null || !str.equals("video/mv-hevc")) {
            z2 = false;
        } else {
            String strF = mbw.f(this.c);
            if (strF.equals("video/mv-hevc")) {
                return true;
            }
            if (strF.equals("video/hevc")) {
                List list = mauVar.r;
                byte[] bArr = mgy.a;
                int i2 = 0;
                loop0: while (true) {
                    if (i2 >= list.size()) {
                        z2 = false;
                        strE = null;
                        break;
                    }
                    byte[] bArr2 = (byte[]) list.get(i2);
                    int length = bArr2.length;
                    if (length > 3) {
                        boolean[] zArr = new boolean[3];
                        int i3 = ekgb.d;
                        ekfw ekfwVar = new ekfw();
                        int i4 = 0;
                        while (true) {
                            int length2 = bArr2.length;
                            if (i4 >= length2) {
                                break;
                            }
                            int iC = mgy.c(bArr2, i4, length2, zArr);
                            if (iC != length2) {
                                ekfwVar.h(Integer.valueOf(iC));
                            }
                            i4 = iC + 3;
                        }
                        ekgb ekgbVarG = ekfwVar.g();
                        for (int i5 = 0; i5 < ((ekoe) ekgbVarG).c; i5++) {
                            if (((Integer) ekgbVarG.get(i5)).intValue() + 3 < length) {
                                mgz mgzVar = new mgz(bArr2, ((Integer) ekgbVarG.get(i5)).intValue() + 3, length);
                                mgm mgmVarF = mgy.f(mgzVar);
                                z2 = false;
                                if (mgmVarF.a == 33 && mgmVarF.b == 0) {
                                    mgzVar.f(4);
                                    int iA = mgzVar.a(3);
                                    mgzVar.e();
                                    mgn mgnVarG = mgy.g(mgzVar, true, iA, null);
                                    strE = mek.e(mgnVarG.a, mgnVarG.b, mgnVarG.c, mgnVarG.d, mgnVarG.e, mgnVarG.f);
                                    break loop0;
                                }
                            }
                        }
                    }
                    i2++;
                }
                pairA = strE == null ? null : mek.b(strE, mgb.ah(strE.trim(), "\\."), mauVar.E);
            }
        }
        if (pairA == null) {
            return true;
        }
        int iIntValue = ((Integer) pairA.first).intValue();
        int iIntValue2 = ((Integer) pairA.second).intValue();
        ?? r2 = iIntValue2;
        if ("video/dolby-vision".equals(str)) {
            String str2 = this.b;
            int iHashCode = str2.hashCode();
            if (iHashCode == -1662735862) {
                if (str2.equals("video/av01")) {
                    r3 = 2;
                }
                if (r3 != 0) {
                }
                r2 = z2;
            } else if (iHashCode != -1662541442) {
                r3 = (iHashCode == 1331836730 && str2.equals("video/avc")) ? z2 : -1;
                if (r3 != 0) {
                    r2 = iIntValue2;
                    iIntValue = (r3 == 1 || r3 == 2) ? 2 : 8;
                }
                r2 = z2;
            } else {
                if (str2.equals("video/hevc")) {
                    r3 = 1;
                }
                if (r3 != 0) {
                }
                r2 = z2;
            }
        }
        if (!this.i) {
            if (iIntValue != 42) {
                return true;
            }
            iIntValue = 42;
        }
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrI = i();
        int length3 = codecProfileLevelArrI.length;
        for (?? r8 = z2; r8 < length3; r8++) {
            MediaCodecInfo.CodecProfileLevel codecProfileLevel = codecProfileLevelArrI[r8];
            if (codecProfileLevel.profile == iIntValue && (codecProfileLevel.level >= r2 || !z)) {
                if (!"video/hevc".equals(this.b) || iIntValue != 2) {
                    return true;
                }
                if (!"sailfish".equals(Build.DEVICE) && !"marlin".equals(Build.DEVICE)) {
                    return true;
                }
            }
        }
        j("codec.profileLevel, " + mauVar.k + ", " + this.c);
        return z2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean d(mau mauVar) {
        return (Objects.equals(mauVar.o, "audio/flac") && mauVar.I == 22 && Build.VERSION.SDK_INT < 34 && this.a.equals("c2.android.flac.decoder")) ? false : true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean e(mau mauVar) {
        int i;
        if (!f(mauVar) || !c(mauVar, true) || !d(mauVar)) {
            return false;
        }
        if (this.i) {
            int i2 = mauVar.v;
            if (i2 <= 0 || (i = mauVar.w) <= 0) {
                return true;
            }
            return h(i2, i, mauVar.z);
        }
        int i3 = mauVar.H;
        if (i3 != -1) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
            if (codecCapabilities == null) {
                j("sampleRate.caps");
                return false;
            }
            MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
            if (audioCapabilities == null) {
                j("sampleRate.aCaps");
                return false;
            }
            if (!audioCapabilities.isSampleRateSupported(i3)) {
                j(a.g(i3, "sampleRate.support, "));
                return false;
            }
        }
        int i4 = mauVar.G;
        if (i4 != -1) {
            MediaCodecInfo.CodecCapabilities codecCapabilities2 = this.d;
            if (codecCapabilities2 == null) {
                j("channelCount.caps");
                return false;
            }
            MediaCodecInfo.AudioCapabilities audioCapabilities2 = codecCapabilities2.getAudioCapabilities();
            if (audioCapabilities2 == null) {
                j("channelCount.aCaps");
                return false;
            }
            String str = this.a;
            String str2 = this.b;
            int maxInputChannelCount = audioCapabilities2.getMaxInputChannelCount();
            if (maxInputChannelCount <= 1 && maxInputChannelCount <= 0 && !"audio/mpeg".equals(str2) && !"audio/3gpp".equals(str2) && !"audio/amr-wb".equals(str2) && !"audio/mp4a-latm".equals(str2) && !"audio/vorbis".equals(str2) && !"audio/opus".equals(str2) && !"audio/raw".equals(str2) && !"audio/flac".equals(str2) && !"audio/g711-alaw".equals(str2) && !"audio/g711-mlaw".equals(str2) && !"audio/gsm".equals(str2)) {
                int i5 = "audio/ac3".equals(str2) ? 6 : "audio/eac3".equals(str2) ? 16 : 30;
                mff.f("MediaCodecInfo", "AssumedMaxChannelAdjustment: " + str + ", [" + maxInputChannelCount + " to " + i5 + "]");
                maxInputChannelCount = i5;
            }
            if (maxInputChannelCount < i4) {
                j(a.g(i4, "channelCount.support, "));
                return false;
            }
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean f(mau mauVar) {
        String str = this.b;
        return str.equals(mauVar.o) || str.equals(ncy.b(mauVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean g(mau mauVar) throws NumberFormatException {
        if (this.i) {
            return this.e;
        }
        int i = ncy.a;
        Pair pairA = mek.a(mauVar);
        return pairA != null && ((Integer) pairA.first).intValue() == 42;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(int i, int i2, double d) {
        int iB;
        Boolean bool;
        List supportedPerformancePoints;
        boolean z;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
        if (codecCapabilities == null) {
            j("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            j("sizeAndRate.vCaps");
            return false;
        }
        if (Build.VERSION.SDK_INT < 29) {
            if (!k(videoCapabilities, i, i2, d)) {
                if (i < i2) {
                    String str = this.a;
                    if ((!"OMX.MTK.VIDEO.DECODER.HEVC".equals(str) || !"mcv5a".equals(Build.DEVICE)) && k(videoCapabilities, i2, i, d)) {
                        mff.b("MediaCodecInfo", "AssumedSupport [" + ("sizeAndRate.rotated, " + i + "x" + i2 + "@" + d) + "] [" + str + ", " + this.b + "] [" + mgb.a + "]");
                    }
                }
                j("sizeAndRate.support, " + i + "x" + i2 + "@" + d);
                return false;
            }
        } else if (Build.VERSION.SDK_INT < 29 || (((bool = nck.a) != null && bool.booleanValue()) || (supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints()) == null || supportedPerformancePoints.isEmpty())) {
            iB = 0;
            if (iB != 2) {
                if (iB == 1) {
                    j("sizeAndRate.cover, " + i + "x" + i2 + "@" + d);
                    return false;
                }
                if (!k(videoCapabilities, i, i2, d)) {
                }
            }
        } else {
            iB = ncj.b(supportedPerformancePoints, new MediaCodecInfo.VideoCapabilities.PerformancePoint(i, i2, (int) d));
            if (iB == 1 && nck.a == null) {
                if (Build.VERSION.SDK_INT >= 35) {
                    z = false;
                    nck.a = Boolean.valueOf(z);
                    if (nck.a.booleanValue()) {
                    }
                } else {
                    int iA = ncj.a(false);
                    int iA2 = ncj.a(true);
                    if (iA == 0 || (iA2 != 0 ? iA != 2 || iA2 != 2 : iA != 2)) {
                        z = true;
                    }
                    nck.a = Boolean.valueOf(z);
                    if (nck.a.booleanValue()) {
                    }
                }
            }
            if (iB != 2) {
            }
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final MediaCodecInfo.CodecProfileLevel[] i() {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
        return (codecCapabilities == null || codecCapabilities.profileLevels == null) ? new MediaCodecInfo.CodecProfileLevel[0] : codecCapabilities.profileLevels;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return this.a;
    }
}
