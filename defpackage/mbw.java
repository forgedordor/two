package defpackage;

import android.text.TextUtils;
import androidx.car.app.hardware.common.CarZone;
import androidx.car.app.hardware.info.EnergyProfile;
import com.android.vcard.VCardConstants;
import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class mbw {
    private static final ArrayList a = new ArrayList();
    private static final Pattern b = Pattern.compile("^mp4a\\.([a-zA-Z0-9]{2})(?:\\.([0-9]{1,2}))?$");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int a(String str, String str2) {
        mbv mbvVarC;
        switch (str) {
            case "audio/mpeg":
                return 9;
            case "audio/mp4a-latm":
                if (str2 == null || (mbvVarC = c(str2)) == null) {
                    return 0;
                }
                return mbvVarC.a();
            case "audio/ac3":
                return 5;
            case "audio/eac3":
                return 6;
            case "audio/eac3-joc":
                return 18;
            case "audio/ac4":
                return 17;
            case "audio/vnd.dts":
                return 7;
            case "audio/vnd.dts.hd":
            case "audio/vnd.dts.hd;profile=lbr":
                return 8;
            case "audio/vnd.dts.uhd;profile=p2":
                return 30;
            case "audio/true-hd":
                return 14;
            case "audio/opus":
                return 20;
            default:
                return 0;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int b(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (i(str)) {
            return 1;
        }
        if (l(str)) {
            return 2;
        }
        if (k(str)) {
            return 3;
        }
        if (j(str)) {
            return 4;
        }
        if ("application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str)) {
            return 5;
        }
        if ("application/x-camera-motion".equals(str)) {
            return 6;
        }
        ArrayList arrayList = a;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            mbu mbuVar = (mbu) arrayList.get(i);
            String str2 = mbuVar.a;
            if (str.equals(null)) {
                int i2 = mbuVar.c;
                return 0;
            }
        }
        return -1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static mbv c(String str) {
        Matcher matcher = b.matcher(str);
        if (!matcher.matches()) {
            return null;
        }
        String strGroup = matcher.group(1);
        mee.f(strGroup);
        String strGroup2 = matcher.group(2);
        try {
            return new mbv(Integer.parseInt(strGroup, 16), strGroup2 != null ? Integer.parseInt(strGroup2) : 0);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String d(String str) {
        mbv mbvVarC;
        String strE = null;
        if (str != null) {
            String strC = ejuf.c(str.trim());
            if (!strC.startsWith("avc1") && !strC.startsWith("avc3")) {
                if (!strC.startsWith("hev1") && !strC.startsWith("hvc1")) {
                    if (!strC.startsWith("dvav") && !strC.startsWith("dva1") && !strC.startsWith("dvhe") && !strC.startsWith("dvh1")) {
                        if (!strC.startsWith("av01")) {
                            if (!strC.startsWith("vp9") && !strC.startsWith("vp09")) {
                                if (!strC.startsWith("vp8") && !strC.startsWith("vp08")) {
                                    if (!strC.startsWith("mp4a")) {
                                        if (!strC.startsWith("mha1")) {
                                            if (!strC.startsWith("mhm1")) {
                                                if (!strC.startsWith("ac-3") && !strC.startsWith("dac3")) {
                                                    if (!strC.startsWith("ec-3") && !strC.startsWith("dec3")) {
                                                        if (!strC.startsWith("ec+3")) {
                                                            if (!strC.startsWith("ac-4") && !strC.startsWith("dac4")) {
                                                                if (!strC.startsWith("dtsc")) {
                                                                    if (!strC.startsWith("dtse")) {
                                                                        if (!strC.startsWith("dtsh") && !strC.startsWith("dtsl")) {
                                                                            if (!strC.startsWith("dtsx")) {
                                                                                if (!strC.startsWith("opus")) {
                                                                                    if (!strC.startsWith("vorbis")) {
                                                                                        if (!strC.startsWith("flac")) {
                                                                                            if (!strC.startsWith("stpp")) {
                                                                                                if (!strC.startsWith("wvtt")) {
                                                                                                    if (!strC.contains("cea708")) {
                                                                                                        if (!strC.contains("eia608") && !strC.contains("cea608")) {
                                                                                                            ArrayList arrayList = a;
                                                                                                            int size = arrayList.size();
                                                                                                            int i = 0;
                                                                                                            while (true) {
                                                                                                                if (i >= size) {
                                                                                                                    break;
                                                                                                                }
                                                                                                                mbu mbuVar = (mbu) arrayList.get(i);
                                                                                                                String str2 = mbuVar.b;
                                                                                                                if (strC.startsWith(null)) {
                                                                                                                    String str3 = mbuVar.a;
                                                                                                                    break;
                                                                                                                }
                                                                                                                i++;
                                                                                                            }
                                                                                                        } else {
                                                                                                            return "application/cea-608";
                                                                                                        }
                                                                                                    } else {
                                                                                                        return "application/cea-708";
                                                                                                    }
                                                                                                } else {
                                                                                                    return "text/vtt";
                                                                                                }
                                                                                            } else {
                                                                                                return "application/ttml+xml";
                                                                                            }
                                                                                        } else {
                                                                                            return "audio/flac";
                                                                                        }
                                                                                    } else {
                                                                                        return "audio/vorbis";
                                                                                    }
                                                                                } else {
                                                                                    return "audio/opus";
                                                                                }
                                                                            } else {
                                                                                return "audio/vnd.dts.uhd;profile=p2";
                                                                            }
                                                                        } else {
                                                                            return "audio/vnd.dts.hd";
                                                                        }
                                                                    } else {
                                                                        return "audio/vnd.dts.hd;profile=lbr";
                                                                    }
                                                                } else {
                                                                    return "audio/vnd.dts";
                                                                }
                                                            } else {
                                                                return "audio/ac4";
                                                            }
                                                        } else {
                                                            return "audio/eac3-joc";
                                                        }
                                                    } else {
                                                        return "audio/eac3";
                                                    }
                                                } else {
                                                    return "audio/ac3";
                                                }
                                            } else {
                                                return "audio/mhm1";
                                            }
                                        } else {
                                            return "audio/mha1";
                                        }
                                    } else {
                                        if (strC.startsWith("mp4a.") && (mbvVarC = c(strC)) != null) {
                                            strE = e(mbvVarC.a);
                                        }
                                        return strE == null ? "audio/mp4a-latm" : strE;
                                    }
                                } else {
                                    return "video/x-vnd.on2.vp8";
                                }
                            } else {
                                return "video/x-vnd.on2.vp9";
                            }
                        } else {
                            return "video/av01";
                        }
                    } else {
                        return "video/dolby-vision";
                    }
                } else {
                    return "video/hevc";
                }
            } else {
                return "video/avc";
            }
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String e(int i) {
        if (i == 32) {
            return "video/mp4v-es";
        }
        if (i == 33) {
            return "video/avc";
        }
        if (i == 35) {
            return "video/hevc";
        }
        if (i == 64) {
            return "audio/mp4a-latm";
        }
        if (i == 163) {
            return "video/wvc1";
        }
        if (i == 177) {
            return "video/x-vnd.on2.vp9";
        }
        if (i == 221) {
            return "audio/vorbis";
        }
        if (i == 165) {
            return "audio/ac3";
        }
        if (i == 166) {
            return "audio/eac3";
        }
        switch (i) {
            case CarZone.CAR_ZONE_COLUMN_PASSENGER /* 96 */:
            case 97:
            case 98:
            case 99:
            case VCardConstants.DEFAULT_PREF /* 100 */:
            case EnergyProfile.EVCONNECTOR_TYPE_OTHER /* 101 */:
                return "video/mpeg2";
            case 102:
            case 103:
            case 104:
                return "audio/mp4a-latm";
            case 105:
            case 107:
                return "audio/mpeg";
            case 106:
                return "video/mpeg";
            case 108:
                return "image/jpeg";
            default:
                switch (i) {
                    case 169:
                    case 172:
                        return "audio/vnd.dts";
                    case 170:
                    case 171:
                        return "audio/vnd.dts.hd";
                    case 173:
                        return "audio/opus";
                    case 174:
                        return "audio/ac4";
                    default:
                        return null;
                }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String f(String str) {
        String strC;
        if (str == null) {
            return null;
        }
        strC = ejuf.c(str);
        switch (strC) {
            case "video/x-mvhevc":
                return "video/mv-hevc";
            case "audio/x-flac":
                return "audio/flac";
            case "audio/mp3":
                return "audio/mpeg";
            case "audio/x-wav":
                return "audio/wav";
            case "application/x-mpegurl":
                return "application/x-mpegURL";
            case "audio/mpeg-l1":
                return "audio/mpeg-L1";
            case "audio/mpeg-l2":
                return "audio/mpeg-L2";
            default:
                return strC;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean g(String str, String str2) {
        mbv mbvVarC;
        int iA;
        if (str == null) {
            return false;
        }
        switch (str) {
            case "audio/mp4a-latm":
                if (str2 != null && (mbvVarC = c(str2)) != null && (iA = mbvVarC.a()) != 0 && iA != 16) {
                }
                break;
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean h(String str, String str2) {
        String string = null;
        if (str != null) {
            String[] strArrAj = mgb.aj(str);
            StringBuilder sb = new StringBuilder();
            for (String str3 : strArrAj) {
                if (str2.equals(d(str3))) {
                    if (sb.length() > 0) {
                        sb.append(",");
                    }
                    sb.append(str3);
                }
            }
            if (sb.length() > 0) {
                string = sb.toString();
            }
        }
        return string != null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean i(String str) {
        return "audio".equals(m(str));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean j(String str) {
        return "image".equals(m(str)) || "application/x-image-uri".equals(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean k(String str) {
        return ConversationSuggestion.SUGGESTION_PROPERTY_TEXT.equals(m(str)) || "application/x-media3-cues".equals(str) || "application/cea-608".equals(str) || "application/cea-708".equals(str) || "application/x-mp4-cea-608".equals(str) || "application/x-subrip".equals(str) || "application/ttml+xml".equals(str) || "application/x-quicktime-tx3g".equals(str) || "application/x-mp4-vtt".equals(str) || "application/x-rawcc".equals(str) || "application/vobsub".equals(str) || "application/pgs".equals(str) || "application/dvbsubs".equals(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean l(String str) {
        return "video".equals(m(str));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static String m(String str) {
        int iIndexOf;
        if (str == null || (iIndexOf = str.indexOf(47)) == -1) {
            return null;
        }
        return str.substring(0, iIndexOf);
    }
}
