package defpackage;

import java.security.MessageDigest;

/* compiled from: PG */
/* loaded from: classes4.dex */
public abstract class dyvv implements res {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dyvv c(Object obj, dxxk dxxkVar) {
        return new dyvm(dyvl.g(obj, dxxkVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.res
    public final void a(MessageDigest messageDigest) {
        messageDigest.update(b().toString().getBytes(a));
    }

    public abstract dyvl b();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "dyvv:" + super.toString();
    }
}
