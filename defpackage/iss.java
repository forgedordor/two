package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class iss implements icq {
    public fdap a;
    public boolean b;
    public final isl c = new isr(this);
    private itc d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ics
    public final /* synthetic */ ics a(ics icsVar) {
        return icn.a(this, icsVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ics
    public final /* synthetic */ Object b(Object obj, fdat fdatVar) {
        return icp.a(this, obj, fdatVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ics
    public final /* synthetic */ boolean c(fdap fdapVar) {
        return icp.b(this, fdapVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final fdap d() {
        fdap fdapVar = this.a;
        if (fdapVar != null) {
            return fdapVar;
        }
        fdbq.c("onTouchEvent");
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(itc itcVar) {
        itc itcVar2 = this.d;
        if (itcVar2 != null) {
            itcVar2.a = null;
        }
        this.d = itcVar;
        if (itcVar != null) {
            itcVar.a = this;
        }
    }
}
