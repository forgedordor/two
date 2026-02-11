package defpackage;

import java.security.Provider;
import java.security.Signature;
import java.security.cert.CertificateFactory;

/* compiled from: PG */
/* loaded from: classes6.dex */
public class ffkv {
    protected final Provider a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ffkv(Provider provider) {
        this.a = provider;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Signature a(String str) {
        return Signature.getInstance(str, this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final CertificateFactory b() {
        return CertificateFactory.getInstance("X.509", this.a);
    }
}
