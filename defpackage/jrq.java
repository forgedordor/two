package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class jrq extends icr implements jfy {
    public boolean a;
    public fdap b;
    private final boolean c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public jrq(boolean z, boolean z2, fdap fdapVar) {
        this.a = z;
        this.c = z2;
        this.b = fdapVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jfy
    public final boolean dP() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jfy
    public final void dQ(jto jtoVar) {
        this.b.invoke(jtoVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jfy
    public final boolean u() {
        return this.a;
    }
}
