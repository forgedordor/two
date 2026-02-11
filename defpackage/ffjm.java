package defpackage;

import org.bouncycastle.asn1.ASN1IA5String;
import org.bouncycastle.asn1.DERIA5String;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ffjm extends DERIA5String {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ffjm(ASN1IA5String aSN1IA5String) {
        super(aSN1IA5String.e());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.bouncycastle.asn1.ASN1IA5String
    public final String toString() {
        return "VerisignCzagExtension: ".concat(e());
    }
}
