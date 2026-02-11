package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dwhy {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r5v6, resolved type: MessageType */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static feeg a(dwqw dwqwVar) {
        int i;
        char c;
        if (dwqwVar == null) {
            return null;
        }
        int iA = dwqwVar.h().a() - 1;
        if (iA != 0) {
            i = 2;
            if (iA != 1) {
                if (iA != 2) {
                    i = 3;
                    if (iA != 3) {
                        i = 4;
                    }
                } else {
                    String str = ((dwnt) dwqwVar.h().b()).a;
                    int iHashCode = str.hashCode();
                    if (iHashCode == -1165975421) {
                        if (str.equals("link_preview")) {
                            c = 2;
                        }
                        if (c != 0) {
                        }
                    } else if (iHashCode != -989034367) {
                        c = (iHashCode == -843123565 && str.equals("rich_card")) ? (char) 1 : (char) 65535;
                        i = c != 0 ? c != 1 ? c != 2 ? 1 : 7 : 6 : 5;
                    } else {
                        if (str.equals("photos")) {
                            c = 0;
                        }
                        if (c != 0) {
                        }
                    }
                }
            }
        } else {
            i = 8;
        }
        feec feecVar = (feec) feee.a.createBuilder();
        feecVar.copyOnWrite();
        feee feeeVar = (feee) feecVar.instance;
        feeeVar.d = i - 1;
        feeeVar.c |= 1;
        feee feeeVar2 = (feee) feecVar.build();
        feef feefVar = (feef) feeg.a.createBuilder();
        feefVar.e(feee.b, feeeVar2);
        return (feeg) feefVar.build();
    }
}
