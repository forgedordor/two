package defpackage;

import android.media.CamcorderProfile;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import android.util.Range;
import android.util.Size;
import androidx.car.app.model.Alert;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ocf {
    public static final /* synthetic */ int a = 0;
    private static final ekby b = new ekby();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int a(MediaCodecInfo mediaCodecInfo, String str, int i) {
        int iMax = -1;
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : mediaCodecInfo.getCapabilitiesForType(str).profileLevels) {
            if (codecProfileLevel.profile == i) {
                iMax = Math.max(iMax, codecProfileLevel.level);
            }
        }
        return iMax;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int b(MediaCodecInfo mediaCodecInfo, String str, int i) {
        MediaCodecInfo.AudioCapabilities audioCapabilities = mediaCodecInfo.getCapabilitiesForType(str).getAudioCapabilities();
        mee.f(audioCapabilities);
        int[] supportedSampleRates = audioCapabilities.getSupportedSampleRates();
        int i2 = Alert.DURATION_SHOW_INDEFINITELY;
        int i3 = 0;
        if (supportedSampleRates != null) {
            while (i3 < supportedSampleRates.length) {
                int i4 = supportedSampleRates[i3];
                if (Math.abs(i4 - i) < Math.abs(i2 - i)) {
                    i2 = i4;
                }
                i3++;
            }
            return i2;
        }
        Range<Integer>[] supportedSampleRateRanges = audioCapabilities.getSupportedSampleRateRanges();
        int length = supportedSampleRateRanges.length;
        while (i3 < length) {
            int iIntValue = ((Integer) supportedSampleRateRanges[i3].clamp(Integer.valueOf(i))).intValue();
            if (Math.abs(iIntValue - i) < Math.abs(i2 - i)) {
                i2 = iIntValue;
            }
            i3++;
        }
        return i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Range c(MediaCodecInfo mediaCodecInfo, String str) {
        MediaCodecInfo.VideoCapabilities videoCapabilities = mediaCodecInfo.getCapabilitiesForType(str).getVideoCapabilities();
        mee.f(videoCapabilities);
        return videoCapabilities.getBitrateRange();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Size d(MediaCodecInfo mediaCodecInfo, String str, int i, int i2) {
        MediaCodecInfo.VideoCapabilities videoCapabilities = mediaCodecInfo.getCapabilitiesForType(str).getVideoCapabilities();
        mee.f(videoCapabilities);
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        int iK = k(i, widthAlignment);
        int iK2 = k(i2, heightAlignment);
        if (j(mediaCodecInfo, str, iK, iK2)) {
            return new Size(iK, iK2);
        }
        float[] fArr = {0.95f, 0.9f, 0.85f, 0.8f, 0.75f, 0.7f, 0.6666667f, 0.6f, 0.55f, 0.5f, 0.4f, 0.33333334f, 0.25f};
        for (int i3 = 0; i3 < 13; i3++) {
            float f = fArr[i3];
            int iK3 = k(Math.round(i * f), widthAlignment);
            int iK4 = k(Math.round(i2 * f), heightAlignment);
            if (j(mediaCodecInfo, str, iK3, iK4)) {
                return new Size(iK3, iK4);
            }
        }
        int iIntValue = ((Integer) videoCapabilities.getSupportedHeightsFor(((Integer) videoCapabilities.getSupportedWidths().clamp(Integer.valueOf(i))).intValue()).clamp(Integer.valueOf(i2))).intValue();
        if (iIntValue != i2) {
            i = k((int) Math.round((i * iIntValue) / i2), widthAlignment);
            i2 = k(iIntValue, heightAlignment);
        }
        if (j(mediaCodecInfo, str, i, i2)) {
            return new Size(i, i2);
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ekgb e(String str, int i) {
        char c;
        switch (str.hashCode()) {
            case -1851077871:
                if (!str.equals("video/dolby-vision")) {
                    c = 65535;
                    break;
                } else {
                    c = 4;
                    break;
                }
            case -1662735862:
                if (str.equals("video/av01")) {
                    c = 3;
                    break;
                }
                break;
            case -1662541442:
                if (str.equals("video/hevc")) {
                    c = 2;
                    break;
                }
                break;
            case 1331836730:
                if (str.equals("video/avc")) {
                    c = 1;
                    break;
                }
                break;
            case 1599127257:
                if (str.equals("video/x-vnd.on2.vp9")) {
                    c = 0;
                    break;
                }
                break;
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    if (c != 3) {
                        if (c == 4 && i == 7) {
                            return ekgb.r(256);
                        }
                    } else {
                        if (i == 7) {
                            return ekgb.r(2);
                        }
                        if (i == 6) {
                            return ekgb.r(4096);
                        }
                    }
                } else {
                    if (i == 7) {
                        return ekgb.r(2);
                    }
                    if (i == 6) {
                        return ekgb.r(4096);
                    }
                }
            } else if (i == 7) {
                return ekgb.r(16);
            }
        } else if (i == 7 || i == 6) {
            return ekgb.s(4096, 8192);
        }
        int i2 = ekgb.d;
        return ekoe.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static synchronized ekgb f(String str) {
        l();
        return ekgb.n(b.c(ejuf.c(str)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    public static ekgb g(String str, mag magVar) {
        if (Build.VERSION.SDK_INT < 33 || magVar == null) {
            int i = ekgb.d;
            return ekoe.a;
        }
        ekgb ekgbVarF = f(str);
        ekfw ekfwVar = new ekfw();
        for (int i2 = 0; i2 < ekgbVarF.size(); i2++) {
            MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) ekgbVarF.get(i2);
            if (!mediaCodecInfo.isAlias() && i(mediaCodecInfo, str, magVar)) {
                ekfwVar.h(mediaCodecInfo);
            }
        }
        return ekfwVar.g();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean h(MediaCodecInfo mediaCodecInfo, String str, String str2) {
        return mediaCodecInfo.getCapabilitiesForType(str).isFeatureSupported(str2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean i(MediaCodecInfo mediaCodecInfo, String str, mag magVar) {
        if (!str.equals("video/dolby-vision") && !h(mediaCodecInfo, str, "hdr-editing") && (magVar.e != 7 || Build.VERSION.SDK_INT < 35 || !h(mediaCodecInfo, str, "hlg-editing"))) {
            return false;
        }
        ekgb ekgbVarE = e(str, magVar.e);
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : mediaCodecInfo.getCapabilitiesForType(str).profileLevels) {
            if (ekgbVarE.contains(Integer.valueOf(codecProfileLevel.profile))) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean j(MediaCodecInfo mediaCodecInfo, String str, int i, int i2) {
        MediaCodecInfo.VideoCapabilities videoCapabilities = mediaCodecInfo.getCapabilitiesForType(str).getVideoCapabilities();
        mee.f(videoCapabilities);
        if (videoCapabilities.isSizeSupported(i, i2)) {
            return true;
        }
        if (i == 1920) {
            if (i2 == 1080) {
                return CamcorderProfile.hasProfile(6);
            }
            return false;
        }
        if (i == 3840 && i2 == 2160) {
            return CamcorderProfile.hasProfile(8);
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int k(int i, int i2) {
        return i % 10 == 1 ? (int) (i2 * Math.floor(r4 / r1)) : i2 * Math.round(i / i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static synchronized void l() {
        ekby ekbyVar = b;
        if (ekbyVar.A()) {
            for (MediaCodecInfo mediaCodecInfo : new MediaCodecList(0).getCodecInfos()) {
                if (mediaCodecInfo.isEncoder()) {
                    for (String str : mediaCodecInfo.getSupportedTypes()) {
                        ekbyVar.t(ejuf.c(str), mediaCodecInfo);
                    }
                }
            }
        }
    }
}
