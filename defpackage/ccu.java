package defpackage;

import android.os.Build;
import androidx.camera.video.internal.compat.quirk.AudioEncoderIgnoresInputTimestampQuirk;
import androidx.camera.video.internal.compat.quirk.AudioTimestampFramePositionIncorrectQuirk;
import androidx.camera.video.internal.compat.quirk.CameraUseInconsistentTimebaseQuirk;
import androidx.camera.video.internal.compat.quirk.CodecStuckOnFlushQuirk;
import androidx.camera.video.internal.compat.quirk.DeactivateEncoderSurfaceBeforeStopEncoderQuirk;
import androidx.camera.video.internal.compat.quirk.EncoderNotUsePersistentInputSurfaceQuirk;
import androidx.camera.video.internal.compat.quirk.ExcludeStretchedVideoQualityQuirk;
import androidx.camera.video.internal.compat.quirk.ExtraSupportedQualityQuirk;
import androidx.camera.video.internal.compat.quirk.ExtraSupportedResolutionQuirk;
import androidx.camera.video.internal.compat.quirk.HdrRepeatingRequestFailureQuirk;
import androidx.camera.video.internal.compat.quirk.MediaCodecDefaultDataSpaceQuirk;
import androidx.camera.video.internal.compat.quirk.MediaCodecInfoReportIncorrectInfoQuirk;
import androidx.camera.video.internal.compat.quirk.MediaFormatMustNotUseFrameRateToFindEncoderQuirk;
import androidx.camera.video.internal.compat.quirk.MediaStoreVideoCannotWrite;
import androidx.camera.video.internal.compat.quirk.NegativeLatLongSavesIncorrectlyQuirk;
import androidx.camera.video.internal.compat.quirk.PrematureEndOfStreamVideoQuirk;
import androidx.camera.video.internal.compat.quirk.PreviewBlackScreenQuirk;
import androidx.camera.video.internal.compat.quirk.PreviewFreezeAfterHighSpeedRecordingQuirk;
import androidx.camera.video.internal.compat.quirk.ReportedVideoQualityNotSupportedQuirk;
import androidx.camera.video.internal.compat.quirk.SignalEosOutputBufferNotComeQuirk;
import androidx.camera.video.internal.compat.quirk.SizeCannotEncodeVideoQuirk;
import androidx.camera.video.internal.compat.quirk.StopCodecAfterSurfaceRemovalCrashMediaServerQuirk;
import androidx.camera.video.internal.compat.quirk.StretchedVideoResolutionQuirk;
import androidx.camera.video.internal.compat.quirk.VideoEncoderCrashQuirk;
import androidx.camera.video.internal.compat.quirk.VideoEncoderSuspendDoesNotIncludeSuspendTimeQuirk;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ccu {
    public static volatile bly a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        blv.b.a(bpc.a(), new lbz() { // from class: cct
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Removed duplicated region for block: B:152:0x0286  */
            /* JADX WARN: Removed duplicated region for block: B:153:0x0289  */
            /* JADX WARN: Removed duplicated region for block: B:54:0x00f4  */
            /* JADX WARN: Removed duplicated region for block: B:55:0x00f6  */
            /* JADX WARN: Removed duplicated region for block: B:60:0x010f  */
            @Override // defpackage.lbz
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void accept(Object obj) {
                boolean z;
                boolean z2;
                blt bltVar = (blt) obj;
                bly blyVar = ccu.a;
                ArrayList arrayList = new ArrayList();
                boolean z3 = false;
                if (bltVar.a(MediaFormatMustNotUseFrameRateToFindEncoderQuirk.class, false)) {
                    arrayList.add(new MediaFormatMustNotUseFrameRateToFindEncoderQuirk());
                }
                List list = MediaCodecInfoReportIncorrectInfoQuirk.a;
                if (bltVar.a(MediaCodecInfoReportIncorrectInfoQuirk.class, ("Nokia".equalsIgnoreCase(Build.BRAND) && "Nokia 1".equalsIgnoreCase(Build.MODEL)) || ("motorola".equalsIgnoreCase(Build.BRAND) && "moto c".equalsIgnoreCase(Build.MODEL)) || (("infinix".equalsIgnoreCase(Build.BRAND) && "infinix x650".equalsIgnoreCase(Build.MODEL)) || (("LGE".equalsIgnoreCase(Build.BRAND) && "LG-X230".equalsIgnoreCase(Build.MODEL)) || (("Huawei".equalsIgnoreCase(Build.BRAND) && "mha-l29".equalsIgnoreCase(Build.MODEL)) || (("Redmi".equalsIgnoreCase(Build.BRAND) && "Redmi Note 8 Pro".equalsIgnoreCase(Build.MODEL)) || (("positivo".equalsIgnoreCase(Build.BRAND) && "twist 2 pro".equalsIgnoreCase(Build.MODEL)) || MediaCodecInfoReportIncorrectInfoQuirk.a()))))))) {
                    arrayList.add(new MediaCodecInfoReportIncorrectInfoQuirk());
                }
                if (bltVar.a(DeactivateEncoderSurfaceBeforeStopEncoderQuirk.class, false)) {
                    arrayList.add(new DeactivateEncoderSurfaceBeforeStopEncoderQuirk());
                }
                Set set = CameraUseInconsistentTimebaseQuirk.a;
                if (Build.VERSION.SDK_INT >= 31) {
                    if (CameraUseInconsistentTimebaseQuirk.b.contains(Build.SOC_MODEL.toLowerCase())) {
                        z = true;
                    } else if ("SAMSUNG".equalsIgnoreCase(Build.BRAND)) {
                        if (!CameraUseInconsistentTimebaseQuirk.a.contains(Build.HARDWARE.toLowerCase())) {
                            if (!CameraUseInconsistentTimebaseQuirk.c.contains(Build.MODEL.toLowerCase())) {
                                z = false;
                            }
                        }
                    }
                }
                if (bltVar.a(CameraUseInconsistentTimebaseQuirk.class, z)) {
                    arrayList.add(new CameraUseInconsistentTimebaseQuirk());
                }
                if (bltVar.a(ReportedVideoQualityNotSupportedQuirk.class, ReportedVideoQualityNotSupportedQuirk.b() || ReportedVideoQualityNotSupportedQuirk.c() || ReportedVideoQualityNotSupportedQuirk.f() || ReportedVideoQualityNotSupportedQuirk.d() || ReportedVideoQualityNotSupportedQuirk.e())) {
                    arrayList.add(new ReportedVideoQualityNotSupportedQuirk());
                }
                if (bltVar.a(EncoderNotUsePersistentInputSurfaceQuirk.class, EncoderNotUsePersistentInputSurfaceQuirk.a.contains(Build.MODEL.toUpperCase()))) {
                    arrayList.add(new EncoderNotUsePersistentInputSurfaceQuirk());
                }
                if (bltVar.a(VideoEncoderCrashQuirk.class, VideoEncoderCrashQuirk.b())) {
                    arrayList.add(new VideoEncoderCrashQuirk());
                }
                if (bltVar.a(ExcludeStretchedVideoQualityQuirk.class, ExcludeStretchedVideoQualityQuirk.b() || ExcludeStretchedVideoQualityQuirk.c() || ExcludeStretchedVideoQualityQuirk.d() || ExcludeStretchedVideoQualityQuirk.e() || ExcludeStretchedVideoQualityQuirk.g() || ExcludeStretchedVideoQualityQuirk.h() || ExcludeStretchedVideoQualityQuirk.f())) {
                    arrayList.add(new ExcludeStretchedVideoQualityQuirk());
                }
                if (bltVar.a(MediaStoreVideoCannotWrite.class, ("positivo".equalsIgnoreCase(Build.BRAND) && "twist 2 pro".equalsIgnoreCase(Build.MODEL)) || ("itel".equalsIgnoreCase(Build.BRAND) && "itel w6004".equalsIgnoreCase(Build.MODEL)))) {
                    arrayList.add(new MediaStoreVideoCannotWrite());
                }
                if (bltVar.a(AudioEncoderIgnoresInputTimestampQuirk.class, "Sony".equalsIgnoreCase(Build.BRAND) && "G3125".equalsIgnoreCase(Build.MODEL))) {
                    arrayList.add(new AudioEncoderIgnoresInputTimestampQuirk());
                }
                if (bltVar.a(VideoEncoderSuspendDoesNotIncludeSuspendTimeQuirk.class, "Samsung".equalsIgnoreCase(Build.BRAND) && Build.VERSION.SDK_INT < 29)) {
                    arrayList.add(new VideoEncoderSuspendDoesNotIncludeSuspendTimeQuirk());
                }
                if (bltVar.a(NegativeLatLongSavesIncorrectlyQuirk.class, Build.VERSION.SDK_INT < 34)) {
                    arrayList.add(new NegativeLatLongSavesIncorrectlyQuirk());
                }
                List list2 = AudioTimestampFramePositionIncorrectQuirk.a;
                if ("oppo".equalsIgnoreCase(Build.BRAND)) {
                    if (AudioTimestampFramePositionIncorrectQuirk.a.contains(Build.MODEL.toLowerCase(Locale.ROOT))) {
                        z2 = true;
                    } else if ((!"lge".equalsIgnoreCase(Build.BRAND) || !"lg-m250".equalsIgnoreCase(Build.MODEL)) && ((!"motorola".equalsIgnoreCase(Build.BRAND) || !"moto c".equalsIgnoreCase(Build.MODEL)) && ((!"realme".equalsIgnoreCase(Build.BRAND) || !"rmx1941".equalsIgnoreCase(Build.MODEL)) && ((!"Xiaomi".equalsIgnoreCase(Build.BRAND) || !"Redmi 6A".equalsIgnoreCase(Build.MODEL)) && ((!"vivo".equalsIgnoreCase(Build.BRAND) || !"vivo 1820".equalsIgnoreCase(Build.MODEL)) && (!"vivo".equalsIgnoreCase(Build.BRAND) || !"VIVO Y17".equalsIgnoreCase(Build.MODEL))))))) {
                        z2 = false;
                    }
                }
                if (bltVar.a(AudioTimestampFramePositionIncorrectQuirk.class, z2)) {
                    arrayList.add(new AudioTimestampFramePositionIncorrectQuirk());
                }
                if (bltVar.a(ExtraSupportedResolutionQuirk.class, "motorola".equalsIgnoreCase(Build.BRAND) && "moto e5 play".equalsIgnoreCase(Build.MODEL))) {
                    arrayList.add(new ExtraSupportedResolutionQuirk());
                }
                if (bltVar.a(StretchedVideoResolutionQuirk.class, "motorola".equalsIgnoreCase(Build.BRAND) && "moto e5 play".equalsIgnoreCase(Build.MODEL))) {
                    arrayList.add(new StretchedVideoResolutionQuirk());
                }
                if (bltVar.a(CodecStuckOnFlushQuirk.class, "Nokia".equalsIgnoreCase(Build.BRAND) && "Nokia 1".equalsIgnoreCase(Build.MODEL))) {
                    arrayList.add(new CodecStuckOnFlushQuirk());
                }
                if (bltVar.a(StopCodecAfterSurfaceRemovalCrashMediaServerQuirk.class, "motorola".equalsIgnoreCase(Build.BRAND) && "moto c".equalsIgnoreCase(Build.MODEL))) {
                    arrayList.add(new StopCodecAfterSurfaceRemovalCrashMediaServerQuirk());
                }
                if (bltVar.a(ExtraSupportedQualityQuirk.class, ExtraSupportedQualityQuirk.a())) {
                    arrayList.add(new ExtraSupportedQualityQuirk());
                }
                if ("Nokia".equalsIgnoreCase(Build.BRAND) && "Nokia 1".equalsIgnoreCase(Build.MODEL)) {
                    z3 = true;
                }
                if (bltVar.a(SignalEosOutputBufferNotComeQuirk.class, z3)) {
                    arrayList.add(new SignalEosOutputBufferNotComeQuirk());
                }
                if (bltVar.a(SizeCannotEncodeVideoQuirk.class, SizeCannotEncodeVideoQuirk.a())) {
                    arrayList.add(new SizeCannotEncodeVideoQuirk());
                }
                if (bltVar.a(PreviewBlackScreenQuirk.class, PreviewBlackScreenQuirk.a)) {
                    arrayList.add(new PreviewBlackScreenQuirk());
                }
                if (bltVar.a(PrematureEndOfStreamVideoQuirk.class, PrematureEndOfStreamVideoQuirk.b)) {
                    arrayList.add(PrematureEndOfStreamVideoQuirk.a);
                }
                if (bltVar.a(MediaCodecDefaultDataSpaceQuirk.class, true)) {
                    arrayList.add(new MediaCodecDefaultDataSpaceQuirk());
                }
                if (bltVar.a(HdrRepeatingRequestFailureQuirk.class, HdrRepeatingRequestFailureQuirk.a())) {
                    arrayList.add(new HdrRepeatingRequestFailureQuirk());
                }
                if (bltVar.a(PreviewFreezeAfterHighSpeedRecordingQuirk.class, PreviewFreezeAfterHighSpeedRecordingQuirk.b)) {
                    arrayList.add(PreviewFreezeAfterHighSpeedRecordingQuirk.a);
                }
                ccu.a = new bly(arrayList);
                bbs.a("DeviceQuirks", "video DeviceQuirks = ".concat(bly.b(ccu.a)));
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static bls a(Class cls) {
        return a.a(cls);
    }
}
