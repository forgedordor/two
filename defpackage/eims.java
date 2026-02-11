package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eims {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static long a(long j, long j2) {
        long j3 = (j ^ j2) & Long.MAX_VALUE;
        if (j3 == 0) {
            return 1L;
        }
        return j3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static long b(eiii eiiiVar) {
        return a(eiiiVar.c, eiiiVar.d);
    }
}
