package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class devm extends Exception {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public devm() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public devm(String str) {
        super(str);
    }

    public devm(Throwable th) {
        super("ContentProvider query failed", th);
    }
}
