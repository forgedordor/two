package defpackage;

import j$.time.Instant;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class awhq {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        eksp.c("BugleRcsCapabilities");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static awhp a(asts astsVar) {
        return c(astsVar, !astsVar.b().equals(Instant.EPOCH));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static awhp b(asva asvaVar) {
        return d(asvaVar).d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static awhp c(asts astsVar, boolean z) {
        awho awhoVarD = d(astsVar.a());
        awhoVarD.c(z);
        return awhoVarD.d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static awho d(asva asvaVar) {
        char c;
        awho awhoVarD = awhp.d();
        for (asvc asvcVar : asvaVar.b) {
            if ((asvcVar.b & 2) == 0) {
                awhoVarD.e(asvcVar.c);
            } else if (asvcVar.c.equals("+g.gsma.rcs.botversion")) {
                String str = asvcVar.c;
                String str2 = asvcVar.d;
                int iHashCode = str2.hashCode();
                if (iHashCode == 32502573) {
                    if (str2.equals("\"#=1\"")) {
                        c = 1;
                    }
                    awhoVarD.e(c != 0 ? c != 1 ? c != 2 ? a.q(str2, str, "=") : "CHATBOT_VERSION_1_2" : "CHATBOT_VERSION_1_0" : "CHATBOT_VERSION_0_92");
                } else if (iHashCode != 1170214697) {
                    c = (iHashCode == 1916000975 && str2.equals("\"#=0.92\"")) ? (char) 0 : (char) 65535;
                    awhoVarD.e(c != 0 ? c != 1 ? c != 2 ? a.q(str2, str, "=") : "CHATBOT_VERSION_1_2" : "CHATBOT_VERSION_1_0" : "CHATBOT_VERSION_0_92");
                } else {
                    if (str2.equals("\"#=1.2\"")) {
                        c = 2;
                    }
                    awhoVarD.e(c != 0 ? c != 1 ? c != 2 ? a.q(str2, str, "=") : "CHATBOT_VERSION_1_2" : "CHATBOT_VERSION_1_0" : "CHATBOT_VERSION_0_92");
                }
            } else if (asvcVar.c.equals("+g.3gpp.iari-ref")) {
                awhoVarD.e(asvcVar.d);
            } else {
                awhoVarD.f(asvcVar.c, asvcVar.d);
            }
        }
        return awhoVarD;
    }
}
