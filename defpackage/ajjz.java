package defpackage;

import com.android.vcard.VCardConstants;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ajjz {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/analytics/statistics/cobalt/AppInstallCobaltLogger");
    public final Optional b;
    public final dcdc c;
    private final ajke d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ajjz(Optional optional, dcdc dcdcVar, ajke ajkeVar) {
        this.b = optional;
        this.c = dcdcVar;
        this.d = ajkeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ekgb a() {
        int i;
        boolean z = false;
        i = 13;
        int i2 = 12;
        switch (this.d.a()) {
            case "UNKNOWN":
                i = 1;
                break;
            case "OTHER":
                i = 2;
                break;
            case "US":
                i = 3;
                break;
            case "GB":
                i = 4;
                break;
            case "DE":
                i = 5;
                break;
            case "FR":
                i = 6;
                break;
            case "IN":
                i = 7;
                break;
            case "ES":
                i = 8;
                break;
            case "IT":
                i = 9;
                break;
            case "ZA":
                i = 10;
                break;
            case "BR":
                i = 11;
                break;
            case "MX":
                i = 12;
                break;
            case "CA":
                break;
            case "AU":
                i = 14;
                break;
            default:
                throw new IllegalArgumentException();
        }
        Integer numValueOf = Integer.valueOf(i - 1);
        String strB = ajke.b();
        switch (strB.hashCode()) {
            case -1712043046:
                if (!strB.equals("SAMSUNG")) {
                    z = -1;
                    break;
                } else {
                    z = 2;
                    break;
                }
            case -1706170181:
                if (strB.equals("XIAOMI")) {
                    z = 4;
                    break;
                }
                break;
            case -1114704827:
                if (strB.equals("TECNOMOBILELIMITED")) {
                    z = 8;
                    break;
                }
                break;
            case -602397472:
                if (strB.equals("ONEPLUS")) {
                    z = 10;
                    break;
                }
                break;
            case 2427:
                if (strB.equals("LG")) {
                    z = 9;
                    break;
                }
                break;
            case 2432928:
                if (strB.equals("OPPO")) {
                    z = 5;
                    break;
                }
                break;
            case 2634924:
                if (strB.equals("VIVO")) {
                    z = 6;
                    break;
                }
                break;
            case 75532016:
                if (strB.equals(VCardConstants.PARAM_PHONE_EXTRA_TYPE_OTHER)) {
                    z = true;
                    break;
                }
                break;
            case 433141802:
                if (!strB.equals("UNKNOWN")) {
                }
                break;
            case 631084431:
                if (strB.equals("MOTOROLA")) {
                    z = 7;
                    break;
                }
                break;
            case 2090691650:
                if (strB.equals("HMDGLOBAL")) {
                    z = 11;
                    break;
                }
                break;
            case 2108052025:
                if (strB.equals("GOOGLE")) {
                    z = 3;
                    break;
                }
                break;
        }
        switch (z) {
            case false:
                i2 = 1;
                break;
            case true:
                i2 = 2;
                break;
            case true:
                i2 = 3;
                break;
            case true:
                i2 = 4;
                break;
            case true:
                i2 = 5;
                break;
            case true:
                i2 = 6;
                break;
            case true:
                i2 = 7;
                break;
            case true:
                i2 = 8;
                break;
            case true:
                i2 = 9;
                break;
            case true:
                i2 = 10;
                break;
            case true:
                i2 = 11;
                break;
            case true:
                break;
            default:
                throw new IllegalArgumentException();
        }
        return ekgb.s(numValueOf, Integer.valueOf(i2 - 1));
    }
}
