package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class dbgd extends Exception {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dbgd(String str) {
        super(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public dbgd(Throwable th) {
        super("Failed to make IPC to Fi app", th);
    }
}
