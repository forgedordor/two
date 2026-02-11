package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dpmc implements dplt, dpor, dplz {
    public final dfw a;
    public final dap b;
    public final dar c;
    private final long d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dpmc(long j, dfw dfwVar) {
        this.d = j;
        this.a = dfwVar;
        icc iccVar = ibw.o;
        this.b = dpop.a(iccVar);
        this.c = dpop.b(iccVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dplt
    public final long a() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dplz
    public final boolean b() {
        throw null;
    }
}
