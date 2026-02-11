package defpackage;

import java.security.MessageDigest;
import java.security.Provider;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ervm implements ervo {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ervo
    public final /* bridge */ /* synthetic */ Object a(String str, Provider provider) {
        return provider == null ? MessageDigest.getInstance(str) : MessageDigest.getInstance(str, provider);
    }
}
