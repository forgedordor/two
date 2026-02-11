package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dhjp implements ebla {
    private final dfzs a;
    private final dhkv b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dhjp(dfzs dfzsVar, dhkv dhkvVar) {
        this.a = dfzsVar;
        this.b = dhkvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009f  */
    @Override // defpackage.ebla
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(ebqq ebqqVar) {
        String str;
        int i;
        String strA;
        int i2;
        String strQ;
        String strA2;
        if (this.a.f()) {
            strQ = "IEEE-802.11;i-wlan-node-id=000000000000";
        } else {
            dhkv dhkvVar = this.b;
            int iA = dhkvVar.a();
            switch (iA) {
                case 1:
                case 2:
                    str = "3GPP-GERAN";
                    i = 0;
                    break;
                case 3:
                case 8:
                case 9:
                case 10:
                case 15:
                    str = "3GPP-UTRAN-FDD";
                    i = 0;
                    break;
                case 4:
                case 5:
                case 6:
                case 7:
                case 12:
                    str = "3GPP2-1X";
                    i = 0;
                    break;
                case 11:
                case 16:
                case 18:
                case 19:
                default:
                    i = 0;
                    dhja.q("Unknown mobile access. Type=%d", Integer.valueOf(iA));
                    str = "";
                    break;
                case 13:
                    str = "3GPP-E-UTRAN-FDD";
                    i = 0;
                    break;
                case 14:
                    str = "3GPP2-1X-HRPD";
                    i = 0;
                    break;
                case 17:
                    str = "3GPP-UTRAN-TDD";
                    i = 0;
                    break;
                case 20:
                    str = "3GPP-NR-FDD";
                    i = 0;
                    break;
            }
            if ("3GPP2-1X".equals(str)) {
                strA = "ci-3gpp2=00000000000000";
            } else if ("3GPP2-1X-HRPD".equals(str)) {
                strA = "ci-3gpp2=0000000000000000000000000000000000";
            } else {
                String strJ = dhkvVar.j();
                if (strJ == null || strJ.isEmpty()) {
                    dhja.q("Could not obtain MNC+MCC. Cannot complete info part of P-Access-Network-Info", new Object[i]);
                } else {
                    switch (str.hashCode()) {
                        case -1156537888:
                            if (!str.equals("3GPP-UTRAN-FDD")) {
                                i2 = -1;
                                break;
                            } else {
                                i2 = 1;
                                break;
                            }
                        case -1156524434:
                            if (str.equals("3GPP-UTRAN-TDD")) {
                                i2 = 2;
                                break;
                            }
                            break;
                        case 198846518:
                            if (str.equals("3GPP-NR-FDD")) {
                                i2 = 4;
                                break;
                            }
                            break;
                        case 415239880:
                            if (str.equals("3GPP-GERAN")) {
                                i2 = i;
                                break;
                            }
                            break;
                        case 479728792:
                            if (str.equals("3GPP-E-UTRAN-FDD")) {
                                i2 = 3;
                                break;
                            }
                            break;
                    }
                    if (i2 == 0) {
                        strA = a.a(strJ, "cgi-3gpp=", "00000000");
                    } else if (i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4) {
                        strA = a.a(strJ, "utran-cell-id-3gpp=", "00000000000");
                    } else {
                        Object[] objArr = new Object[1];
                        objArr[i] = str;
                        dhja.q("Unknown network type %s", objArr);
                    }
                }
                strA = null;
            }
            strQ = strA == null ? "" : a.q(strA, str, ";");
        }
        if (strQ.isEmpty() || (strA2 = ebqm.a(ebqqVar)) == null) {
            return;
        }
        switch (strA2) {
            case "BYE":
            case "INFO":
            case "MESSAGE":
            case "NOTIFY":
            case "PRACK":
            case "REFER":
            case "UPDATE":
            case "REGISTER":
            case "INVITE":
            case "OPTIONS":
            case "PUBLISH":
            case "SUBSCRIBE":
                try {
                    ebqqVar.q(ebql.g("P-Access-Network-Info", strQ));
                    break;
                } catch (Exception e) {
                    dhja.i(e, "Exception while adding Access Info Header", new Object[0]);
                    return;
                }
        }
    }
}
