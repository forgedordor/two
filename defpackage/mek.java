package defpackage;

import android.util.Pair;
import com.android.vcard.VCardConfig;
import com.android.vcard.VCardConstants;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class mek {
    public static final byte[] a = {0, 0, 0, 1};
    private static final String[] b = {"", "A", VCardConstants.PARAM_ENCODING_B, "C"};
    private static final Pattern c = Pattern.compile("^\\D?(\\d+)$");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:139:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Pair a(mau mauVar) throws NumberFormatException {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        Integer num;
        Integer num2;
        String str = mauVar.k;
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.split("\\.");
        int i8 = 16;
        int i9 = 3;
        int i10 = 2;
        if ("video/dolby-vision".equals(mauVar.o)) {
            if (strArrSplit.length < 3) {
                mff.f("CodecSpecificDataUtil", "Ignoring malformed Dolby Vision codec string: ".concat(str));
                return null;
            }
            Matcher matcher = c.matcher(strArrSplit[1]);
            if (!matcher.matches()) {
                mff.f("CodecSpecificDataUtil", "Ignoring malformed Dolby Vision codec string: ".concat(str));
                return null;
            }
            String strGroup = matcher.group(1);
            if (strGroup != null) {
                int iHashCode = strGroup.hashCode();
                if (iHashCode != 1567) {
                    switch (iHashCode) {
                        case 1536:
                            if (!strGroup.equals("00")) {
                                num = null;
                                break;
                            } else {
                                num = 1;
                                break;
                            }
                        case 1537:
                            if (strGroup.equals("01")) {
                                num = 2;
                                break;
                            }
                            break;
                        case 1538:
                            if (strGroup.equals("02")) {
                                num = 4;
                                break;
                            }
                            break;
                        case 1539:
                            if (strGroup.equals("03")) {
                                num = 8;
                                break;
                            }
                            break;
                        case 1540:
                            if (strGroup.equals("04")) {
                                num = 16;
                                break;
                            }
                            break;
                        case 1541:
                            if (strGroup.equals("05")) {
                                num = 32;
                                break;
                            }
                            break;
                        case 1542:
                            if (strGroup.equals("06")) {
                                num = 64;
                                break;
                            }
                            break;
                        case 1543:
                            if (strGroup.equals("07")) {
                                num = 128;
                                break;
                            }
                            break;
                        case 1544:
                            if (strGroup.equals("08")) {
                                num = 256;
                                break;
                            }
                            break;
                        case 1545:
                            if (strGroup.equals("09")) {
                                num = 512;
                                break;
                            }
                            break;
                    }
                } else if (strGroup.equals("10")) {
                    num = 1024;
                }
            }
            if (num == null) {
                mff.f("CodecSpecificDataUtil", "Unknown Dolby Vision profile string: ".concat(String.valueOf(strGroup)));
                return null;
            }
            String str2 = strArrSplit[2];
            if (str2 != null) {
                int iHashCode2 = str2.hashCode();
                switch (iHashCode2) {
                    case 1537:
                        if (str2.equals("01")) {
                            num2 = 1;
                            break;
                        }
                        break;
                    case 1538:
                        if (str2.equals("02")) {
                            num2 = 2;
                            break;
                        }
                        break;
                    case 1539:
                        if (str2.equals("03")) {
                            num2 = 4;
                            break;
                        }
                        break;
                    case 1540:
                        if (str2.equals("04")) {
                            num2 = 8;
                            break;
                        }
                        break;
                    case 1541:
                        if (str2.equals("05")) {
                            num2 = 16;
                            break;
                        }
                        break;
                    case 1542:
                        if (str2.equals("06")) {
                            num2 = 32;
                            break;
                        }
                        break;
                    case 1543:
                        if (str2.equals("07")) {
                            num2 = 64;
                            break;
                        }
                        break;
                    case 1544:
                        if (str2.equals("08")) {
                            num2 = 128;
                            break;
                        }
                        break;
                    case 1545:
                        if (str2.equals("09")) {
                            num2 = 256;
                            break;
                        }
                        break;
                    default:
                        switch (iHashCode2) {
                            case 1567:
                                if (str2.equals("10")) {
                                    num2 = 512;
                                    break;
                                }
                                break;
                            case 1568:
                                if (str2.equals("11")) {
                                    num2 = 1024;
                                    break;
                                }
                                break;
                            case 1569:
                                if (str2.equals("12")) {
                                    num2 = 2048;
                                    break;
                                }
                                break;
                            case 1570:
                                if (str2.equals("13")) {
                                    num2 = 4096;
                                    break;
                                }
                                break;
                        }
                }
            } else {
                num2 = null;
            }
            if (num2 != null) {
                return new Pair(num, num2);
            }
            mff.f("CodecSpecificDataUtil", "Unknown Dolby Vision level string: ".concat(String.valueOf(str2)));
            return null;
        }
        i = 0;
        switch (strArrSplit[0]) {
            case "s263":
                String str3 = mauVar.k;
                Pair pair = new Pair(1, 1);
                if (strArrSplit.length < 3) {
                    mff.f("CodecSpecificDataUtil", "Ignoring malformed H263 codec string: ".concat(String.valueOf(str3)));
                    return pair;
                }
                try {
                    return new Pair(Integer.valueOf(Integer.parseInt(strArrSplit[1])), Integer.valueOf(Integer.parseInt(strArrSplit[2])));
                } catch (NumberFormatException unused) {
                    mff.f("CodecSpecificDataUtil", "Ignoring malformed H263 codec string: ".concat(String.valueOf(str3)));
                    return pair;
                }
            case "avc1":
            case "avc2":
                String str4 = mauVar.k;
                int length = strArrSplit.length;
                if (length >= 2) {
                    try {
                        if (strArrSplit[1].length() == 6) {
                            i2 = Integer.parseInt(strArrSplit[1].substring(0, 2), 16);
                            i3 = Integer.parseInt(strArrSplit[1].substring(4), 16);
                        } else {
                            if (length < 3) {
                                mff.f("CodecSpecificDataUtil", a.v(str4, "Ignoring malformed AVC codec string: "));
                                return null;
                            }
                            i2 = Integer.parseInt(strArrSplit[1]);
                            i3 = Integer.parseInt(strArrSplit[2]);
                        }
                        if (i2 == 66) {
                            i10 = 1;
                        } else if (i2 != 77) {
                            i10 = i2 != 88 ? i2 != 100 ? i2 != 110 ? i2 != 122 ? i2 != 244 ? -1 : 64 : 32 : 16 : 8 : 4;
                        }
                        if (i10 == -1) {
                            mff.f("CodecSpecificDataUtil", a.g(i2, "Unknown AVC profile: "));
                            return null;
                        }
                        switch (i3) {
                            case 10:
                                i4 = 1;
                                break;
                            case 11:
                                i4 = 4;
                                break;
                            case 12:
                                i4 = 8;
                                break;
                            case 13:
                                i4 = 16;
                                break;
                            default:
                                switch (i3) {
                                    case 20:
                                        i4 = 32;
                                        break;
                                    case 21:
                                        i4 = 64;
                                        break;
                                    case 22:
                                        i4 = 128;
                                        break;
                                    default:
                                        switch (i3) {
                                            case 30:
                                                i4 = 256;
                                                break;
                                            case 31:
                                                i4 = 512;
                                                break;
                                            case 32:
                                                i4 = 1024;
                                                break;
                                            default:
                                                switch (i3) {
                                                    case 40:
                                                        i4 = 2048;
                                                        break;
                                                    case 41:
                                                        i4 = 4096;
                                                        break;
                                                    case 42:
                                                        i4 = 8192;
                                                        break;
                                                    default:
                                                        switch (i3) {
                                                            case 50:
                                                                i4 = 16384;
                                                                break;
                                                            case 51:
                                                                i4 = 32768;
                                                                break;
                                                            case 52:
                                                                i4 = 65536;
                                                                break;
                                                            default:
                                                                i4 = -1;
                                                                break;
                                                        }
                                                }
                                        }
                                }
                        }
                        if (i4 != -1) {
                            return new Pair(Integer.valueOf(i10), Integer.valueOf(i4));
                        }
                        mff.f("CodecSpecificDataUtil", a.g(i3, "Unknown AVC level: "));
                        return null;
                    } catch (NumberFormatException unused2) {
                        mff.f("CodecSpecificDataUtil", "Ignoring malformed AVC codec string: ".concat(String.valueOf(str4)));
                        break;
                    }
                } else {
                    mff.f("CodecSpecificDataUtil", "Ignoring malformed AVC codec string: ".concat(String.valueOf(str4)));
                    return null;
                }
            case "vp09":
                String str5 = mauVar.k;
                if (strArrSplit.length >= 3) {
                    try {
                        int i11 = Integer.parseInt(strArrSplit[1]);
                        int i12 = Integer.parseInt(strArrSplit[2]);
                        int i13 = i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != 3 ? -1 : 8 : 4 : 2 : 1;
                        if (i13 == -1) {
                            mff.f("CodecSpecificDataUtil", a.g(i11, "Unknown VP9 profile: "));
                            return null;
                        }
                        if (i12 == 10) {
                            i10 = 1;
                        } else if (i12 != 11) {
                            if (i12 == 20) {
                                i10 = 4;
                            } else if (i12 == 21) {
                                i10 = 8;
                            } else if (i12 == 30) {
                                i10 = 16;
                            } else if (i12 == 31) {
                                i10 = 32;
                            } else if (i12 == 40) {
                                i10 = 64;
                            } else if (i12 == 41) {
                                i10 = 128;
                            } else if (i12 == 50) {
                                i10 = 256;
                            } else if (i12 != 51) {
                                switch (i12) {
                                    case 60:
                                        i10 = 2048;
                                        break;
                                    case 61:
                                        i10 = 4096;
                                        break;
                                    case 62:
                                        i10 = 8192;
                                        break;
                                    default:
                                        i10 = -1;
                                        break;
                                }
                            } else {
                                i10 = 512;
                            }
                        }
                        if (i10 != -1) {
                            return new Pair(Integer.valueOf(i13), Integer.valueOf(i10));
                        }
                        mff.f("CodecSpecificDataUtil", a.g(i12, "Unknown VP9 level: "));
                        return null;
                    } catch (NumberFormatException unused3) {
                        mff.f("CodecSpecificDataUtil", "Ignoring malformed VP9 codec string: ".concat(String.valueOf(str5)));
                        break;
                    }
                } else {
                    mff.f("CodecSpecificDataUtil", "Ignoring malformed VP9 codec string: ".concat(String.valueOf(str5)));
                    return null;
                }
            case "hev1":
            case "hvc1":
                return b(mauVar.k, strArrSplit, mauVar.E);
            case "av01":
                String str6 = mauVar.k;
                mag magVar = mauVar.E;
                if (strArrSplit.length >= 4) {
                    try {
                        int i14 = Integer.parseInt(strArrSplit[1]);
                        int i15 = Integer.parseInt(strArrSplit[2].substring(0, 2));
                        int i16 = Integer.parseInt(strArrSplit[3]);
                        if (i14 != 0) {
                            mff.f("CodecSpecificDataUtil", a.g(i14, "Unknown AV1 profile: "));
                            return null;
                        }
                        if (i16 == 8) {
                            i5 = 1;
                        } else {
                            if (i16 != 10) {
                                mff.f("CodecSpecificDataUtil", a.g(i16, "Unknown AV1 bit depth: "));
                                return null;
                            }
                            i5 = (magVar == null || !(magVar.f != null || (i6 = magVar.e) == 7 || i6 == 6)) ? 2 : 4096;
                        }
                        switch (i15) {
                            case 0:
                                i10 = 1;
                                break;
                            case 1:
                                break;
                            case 2:
                                i10 = 4;
                                break;
                            case 3:
                                i10 = 8;
                                break;
                            case 4:
                                i10 = 16;
                                break;
                            case 5:
                                i10 = 32;
                                break;
                            case 6:
                                i10 = 64;
                                break;
                            case 7:
                                i10 = 128;
                                break;
                            case 8:
                                i10 = 256;
                                break;
                            case 9:
                                i10 = 512;
                                break;
                            case 10:
                                i10 = 1024;
                                break;
                            case 11:
                                i10 = 2048;
                                break;
                            case 12:
                                i10 = 4096;
                                break;
                            case 13:
                                i10 = 8192;
                                break;
                            case 14:
                                i10 = 16384;
                                break;
                            case 15:
                                i10 = 32768;
                                break;
                            case 16:
                                i10 = 65536;
                                break;
                            case 17:
                                i10 = 131072;
                                break;
                            case 18:
                                i10 = 262144;
                                break;
                            case 19:
                                i10 = 524288;
                                break;
                            case 20:
                                i10 = 1048576;
                                break;
                            case 21:
                                i10 = 2097152;
                                break;
                            case 22:
                                i10 = 4194304;
                                break;
                            case 23:
                                i10 = VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
                                break;
                            default:
                                i10 = -1;
                                break;
                        }
                        if (i10 != -1) {
                            return new Pair(Integer.valueOf(i5), Integer.valueOf(i10));
                        }
                        mff.f("CodecSpecificDataUtil", a.g(i15, "Unknown AV1 level: "));
                        return null;
                    } catch (NumberFormatException unused4) {
                        mff.f("CodecSpecificDataUtil", "Ignoring malformed AV1 codec string: ".concat(String.valueOf(str6)));
                        break;
                    }
                } else {
                    mff.f("CodecSpecificDataUtil", "Ignoring malformed AV1 codec string: ".concat(String.valueOf(str6)));
                    return null;
                }
            case "mp4a":
                String str7 = mauVar.k;
                if (strArrSplit.length == 3) {
                    try {
                        if ("audio/mp4a-latm".equals(mbw.e(Integer.parseInt(strArrSplit[1], 16)))) {
                            int i17 = Integer.parseInt(strArrSplit[2]);
                            if (i17 == 17) {
                                i9 = 17;
                            } else if (i17 == 20) {
                                i9 = 20;
                            } else if (i17 == 23) {
                                i9 = 23;
                            } else if (i17 == 29) {
                                i9 = 29;
                            } else if (i17 == 39) {
                                i9 = 39;
                            } else if (i17 != 42) {
                                switch (i17) {
                                    case 1:
                                        i9 = 1;
                                        break;
                                    case 2:
                                        i9 = 2;
                                        break;
                                    case 3:
                                        break;
                                    case 4:
                                        i9 = 4;
                                        break;
                                    case 5:
                                        i9 = 5;
                                        break;
                                    case 6:
                                        i9 = 6;
                                        break;
                                    default:
                                        i9 = -1;
                                        break;
                                }
                            } else {
                                i9 = 42;
                            }
                            if (i9 != -1) {
                                return new Pair(Integer.valueOf(i9), 0);
                            }
                        }
                        return null;
                    } catch (NumberFormatException unused5) {
                        mff.f("CodecSpecificDataUtil", "Ignoring malformed MP4A codec string: ".concat(String.valueOf(str7)));
                        break;
                    }
                } else {
                    mff.f("CodecSpecificDataUtil", "Ignoring malformed MP4A codec string: ".concat(String.valueOf(str7)));
                    return null;
                }
            case "ac-4":
                if (strArrSplit.length == 4) {
                    try {
                        int i18 = Integer.parseInt(strArrSplit[1]);
                        int i19 = Integer.parseInt(strArrSplit[2]);
                        int i20 = Integer.parseInt(strArrSplit[3]);
                        if (i18 != 0) {
                            if (i18 != 1) {
                                if (i18 == 2) {
                                    if (i19 == 1) {
                                        i7 = 1026;
                                        i = 1;
                                    } else if (i19 == 2) {
                                        i7 = 1028;
                                        i = 2;
                                    } else {
                                        i = i19;
                                        i7 = -1;
                                    }
                                }
                            } else if (i19 == 0) {
                                i7 = 513;
                            } else {
                                if (i19 == 1) {
                                    i7 = 514;
                                    i = 1;
                                }
                                i = i19;
                                i7 = -1;
                            }
                        } else if (i19 == 0) {
                            i7 = 257;
                        }
                        if (i7 == -1) {
                            mff.f("CodecSpecificDataUtil", a.s(i, i18, "Unknown AC-4 profile: ", "."));
                            return null;
                        }
                        if (i20 == 0) {
                            i8 = 1;
                        } else if (i20 == 1) {
                            i8 = 2;
                        } else if (i20 == 2) {
                            i8 = 4;
                        } else if (i20 == 3) {
                            i8 = 8;
                        } else if (i20 != 4) {
                            i8 = -1;
                        }
                        if (i8 != -1) {
                            return new Pair(Integer.valueOf(i7), Integer.valueOf(i8));
                        }
                        mff.f("CodecSpecificDataUtil", a.g(i20, "Unknown AC-4 level: "));
                        return null;
                    } catch (NumberFormatException unused6) {
                        mff.f("CodecSpecificDataUtil", "Ignoring malformed AC-4 codec string: ".concat(str));
                        break;
                    }
                } else {
                    mff.f("CodecSpecificDataUtil", "Ignoring malformed AC-4 codec string: ".concat(str));
                    return null;
                }
            default:
                return null;
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Pair b(String str, String[] strArr, mag magVar) {
        int i;
        Integer numValueOf;
        if (strArr.length < 4) {
            mff.f("CodecSpecificDataUtil", "Ignoring malformed HEVC codec string: ".concat(String.valueOf(str)));
            return null;
        }
        Matcher matcher = c.matcher(strArr[1]);
        if (!matcher.matches()) {
            mff.f("CodecSpecificDataUtil", "Ignoring malformed HEVC codec string: ".concat(String.valueOf(str)));
            return null;
        }
        String strGroup = matcher.group(1);
        char c2 = 6;
        if ("1".equals(strGroup)) {
            i = 1;
        } else if ("2".equals(strGroup)) {
            i = (magVar == null || magVar.e != 6) ? 2 : 4096;
        } else {
            if (!"6".equals(strGroup)) {
                mff.f("CodecSpecificDataUtil", "Unknown HEVC profile string: ".concat(String.valueOf(strGroup)));
                return null;
            }
            i = 6;
        }
        String str2 = strArr[3];
        if (str2 != null) {
            switch (str2.hashCode()) {
                case 70821:
                    if (!str2.equals("H30")) {
                        c2 = 65535;
                        break;
                    } else {
                        c2 = '\r';
                        break;
                    }
                case 70914:
                    if (str2.equals("H60")) {
                        c2 = 14;
                        break;
                    }
                    break;
                case 70917:
                    if (str2.equals("H63")) {
                        c2 = 15;
                        break;
                    }
                    break;
                case 71007:
                    if (str2.equals("H90")) {
                        c2 = 16;
                        break;
                    }
                    break;
                case 71010:
                    if (str2.equals("H93")) {
                        c2 = 17;
                        break;
                    }
                    break;
                case 74665:
                    if (str2.equals("L30")) {
                        c2 = 0;
                        break;
                    }
                    break;
                case 74758:
                    if (str2.equals("L60")) {
                        c2 = 1;
                        break;
                    }
                    break;
                case 74761:
                    if (str2.equals("L63")) {
                        c2 = 2;
                        break;
                    }
                    break;
                case 74851:
                    if (str2.equals("L90")) {
                        c2 = 3;
                        break;
                    }
                    break;
                case 74854:
                    if (str2.equals("L93")) {
                        c2 = 4;
                        break;
                    }
                    break;
                case 2193639:
                    if (str2.equals("H120")) {
                        c2 = 18;
                        break;
                    }
                    break;
                case 2193642:
                    if (str2.equals("H123")) {
                        c2 = 19;
                        break;
                    }
                    break;
                case 2193732:
                    if (str2.equals("H150")) {
                        c2 = 20;
                        break;
                    }
                    break;
                case 2193735:
                    if (str2.equals("H153")) {
                        c2 = 21;
                        break;
                    }
                    break;
                case 2193738:
                    if (str2.equals("H156")) {
                        c2 = 22;
                        break;
                    }
                    break;
                case 2193825:
                    if (str2.equals("H180")) {
                        c2 = 23;
                        break;
                    }
                    break;
                case 2193828:
                    if (str2.equals("H183")) {
                        c2 = 24;
                        break;
                    }
                    break;
                case 2193831:
                    if (str2.equals("H186")) {
                        c2 = 25;
                        break;
                    }
                    break;
                case 2312803:
                    if (str2.equals("L120")) {
                        c2 = 5;
                        break;
                    }
                    break;
                case 2312806:
                    if (!str2.equals("L123")) {
                    }
                    break;
                case 2312896:
                    if (str2.equals("L150")) {
                        c2 = 7;
                        break;
                    }
                    break;
                case 2312899:
                    if (str2.equals("L153")) {
                        c2 = '\b';
                        break;
                    }
                    break;
                case 2312902:
                    if (str2.equals("L156")) {
                        c2 = '\t';
                        break;
                    }
                    break;
                case 2312989:
                    if (str2.equals("L180")) {
                        c2 = '\n';
                        break;
                    }
                    break;
                case 2312992:
                    if (str2.equals("L183")) {
                        c2 = 11;
                        break;
                    }
                    break;
                case 2312995:
                    if (str2.equals("L186")) {
                        c2 = '\f';
                        break;
                    }
                    break;
            }
            switch (c2) {
                case 0:
                    numValueOf = 1;
                    break;
                case 1:
                    numValueOf = 4;
                    break;
                case 2:
                    numValueOf = 16;
                    break;
                case 3:
                    numValueOf = 64;
                    break;
                case 4:
                    numValueOf = 256;
                    break;
                case 5:
                    numValueOf = 1024;
                    break;
                case 6:
                    numValueOf = 4096;
                    break;
                case 7:
                    numValueOf = 16384;
                    break;
                case '\b':
                    numValueOf = 65536;
                    break;
                case '\t':
                    numValueOf = 262144;
                    break;
                case '\n':
                    numValueOf = 1048576;
                    break;
                case 11:
                    numValueOf = 4194304;
                    break;
                case '\f':
                    numValueOf = 16777216;
                    break;
                case '\r':
                    numValueOf = 2;
                    break;
                case 14:
                    numValueOf = 8;
                    break;
                case 15:
                    numValueOf = 32;
                    break;
                case 16:
                    numValueOf = 128;
                    break;
                case 17:
                    numValueOf = 512;
                    break;
                case 18:
                    numValueOf = 2048;
                    break;
                case 19:
                    numValueOf = 8192;
                    break;
                case 20:
                    numValueOf = 32768;
                    break;
                case 21:
                    numValueOf = 131072;
                    break;
                case 22:
                    numValueOf = 524288;
                    break;
                case 23:
                    numValueOf = 2097152;
                    break;
                case 24:
                    numValueOf = Integer.valueOf(VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT);
                    break;
                case 25:
                    numValueOf = Integer.valueOf(VCardConfig.FLAG_REFRAIN_PHONE_NUMBER_FORMATTING);
                    break;
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return new Pair(Integer.valueOf(i), numValueOf);
        }
        mff.f("CodecSpecificDataUtil", "Unknown HEVC level string: ".concat(String.valueOf(str2)));
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ekgb c(byte b2, byte b3, byte b4, byte b5) {
        return ekgb.r(new byte[]{1, 1, b2, 2, 1, b3, 3, 1, b4, 4, 1, b5});
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String d(int i, int i2, int i3) {
        return String.format("avc1.%02X%02X%02X", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String e(int i, boolean z, int i2, int i3, int[] iArr, int i4) {
        StringBuilder sb = new StringBuilder(mgb.I("hvc1.%s%d.%X.%c%d", b[i], Integer.valueOf(i2), Integer.valueOf(i3), Character.valueOf(true != z ? 'L' : 'H'), Integer.valueOf(i4)));
        int i5 = 6;
        while (i5 > 0) {
            int i6 = i5 - 1;
            if (iArr[i6] != 0) {
                break;
            }
            i5 = i6;
        }
        for (int i7 = 0; i7 < i5; i7++) {
            sb.append(String.format(".%02X", Integer.valueOf(iArr[i7])));
        }
        return sb.toString();
    }
}
