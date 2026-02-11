package defpackage;

import java.security.GeneralSecurityException;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ersi extends ertn {
    public final erso a;
    public final erwp b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private ersi(erso ersoVar, erwp erwpVar) {
        this.a = ersoVar;
        this.b = erwpVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ersi c(erso ersoVar, erwp erwpVar) throws GeneralSecurityException {
        if (ersoVar.e() == erwpVar.a()) {
            return new ersi(ersoVar, erwpVar);
        }
        throw new GeneralSecurityException("Key size mismatch");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ertn, defpackage.eqsg
    public final /* synthetic */ eqst a() {
        return this.a;
    }
}
