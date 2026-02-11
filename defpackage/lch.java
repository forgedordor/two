package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final /* synthetic */ class lch implements lci {
    public final /* synthetic */ lci a;
    public final /* synthetic */ lci b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ lch(lci lciVar, lci lciVar2) {
        this.a = lciVar;
        this.b = lciVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lci
    public final /* synthetic */ lci a(lci lciVar) {
        return new lch(this, lciVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lci
    public final boolean b(Object obj) {
        return this.a.b(obj) || this.b.b(obj);
    }
}
