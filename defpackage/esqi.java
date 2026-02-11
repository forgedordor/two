package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class esqi extends Exception {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public esqi() {
        super("Failed to get a Native provider. Rejecting JavaCronetEngine fallback.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public esqi(Throwable th) {
        super("Failed to get a Native provider", th);
    }
}
