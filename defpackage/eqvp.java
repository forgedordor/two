package defpackage;

import java.security.GeneralSecurityException;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eqvp extends eqtd {
    public final eqvs a;
    public final erwn b;
    public final Integer c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private eqvp(eqvs eqvsVar, erwn erwnVar, Integer num) {
        this.a = eqvsVar;
        this.b = erwnVar;
        this.c = num;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eqvp d(eqvs eqvsVar, Integer num) throws GeneralSecurityException {
        erwn erwnVarB;
        eqvr eqvrVar = eqvsVar.a;
        if (eqvrVar == eqvr.b) {
            if (num != null) {
                throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
            }
            erwnVarB = erfc.a;
        } else {
            if (eqvrVar != eqvr.a) {
                throw new GeneralSecurityException("Unknown Variant: ".concat(eqvrVar.c));
            }
            if (num == null) {
                throw new GeneralSecurityException("For given Variant TINK the value of idRequirement must be non-null");
            }
            erwnVarB = erfc.b(num.intValue());
        }
        return new eqvp(eqvsVar, erwnVarB, num);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eqtd, defpackage.eqsg
    public final /* synthetic */ eqst a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eqsg
    public final Integer b() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eqtd
    public final erwn c() {
        return this.b;
    }
}
