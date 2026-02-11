package defpackage;

import java.security.Signature;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class ffjz implements ffjx {
    final /* synthetic */ ffkc a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ffjz(ffkc ffkcVar) {
        this.a = ffkcVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ffjx
    public final Signature a(String str) {
        try {
            return this.a.e.a(str);
        } catch (Exception unused) {
            return Signature.getInstance(str);
        }
    }
}
