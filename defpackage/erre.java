package defpackage;

import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.Signature;
import java.security.interfaces.ECPublicKey;
import java.security.spec.EllipticCurve;
import java.util.Arrays;
import java.util.HashMap;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class erre implements eqsw {
    public static final byte[] a = new byte[0];
    public static final byte[] b = {0};
    public static final erdy c;
    public static final erdy d;
    public static final erdy e;
    private final ECPublicKey f;
    private final String g;
    private final eruy h;
    private final byte[] i;
    private final byte[] j;
    private final Provider k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        erdx.b(ervp.SHA256, erod.a, map, map2);
        erdx.b(ervp.SHA384, erod.b, map, map2);
        erdx.b(ervp.SHA512, erod.c, map, map2);
        c = erdx.a(map, map2);
        HashMap map3 = new HashMap();
        HashMap map4 = new HashMap();
        erdx.b(eruy.IEEE_P1363, eroe.a, map3, map4);
        erdx.b(eruy.DER, eroe.b, map3, map4);
        d = erdx.a(map3, map4);
        HashMap map5 = new HashMap();
        HashMap map6 = new HashMap();
        erdx.b(erux.NIST_P256, eroc.a, map5, map6);
        erdx.b(erux.NIST_P384, eroc.b, map5, map6);
        erdx.b(erux.NIST_P521, eroc.c, map5, map6);
        e = erdx.a(map5, map6);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public erre(ECPublicKey eCPublicKey, ervp ervpVar, eruy eruyVar, byte[] bArr, byte[] bArr2, Provider provider) throws GeneralSecurityException {
        if (!eqza.a(2)) {
            throw new GeneralSecurityException("Can not use ECDSA in FIPS-mode, as BoringCrypto is not available.");
        }
        this.g = erwj.b(ervpVar);
        this.f = eCPublicKey;
        this.h = eruyVar;
        this.i = bArr;
        this.j = bArr2;
        this.k = provider;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x011c A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        byte b2;
        int i6;
        byte b3;
        Signature signature;
        byte[] bArr3;
        byte[] bArr4;
        int i7;
        if (this.h == eruy.IEEE_P1363) {
            EllipticCurve curve = this.f.getParams().getCurve();
            int length = bArr.length;
            int iA = erva.a(curve);
            if (length != iA + iA) {
                throw new GeneralSecurityException("Invalid signature");
            }
            if ((length & 1) != 0 || length == 0 || length > 132) {
                throw new GeneralSecurityException("Invalid IEEE_P1363 encoding");
            }
            int i8 = length >> 1;
            byte[] bArrL = erva.l(Arrays.copyOf(bArr, i8));
            byte[] bArrL2 = erva.l(Arrays.copyOfRange(bArr, i8, length));
            int length2 = bArrL.length;
            int length3 = bArrL2.length;
            int i9 = length2 + 4 + length3;
            if (i9 >= 128) {
                bArr4 = new byte[i9 + 3];
                bArr4[0] = 48;
                bArr4[1] = -127;
                bArr4[2] = (byte) i9;
                i7 = 3;
            } else {
                bArr4 = new byte[i9 + 2];
                bArr4[0] = 48;
                bArr4[1] = (byte) i9;
                i7 = 2;
            }
            int i10 = i7 + 1;
            bArr4[i7] = 2;
            int i11 = i7 + 2;
            bArr4[i10] = (byte) length2;
            System.arraycopy(bArrL, 0, bArr4, i11, length2);
            int i12 = i11 + length2;
            bArr4[i12] = 2;
            bArr4[i12 + 1] = (byte) length3;
            System.arraycopy(bArrL2, 0, bArr4, i12 + 2, length3);
            bArr = bArr4;
        }
        int length4 = bArr.length;
        if (length4 >= 8 && bArr[0] == 48) {
            int i13 = bArr[1] & 255;
            if (i13 == 129) {
                i13 = bArr[2] & 255;
                if (i13 >= 128) {
                    i = 2;
                    if (i13 == (length4 - 1) - i && bArr[i + 1] == 2 && (i5 = (i4 = (i3 = i + 3) + (i2 = bArr[i + 2] & 255)) + 1) < length4 && i2 != 0) {
                        b2 = bArr[i3];
                        if ((b2 & 255) < 128 && ((i2 <= 1 || b2 != 0 || (bArr[i + 4] & 255) >= 128) && bArr[i4] == 2)) {
                            i6 = bArr[i5] & 255;
                            if (i4 + 2 + i6 == length4 && i6 != 0) {
                                b3 = bArr[i + 5 + i2];
                                if ((b3 & 255) < 128 && (i6 <= 1 || b3 != 0 || (bArr[i + 6 + i2] & 255) >= 128)) {
                                    String str = this.g;
                                    Provider provider = this.k;
                                    signature = provider == null ? Signature.getInstance(str, provider) : (Signature) ervg.c.a(str);
                                    signature.initVerify(this.f);
                                    signature.update(bArr2);
                                    bArr3 = this.j;
                                    if (bArr3.length > 0) {
                                        signature.update(bArr3);
                                    }
                                    try {
                                        if (signature.verify(bArr)) {
                                            return;
                                        }
                                    } catch (RuntimeException unused) {
                                    }
                                    throw new GeneralSecurityException("Invalid signature");
                                }
                            }
                        }
                    }
                }
            } else if (i13 != 128 && i13 <= 129) {
                i = 1;
                if (i13 == (length4 - 1) - i) {
                    b2 = bArr[i3];
                    if ((b2 & 255) < 128) {
                        i6 = bArr[i5] & 255;
                        if (i4 + 2 + i6 == length4) {
                            b3 = bArr[i + 5 + i2];
                            if ((b3 & 255) < 128) {
                                String str2 = this.g;
                                Provider provider2 = this.k;
                                if (provider2 == null) {
                                }
                                signature.initVerify(this.f);
                                signature.update(bArr2);
                                bArr3 = this.j;
                                if (bArr3.length > 0) {
                                }
                                if (signature.verify(bArr)) {
                                }
                                throw new GeneralSecurityException("Invalid signature");
                            }
                        }
                    }
                }
            }
        }
        throw new GeneralSecurityException("Invalid signature");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eqsw
    public final void a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.i;
        int length = bArr3.length;
        if (length == 0) {
            b(bArr, bArr2);
        } else {
            if (!ergh.e(bArr3, bArr)) {
                throw new GeneralSecurityException("Invalid signature (output prefix mismatch)");
            }
            b(Arrays.copyOfRange(bArr, length, bArr.length), bArr2);
        }
    }
}
