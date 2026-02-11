package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cnxw extends Exception {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cnxw(String str, Throwable th) {
        super("A delay was requested while running processBatch. Reason: ".concat(str), th);
    }
}
