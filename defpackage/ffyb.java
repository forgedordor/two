package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ffyb extends RuntimeException {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ffyb(String str, Throwable th) {
        super("Native stack trace:" + System.lineSeparator() + str, th);
    }
}
