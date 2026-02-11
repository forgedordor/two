package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fddg {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final int a(int i) {
        return 31 - Integer.numberOfLeadingZeros(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final int b(int i, int i2) {
        return (i >>> (32 - i2)) & ((-i2) >> 31);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final String c(Object obj, Object obj2) {
        return a.j(obj2, obj, "Random range is empty: [", ", ", ").");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final fddf d(long j) {
        return new fddh((int) j, (int) (j >> 32));
    }
}
