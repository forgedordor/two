package defpackage;

import java.security.cert.CRLException;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class ffjt extends CRLException {
    final Throwable a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ffjt(Throwable th) {
        super("Exception reading IssuingDistributionPoint");
        this.a = th;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.a;
    }
}
