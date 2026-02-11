package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class ccpn implements ccpl {
    private final aubq a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ccpn(aubq aubqVar) {
        this.a = aubqVar;
    }

    /* JADX DEBUG: Class process forced to load method for inline: ccpt.a(ccpr):ccps */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ccpl
    public final ccps a() {
        ccpr ccprVar = (ccpr) ccps.a.createBuilder();
        ccprVar.getClass();
        ccpt.b(d(), ccprVar);
        return ccpt.a(ccprVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ccpl
    public final String b() {
        return d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ccpl
    public final Object c() {
        return d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String d() throws ccot {
        String str;
        aubq aubqVar = this.a;
        if (aubqVar == null || (str = aubqVar.d) == null) {
            throw new ccot();
        }
        return str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ccpn) && fdbq.f(this.a, ((ccpn) obj).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        aubq aubqVar = this.a;
        if (aubqVar == null) {
            return 0;
        }
        return aubqVar.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "MsisdnMlsIdentity(selfChatEndpoint=" + this.a + ")";
    }
}
