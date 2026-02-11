package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dpme implements dplt, dpor, dplz {
    public final dfw a;
    public final fdae b;
    public final dap c;
    public final dar d;
    private final long f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dpme(long j, dfw dfwVar, fdae fdaeVar) {
        this.f = j;
        this.a = dfwVar;
        this.b = fdaeVar;
        icc iccVar = ibw.m;
        this.c = dpop.a(iccVar);
        this.d = dpop.b(iccVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dplt
    public final long a() {
        return this.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dplz
    public final boolean b() {
        throw null;
    }
}
