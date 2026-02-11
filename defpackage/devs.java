package defpackage;

import android.content.Context;
import android.telephony.CellIdentityCdma;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.ServiceState;
import android.telephony.cdma.CdmaCellLocation;
import java.util.List;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class devs extends devr {
    private static final dhip d = new dhip("MobileNetworkAccess");
    private static final dfny e = dfod.a(184659928);
    private static final dfny f = dfod.a(184656641);
    private static final dfny g = dfod.a(340231737);
    final dhkv c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public devs(Context context) {
        this.c = dhkv.g(context);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final String h(int i) {
        String upperCase = Integer.toHexString(i).toUpperCase(Locale.US);
        int length = 4 - upperCase.length();
        if (length < 0) {
            dhja.r(d, "incorrect expected bits %d for number: %d", 16, Integer.valueOf(i));
            return upperCase;
        }
        if (length <= 0) {
            return upperCase;
        }
        StringBuilder sb = new StringBuilder(upperCase);
        for (int i2 = 0; i2 < length; i2++) {
            sb.insert(0, 0);
        }
        return sb.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0119  */
    @Override // defpackage.devr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String a() throws dhkf {
        CdmaCellLocation cdmaCellLocation;
        int systemId;
        int networkId;
        int basestationId;
        String strB = b();
        List<CellInfo> allCellInfo = null;
        if (strB != null && ("3GPP-GERAN".equals(strB) || strB.startsWith("3GPP-UTRAN") || strB.startsWith("3GPP-E-UTRAN") || "3GPP-NR-FDD".equals(strB))) {
            String strJ = this.c.j();
            if (strJ == null || strJ.equals("")) {
                dhja.r(d, "Could not obtain MNC+MCC. Cannot complete info part of P-Access-Network-Info", new Object[0]);
                return null;
            }
            if ("3GPP-GERAN".equals(strB)) {
                return a.a(strJ, "cgi-3gpp=", "00000000");
            }
            if ("3GPP-UTRAN-FDD".equals(strB) || "3GPP-UTRAN-TDD".equals(strB)) {
                return a.a(strJ, "utran-cell-id-3gpp=", "00000000000");
            }
            if (strB.startsWith("3GPP-E-UTRAN") || strB.equals("3GPP-NR-FDD")) {
                return a.a(strJ, "utran-cell-id-3gpp=", "00000000000");
            }
            return null;
        }
        if (!"3GPP2-1X".equals(strB)) {
            return null;
        }
        if (((Boolean) f.a()).booleanValue()) {
            return "ci-3gpp2=00000000000000";
        }
        dhkv dhkvVar = this.c;
        try {
            try {
                cdmaCellLocation = (CdmaCellLocation) dhkvVar.a.getCellLocation();
            } catch (SecurityException e2) {
                throw new dhkf("ACCESS_FINE_LOCATION permission is missing.", e2);
            }
        } catch (dhkf e3) {
            dhja.t(e3, d, "Can't get cell location, missing permissions.", new Object[0]);
            cdmaCellLocation = null;
        }
        try {
        } catch (dhkf e4) {
            dhja.t(e4, d, "Can't get all cell info, missing permissions.", new Object[0]);
        }
        if (cdmaCellLocation != null) {
            systemId = cdmaCellLocation.getSystemId();
            networkId = cdmaCellLocation.getNetworkId();
            basestationId = cdmaCellLocation.getBaseStationId();
            if (systemId == -1) {
                systemId = 0;
            }
            if (networkId == -1) {
                networkId = 0;
            }
            int i = basestationId != -1 ? basestationId : 0;
            return "ci-3gpp2=" + h(systemId) + h(networkId) + "00" + h(i);
        }
        try {
            allCellInfo = dhkvVar.a.getAllCellInfo();
            if (allCellInfo != null) {
                for (CellInfo cellInfo : allCellInfo) {
                    if (cellInfo instanceof CellInfoCdma) {
                        CellIdentityCdma cellIdentity = ((CellInfoCdma) cellInfo).getCellIdentity();
                        int systemId2 = cellIdentity.getSystemId();
                        int networkId2 = cellIdentity.getNetworkId();
                        basestationId = cellIdentity.getBasestationId();
                        systemId = systemId2;
                        networkId = networkId2;
                        break;
                    }
                }
                systemId = -1;
                networkId = -1;
                basestationId = -1;
            } else {
                systemId = -1;
                networkId = -1;
                basestationId = -1;
            }
            if (systemId == -1) {
            }
            if (networkId == -1) {
            }
            if (basestationId != -1) {
            }
            return "ci-3gpp2=" + h(systemId) + h(networkId) + "00" + h(i);
        } catch (SecurityException e5) {
            throw new dhkf("ACCESS_FINE_LOCATION permission is missing.", e5);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.devr
    public final String b() {
        dhkv dhkvVar = this.c;
        int iC = dhkvVar.c();
        ServiceState serviceState = null;
        switch (iC) {
            case 1:
            case 2:
                break;
            case 3:
            case 8:
            case 9:
            case 10:
            case 15:
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 12:
                break;
            case 11:
            case 16:
            case 18:
            case 19:
            default:
                dhja.r(d, "Unknown mobile access. Type=%d", Integer.valueOf(iC));
                break;
            case 13:
                if (!((Boolean) e.a()).booleanValue()) {
                    if (craf.b) {
                        try {
                            serviceState = dhkvVar.a.getServiceState();
                        } catch (SecurityException unused) {
                        }
                        if (serviceState == null || serviceState.getDuplexMode() != 1) {
                        }
                    }
                }
                break;
            case 14:
                break;
            case 17:
                break;
            case 20:
                if (!((Boolean) g.a()).booleanValue()) {
                    dhja.r(d, "5G NR mobile access type disabled. Type=%d", Integer.valueOf(iC));
                    break;
                }
                break;
        }
        return null;
    }
}
