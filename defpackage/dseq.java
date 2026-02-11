package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dseq implements dsea {
    private final dsbr a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dseq(dsbr dsbrVar) {
        this.a = dsbrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dsea
    public final dsdz a() {
        return dsdz.MINOR_FILTER;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ejug
    public final /* bridge */ /* synthetic */ boolean b(Object obj, Object obj2) {
        dsec dsecVar = (dsec) obj2;
        if (!fbby.a.get().c()) {
            return true;
        }
        this.a.c(dsecVar.a(), "Promotion blocked: Minor account on device", new Object[0]);
        return false;
    }
}
