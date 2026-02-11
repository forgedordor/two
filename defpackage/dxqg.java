package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dxqg extends Exception {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dxqg() {
        super("Failed to access GNP API");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public dxqg(Throwable th) {
        super("Failed to parse the response returned from GNP API", th);
    }
}
