package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ejyb {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void a(boolean z) {
        if (!z) {
            throw new ejyc();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void b(boolean z, String str, Object obj) {
        if (!z) {
            throw new ejyc(ejxq.a(str, obj));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void c(boolean z, String str, Object... objArr) {
        if (!z) {
            throw new ejyc(ejxq.a(str, objArr));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void d(boolean z, int i, int i2) {
        if (!z) {
            throw new ejyc(ejxq.a("Require minMessagesToUpdatePerBatch <= maxMessagesToUpdatePerBatch, but found %s > %s.", Integer.valueOf(i), Integer.valueOf(i2)));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void e(Object obj) {
        Object[] objArr = new Object[0];
        if (obj == null) {
            throw new ejyc(ejxq.a("expected a non-null reference", objArr));
        }
    }
}
