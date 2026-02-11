package defpackage;

import java.security.GeneralSecurityException;
import java.util.Arrays;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eror extends erqu {
    public final erox a;
    public final erwp b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private eror(erox eroxVar, erwp erwpVar) {
        this.a = eroxVar;
        this.b = erwpVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eror f(erox eroxVar, erwp erwpVar) throws GeneralSecurityException {
        if (erwpVar.a() == 32) {
            if (Arrays.equals(eroxVar.b.c(), erds.j(erds.i(erwpVar.d())))) {
                return new eror(eroxVar, erwpVar);
            }
            throw new GeneralSecurityException("Ed25519 keys mismatch");
        }
        throw new GeneralSecurityException("Ed25519 key must be constructed with key of length 32 bytes, not " + erwpVar.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.erqu, defpackage.eqsu
    public final /* synthetic */ eqsg c() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: a()Leqst; */
    @Override // defpackage.erqu, defpackage.eqsg
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public final eroq a() {
        return this.a.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.erqu
    public final /* synthetic */ erqv e() {
        return this.a;
    }
}
