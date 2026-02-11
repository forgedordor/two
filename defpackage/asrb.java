package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class asrb extends IllegalArgumentException {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public asrb(String str) {
        super(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static asrb a(String str, Throwable th) {
        return new asrb(String.format("%s cannot be converted into a ChatEndpoint.", str), th);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private asrb(String str, Throwable th) {
        super(str, th);
    }
}
