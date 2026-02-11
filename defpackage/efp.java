package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class efp extends efo {
    public boolean a = true;
    public int b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public efp(int i) {
        this.b = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.efo
    public final boolean a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.efo, defpackage.jcd
    public final int f(ivu ivuVar, ivt ivtVar, int i) {
        return this.b == 1 ? ivtVar.d(i) : ivtVar.b(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.efo, defpackage.jcd
    public final int h(ivu ivuVar, ivt ivtVar, int i) {
        return this.b == 1 ? ivtVar.d(i) : ivtVar.b(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.efo
    public final long i(ixk ixkVar, long j) {
        int iD = this.b == 1 ? ixkVar.d(kil.a(j)) : ixkVar.b(kil.a(j));
        if (iD < 0) {
            iD = 0;
        }
        return kik.d(iD);
    }
}
