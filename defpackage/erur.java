package defpackage;

import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.security.interfaces.ECPrivateKey;
import java.security.spec.EllipticCurve;
import java.util.Arrays;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class erur implements eqse {
    private final ECPrivateKey a;
    private final erut b;
    private final String c;
    private final byte[] d;
    private final eruz e;
    private final erbz f;
    private final byte[] g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private erur(ECPrivateKey eCPrivateKey, byte[] bArr, String str, eruz eruzVar, erbz erbzVar, byte[] bArr2) {
        this.a = eCPrivateKey;
        this.b = new erut(eCPrivateKey);
        this.d = bArr;
        this.c = str;
        this.e = eruzVar;
        this.f = erbzVar;
        this.g = bArr2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eqse b(eral eralVar) throws NoSuchAlgorithmException {
        ECPrivateKey eCPrivateKeyD = erva.d((erux) erus.a.a(eralVar.a().b), erdk.a(eralVar.b.a));
        byte[] bArrC = new byte[0];
        if (eralVar.a().g != null) {
            bArrC = eralVar.a().g.c();
        }
        return new erur(eCPrivateKeyD, bArrC, erus.c(eralVar.a().c), (eruz) erus.b.a(eralVar.a().d), erca.a(eralVar.a()), eralVar.g().c());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005d  */
    @Override // defpackage.eqse
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int i;
        int i2;
        byte[] bArr3 = this.g;
        if (!ergh.e(bArr3, bArr)) {
            throw new GeneralSecurityException("Invalid ciphertext (output prefix mismatch)");
        }
        EllipticCurve curve = this.a.getParams().getCurve();
        eruz eruzVar = this.e;
        int iA = erva.a(curve);
        int iOrdinal = eruzVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    throw new GeneralSecurityException("unknown EC point format");
                }
                i = iA + iA;
            }
            int length = bArr3.length;
            i2 = i + length;
            if (bArr.length >= i2) {
                throw new GeneralSecurityException("ciphertext too short");
            }
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, length, i2);
            erut erutVar = this.b;
            String str = this.c;
            byte[] bArr4 = this.d;
            erbz erbzVar = this.f;
            int iA2 = erbzVar.a();
            ECPrivateKey eCPrivateKey = erutVar.a;
            return erbzVar.b(ervr.a(bArrCopyOfRange, erva.i(eCPrivateKey, erva.f(eCPrivateKey.getParams(), eruzVar, bArrCopyOfRange)), str, bArr4, bArr2, iA2), bArr, i2);
        }
        iA += iA;
        i = iA + 1;
        int length2 = bArr3.length;
        i2 = i + length2;
        if (bArr.length >= i2) {
        }
    }
}
