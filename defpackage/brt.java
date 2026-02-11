package defpackage;

import android.os.Build;
import android.util.Pair;
import androidx.camera.core.internal.compat.quirk.CaptureFailedRetryQuirk;
import androidx.camera.core.internal.compat.quirk.ImageCaptureFailedForSpecificCombinationQuirk;
import androidx.camera.core.internal.compat.quirk.ImageCaptureRotationOptionQuirk;
import androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk;
import androidx.camera.core.internal.compat.quirk.LargeJpegImageQuirk;
import androidx.camera.core.internal.compat.quirk.LowMemoryQuirk;
import androidx.camera.core.internal.compat.quirk.PreviewGreenTintQuirk;
import androidx.camera.core.internal.compat.quirk.SurfaceOrderQuirk;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class brt {
    public static volatile bly a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        blv.b.a(bpc.a(), new lbz() { // from class: brs
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Removed duplicated region for block: B:61:0x014b  */
            @Override // defpackage.lbz
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void accept(Object obj) {
                boolean z;
                boolean z2;
                blt bltVar = (blt) obj;
                bly blyVar = brt.a;
                ArrayList arrayList = new ArrayList();
                boolean z3 = true;
                if (("HUAWEI".equalsIgnoreCase(Build.BRAND) && "SNE-LX1".equalsIgnoreCase(Build.MODEL)) || ("HONOR".equalsIgnoreCase(Build.BRAND) && "STK-LX1".equalsIgnoreCase(Build.MODEL))) {
                    z = true;
                } else {
                    if (!Build.FINGERPRINT.startsWith("generic") && !Build.FINGERPRINT.startsWith("unknown") && !Build.MODEL.contains("google_sdk") && !Build.MODEL.contains("Emulator") && !Build.MODEL.contains("Cuttlefish") && !Build.MODEL.contains("Android SDK built for x86") && !Build.MANUFACTURER.contains("Genymotion") && ((!Build.BRAND.startsWith("generic") || !Build.DEVICE.startsWith("generic")) && !Build.PRODUCT.equals("google_sdk"))) {
                        Build.HARDWARE.contains("ranchu");
                    }
                    z = false;
                }
                if (bltVar.a(ImageCaptureRotationOptionQuirk.class, z)) {
                    arrayList.add(new ImageCaptureRotationOptionQuirk());
                }
                if (bltVar.a(SurfaceOrderQuirk.class, true)) {
                    arrayList.add(new SurfaceOrderQuirk());
                }
                Set set = CaptureFailedRetryQuirk.a;
                if (bltVar.a(CaptureFailedRetryQuirk.class, CaptureFailedRetryQuirk.a.contains(Pair.create(Build.BRAND.toUpperCase(Locale.US), Build.MODEL.toUpperCase(Locale.US))))) {
                    arrayList.add(new CaptureFailedRetryQuirk());
                }
                if (bltVar.a(LowMemoryQuirk.class, LowMemoryQuirk.a.contains(Build.MODEL.toUpperCase(Locale.US)))) {
                    arrayList.add(new LowMemoryQuirk());
                }
                Set set2 = LargeJpegImageQuirk.a;
                if (bltVar.a(LargeJpegImageQuirk.class, "Samsung".equalsIgnoreCase(Build.BRAND) || LargeJpegImageQuirk.a())) {
                    arrayList.add(new LargeJpegImageQuirk());
                }
                Set set3 = IncorrectJpegMetadataQuirk.a;
                if ("Samsung".equalsIgnoreCase(Build.BRAND)) {
                    z2 = IncorrectJpegMetadataQuirk.a.contains(Build.DEVICE.toUpperCase(Locale.US));
                }
                if (bltVar.a(IncorrectJpegMetadataQuirk.class, z2)) {
                    arrayList.add(new IncorrectJpegMetadataQuirk());
                }
                if (!ImageCaptureFailedForSpecificCombinationQuirk.a() && !ImageCaptureFailedForSpecificCombinationQuirk.b()) {
                    z3 = false;
                }
                if (bltVar.a(ImageCaptureFailedForSpecificCombinationQuirk.class, z3)) {
                    arrayList.add(new ImageCaptureFailedForSpecificCombinationQuirk());
                }
                PreviewGreenTintQuirk previewGreenTintQuirk = PreviewGreenTintQuirk.a;
                if (bltVar.a(PreviewGreenTintQuirk.class, PreviewGreenTintQuirk.a())) {
                    arrayList.add(previewGreenTintQuirk);
                }
                brt.a = new bly(arrayList);
                bbs.a("DeviceQuirks", "core DeviceQuirks = ".concat(bly.b(brt.a)));
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static bls a(Class cls) {
        return a.a(cls);
    }
}
