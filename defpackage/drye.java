package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class drye extends Exception {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public drye(String str, String str2) {
        this(str, str2, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public drye(String str, String str2, Throwable th) {
        super(a.q(str2, str, ": "), th);
    }
}
