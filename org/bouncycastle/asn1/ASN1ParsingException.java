package org.bouncycastle.asn1;

/* compiled from: PG */
/* loaded from: classes6.dex */
public class ASN1ParsingException extends IllegalStateException {
    private Throwable a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ASN1ParsingException(String str) {
        super(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ASN1ParsingException(String str, Throwable th) {
        super(str);
        this.a = th;
    }
}
