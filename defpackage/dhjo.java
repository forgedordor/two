package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dhjo implements ebla {
    private static final dhip a = new dhip("PAccesNetworkInfoMessageFilter");
    private final dfyu b;
    private final int c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dhjo(int i, dfyu dfyuVar) {
        this.c = i;
        this.b = dfyuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void b(ebqq ebqqVar, String str) {
        try {
            ebqqVar.q(ebql.g("P-Access-Network-Info", str));
        } catch (Exception e) {
            dhja.j(e, a, "Exception while adding Access Info Header", new Object[0]);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0105  */
    @Override // defpackage.ebla
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(ebqq ebqqVar) {
        String strConcat;
        dfyu dfyuVar = this.b;
        char c = 0;
        if (dfyuVar == null) {
            dhja.r(a, "no PANI added, network interface is null", new Object[0]);
        }
        devr devrVar = dfyuVar.e;
        String strB = devrVar.b();
        String strA = devrVar.a();
        if (strB != null) {
            strConcat = strB.concat(strA != null ? ";".concat(strA) : "");
        } else {
            strConcat = null;
        }
        if (strConcat == null) {
            dhja.r(a, "no PANI added, access info is null", new Object[0]);
            return;
        }
        if (this.c != 1) {
            String strA2 = ebqm.a(ebqqVar);
            if (strA2 == null) {
                return;
            }
            int iHashCode = strA2.hashCode();
            if (iHashCode != -2130369783) {
                c = (iHashCode == 92413603 && strA2.equals("REGISTER")) ? (char) 1 : (char) 65535;
            } else if (!strA2.equals("INVITE")) {
            }
            if (c == 0 || c == 1) {
                b(ebqqVar, strConcat);
                return;
            }
            return;
        }
        String strA3 = ebqm.a(ebqqVar);
        if (strA3 == null) {
            dhja.r(a, "no PANI added, method is null", new Object[0]);
            return;
        }
        switch (strA3.hashCode()) {
            case -2130369783:
                if (!strA3.equals("INVITE")) {
                    c = 65535;
                    break;
                } else {
                    c = '\b';
                    break;
                }
            case -1986360503:
                if (strA3.equals("NOTIFY")) {
                    c = 3;
                    break;
                }
                break;
            case -1785516855:
                if (strA3.equals("UPDATE")) {
                    c = 6;
                    break;
                }
                break;
            case -993530582:
                if (strA3.equals("SUBSCRIBE")) {
                    c = 11;
                    break;
                }
                break;
            case -531492226:
                if (strA3.equals("OPTIONS")) {
                    c = '\t';
                    break;
                }
                break;
            case 66254:
                if (!strA3.equals("BYE")) {
                }
                break;
            case 2251950:
                if (strA3.equals("INFO")) {
                    c = 1;
                    break;
                }
                break;
            case 76389159:
                if (strA3.equals("PRACK")) {
                    c = 4;
                    break;
                }
                break;
            case 77853792:
                if (strA3.equals("REFER")) {
                    c = 5;
                    break;
                }
                break;
            case 92413603:
                if (strA3.equals("REGISTER")) {
                    c = 7;
                    break;
                }
                break;
            case 482617583:
                if (strA3.equals("PUBLISH")) {
                    c = '\n';
                    break;
                }
                break;
            case 1672907751:
                if (strA3.equals("MESSAGE")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case '\b':
            case '\t':
            case '\n':
            case 11:
                b(ebqqVar, strConcat);
                break;
        }
    }
}
