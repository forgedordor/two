package defpackage;

import java.security.Signature;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class ffkg implements ffjx {
    final /* synthetic */ ffkj a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ffkg(ffkj ffkjVar) {
        this.a = ffkjVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ffjx
    public final Signature a(String str) {
        try {
            return this.a.f.a(str);
        } catch (Exception unused) {
            return Signature.getInstance(str);
        }
    }
}
