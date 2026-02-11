package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class batm extends RuntimeException {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public batm(String str) {
        super(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public batm(Throwable th) {
        super("Failed to create an attachment", th);
    }
}
