package defpackage;

import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class erci {
    private final String a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public erci(String str) {
        this.a = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final byte[] f(byte[] bArr, byte[] bArr2, int i) throws IllegalStateException, GeneralSecurityException {
        ervg ervgVar = ervg.b;
        String str = this.a;
        Mac mac = (Mac) ervgVar.a(str);
        if (i > mac.getMacLength() * 255) {
            throw new GeneralSecurityException("size too large");
        }
        byte[] bArr3 = new byte[i];
        mac.init(new SecretKeySpec(bArr, str));
        byte[] bArrDoFinal = new byte[0];
        int i2 = 1;
        int i3 = 0;
        while (true) {
            mac.update(bArrDoFinal);
            mac.update(bArr2);
            mac.update((byte) i2);
            bArrDoFinal = mac.doFinal();
            int length = bArrDoFinal.length;
            int i4 = i3 + length;
            if (i4 >= i) {
                System.arraycopy(bArrDoFinal, 0, bArr3, i3, i - i3);
                return bArr3;
            }
            System.arraycopy(bArrDoFinal, 0, bArr3, i3, length);
            i2++;
            i3 = i4;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final byte[] g(byte[] bArr, byte[] bArr2) throws InvalidKeyException {
        ervg ervgVar = ervg.b;
        String str = this.a;
        Mac mac = (Mac) ervgVar.a(str);
        if (bArr2 == null || bArr2.length == 0) {
            mac.init(new SecretKeySpec(new byte[mac.getMacLength()], str));
        } else {
            mac.init(new SecretKeySpec(bArr2, str));
        }
        return mac.doFinal(bArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final int a() {
        return Mac.getInstance(this.a).getMacLength();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final byte[] b() throws GeneralSecurityException {
        char c;
        String str = this.a;
        int iHashCode = str.hashCode();
        if (iHashCode != 984523022) {
            if (iHashCode != 984524074) {
                c = (iHashCode == 984525777 && str.equals("HmacSha512")) ? (char) 2 : (char) 65535;
            } else if (str.equals("HmacSha384")) {
                c = 1;
            }
        } else if (str.equals("HmacSha256")) {
            c = 0;
        }
        if (c == 0) {
            return ercv.f;
        }
        if (c == 1) {
            return ercv.g;
        }
        if (c == 2) {
            return ercv.h;
        }
        throw new GeneralSecurityException("Could not determine HPKE KDF ID");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final byte[] c(byte[] bArr, byte[] bArr2, String str, byte[] bArr3, int i) {
        return f(bArr, ercv.e(str, bArr2, bArr3, i), i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final byte[] d(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return g(ercv.d(str, bArr2, bArr3), bArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final byte[] e(byte[] bArr, byte[] bArr2, byte[] bArr3, int i) {
        return f(g(ercv.d("eae_prk", bArr, bArr3), null), ercv.e("shared_secret", bArr2, bArr3, i), i);
    }
}
