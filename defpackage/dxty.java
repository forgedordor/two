package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dxty extends Exception {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dxty() {
        super("Failed to get ContentProviderClient for accounts from GmsCore");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public dxty(Throwable th) {
        super("Error getting accounts via GmsCore", th);
    }
}
