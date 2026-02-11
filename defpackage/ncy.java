package defpackage;

import android.media.MediaCodecInfo;
import android.os.Build;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ncy {
    public static final /* synthetic */ int a = 0;
    private static final HashMap b = new HashMap();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static nci a() {
        List listC = c("audio/raw", false, false);
        if (listC.isEmpty()) {
            return null;
        }
        return (nci) listC.get(0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String b(mau mauVar) {
        Pair pairA;
        String str = mauVar.o;
        if ("audio/eac3-joc".equals(str)) {
            return "audio/eac3";
        }
        if ("video/dolby-vision".equals(str) && (pairA = mek.a(mauVar)) != null) {
            int iIntValue = ((Integer) pairA.first).intValue();
            if (iIntValue == 16 || iIntValue == 256) {
                return "video/hevc";
            }
            if (iIntValue == 512) {
                return "video/avc";
            }
            if (iIntValue == 1024) {
                return "video/av01";
            }
        }
        if ("video/mv-hevc".equals(str)) {
            return "video/hevc";
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x011b A[Catch: Exception -> 0x01bb, all -> 0x0224, PHI: r13
      0x011b: PHI (r13v4 boolean) = (r13v3 boolean), (r13v8 boolean) binds: [B:67:0x0116, B:69:0x011a] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {, blocks: (B:4:0x0009, B:8:0x001a, B:9:0x0025, B:11:0x0035, B:13:0x0042, B:17:0x004d, B:19:0x0058, B:21:0x0060, B:58:0x00e9, B:64:0x0104, B:70:0x011b, B:72:0x0121, B:77:0x012f, B:79:0x013a, B:86:0x015d, B:88:0x0161, B:93:0x016e, B:95:0x0175, B:99:0x0180, B:102:0x0188, B:104:0x0190, B:106:0x019a, B:111:0x01b2, B:80:0x013e, B:82:0x014e, B:84:0x0156, B:73:0x0126, B:114:0x01bc, B:115:0x01cb, B:24:0x006a, B:25:0x006d, B:27:0x0076, B:30:0x0081, B:32:0x0089, B:35:0x0094, B:37:0x009c, B:39:0x00a4, B:42:0x00af, B:44:0x00b7, B:47:0x00c2, B:49:0x00ca, B:52:0x00d5, B:54:0x00dd, B:120:0x01d9, B:121:0x01dc, B:123:0x01e4, B:124:0x01ec, B:126:0x01f2, B:128:0x01f9, B:130:0x0209, B:131:0x0212, B:135:0x021e, B:136:0x0223), top: B:142:0x0009, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0121 A[Catch: Exception -> 0x01bb, all -> 0x0224, TryCatch #1 {, blocks: (B:4:0x0009, B:8:0x001a, B:9:0x0025, B:11:0x0035, B:13:0x0042, B:17:0x004d, B:19:0x0058, B:21:0x0060, B:58:0x00e9, B:64:0x0104, B:70:0x011b, B:72:0x0121, B:77:0x012f, B:79:0x013a, B:86:0x015d, B:88:0x0161, B:93:0x016e, B:95:0x0175, B:99:0x0180, B:102:0x0188, B:104:0x0190, B:106:0x019a, B:111:0x01b2, B:80:0x013e, B:82:0x014e, B:84:0x0156, B:73:0x0126, B:114:0x01bc, B:115:0x01cb, B:24:0x006a, B:25:0x006d, B:27:0x0076, B:30:0x0081, B:32:0x0089, B:35:0x0094, B:37:0x009c, B:39:0x00a4, B:42:0x00af, B:44:0x00b7, B:47:0x00c2, B:49:0x00ca, B:52:0x00d5, B:54:0x00dd, B:120:0x01d9, B:121:0x01dc, B:123:0x01e4, B:124:0x01ec, B:126:0x01f2, B:128:0x01f9, B:130:0x0209, B:131:0x0212, B:135:0x021e, B:136:0x0223), top: B:142:0x0009, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0126 A[Catch: Exception -> 0x01bb, all -> 0x0224, TryCatch #1 {, blocks: (B:4:0x0009, B:8:0x001a, B:9:0x0025, B:11:0x0035, B:13:0x0042, B:17:0x004d, B:19:0x0058, B:21:0x0060, B:58:0x00e9, B:64:0x0104, B:70:0x011b, B:72:0x0121, B:77:0x012f, B:79:0x013a, B:86:0x015d, B:88:0x0161, B:93:0x016e, B:95:0x0175, B:99:0x0180, B:102:0x0188, B:104:0x0190, B:106:0x019a, B:111:0x01b2, B:80:0x013e, B:82:0x014e, B:84:0x0156, B:73:0x0126, B:114:0x01bc, B:115:0x01cb, B:24:0x006a, B:25:0x006d, B:27:0x0076, B:30:0x0081, B:32:0x0089, B:35:0x0094, B:37:0x009c, B:39:0x00a4, B:42:0x00af, B:44:0x00b7, B:47:0x00c2, B:49:0x00ca, B:52:0x00d5, B:54:0x00dd, B:120:0x01d9, B:121:0x01dc, B:123:0x01e4, B:124:0x01ec, B:126:0x01f2, B:128:0x01f9, B:130:0x0209, B:131:0x0212, B:135:0x021e, B:136:0x0223), top: B:142:0x0009, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x013a A[Catch: Exception -> 0x01bb, all -> 0x0224, TryCatch #1 {, blocks: (B:4:0x0009, B:8:0x001a, B:9:0x0025, B:11:0x0035, B:13:0x0042, B:17:0x004d, B:19:0x0058, B:21:0x0060, B:58:0x00e9, B:64:0x0104, B:70:0x011b, B:72:0x0121, B:77:0x012f, B:79:0x013a, B:86:0x015d, B:88:0x0161, B:93:0x016e, B:95:0x0175, B:99:0x0180, B:102:0x0188, B:104:0x0190, B:106:0x019a, B:111:0x01b2, B:80:0x013e, B:82:0x014e, B:84:0x0156, B:73:0x0126, B:114:0x01bc, B:115:0x01cb, B:24:0x006a, B:25:0x006d, B:27:0x0076, B:30:0x0081, B:32:0x0089, B:35:0x0094, B:37:0x009c, B:39:0x00a4, B:42:0x00af, B:44:0x00b7, B:47:0x00c2, B:49:0x00ca, B:52:0x00d5, B:54:0x00dd, B:120:0x01d9, B:121:0x01dc, B:123:0x01e4, B:124:0x01ec, B:126:0x01f2, B:128:0x01f9, B:130:0x0209, B:131:0x0212, B:135:0x021e, B:136:0x0223), top: B:142:0x0009, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x013e A[Catch: Exception -> 0x01bb, all -> 0x0224, TryCatch #1 {, blocks: (B:4:0x0009, B:8:0x001a, B:9:0x0025, B:11:0x0035, B:13:0x0042, B:17:0x004d, B:19:0x0058, B:21:0x0060, B:58:0x00e9, B:64:0x0104, B:70:0x011b, B:72:0x0121, B:77:0x012f, B:79:0x013a, B:86:0x015d, B:88:0x0161, B:93:0x016e, B:95:0x0175, B:99:0x0180, B:102:0x0188, B:104:0x0190, B:106:0x019a, B:111:0x01b2, B:80:0x013e, B:82:0x014e, B:84:0x0156, B:73:0x0126, B:114:0x01bc, B:115:0x01cb, B:24:0x006a, B:25:0x006d, B:27:0x0076, B:30:0x0081, B:32:0x0089, B:35:0x0094, B:37:0x009c, B:39:0x00a4, B:42:0x00af, B:44:0x00b7, B:47:0x00c2, B:49:0x00ca, B:52:0x00d5, B:54:0x00dd, B:120:0x01d9, B:121:0x01dc, B:123:0x01e4, B:124:0x01ec, B:126:0x01f2, B:128:0x01f9, B:130:0x0209, B:131:0x0212, B:135:0x021e, B:136:0x0223), top: B:142:0x0009, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x015d A[Catch: Exception -> 0x01bb, all -> 0x0224, TryCatch #1 {, blocks: (B:4:0x0009, B:8:0x001a, B:9:0x0025, B:11:0x0035, B:13:0x0042, B:17:0x004d, B:19:0x0058, B:21:0x0060, B:58:0x00e9, B:64:0x0104, B:70:0x011b, B:72:0x0121, B:77:0x012f, B:79:0x013a, B:86:0x015d, B:88:0x0161, B:93:0x016e, B:95:0x0175, B:99:0x0180, B:102:0x0188, B:104:0x0190, B:106:0x019a, B:111:0x01b2, B:80:0x013e, B:82:0x014e, B:84:0x0156, B:73:0x0126, B:114:0x01bc, B:115:0x01cb, B:24:0x006a, B:25:0x006d, B:27:0x0076, B:30:0x0081, B:32:0x0089, B:35:0x0094, B:37:0x009c, B:39:0x00a4, B:42:0x00af, B:44:0x00b7, B:47:0x00c2, B:49:0x00ca, B:52:0x00d5, B:54:0x00dd, B:120:0x01d9, B:121:0x01dc, B:123:0x01e4, B:124:0x01ec, B:126:0x01f2, B:128:0x01f9, B:130:0x0209, B:131:0x0212, B:135:0x021e, B:136:0x0223), top: B:142:0x0009, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized List c(String str, boolean z, boolean z2) {
        int i;
        String str2;
        boolean z3;
        MediaCodecInfo.CodecCapabilities codecCapabilities;
        boolean z4;
        boolean z5;
        ncu ncuVar = new ncu(str, z, z2);
        List list = (List) b.get(ncuVar);
        if (list != null) {
            return list;
        }
        ncw ncwVar = new ncw(z, z2, str.equals("video/mv-hevc"));
        try {
            ArrayList arrayList = new ArrayList();
            String str3 = ncuVar.a;
            ncwVar.a();
            int length = ncwVar.a.length;
            for (int i2 = 0; i2 < length; i2 = i + 1) {
                ncwVar.a();
                MediaCodecInfo mediaCodecInfo = ncwVar.a[i2];
                if (Build.VERSION.SDK_INT < 29 || !mediaCodecInfo.isAlias()) {
                    int i3 = i2;
                    String name = mediaCodecInfo.getName();
                    if (!mediaCodecInfo.isEncoder()) {
                        String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
                        int length2 = supportedTypes.length;
                        int i4 = 0;
                        while (true) {
                            if (i4 < length2) {
                                str2 = supportedTypes[i4];
                                if (str2.equalsIgnoreCase(str3)) {
                                    break;
                                }
                                i4++;
                            } else {
                                str2 = null;
                                if (str3.equals("video/dolby-vision")) {
                                    if ("OMX.MS.HEVCDV.Decoder".equals(name)) {
                                        str2 = "video/hevcdv";
                                    } else if ("OMX.RTK.video.decoder".equals(name) || "OMX.realtek.video.decoder.tunneled".equals(name)) {
                                        str2 = "video/dv_hevc";
                                    }
                                } else if (str3.equals("video/mv-hevc")) {
                                    if ("c2.qti.mvhevc.decoder".equals(name) || "c2.qti.mvhevc.decoder.secure".equals(name)) {
                                        str2 = "video/x-mvhevc";
                                    }
                                } else if (str3.equals("audio/alac") && "OMX.lge.alac.decoder".equals(name)) {
                                    str2 = "audio/x-lg-alac";
                                } else if (str3.equals("audio/flac") && "OMX.lge.flac.decoder".equals(name)) {
                                    str2 = "audio/x-lg-flac";
                                } else if (str3.equals("audio/ac3") && "OMX.lge.ac3.decoder".equals(name)) {
                                    str2 = "audio/lg-ac3";
                                }
                            }
                        }
                        if (str2 != null) {
                            try {
                                MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str2);
                                boolean zIsFeatureSupported = capabilitiesForType.isFeatureSupported("tunneled-playback");
                                boolean zIsFeatureRequired = capabilitiesForType.isFeatureRequired("tunneled-playback");
                                if (ncuVar.c) {
                                    if (zIsFeatureSupported) {
                                        boolean zIsFeatureSupported2 = capabilitiesForType.isFeatureSupported("secure-playback");
                                        boolean zIsFeatureRequired2 = capabilitiesForType.isFeatureRequired("secure-playback");
                                        z3 = ncuVar.b;
                                        if (!z3) {
                                            if (!z3) {
                                            }
                                        }
                                    }
                                } else if (!zIsFeatureRequired) {
                                    boolean zIsFeatureSupported22 = capabilitiesForType.isFeatureSupported("secure-playback");
                                    boolean zIsFeatureRequired22 = capabilitiesForType.isFeatureRequired("secure-playback");
                                    z3 = ncuVar.b;
                                    if (!z3 || !zIsFeatureRequired22) {
                                        if (!z3) {
                                            boolean zIsHardwareAccelerated = Build.VERSION.SDK_INT < 29 ? mediaCodecInfo.isHardwareAccelerated() : !h(mediaCodecInfo, str3);
                                            h(mediaCodecInfo, str3);
                                            boolean z6 = zIsHardwareAccelerated;
                                            if (Build.VERSION.SDK_INT < 29) {
                                                mediaCodecInfo.isVendor();
                                            } else {
                                                String strC = ejuf.c(mediaCodecInfo.getName());
                                                if (!strC.startsWith("omx.google.") && !strC.startsWith("c2.android.")) {
                                                    strC.startsWith("c2.google.");
                                                }
                                            }
                                            if (z3 == zIsFeatureSupported22) {
                                                boolean z7 = capabilitiesForType != null && capabilitiesForType.isFeatureSupported("adaptive-playback");
                                                if (capabilitiesForType != null) {
                                                    capabilitiesForType.isFeatureSupported("tunneled-playback");
                                                }
                                                boolean z8 = capabilitiesForType != null && capabilitiesForType.isFeatureSupported("secure-playback");
                                                if (Build.VERSION.SDK_INT < 35 || capabilitiesForType == null || !capabilitiesForType.isFeatureSupported("detached-surface") || Build.MANUFACTURER.equals("Xiaomi") || Build.MANUFACTURER.equals("OPPO")) {
                                                    codecCapabilities = capabilitiesForType;
                                                    i = i3;
                                                    z4 = z6;
                                                    z5 = false;
                                                } else {
                                                    codecCapabilities = capabilitiesForType;
                                                    i = i3;
                                                    z4 = z6;
                                                    z5 = true;
                                                }
                                                arrayList.add(new nci(name, str3, str2, codecCapabilities, z4, z7, z8, z5));
                                            }
                                        } else if (zIsFeatureSupported22) {
                                            zIsFeatureSupported22 = true;
                                            if (Build.VERSION.SDK_INT < 29) {
                                            }
                                            h(mediaCodecInfo, str3);
                                            boolean z62 = zIsHardwareAccelerated;
                                            if (Build.VERSION.SDK_INT < 29) {
                                            }
                                            if (z3 == zIsFeatureSupported22) {
                                            }
                                        }
                                    }
                                }
                            } catch (Exception e) {
                                mff.c("MediaCodecUtil", a.d(str2, name, "Failed to query codec ", " (", ")"));
                                throw e;
                            }
                        }
                    }
                    i = i3;
                } else {
                    i = i2;
                }
            }
            if (z) {
                arrayList.isEmpty();
            }
            if ("audio/raw".equals(str)) {
                e(arrayList, new ncx() { // from class: ncs
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ncx
                    public final int a(Object obj) {
                        int i5 = ncy.a;
                        String str4 = ((nci) obj).a;
                        return (str4.startsWith("OMX.google") || str4.startsWith("c2.android")) ? 1 : 0;
                    }
                });
            }
            if (Build.VERSION.SDK_INT < 32 && arrayList.size() > 1 && "OMX.qti.audio.decoder.flac".equals(((nci) arrayList.get(0)).a)) {
                arrayList.add((nci) arrayList.remove(0));
            }
            ekgb ekgbVarN = ekgb.n(arrayList);
            b.put(ncuVar, ekgbVarN);
            return ekgbVarN;
        } catch (Exception e2) {
            throw new ncv(e2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static List d(List list, final mau mauVar) {
        ArrayList arrayList = new ArrayList(list);
        e(arrayList, new ncx() { // from class: nct
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ncx
            public final int a(Object obj) {
                nci nciVar = (nci) obj;
                int i = ncy.a;
                mau mauVar2 = mauVar;
                return (nciVar.f(mauVar2) && nciVar.c(mauVar2, false) && nciVar.d(mauVar2)) ? 1 : 0;
            }
        });
        return arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void e(List list, final ncx ncxVar) {
        Collections.sort(list, new Comparator() { // from class: ncr
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int i = ncy.a;
                ncx ncxVar2 = ncxVar;
                return ncxVar2.a(obj2) - ncxVar2.a(obj);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static List f(mau mauVar, boolean z, boolean z2) {
        String strB = b(mauVar);
        if (strB != null) {
            return c(strB, z, z2);
        }
        int i = ekgb.d;
        return ekoe.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static List g(mau mauVar, boolean z, boolean z2) {
        List listC = c(mauVar.o, z, z2);
        List listF = f(mauVar, z, z2);
        int i = ekgb.d;
        ekfw ekfwVar = new ekfw();
        ekfwVar.j(listC);
        ekfwVar.j(listF);
        return ekfwVar.g();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean h(MediaCodecInfo mediaCodecInfo, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            return mediaCodecInfo.isSoftwareOnly();
        }
        if (mbw.i(str)) {
            return true;
        }
        String strC = ejuf.c(mediaCodecInfo.getName());
        if (strC.startsWith("arc.")) {
            return false;
        }
        if (strC.startsWith("omx.google.") || strC.startsWith("omx.ffmpeg.") || ((strC.startsWith("omx.sec.") && strC.contains(".sw.")) || strC.equals("omx.qcom.video.decoder.hevcswvdec") || strC.startsWith("c2.android.") || strC.startsWith("c2.google."))) {
            return true;
        }
        return (strC.startsWith("omx.") || strC.startsWith("c2.")) ? false : true;
    }
}
