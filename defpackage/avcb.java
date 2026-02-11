package defpackage;

import android.os.DeadObjectException;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class avcb {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean a(Throwable th) {
        if (b(th)) {
            return true;
        }
        Throwable cause = th.getCause();
        return cause != null && b(cause);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final boolean b(Throwable th) {
        return (th instanceof DeadObjectException) || (th instanceof egrl) || (th instanceof egrj);
    }
}
