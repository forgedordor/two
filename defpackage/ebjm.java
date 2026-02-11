package defpackage;

import java.io.IOException;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ebjm extends ebjw {
    public final ebis a;
    public final int b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ebjm(String str, String str2) {
        char c;
        super(str);
        this.a = new ebis();
        int i = 1;
        try {
            int iHashCode = str2.hashCode();
            if (iHashCode == -1881192140) {
                if (str2.equals("REPORT")) {
                    c = 2;
                }
                if (c != 0) {
                }
            } else if (iHashCode != 2541448) {
                c = (iHashCode == 433141802 && str2.equals("UNKNOWN")) ? (char) 0 : (char) 65535;
                if (c != 0) {
                    if (c == 1) {
                        i = 2;
                    } else {
                        if (c != 2) {
                            throw new IllegalArgumentException();
                        }
                        i = 3;
                    }
                }
            } else {
                if (str2.equals("SEND")) {
                    c = 1;
                }
                if (c != 0) {
                }
            }
        } catch (IllegalArgumentException unused) {
            dhja.q("Msrp method not understood: %s", str2);
        }
        this.b = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String a() {
        return (String) this.c.get("Message-ID");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() {
        try {
            ebis ebisVar = this.a;
            ebisVar.c();
            ebisVar.b();
        } catch (IOException e) {
            dhja.i(e, "Error while closing request: %s", e.getMessage());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebjw
    public final boolean c() {
        if (super.c() && h("Message-ID")) {
            return h("Status") || this.b != 3;
        }
        return false;
    }
}
