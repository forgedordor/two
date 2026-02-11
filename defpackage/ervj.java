package defpackage;

import java.security.KeyFactory;
import java.security.Provider;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ervj implements ervo {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ervo
    public final /* bridge */ /* synthetic */ Object a(String str, Provider provider) {
        return provider == null ? KeyFactory.getInstance(str) : KeyFactory.getInstance(str, provider);
    }
}
