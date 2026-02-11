package defpackage;

import java.security.Provider;
import java.security.Signature;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class ffki implements ffjx {
    final /* synthetic */ Provider a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ffki(Provider provider) {
        this.a = provider;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ffjx
    public final Signature a(String str) {
        Provider provider = this.a;
        return provider != null ? Signature.getInstance(str, provider) : Signature.getInstance(str);
    }
}
