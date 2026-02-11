package defpackage;

import android.media.CamcorderProfile;
import android.media.EncoderProfiles;
import android.os.Build;
import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.CamcorderProfileResolutionQuirk;
import androidx.camera.camera2.internal.compat.quirk.InvalidVideoProfilesQuirk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class apn implements bkf {
    private final boolean c;
    private final String d;
    private final int e;
    private final Map f = new HashMap();
    private final bly g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public apn(String str, bly blyVar) throws NumberFormatException {
        int i;
        boolean z;
        this.d = str;
        try {
            i = Integer.parseInt(str);
            z = true;
        } catch (NumberFormatException unused) {
            bbs.f("Camera2EncoderProfilesProvider", a.a(str, "Camera id is not an integer: ", ", unable to create Camera2EncoderProfilesProvider"));
            i = -1;
            z = false;
        }
        this.c = z;
        this.e = i;
        this.g = blyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x022b  */
    @Override // defpackage.bkf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final bkj a(int i) {
        CamcorderProfile camcorderProfile;
        String str;
        int i2;
        int i3;
        String str2;
        bkh bkhVarE;
        CamcorderProfileResolutionQuirk camcorderProfileResolutionQuirk;
        int i4 = i;
        bkj bkjVar = null;
        if (!this.c || !CamcorderProfile.hasProfile(this.e, i4)) {
            return null;
        }
        Map map = this.f;
        Integer numValueOf = Integer.valueOf(i4);
        if (map.containsKey(numValueOf)) {
            return (bkj) this.f.get(numValueOf);
        }
        if (Build.VERSION.SDK_INT < 31) {
            try {
                camcorderProfile = CamcorderProfile.get(this.e, i4);
            } catch (RuntimeException e) {
                bbs.g("Camera2EncoderProfilesProvider", a.g(i4, "Unable to get CamcorderProfile by quality: "), e);
                camcorderProfile = null;
            }
            if (camcorderProfile == null) {
                if (Build.VERSION.SDK_INT >= 31) {
                    bbs.f("EncoderProfilesProxyCompat", "Should use from(EncoderProfiles) on API " + Build.VERSION.SDK_INT + "instead. CamcorderProfile is deprecated on API 31.");
                }
                int i5 = camcorderProfile.duration;
                int i6 = camcorderProfile.fileFormat;
                ArrayList arrayList = new ArrayList();
                int i7 = camcorderProfile.audioCodec;
                switch (camcorderProfile.audioCodec) {
                    case 1:
                        str = "audio/3gpp";
                        break;
                    case 2:
                        str = "audio/amr-wb";
                        break;
                    case 3:
                    case 4:
                    case 5:
                        str = "audio/mp4a-latm";
                        break;
                    case 6:
                        str = "audio/vorbis";
                        break;
                    case 7:
                        str = "audio/opus";
                        break;
                    default:
                        str = "audio/none";
                        break;
                }
                String str3 = str;
                int i8 = camcorderProfile.audioBitRate;
                int i9 = camcorderProfile.audioSampleRate;
                int i10 = camcorderProfile.audioChannels;
                int i11 = camcorderProfile.audioCodec;
                if (i11 != 3) {
                    i2 = 5;
                    if (i11 != 4) {
                        if (i11 != 5) {
                            i3 = -1;
                            arrayList.add(new bhe(i7, str3, i8, i9, i10, i3));
                            ArrayList arrayList2 = new ArrayList();
                            int i12 = camcorderProfile.videoCodec;
                            switch (camcorderProfile.videoCodec) {
                                case 1:
                                    str2 = "video/3gpp";
                                    break;
                                case 2:
                                    str2 = "video/avc";
                                    break;
                                case 3:
                                    str2 = "video/mp4v-es";
                                    break;
                                case 4:
                                    str2 = "video/x-vnd.on2.vp8";
                                    break;
                                case 5:
                                    str2 = "video/hevc";
                                    break;
                                case 6:
                                    str2 = "video/x-vnd.on2.vp9";
                                    break;
                                case 7:
                                    str2 = "video/dolby-vision";
                                    break;
                                case 8:
                                    str2 = "video/av01";
                                    break;
                                default:
                                    str2 = "video/none";
                                    break;
                            }
                            arrayList2.add(new bhg(i12, str2, camcorderProfile.videoBitRate, camcorderProfile.videoFrameRate, camcorderProfile.videoFrameWidth, camcorderProfile.videoFrameHeight, -1, 8, 0, 0));
                            bkhVarE = bkh.e(i5, i6, arrayList, arrayList2);
                        } else {
                            i2 = 39;
                        }
                    }
                } else {
                    i2 = 2;
                }
                i3 = i2;
                arrayList.add(new bhe(i7, str3, i8, i9, i10, i3));
                ArrayList arrayList22 = new ArrayList();
                int i122 = camcorderProfile.videoCodec;
                switch (camcorderProfile.videoCodec) {
                }
                arrayList22.add(new bhg(i122, str2, camcorderProfile.videoBitRate, camcorderProfile.videoFrameRate, camcorderProfile.videoFrameWidth, camcorderProfile.videoFrameHeight, -1, 8, 0, 0));
                bkhVarE = bkh.e(i5, i6, arrayList, arrayList22);
            } else {
                bkhVarE = null;
            }
        } else {
            EncoderProfiles all = CamcorderProfile.getAll(this.d, i4);
            if (all != null) {
                if (awv.a(InvalidVideoProfilesQuirk.class) != null) {
                    bbs.a("Camera2EncoderProfilesProvider", "EncoderProfiles contains invalid video profiles, use CamcorderProfile to create EncoderProfilesProxy.");
                } else {
                    try {
                        if (Build.VERSION.SDK_INT >= 33) {
                            int defaultDurationSeconds = all.getDefaultDurationSeconds();
                            int recommendedFileFormat = all.getRecommendedFileFormat();
                            List audioProfiles = all.getAudioProfiles();
                            ArrayList arrayList3 = new ArrayList();
                            Iterator it = audioProfiles.iterator();
                            while (it.hasNext()) {
                                EncoderProfiles.AudioProfile audioProfileM112m = air$$ExternalSyntheticApiModelOutline1.m112m(it.next());
                                arrayList3.add(new bhe(audioProfileM112m.getCodec(), audioProfileM112m.getMediaType(), audioProfileM112m.getBitrate(), audioProfileM112m.getSampleRate(), audioProfileM112m.getChannels(), audioProfileM112m.getProfile()));
                            }
                            List videoProfiles = all.getVideoProfiles();
                            ArrayList arrayList4 = new ArrayList();
                            Iterator it2 = videoProfiles.iterator();
                            while (it2.hasNext()) {
                                EncoderProfiles.VideoProfile videoProfileM113m = air$$ExternalSyntheticApiModelOutline1.m113m(it2.next());
                                arrayList4.add(new bhg(videoProfileM113m.getCodec(), videoProfileM113m.getMediaType(), videoProfileM113m.getBitrate(), videoProfileM113m.getFrameRate(), videoProfileM113m.getWidth(), videoProfileM113m.getHeight(), videoProfileM113m.getProfile(), videoProfileM113m.getBitDepth(), videoProfileM113m.getChromaSubsampling(), videoProfileM113m.getHdrFormat()));
                            }
                            bkhVarE = bkh.e(defaultDurationSeconds, recommendedFileFormat, arrayList3, arrayList4);
                        } else {
                            if (Build.VERSION.SDK_INT < 31) {
                                throw new RuntimeException("Unable to call from(EncoderProfiles) on API " + Build.VERSION.SDK_INT + ". Version 31 or higher required.");
                            }
                            int defaultDurationSeconds2 = all.getDefaultDurationSeconds();
                            int recommendedFileFormat2 = all.getRecommendedFileFormat();
                            List audioProfiles2 = all.getAudioProfiles();
                            ArrayList arrayList5 = new ArrayList();
                            Iterator it3 = audioProfiles2.iterator();
                            while (it3.hasNext()) {
                                EncoderProfiles.AudioProfile audioProfileM112m2 = air$$ExternalSyntheticApiModelOutline1.m112m(it3.next());
                                arrayList5.add(new bhe(audioProfileM112m2.getCodec(), audioProfileM112m2.getMediaType(), audioProfileM112m2.getBitrate(), audioProfileM112m2.getSampleRate(), audioProfileM112m2.getChannels(), audioProfileM112m2.getProfile()));
                            }
                            List videoProfiles2 = all.getVideoProfiles();
                            ArrayList arrayList6 = new ArrayList();
                            Iterator it4 = videoProfiles2.iterator();
                            while (it4.hasNext()) {
                                EncoderProfiles.VideoProfile videoProfileM113m2 = air$$ExternalSyntheticApiModelOutline1.m113m(it4.next());
                                arrayList6.add(new bhg(videoProfileM113m2.getCodec(), videoProfileM113m2.getMediaType(), videoProfileM113m2.getBitrate(), videoProfileM113m2.getFrameRate(), videoProfileM113m2.getWidth(), videoProfileM113m2.getHeight(), videoProfileM113m2.getProfile(), 8, 0, 0));
                            }
                            bkhVarE = bkh.e(defaultDurationSeconds2, recommendedFileFormat2, arrayList5, arrayList6);
                        }
                    } catch (NullPointerException e2) {
                        bbs.g("Camera2EncoderProfilesProvider", "Failed to create EncoderProfilesProxy, EncoderProfiles might  contain invalid video profiles. Use CamcorderProfile instead.", e2);
                    }
                }
                camcorderProfile = CamcorderProfile.get(this.e, i4);
                if (camcorderProfile == null) {
                }
            }
        }
        if (bkhVarE == null || (camcorderProfileResolutionQuirk = (CamcorderProfileResolutionQuirk) this.g.a(CamcorderProfileResolutionQuirk.class)) == null) {
            bkjVar = bkhVarE;
        } else {
            List list = ((bhf) bkhVarE).a;
            if (!list.isEmpty()) {
                bki bkiVar = (bki) list.get(0);
                if (camcorderProfileResolutionQuirk.b == null) {
                    Size[] sizeArrC = camcorderProfileResolutionQuirk.a.c(34);
                    camcorderProfileResolutionQuirk.b = sizeArrC != null ? Arrays.asList((Size[]) sizeArrC.clone()) : Collections.EMPTY_LIST;
                    List list2 = camcorderProfileResolutionQuirk.b;
                    Objects.toString(list2);
                    bbs.a("CamcorderProfileResolutionQuirk", "mSupportedResolutions = ".concat(String.valueOf(list2)));
                }
                if (!new ArrayList(camcorderProfileResolutionQuirk.b).contains(bkiVar.k())) {
                    if (i4 == 1) {
                        Iterator it5 = b.iterator();
                        while (true) {
                            if (it5.hasNext()) {
                                bkj bkjVarA = a(((Integer) it5.next()).intValue());
                                if (bkjVarA != null) {
                                    bkjVar = bkjVarA;
                                }
                            }
                        }
                    } else if (i4 == 0) {
                        int size = b.size() - 1;
                        while (true) {
                            if (size >= 0) {
                                bkj bkjVarA2 = a(size);
                                if (bkjVarA2 != null) {
                                    bkjVar = bkjVarA2;
                                } else {
                                    size--;
                                }
                            }
                        }
                        i4 = 0;
                    }
                }
            }
        }
        this.f.put(Integer.valueOf(i4), bkjVar);
        return bkjVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bkf
    public final boolean b(int i) {
        return this.c && a(i) != null;
    }
}
