package defpackage;

import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class ffrv extends ffsl {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ffsl
    public final ffiz a(SubjectPublicKeyInfo subjectPublicKeyInfo) {
        byte[] bArrN = subjectPublicKeyInfo.b.n();
        return new ffox(ffsq.A(subjectPublicKeyInfo.a.a), ffwk.g(bArrN, 1, bArrN.length));
    }
}
