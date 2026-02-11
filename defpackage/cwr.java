package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class cwr implements hnx {
    final /* synthetic */ iac a;
    final /* synthetic */ Object b;
    final /* synthetic */ cxg c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cwr(iac iacVar, Object obj, cxg cxgVar) {
        this.a = iacVar;
        this.b = obj;
        this.c = cxgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hnx
    public final void a() {
        iac iacVar = this.a;
        Object obj = this.b;
        iacVar.remove(obj);
        this.c.d.b(obj);
    }
}
