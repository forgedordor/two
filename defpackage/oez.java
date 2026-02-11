package defpackage;

import android.content.Context;
import android.media.MediaCodecInfo;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.util.Size;
import android.view.Surface;
import androidx.car.app.model.Alert;
import com.google.android.ims.rcsservice.businessinfo.BusinessInfoDatabaseConstants;
import j$.util.Objects;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
final class oez implements mdc {
    public final mdd a;
    public final boolean b = true;
    public final long c = 0;
    final /* synthetic */ ofa d;
    private final meo e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public oez(ofa ofaVar, Context context, mdb mdbVar, mag magVar, maj majVar, mcv mcvVar, List list, meo meoVar) {
        this.d = ofaVar;
        this.e = meoVar;
        this.a = mdbVar.a(context, magVar, majVar, this, eoqg.a, mcvVar, list, true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mdc
    public final void a(long j) throws InterruptedException, ocp {
        ofa ofaVar = this.d;
        ofaVar.f = j;
        try {
            oex oexVar = ofaVar.e;
            if (oexVar.k != null) {
                oaw oawVar = oexVar.k;
                if (!((obe) oawVar).f.get()) {
                    try {
                        Thread.sleep(30L);
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
                int i = mjr.a;
                try {
                    ((obe) oawVar).b.signalEndOfInputStream();
                } catch (RuntimeException e) {
                    mff.h(e);
                    throw ((obe) oawVar).k(e);
                }
            }
        } catch (ocp e2) {
            this.e.a(e2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mdc
    public final void b(mcw mcwVar) {
        this.e.a(new ocp("Video frame processing error", mcwVar, 5001));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r12v3, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r2v16, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r2v50, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r7v13, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r9v11, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0467 A[Catch: ocp -> 0x0474, TryCatch #0 {ocp -> 0x0474, blocks: (B:3:0x0004, B:6:0x000e, B:11:0x001b, B:12:0x0024, B:14:0x0030, B:15:0x0032, B:17:0x0041, B:19:0x0051, B:20:0x0054, B:21:0x0065, B:23:0x0081, B:25:0x0085, B:30:0x0096, B:38:0x00d7, B:39:0x00e5, B:41:0x00ea, B:45:0x00f2, B:49:0x00fe, B:53:0x0108, B:56:0x0128, B:94:0x020f, B:97:0x0248, B:99:0x024c, B:103:0x0272, B:105:0x0278, B:108:0x0286, B:110:0x0292, B:111:0x029d, B:113:0x02a4, B:115:0x02ad, B:136:0x0304, B:139:0x030c, B:141:0x0314, B:143:0x032f, B:147:0x0340, B:151:0x0357, B:172:0x03c5, B:174:0x03cb, B:176:0x03d9, B:177:0x03dc, B:179:0x041b, B:180:0x041d, B:182:0x0427, B:184:0x042c, B:186:0x0432, B:190:0x043d, B:192:0x045f, B:193:0x0464, B:187:0x0435, B:189:0x043b, B:152:0x035b, B:154:0x035f, B:156:0x0365, B:158:0x0371, B:160:0x037d, B:162:0x0389, B:164:0x0395, B:166:0x03a1, B:168:0x03ad, B:170:0x03b9, B:171:0x03bf, B:144:0x0333, B:145:0x0339, B:146:0x033a, B:116:0x02b1, B:118:0x02b7, B:120:0x02c1, B:122:0x02cb, B:126:0x02d8, B:128:0x02e4, B:129:0x02e8, B:131:0x02ef, B:133:0x02f8, B:134:0x02fb, B:100:0x0253, B:102:0x025b, B:194:0x0467, B:195:0x046d, B:59:0x0131, B:61:0x0139, B:64:0x0140, B:66:0x014e, B:69:0x0155, B:72:0x0165, B:78:0x0193, B:81:0x01a3, B:84:0x01b6, B:86:0x01f1, B:88:0x01f5, B:92:0x01ff, B:91:0x01fc, B:75:0x0179, B:77:0x017d, B:65:0x014a, B:196:0x046e, B:197:0x0473, B:33:0x00c8, B:35:0x00cc, B:26:0x0088, B:28:0x0090, B:29:0x0093), top: B:203:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x020f A[Catch: ocp -> 0x0474, TRY_LEAVE, TryCatch #0 {ocp -> 0x0474, blocks: (B:3:0x0004, B:6:0x000e, B:11:0x001b, B:12:0x0024, B:14:0x0030, B:15:0x0032, B:17:0x0041, B:19:0x0051, B:20:0x0054, B:21:0x0065, B:23:0x0081, B:25:0x0085, B:30:0x0096, B:38:0x00d7, B:39:0x00e5, B:41:0x00ea, B:45:0x00f2, B:49:0x00fe, B:53:0x0108, B:56:0x0128, B:94:0x020f, B:97:0x0248, B:99:0x024c, B:103:0x0272, B:105:0x0278, B:108:0x0286, B:110:0x0292, B:111:0x029d, B:113:0x02a4, B:115:0x02ad, B:136:0x0304, B:139:0x030c, B:141:0x0314, B:143:0x032f, B:147:0x0340, B:151:0x0357, B:172:0x03c5, B:174:0x03cb, B:176:0x03d9, B:177:0x03dc, B:179:0x041b, B:180:0x041d, B:182:0x0427, B:184:0x042c, B:186:0x0432, B:190:0x043d, B:192:0x045f, B:193:0x0464, B:187:0x0435, B:189:0x043b, B:152:0x035b, B:154:0x035f, B:156:0x0365, B:158:0x0371, B:160:0x037d, B:162:0x0389, B:164:0x0395, B:166:0x03a1, B:168:0x03ad, B:170:0x03b9, B:171:0x03bf, B:144:0x0333, B:145:0x0339, B:146:0x033a, B:116:0x02b1, B:118:0x02b7, B:120:0x02c1, B:122:0x02cb, B:126:0x02d8, B:128:0x02e4, B:129:0x02e8, B:131:0x02ef, B:133:0x02f8, B:134:0x02fb, B:100:0x0253, B:102:0x025b, B:194:0x0467, B:195:0x046d, B:59:0x0131, B:61:0x0139, B:64:0x0140, B:66:0x014e, B:69:0x0155, B:72:0x0165, B:78:0x0193, B:81:0x01a3, B:84:0x01b6, B:86:0x01f1, B:88:0x01f5, B:92:0x01ff, B:91:0x01fc, B:75:0x0179, B:77:0x017d, B:65:0x014a, B:196:0x046e, B:197:0x0473, B:33:0x00c8, B:35:0x00cc, B:26:0x0088, B:28:0x0090, B:29:0x0093), top: B:203:0x0004 }] */
    @Override // defpackage.mdc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(int i, int i2) throws ocp {
        mch mchVar;
        oex oexVar;
        obp obpVar;
        int i3;
        oav oavVar;
        int i4;
        try {
            oexVar = this.d.e;
        } catch (ocp e) {
            this.e.a(e);
        }
        if (oexVar.m) {
            mchVar = null;
            this.a.j(mchVar);
        }
        mch mchVar2 = oexVar.j;
        if (mchVar2 != null) {
            mchVar = mchVar2;
        } else {
            int i5 = i;
            int i6 = i2;
            if (i5 < i6) {
                oexVar.l = 90;
                i6 = i5;
                i5 = i6;
            }
            mau mauVar = oexVar.b;
            int i7 = mauVar.A;
            if (i7 % 180 == oexVar.l % 180) {
                oexVar.l = i7;
            }
            ekgb ekgbVar = oexVar.c;
            if (!ekgbVar.contains(Integer.valueOf(oexVar.l))) {
                int i8 = (oexVar.l + 180) % 360;
                if (ekgbVar.contains(Integer.valueOf(i8))) {
                    oexVar.l = i8;
                } else {
                    oexVar.l = ((Integer) ekgbVar.get(0)).intValue();
                    int i9 = i6;
                    i6 = i5;
                    i5 = i9;
                }
            }
            mat matVar = new mat();
            matVar.t = i5;
            matVar.u = i6;
            matVar.y = 0;
            matVar.x = mauVar.z;
            matVar.c(oexVar.g);
            mag magVar = mauVar.E;
            if ((!mag.i(magVar) || oexVar.h == 0) && !mag.b.equals(magVar)) {
                mee.f(magVar);
            } else {
                magVar = mag.a;
            }
            matVar.C = magVar;
            matVar.j = mauVar.k;
            mau mauVar2 = new mau(matVar);
            oav oavVar2 = oexVar.a;
            mat matVar2 = new mat(mauVar2);
            matVar2.c(odm.k(mauVar2, oexVar.d));
            mau mauVar3 = new mau(matVar2);
            LogSessionId logSessionId = oexVar.i;
            oav oavVar3 = ((oat) oavVar2).a;
            if (mauVar3.z == -1.0f || (Build.VERSION.SDK_INT < 30 && Build.DEVICE.equals("joyeuse"))) {
                mat matVar3 = new mat(mauVar3);
                matVar3.x = 30.0f;
                mauVar3 = new mau(matVar3);
            }
            final String str = mauVar3.o;
            if (str == null) {
                throw obq.b(mauVar3, true);
            }
            final int i10 = mauVar3.v;
            mee.a(i10 != -1);
            final int i11 = mauVar3.w;
            mee.a(i11 != -1);
            mee.a(mauVar3.A == 0);
            oew oewVar = ((obq) oavVar3).b;
            ekgb ekgbVarF = ocf.f(str);
            ekgb ekgbVarJ = ekgb.j(ekis.d(ekgbVarF, new ejwm() { // from class: occ
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                /* JADX WARN: Code restructure failed: missing block: B:31:0x0079, code lost:
                
                    if (r5.startsWith("c2.") == false) goto L34;
                 */
                @Override // defpackage.ejwm
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final boolean a(Object obj) {
                    boolean zIsSoftwareOnly;
                    MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) obj;
                    int i12 = ocf.a;
                    if (Build.VERSION.SDK_INT >= 29) {
                        return mediaCodecInfo.isHardwareAccelerated();
                    }
                    if (Build.VERSION.SDK_INT < 29) {
                        if (mbw.i(str)) {
                            return false;
                        }
                        String strC = ejuf.c(mediaCodecInfo.getName());
                        if (!strC.startsWith("arc.")) {
                            if (strC.startsWith("omx.google.") || strC.startsWith("omx.ffmpeg.") || ((strC.startsWith("omx.sec.") && strC.contains(".sw.")) || strC.equals("omx.qcom.video.decoder.hevcswvdec") || strC.startsWith("c2.android.") || strC.startsWith("c2.google."))) {
                                zIsSoftwareOnly = true;
                            } else if (strC.startsWith("omx.")) {
                                zIsSoftwareOnly = false;
                            }
                        }
                    }
                    zIsSoftwareOnly = mediaCodecInfo.isSoftwareOnly();
                    return !zIsSoftwareOnly;
                }
            }));
            if (true != ekgbVarJ.isEmpty()) {
                ekgbVarF = ekgbVarJ;
            }
            if (ekgbVarF.isEmpty()) {
                obpVar = null;
                if (obpVar != null) {
                    throw obq.a(mauVar3, "The requested video encoding format is not supported.");
                }
                MediaCodecInfo mediaCodecInfo = obpVar.a;
                mau mauVar4 = obpVar.b;
                oew oewVar2 = obpVar.c;
                String str2 = mauVar4.o;
                mee.f(str2);
                int i12 = oewVar2.b;
                mat matVar4 = new mat(mauVar4);
                matVar4.h = i12;
                mau mauVar5 = new mau(matVar4);
                MediaFormat mediaFormatB = mfi.b(mauVar5);
                mediaFormatB.setInteger("bitrate-mode", 1);
                mediaFormatB.setInteger("frame-rate", Math.round(mauVar5.z));
                int i13 = oewVar2.d;
                if (i13 == -1 || (i4 = oewVar2.e) == -1) {
                    mag magVar2 = mauVar3.E;
                    if (mag.i(magVar2)) {
                        mee.f(magVar2);
                        mediaFormatB.setInteger("profile", ((Integer) ocf.e(str2, magVar2.e).get(0)).intValue());
                    }
                } else {
                    mediaFormatB.setInteger("profile", i13);
                    mediaFormatB.setInteger("level", i4);
                }
                if (str2.equals("video/avc")) {
                    mag magVar3 = mauVar3.E;
                    oavVar = oavVar3;
                    int iIntValue = 8;
                    if (Build.VERSION.SDK_INT >= 29) {
                        if (magVar3 != null) {
                            ekgb ekgbVarE = ocf.e("video/avc", magVar3.e);
                            if (!ekgbVarE.isEmpty()) {
                                iIntValue = ((Integer) ekgbVarE.get(0)).intValue();
                            }
                        }
                        int iA = ocf.a(mediaCodecInfo, "video/avc", iIntValue);
                        if (iA != -1) {
                            mediaFormatB.setInteger("profile", iIntValue);
                            if (!mediaFormatB.containsKey("level")) {
                                mediaFormatB.setInteger("level", iA);
                            }
                        }
                    } else if (Build.VERSION.SDK_INT == 27 && (Build.DEVICE.equals("ASUS_X00T_3") || Build.DEVICE.equals("TC77"))) {
                        int iA2 = ocf.a(mediaCodecInfo, "video/avc", 1);
                        mee.c(iA2 != -1);
                        mediaFormatB.setInteger("profile", 1);
                        if (!mediaFormatB.containsKey("level")) {
                            mediaFormatB.setInteger("level", iA2);
                        }
                    } else {
                        int iA3 = ocf.a(mediaCodecInfo, "video/avc", 8);
                        if (iA3 != -1) {
                            mediaFormatB.setInteger("profile", 8);
                            if (!mediaFormatB.containsKey("level")) {
                                mediaFormatB.setInteger("level", iA3);
                            }
                            mediaFormatB.setInteger("latency", 1);
                        }
                    }
                } else {
                    oavVar = oavVar3;
                }
                if (Build.VERSION.SDK_INT < 31 || !mag.i(mauVar3.E)) {
                    mediaFormatB.setInteger("color-format", 2130708361);
                } else {
                    if (!ekgb.n(eonc.h(mediaCodecInfo.getCapabilitiesForType(str2).colorFormats)).contains(2130750114)) {
                        throw obq.a(mauVar3, "Encoding HDR is not supported on this device.");
                    }
                    mediaFormatB.setInteger("color-format", 2130750114);
                }
                mediaFormatB.setFloat("i-frame-interval", 1.0f);
                mediaFormatB.setInteger("priority", 1);
                if (Build.VERSION.SDK_INT == 26) {
                    mediaFormatB.setInteger("operating-rate", 30);
                } else if (Build.VERSION.SDK_INT < 31 || Build.VERSION.SDK_INT > 34 || !(Build.SOC_MODEL.equals("SM8550") || Build.SOC_MODEL.equals("SM7450") || Build.SOC_MODEL.equals("SM6450") || Build.SOC_MODEL.equals("SC9863A") || Build.SOC_MODEL.equals("T612") || Build.SOC_MODEL.equals("T606") || Build.SOC_MODEL.equals("T603"))) {
                    mediaFormatB.setInteger("operating-rate", Alert.DURATION_SHOW_INDEFINITELY);
                } else {
                    mediaFormatB.setInteger("operating-rate", 1000);
                }
                if (Build.VERSION.SDK_INT >= 35) {
                    mediaFormatB.setInteger(BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.IMPORTANCE, Math.max(0, 2000));
                    if (logSessionId != null) {
                        oet.a(mediaFormatB, logSessionId);
                    }
                }
                obe obeVar = new obe(((obq) oavVar).a, mauVar5, mediaFormatB, mediaCodecInfo.getName(), false, null);
                ((oat) oavVar2).c = obeVar.c();
                oexVar.k = obeVar;
                mau mauVar6 = ((obe) oexVar.k).a;
                ocv ocvVar = oexVar.f;
                odx odxVar = oexVar.e;
                int i14 = oexVar.l;
                int i15 = oexVar.h;
                odw odwVar = new odw(odxVar);
                if (odxVar.d != i15) {
                    odwVar.b = i15;
                }
                String str3 = mauVar2.o;
                String str4 = mauVar6.o;
                if (!Objects.equals(str3, str4)) {
                    odwVar.c(str4);
                }
                if (i14 != 0) {
                    int i16 = mauVar2.v;
                    int i17 = mauVar6.v;
                    if (i16 != i17) {
                        odwVar.a = i17;
                    }
                } else {
                    int i18 = mauVar2.w;
                    int i19 = mauVar6.w;
                    if (i18 != i19) {
                        odwVar.a = i19;
                    }
                }
                ocvVar.a(odwVar.a());
                Surface surface = ((obe) oexVar.k).c;
                mee.g(surface);
                oexVar.j = new mch(surface, mauVar6.v, mauVar6.w, oexVar.l, true);
                if (oexVar.m) {
                    oexVar.k.f();
                }
                mchVar = oexVar.j;
            } else {
                final mag magVar4 = mauVar3.E;
                ekgb ekgbVarN = (Build.VERSION.SDK_INT < 33 || !mag.i(magVar4)) ? ekgb.n(ekgbVarF) : obq.c(ekgbVarF, new obn() { // from class: obj
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.obn
                    public final int a(MediaCodecInfo mediaCodecInfo2) {
                        mag magVar5 = magVar4;
                        mee.f(magVar5);
                        if (ocf.i(mediaCodecInfo2, str, magVar5)) {
                            return 0;
                        }
                        return Alert.DURATION_SHOW_INDEFINITELY;
                    }
                });
                if (!ekgbVarN.isEmpty()) {
                    ekgb ekgbVarC = obq.c(ekgbVarN, new obn() { // from class: obk
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.obn
                        public final int a(MediaCodecInfo mediaCodecInfo2) {
                            String str5 = str;
                            int i20 = i10;
                            int i21 = i11;
                            Size sizeD = ocf.d(mediaCodecInfo2, str5, i20, i21);
                            return sizeD == null ? Alert.DURATION_SHOW_INDEFINITELY : Math.abs((i20 * i21) - (sizeD.getWidth() * sizeD.getHeight()));
                        }
                    });
                    if (!ekgbVarC.isEmpty()) {
                        Size sizeD = ocf.d((MediaCodecInfo) ekgbVarC.get(0), str, i10, i11);
                        mee.f(sizeD);
                        final int i20 = oewVar.b;
                        if (i20 == -1 && (i20 = mauVar3.h) == -1) {
                            double width = sizeD.getWidth() * sizeD.getHeight() * mauVar3.z * 0.07d;
                            i20 = (int) (width + width);
                        }
                        ekgb ekgbVarC2 = obq.c(ekgbVarC, new obn() { // from class: obh
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.obn
                            public final int a(MediaCodecInfo mediaCodecInfo2) {
                                int i21 = i20;
                                return Math.abs(((Integer) ocf.c(mediaCodecInfo2, str).clamp(Integer.valueOf(i21))).intValue() - i21);
                            }
                        });
                        if (!ekgbVarC2.isEmpty()) {
                            int i21 = oewVar.c;
                            ekgb ekgbVarC3 = obq.c(ekgbVarC2, new obn() { // from class: obi
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.obn
                                public final int a(MediaCodecInfo mediaCodecInfo2) {
                                    int i22 = ocf.a;
                                    MediaCodecInfo.EncoderCapabilities encoderCapabilities = mediaCodecInfo2.getCapabilitiesForType(str).getEncoderCapabilities();
                                    mee.f(encoderCapabilities);
                                    if (encoderCapabilities.isBitrateModeSupported(1)) {
                                        return 0;
                                    }
                                    return Alert.DURATION_SHOW_INDEFINITELY;
                                }
                            });
                            if (!ekgbVarC3.isEmpty()) {
                                oev oevVar = new oev(oewVar);
                                mat matVar5 = new mat(mauVar3);
                                matVar5.c(str);
                                matVar5.t = sizeD.getWidth();
                                matVar5.u = sizeD.getHeight();
                                MediaCodecInfo mediaCodecInfo2 = (MediaCodecInfo) ekgbVarC3.get(0);
                                int iIntValue2 = ((Integer) ocf.c(mediaCodecInfo2, str).clamp(Integer.valueOf(i20))).intValue();
                                oevVar.a = iIntValue2;
                                matVar5.h = iIntValue2;
                                int i22 = oewVar.d;
                                int i23 = -1;
                                if (i22 == -1 || (i3 = oewVar.e) == -1) {
                                    oevVar.b(i23, i23);
                                    obpVar = new obp(mediaCodecInfo2, new mau(matVar5), oevVar.a());
                                    if (obpVar != null) {
                                    }
                                } else {
                                    if (i3 > ocf.a(mediaCodecInfo2, str, i22)) {
                                        i23 = -1;
                                        oevVar.b(i23, i23);
                                    }
                                    obpVar = new obp(mediaCodecInfo2, new mau(matVar5), oevVar.a());
                                    if (obpVar != null) {
                                    }
                                }
                            }
                        }
                    }
                }
                obpVar = null;
                if (obpVar != null) {
                }
            }
        }
        this.a.j(mchVar);
    }

    @Override // defpackage.mdc
    public final /* synthetic */ void d(float f) {
    }

    @Override // defpackage.mdc
    public final void c(long j, boolean z) {
    }
}
