package defpackage;

import java.security.GeneralSecurityException;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class erbo implements eqsf {
    private final erbn a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public erbo(erbn erbnVar) {
        this.a = erbnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eqsf
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        eqsf eqsfVar = this.a.a;
        if (eqsfVar == null) {
            throw new GeneralSecurityException("keyset without primary key");
        }
        byte[] bArrA = eqsfVar.a(bArr, bArr2);
        int length = bArr.length;
        return bArrA;
    }
}
