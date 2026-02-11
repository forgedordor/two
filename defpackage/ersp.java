package defpackage;

import java.security.GeneralSecurityException;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ersp extends ertn {
    public final ersx a;
    public final erwp b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private ersp(ersx ersxVar, erwp erwpVar) {
        this.a = ersxVar;
        this.b = erwpVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ersp c(ersx ersxVar, erwp erwpVar) throws GeneralSecurityException {
        if (ersxVar.d() == erwpVar.a()) {
            return new ersp(ersxVar, erwpVar);
        }
        throw new GeneralSecurityException("Key size mismatch");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ertn, defpackage.eqsg
    public final /* synthetic */ eqst a() {
        return this.a;
    }
}
