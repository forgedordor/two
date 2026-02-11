package defpackage;

import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Range;
import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.ExcludedSupportedSizesQuirk;
import androidx.camera.camera2.internal.compat.quirk.ExtraSupportedOutputSizeQuirk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class avv {
    public final axg a;
    public final avx b;
    private final Map c = new HashMap();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public avv(StreamConfigurationMap streamConfigurationMap, axg axgVar) {
        new HashMap();
        new HashMap();
        this.b = new avw(streamConfigurationMap);
        this.a = axgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final StreamConfigurationMap a() {
        return this.b.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Range[] b(Size size) {
        return this.b.a.getHighSpeedVideoFpsRangesFor(size);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Size[] c(int i) {
        Size[] sizeArr;
        List arrayList;
        ArrayList arrayList2;
        int i2 = i;
        Map map = this.c;
        Integer numValueOf = Integer.valueOf(i2);
        Size[] outputSizes = null;
        if (map.containsKey(numValueOf)) {
            Map map2 = this.c;
            if (((Size[]) map2.get(numValueOf)) == null) {
                return null;
            }
            return (Size[]) ((Size[]) map2.get(numValueOf)).clone();
        }
        try {
            outputSizes = ((avw) this.b).a.getOutputSizes(i2);
        } catch (Throwable th) {
            bbs.g("StreamConfigurationMapCompat", a.g(i2, "Failed to get output sizes for "), th);
        }
        if (outputSizes == null || outputSizes.length == 0) {
            bbs.f("StreamConfigurationMapCompat", a.g(i2, "Retrieved output sizes array is null or empty for format "));
            return outputSizes;
        }
        axg axgVar = this.a;
        ArrayList arrayList3 = new ArrayList(Arrays.asList(outputSizes));
        if (axgVar.a != null) {
            if (i2 != 34) {
                sizeArr = new Size[0];
                if (sizeArr.length > 0) {
                    arrayList3.addAll(Arrays.asList(sizeArr));
                }
            } else if (ExtraSupportedOutputSizeQuirk.a()) {
                sizeArr = new Size[]{new Size(1440, 1080), new Size(960, 720)};
                i2 = 34;
                if (sizeArr.length > 0) {
                }
            } else {
                i2 = 34;
                sizeArr = new Size[0];
                if (sizeArr.length > 0) {
                }
            }
        }
        int i3 = i2;
        awz awzVar = axgVar.b;
        if (((ExcludedSupportedSizesQuirk) awv.a(ExcludedSupportedSizesQuirk.class)) == null) {
            arrayList = new ArrayList();
        } else {
            String str = awzVar.a;
            if (ExcludedSupportedSizesQuirk.b()) {
                arrayList2 = new ArrayList();
                if (str.equals("0") && i2 == 256) {
                    arrayList2.add(new Size(4160, 3120));
                    arrayList2.add(new Size(4000, 3000));
                }
            } else if (ExcludedSupportedSizesQuirk.c()) {
                arrayList2 = new ArrayList();
                if (str.equals("0") && i2 == 256) {
                    arrayList2.add(new Size(4160, 3120));
                    arrayList2.add(new Size(4000, 3000));
                }
            } else if (ExcludedSupportedSizesQuirk.a()) {
                ArrayList arrayList4 = new ArrayList();
                if (str.equals("0") && (i2 == 34 || i2 == 35)) {
                    arrayList4.add(new Size(720, 720));
                    arrayList4.add(new Size(400, 400));
                }
                arrayList = arrayList4;
            } else if (ExcludedSupportedSizesQuirk.g()) {
                arrayList2 = new ArrayList();
                if (str.equals("0")) {
                    if (i2 == 34) {
                        arrayList2.add(new Size(4128, 3096));
                        arrayList2.add(new Size(4128, 2322));
                        arrayList2.add(new Size(3088, 3088));
                        arrayList2.add(new Size(3264, 2448));
                        arrayList2.add(new Size(3264, 1836));
                        arrayList2.add(new Size(2048, 1536));
                        arrayList2.add(new Size(2048, 1152));
                        arrayList2.add(new Size(1920, 1080));
                    } else if (i2 == 35) {
                        arrayList2.add(new Size(4128, 2322));
                        arrayList2.add(new Size(3088, 3088));
                        arrayList2.add(new Size(3264, 2448));
                        arrayList2.add(new Size(3264, 1836));
                        arrayList2.add(new Size(2048, 1536));
                        arrayList2.add(new Size(2048, 1152));
                        arrayList2.add(new Size(1920, 1080));
                    }
                } else if (str.equals("1") && (i2 == 34 || i2 == 35)) {
                    arrayList2.add(new Size(3264, 2448));
                    arrayList2.add(new Size(3264, 1836));
                    arrayList2.add(new Size(2448, 2448));
                    arrayList2.add(new Size(1920, 1920));
                    arrayList2.add(new Size(2048, 1536));
                    arrayList2.add(new Size(2048, 1152));
                    arrayList2.add(new Size(1920, 1080));
                }
            } else if (ExcludedSupportedSizesQuirk.f()) {
                arrayList2 = new ArrayList();
                if (str.equals("0")) {
                    if (i2 == 34) {
                        arrayList2.add(new Size(4128, 3096));
                        arrayList2.add(new Size(4128, 2322));
                        arrayList2.add(new Size(3088, 3088));
                        arrayList2.add(new Size(3264, 2448));
                        arrayList2.add(new Size(3264, 1836));
                        arrayList2.add(new Size(2048, 1536));
                        arrayList2.add(new Size(2048, 1152));
                        arrayList2.add(new Size(1920, 1080));
                    } else if (i2 == 35) {
                        arrayList2.add(new Size(2048, 1536));
                        arrayList2.add(new Size(2048, 1152));
                        arrayList2.add(new Size(1920, 1080));
                    }
                } else if (str.equals("1") && (i2 == 34 || i2 == 35)) {
                    arrayList2.add(new Size(2576, 1932));
                    arrayList2.add(new Size(2560, 1440));
                    arrayList2.add(new Size(1920, 1920));
                    arrayList2.add(new Size(2048, 1536));
                    arrayList2.add(new Size(2048, 1152));
                    arrayList2.add(new Size(1920, 1080));
                }
            } else if (ExcludedSupportedSizesQuirk.d()) {
                arrayList2 = new ArrayList();
                if (str.equals("0") && i2 == 256) {
                    arrayList2.add(new Size(9280, 6944));
                }
            } else if (ExcludedSupportedSizesQuirk.e()) {
                arrayList = new ArrayList();
                if (i2 == 35) {
                    arrayList.add(new Size(3840, 2160));
                    arrayList.add(new Size(3264, 2448));
                    arrayList.add(new Size(3200, 2400));
                    arrayList.add(new Size(2688, 1512));
                    arrayList.add(new Size(2592, 1944));
                    arrayList.add(new Size(2592, 1940));
                    arrayList.add(new Size(1920, 1440));
                }
            } else {
                bbs.f("ExcludedSupportedSizesQuirk", "Cannot retrieve list of supported sizes to exclude on this device.");
                arrayList = Collections.EMPTY_LIST;
            }
            arrayList = arrayList2;
        }
        if (!arrayList.isEmpty()) {
            arrayList3.removeAll(arrayList);
        }
        if (arrayList3.isEmpty()) {
            bbs.f("OutputSizesCorrector", "Sizes array becomes empty after excluding problematic output sizes.");
        }
        Size[] sizeArr2 = (Size[]) arrayList3.toArray(new Size[0]);
        this.c.put(Integer.valueOf(i3), sizeArr2);
        return (Size[]) sizeArr2.clone();
    }
}
