package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class nda implements ndb {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0042  */
    @Override // defpackage.ndb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final nqk a(mau mauVar) {
        char c;
        String str = mauVar.o;
        if (str != null) {
            switch (str.hashCode()) {
                case -1354451219:
                    if (!str.equals("application/vnd.dvb.ait")) {
                        c = 65535;
                        break;
                    } else {
                        c = 4;
                        break;
                    }
                case -1348231605:
                    if (str.equals("application/x-icy")) {
                        c = 3;
                        break;
                    }
                    break;
                case -1248341703:
                    if (str.equals("application/id3")) {
                        c = 0;
                        break;
                    }
                    break;
                case 1154383568:
                    if (str.equals("application/x-emsg")) {
                        c = 1;
                        break;
                    }
                    break;
                case 1652648887:
                    if (str.equals("application/x-scte35")) {
                        c = 2;
                        break;
                    }
                    break;
            }
            if (c == 0) {
                return new nrf(null);
            }
            if (c == 1) {
                return new nqq();
            }
            if (c == 2) {
                return new nrt();
            }
            if (c == 3) {
                return new nqu();
            }
            if (c == 4) {
                return new nqo();
            }
        }
        throw new IllegalArgumentException("Attempted to create decoder for unsupported MIME type: ".concat(String.valueOf(str)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ndb
    public final boolean b(mau mauVar) {
        String str = mauVar.o;
        return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
    }
}
