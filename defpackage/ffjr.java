package defpackage;

import java.security.cert.CertificateException;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class ffjr extends CertificateException {
    private final Throwable a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ffjr(String str, Throwable th) {
        super(str);
        this.a = th;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.a;
    }
}
