package defpackage;

import com.google.android.gms.auth.UserRecoverableAuthException;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class edgi {
    private final eddp a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public edgi(eddp eddpVar) {
        this.a = eddpVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean b(Throwable th) {
        return (th instanceof UserRecoverableAuthException) || (th instanceof dbmz);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final edhe a(Throwable th) {
        return !this.a.a() ? edhe.OFFLINE : b(th) ? edhe.RETRYABLE : edhe.NON_RETRYABLE;
    }
}
