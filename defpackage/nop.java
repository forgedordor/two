package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public class nop implements noq {
    private final long a;
    private final noo b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public nop(long j) {
        this(j, 0L);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.noq
    public final noo b(long j) {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.noq
    public final long w() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.noq
    public final boolean y() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public nop(long j, long j2) {
        this.a = j;
        nor norVar = j2 == 0 ? nor.a : new nor(0L, j2);
        this.b = new noo(norVar, norVar);
    }
}
