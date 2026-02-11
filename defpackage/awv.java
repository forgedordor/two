package defpackage;

import android.os.Build;
import android.util.Pair;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionOnClosedNotCalledQuirk;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionShouldUseMrirQuirk;
import androidx.camera.camera2.internal.compat.quirk.CrashWhenTakingPhotoWithAutoFlashAEModeQuirk;
import androidx.camera.camera2.internal.compat.quirk.ExcludedSupportedSizesQuirk;
import androidx.camera.camera2.internal.compat.quirk.ExtraCroppingQuirk;
import androidx.camera.camera2.internal.compat.quirk.ExtraSupportedOutputSizeQuirk;
import androidx.camera.camera2.internal.compat.quirk.ExtraSupportedSurfaceCombinationsQuirk;
import androidx.camera.camera2.internal.compat.quirk.FlashAvailabilityBufferUnderflowQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCapturePixelHDRPlusQuirk;
import androidx.camera.camera2.internal.compat.quirk.InvalidVideoProfilesQuirk;
import androidx.camera.camera2.internal.compat.quirk.Nexus4AndroidLTargetAspectRatioQuirk;
import androidx.camera.camera2.internal.compat.quirk.Preview3AThreadCrashQuirk;
import androidx.camera.camera2.internal.compat.quirk.PreviewPixelHDRnetQuirk;
import androidx.camera.camera2.internal.compat.quirk.PreviewUnderExposureQuirk;
import androidx.camera.camera2.internal.compat.quirk.RepeatingStreamConstraintForVideoRecordingQuirk;
import androidx.camera.camera2.internal.compat.quirk.SmallDisplaySizeQuirk;
import androidx.camera.camera2.internal.compat.quirk.StillCaptureFlashStopRepeatingQuirk;
import androidx.camera.camera2.internal.compat.quirk.TextureViewIsClosedQuirk;
import androidx.camera.camera2.internal.compat.quirk.TorchIsClosedAfterImageCapturingQuirk;
import androidx.camera.camera2.internal.compat.quirk.ZslDisablerQuirk;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class awv {
    public static volatile bly a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        blv.b.a(bpc.a(), new lbz() { // from class: awu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Removed duplicated region for block: B:106:0x0220  */
            /* JADX WARN: Removed duplicated region for block: B:45:0x00db  */
            @Override // defpackage.lbz
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void accept(Object obj) {
                boolean z;
                boolean z2;
                blt bltVar = (blt) obj;
                bly blyVar = awv.a;
                ArrayList arrayList = new ArrayList();
                boolean z3 = false;
                if (bltVar.a(ImageCapturePixelHDRPlusQuirk.class, ImageCapturePixelHDRPlusQuirk.a.contains(Build.MODEL) && "Google".equals(Build.MANUFACTURER))) {
                    arrayList.add(new ImageCapturePixelHDRPlusQuirk());
                }
                if (bltVar.a(ExtraCroppingQuirk.class, ExtraCroppingQuirk.a())) {
                    arrayList.add(new ExtraCroppingQuirk());
                }
                int i = Nexus4AndroidLTargetAspectRatioQuirk.a;
                "GOOGLE".equalsIgnoreCase(Build.BRAND);
                if (bltVar.a(Nexus4AndroidLTargetAspectRatioQuirk.class, false)) {
                    arrayList.add(new Nexus4AndroidLTargetAspectRatioQuirk());
                }
                if (bltVar.a(ExcludedSupportedSizesQuirk.class, ExcludedSupportedSizesQuirk.b() || ExcludedSupportedSizesQuirk.c() || ExcludedSupportedSizesQuirk.a() || ExcludedSupportedSizesQuirk.g() || ExcludedSupportedSizesQuirk.f() || ExcludedSupportedSizesQuirk.d() || ExcludedSupportedSizesQuirk.e())) {
                    arrayList.add(new ExcludedSupportedSizesQuirk());
                }
                if (bltVar.a(CrashWhenTakingPhotoWithAutoFlashAEModeQuirk.class, CrashWhenTakingPhotoWithAutoFlashAEModeQuirk.a.contains(Build.MODEL.toUpperCase(Locale.US)))) {
                    arrayList.add(new CrashWhenTakingPhotoWithAutoFlashAEModeQuirk());
                }
                List list = PreviewPixelHDRnetQuirk.a;
                if ("Google".equals(Build.MANUFACTURER)) {
                    z = PreviewPixelHDRnetQuirk.a.contains(Build.DEVICE.toLowerCase(Locale.getDefault()));
                }
                if (bltVar.a(PreviewPixelHDRnetQuirk.class, z)) {
                    arrayList.add(new PreviewPixelHDRnetQuirk());
                }
                if (bltVar.a(StillCaptureFlashStopRepeatingQuirk.class, "SAMSUNG".equals(Build.MANUFACTURER.toUpperCase(Locale.US)) && Build.MODEL.toUpperCase(Locale.US).startsWith("SM-A716"))) {
                    arrayList.add(new StillCaptureFlashStopRepeatingQuirk());
                }
                if (bltVar.a(ExtraSupportedSurfaceCombinationsQuirk.class, ExtraSupportedSurfaceCombinationsQuirk.a() || ExtraSupportedSurfaceCombinationsQuirk.b() || ExtraSupportedSurfaceCombinationsQuirk.c())) {
                    arrayList.add(new ExtraSupportedSurfaceCombinationsQuirk());
                }
                if (bltVar.a(FlashAvailabilityBufferUnderflowQuirk.class, FlashAvailabilityBufferUnderflowQuirk.a.contains(new Pair(Build.MANUFACTURER.toLowerCase(Locale.US), Build.MODEL.toLowerCase(Locale.US))))) {
                    arrayList.add(new FlashAvailabilityBufferUnderflowQuirk());
                }
                if (bltVar.a(RepeatingStreamConstraintForVideoRecordingQuirk.class, RepeatingStreamConstraintForVideoRecordingQuirk.a())) {
                    arrayList.add(new RepeatingStreamConstraintForVideoRecordingQuirk());
                }
                if (bltVar.a(TextureViewIsClosedQuirk.class, false)) {
                    arrayList.add(new TextureViewIsClosedQuirk());
                }
                if (bltVar.a(CaptureSessionOnClosedNotCalledQuirk.class, false)) {
                    arrayList.add(new CaptureSessionOnClosedNotCalledQuirk());
                }
                if (bltVar.a(TorchIsClosedAfterImageCapturingQuirk.class, TorchIsClosedAfterImageCapturingQuirk.a.contains(Build.MODEL.toLowerCase(Locale.US)))) {
                    arrayList.add(new TorchIsClosedAfterImageCapturingQuirk());
                }
                List list2 = ZslDisablerQuirk.a;
                if (bltVar.a(ZslDisablerQuirk.class, ("samsung".equalsIgnoreCase(Build.BRAND) && ZslDisablerQuirk.a(ZslDisablerQuirk.a)) || ("xiaomi".equalsIgnoreCase(Build.BRAND) && ZslDisablerQuirk.a(ZslDisablerQuirk.b)))) {
                    arrayList.add(new ZslDisablerQuirk());
                }
                if (bltVar.a(ExtraSupportedOutputSizeQuirk.class, ExtraSupportedOutputSizeQuirk.a())) {
                    arrayList.add(new ExtraSupportedOutputSizeQuirk());
                }
                List list3 = InvalidVideoProfilesQuirk.a;
                if (!"samsung".equalsIgnoreCase(Build.BRAND) || !InvalidVideoProfilesQuirk.b()) {
                    if ((!InvalidVideoProfilesQuirk.a.contains(Build.MODEL.toLowerCase(Locale.ROOT)) || (!InvalidVideoProfilesQuirk.b() && !Build.ID.toLowerCase(Locale.ROOT).startsWith("td1a"))) && ((!"redmi".equalsIgnoreCase(Build.BRAND) && !"xiaomi".equalsIgnoreCase(Build.BRAND)) || (!Build.ID.toLowerCase(Locale.ROOT).startsWith("tkq1") && !InvalidVideoProfilesQuirk.b()))) {
                        if (!InvalidVideoProfilesQuirk.b.contains(Build.MODEL.toLowerCase(Locale.ROOT)) || !InvalidVideoProfilesQuirk.a()) {
                            z2 = InvalidVideoProfilesQuirk.c.contains(Build.MODEL.toLowerCase(Locale.ROOT)) && InvalidVideoProfilesQuirk.a();
                        }
                    }
                }
                if (bltVar.a(InvalidVideoProfilesQuirk.class, z2)) {
                    arrayList.add(new InvalidVideoProfilesQuirk());
                }
                if (bltVar.a(Preview3AThreadCrashQuirk.class, "samsungexynos7870".equalsIgnoreCase(Build.HARDWARE))) {
                    arrayList.add(new Preview3AThreadCrashQuirk());
                }
                if (bltVar.a(SmallDisplaySizeQuirk.class, SmallDisplaySizeQuirk.a.containsKey(Build.MODEL.toUpperCase(Locale.US)))) {
                    arrayList.add(new SmallDisplaySizeQuirk());
                }
                if (bltVar.a(PreviewUnderExposureQuirk.class, PreviewUnderExposureQuirk.b)) {
                    arrayList.add(PreviewUnderExposureQuirk.a);
                }
                if ("google".equalsIgnoreCase(Build.BRAND) && Build.VERSION.SDK_INT >= 35) {
                    z3 = true;
                }
                if (bltVar.a(CaptureSessionShouldUseMrirQuirk.class, z3)) {
                    arrayList.add(new CaptureSessionShouldUseMrirQuirk());
                }
                awv.a = new bly(arrayList);
                bbs.a("DeviceQuirks", "camera2 DeviceQuirks = ".concat(bly.b(awv.a)));
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static bls a(Class cls) {
        return a.a(cls);
    }
}
