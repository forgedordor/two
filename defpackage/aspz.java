package defpackage;

import android.text.TextUtils;
import java.util.regex.Pattern;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class aspz {
    public static final cqce a = cqce.g("Bugle", "RbmBusinessLogger");
    public final fcsu b;
    public final eosc c;
    public final ains d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aspz(fcsu fcsuVar, eosc eoscVar, ains ainsVar) {
        this.b = fcsuVar;
        this.c = eoscVar;
        this.d = ainsVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String a(String str) {
        int iIndexOf = str.indexOf(64);
        return Pattern.matches("\\+[01234567890]+", iIndexOf >= 0 ? str.substring(0, iIndexOf) : str) ? "REDACTED-phone number" : str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int j(String str) {
        char c;
        if (str == null) {
            return 1;
        }
        switch (str.hashCode()) {
            case 112701:
                if (!str.equals("rbm")) {
                    c = 65535;
                    break;
                } else {
                    c = 4;
                    break;
                }
            case 114009:
                if (str.equals("sms")) {
                    c = 3;
                    break;
                }
                break;
            case 3213448:
                if (str.equals("http")) {
                    c = 0;
                    break;
                }
                break;
            case 99617003:
                if (str.equals("https")) {
                    c = 1;
                    break;
                }
                break;
            case 109566356:
                if (str.equals("smsto")) {
                    c = 2;
                    break;
                }
                break;
        }
        if (c == 0 || c == 1) {
            return 2;
        }
        if (c == 2 || c == 3) {
            return 3;
        }
        return c != 4 ? 1 : 4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void n(enev enevVar) {
        enfb enfbVar = (enfb) enfc.a.createBuilder();
        enfbVar.copyOnWrite();
        enfc enfcVar = (enfc) enfbVar.instance;
        enevVar.getClass();
        enfcVar.d = enevVar;
        enfcVar.c = 12;
        f((enfc) enfbVar.build());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void o(enfs enfsVar) {
        enfb enfbVar = (enfb) enfc.a.createBuilder();
        enfbVar.copyOnWrite();
        enfc enfcVar = (enfc) enfbVar.instance;
        enfsVar.getClass();
        enfcVar.d = enfsVar;
        enfcVar.c = 9;
        f((enfc) enfbVar.build());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(String str) {
        enet enetVar = (enet) enev.a.createBuilder();
        enetVar.copyOnWrite();
        enev enevVar = (enev) enetVar.instance;
        enevVar.c = 1;
        enevVar.b |= 1;
        enetVar.copyOnWrite();
        enev enevVar2 = (enev) enetVar.instance;
        enevVar2.f = 1;
        enevVar2.b |= 8;
        if (str != null) {
            enetVar.copyOnWrite();
            enev enevVar3 = (enev) enetVar.instance;
            enevVar3.b |= 4;
            enevVar3.e = str;
        }
        n((enev) enetVar.build());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(String str, String str2) {
        enet enetVar = (enet) enev.a.createBuilder();
        enetVar.copyOnWrite();
        enev enevVar = (enev) enetVar.instance;
        enevVar.c = 2;
        enevVar.b |= 1;
        enetVar.copyOnWrite();
        enev enevVar2 = (enev) enetVar.instance;
        enevVar2.f = 1;
        enevVar2.b |= 8;
        if (str != null) {
            enetVar.copyOnWrite();
            enev enevVar3 = (enev) enetVar.instance;
            enevVar3.b |= 4;
            enevVar3.e = str;
        }
        enfb enfbVar = (enfb) enfc.a.createBuilder();
        enev enevVar4 = (enev) enetVar.build();
        enfbVar.copyOnWrite();
        enfc enfcVar = (enfc) enfbVar.instance;
        enevVar4.getClass();
        enfcVar.d = enevVar4;
        enfcVar.c = 12;
        String strA = a(str2);
        enfbVar.copyOnWrite();
        enfc enfcVar2 = (enfc) enfbVar.instance;
        strA.getClass();
        enfcVar2.b |= 1;
        enfcVar2.e = strA;
        f((enfc) enfbVar.build());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(enfa enfaVar, String str) {
        e(enfaVar, str, null, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(enfa enfaVar, String str, String str2, String str3) {
        enfb enfbVar = (enfb) enfc.a.createBuilder();
        enew enewVar = (enew) enfaVar.toBuilder();
        enewVar.copyOnWrite();
        enfa enfaVar2 = (enfa) enewVar.instance;
        enfaVar2.f = j(str2) - 1;
        enfaVar2.b |= 8;
        if (str3 != null) {
            enewVar.copyOnWrite();
            enfa enfaVar3 = (enfa) enewVar.instance;
            enfaVar3.b |= 16;
            enfaVar3.g = str3;
        }
        enfa enfaVar4 = (enfa) enewVar.build();
        enfbVar.copyOnWrite();
        enfc enfcVar = (enfc) enfbVar.instance;
        enfaVar4.getClass();
        enfcVar.d = enfaVar4;
        enfcVar.c = 14;
        if (str != null) {
            String strA = a(str);
            enfbVar.copyOnWrite();
            enfc enfcVar2 = (enfc) enfbVar.instance;
            strA.getClass();
            enfcVar2.b |= 1;
            enfcVar2.e = strA;
        }
        f((enfc) enfbVar.build());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(enfc enfcVar) {
        aill aillVar = (aill) this.b.b();
        ellg ellgVar = (ellg) ellh.a.createBuilder();
        ellf ellfVar = ellf.RBM_EVENT;
        ellgVar.copyOnWrite();
        ellh ellhVar = (ellh) ellgVar.instance;
        ellhVar.j = ellfVar.f11do;
        ellhVar.b |= 1;
        ellgVar.copyOnWrite();
        ellh ellhVar2 = (ellh) ellgVar.instance;
        enfcVar.getClass();
        ellhVar2.aI = enfcVar;
        ellhVar2.e |= 2048;
        aillVar.o(ellgVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g(enfq enfqVar, String str) {
        enfb enfbVar = (enfb) enfc.a.createBuilder();
        enfbVar.copyOnWrite();
        enfc enfcVar = (enfc) enfbVar.instance;
        enfqVar.getClass();
        enfcVar.d = enfqVar;
        enfcVar.c = 15;
        if (str != null) {
            String strA = a(str);
            enfbVar.copyOnWrite();
            enfc enfcVar2 = (enfc) enfbVar.instance;
            strA.getClass();
            enfcVar2.b |= 1;
            enfcVar2.e = strA;
        }
        f((enfc) enfbVar.build());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h(enfv enfvVar) {
        enfr enfrVar = (enfr) enfs.a.createBuilder();
        enfrVar.copyOnWrite();
        enfs enfsVar = (enfs) enfrVar.instance;
        enfvVar.getClass();
        enfsVar.c = enfvVar;
        enfsVar.b = 2;
        o((enfs) enfrVar.build());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i(enfy enfyVar) {
        enfr enfrVar = (enfr) enfs.a.createBuilder();
        enfrVar.copyOnWrite();
        enfs enfsVar = (enfs) enfrVar.instance;
        enfyVar.getClass();
        enfsVar.c = enfyVar;
        enfsVar.b = 1;
        o((enfs) enfrVar.build());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void k(int i, String str) {
        enfb enfbVar = (enfb) enfc.a.createBuilder();
        enec enecVar = (enec) enee.a.createBuilder();
        enecVar.copyOnWrite();
        enee eneeVar = (enee) enecVar.instance;
        eneeVar.c = i - 1;
        eneeVar.b |= 1;
        enfbVar.copyOnWrite();
        enfc enfcVar = (enfc) enfbVar.instance;
        enee eneeVar2 = (enee) enecVar.build();
        eneeVar2.getClass();
        enfcVar.d = eneeVar2;
        enfcVar.c = 3;
        if (!TextUtils.isEmpty(str)) {
            String strA = a(str);
            enfbVar.copyOnWrite();
            enfc enfcVar2 = (enfc) enfbVar.instance;
            strA.getClass();
            enfcVar2.b |= 1;
            enfcVar2.e = strA;
        }
        aill aillVar = (aill) this.b.b();
        ellg ellgVar = (ellg) ellh.a.createBuilder();
        ellf ellfVar = ellf.RBM_EVENT;
        ellgVar.copyOnWrite();
        ellh ellhVar = (ellh) ellgVar.instance;
        ellhVar.j = ellfVar.f11do;
        ellhVar.b |= 1;
        ellgVar.copyOnWrite();
        ellh ellhVar2 = (ellh) ellgVar.instance;
        enfc enfcVar3 = (enfc) enfbVar.build();
        enfcVar3.getClass();
        ellhVar2.aI = enfcVar3;
        ellhVar2.e |= 2048;
        aillVar.j(ellgVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void l(String str, int i) {
        enet enetVar = (enet) enev.a.createBuilder();
        enetVar.copyOnWrite();
        enev enevVar = (enev) enetVar.instance;
        enevVar.c = 3;
        enevVar.b |= 1;
        enetVar.copyOnWrite();
        enev enevVar2 = (enev) enetVar.instance;
        enevVar2.d = i - 1;
        enevVar2.b |= 2;
        enetVar.copyOnWrite();
        enev enevVar3 = (enev) enetVar.instance;
        enevVar3.f = 1;
        enevVar3.b |= 8;
        if (str != null) {
            enetVar.copyOnWrite();
            enev enevVar4 = (enev) enetVar.instance;
            enevVar4.b |= 4;
            enevVar4.e = str;
        }
        n((enev) enetVar.build());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void m(int i, String str, String str2, String str3) {
        enew enewVar = (enew) enfa.a.createBuilder();
        enewVar.copyOnWrite();
        enfa enfaVar = (enfa) enewVar.instance;
        enfaVar.c = 4;
        enfaVar.b |= 1;
        enewVar.copyOnWrite();
        enfa enfaVar2 = (enfa) enewVar.instance;
        enfaVar2.d = i - 1;
        enfaVar2.b |= 2;
        enewVar.copyOnWrite();
        enfa enfaVar3 = (enfa) enewVar.instance;
        enfaVar3.f = j(str2) - 1;
        enfaVar3.b |= 8;
        e((enfa) enewVar.build(), str, str2, str3);
    }
}
