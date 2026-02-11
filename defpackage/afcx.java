package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class afcx {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dqxe a(boolean z) {
        return new dqxl("CAST(IFNULL($V, 0) AS INT) = $V", new Object[]{adty.c.d, Integer.valueOf(d(z))});
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static dqxe b(boolean z) {
        return new dqxl("CAST(IFNULL($V, 0) AS INT) > $V", new Object[]{adty.c.d, Integer.valueOf(d(z))});
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dqxe c(boolean z) {
        return new dqxl("CAST(IFNULL($V, 0) AS INT) < $V", new Object[]{adty.c.d, Integer.valueOf(d(z))});
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int d(boolean z) {
        return z ? 1 : 0;
    }
}
