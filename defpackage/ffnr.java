package defpackage;

import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DEROctetString;
import org.bouncycastle.asn1.DERSequence;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ffnr extends ASN1Object {
    private final byte[] a;
    private final byte[] b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private ffnr(ASN1Sequence aSN1Sequence) {
        if (!ASN1Integer.m(aSN1Sequence.h(0)).o(0)) {
            throw new IllegalArgumentException("unknown version of sequence");
        }
        this.a = ffwk.c(DEROctetString.f(aSN1Sequence.h(1)).c);
        this.b = ffwk.c(DEROctetString.f(aSN1Sequence.h(2)).c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ffnr a(Object obj) {
        if (obj != null) {
            return new ffnr(ASN1Sequence.j(obj));
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final byte[] b() {
        return ffwk.c(this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final byte[] c() {
        return ffwk.c(this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.bouncycastle.asn1.ASN1Object, org.bouncycastle.asn1.ASN1Encodable
    public final ASN1Primitive p() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector();
        aSN1EncodableVector.b(new ASN1Integer(0L));
        aSN1EncodableVector.b(new DEROctetString(this.a));
        aSN1EncodableVector.b(new DEROctetString(this.b));
        return new DERSequence(aSN1EncodableVector);
    }

    public ffnr(byte[] bArr, byte[] bArr2) {
        this.a = ffwk.c(bArr);
        this.b = ffwk.c(bArr2);
    }
}
