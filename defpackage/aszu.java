package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class aszu {
    private static final eksp a = eksp.c("BugleRcsCapabilities");
    private final cogw b;
    private final aszw c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aszu(cogw cogwVar, aszw aszwVar) {
        this.b = cogwVar;
        this.c = aszwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean a(asts astsVar) {
        boolean zIsAfter = astsVar.b().plus(astsVar.c() ? this.c.b() : this.c.a()).isAfter(this.b.f());
        ((eksl) a.n().h("com/google/android/apps/messaging/shared/chatapi/capabilities/provider/validity/RcsCapabilitiesValidityChecker", "areCapabilitiesValid", 44, "RcsCapabilitiesValidityChecker.java")).G("RcsCapabilitiesValidityChecker: areCapabilitiesValid: %s for capabilities %s", zIsAfter, astsVar);
        return zIsAfter;
    }
}
