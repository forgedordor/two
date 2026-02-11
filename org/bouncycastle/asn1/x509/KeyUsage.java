package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.ASN1BitString;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;

/* compiled from: PG */
/* loaded from: classes6.dex */
public class KeyUsage extends ASN1Object {
    private final ASN1BitString a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public KeyUsage(ASN1BitString aSN1BitString) {
        this.a = aSN1BitString;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.bouncycastle.asn1.ASN1Object, org.bouncycastle.asn1.ASN1Encodable
    public final ASN1Primitive p() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        byte[] bArrM = this.a.m();
        if (bArrM.length == 1) {
            return "KeyUsage: 0x".concat(String.valueOf(Integer.toHexString(bArrM[0] & 255)));
        }
        int i = bArrM[1] & 255;
        return "KeyUsage: 0x".concat(String.valueOf(Integer.toHexString((bArrM[0] & 255) | (i << 8))));
    }
}
