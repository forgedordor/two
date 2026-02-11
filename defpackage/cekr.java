package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public abstract class cekr {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected cekr() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static cekr c(evqs evqsVar, long j) {
        if (evqsVar == null) {
            evqsVar = evqs.b;
        }
        return new cedr(evqsVar, j);
    }

    public abstract long a();

    public abstract evqs b();
}
