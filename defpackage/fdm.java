package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final /* synthetic */ class fdm implements fdae {
    public final /* synthetic */ fdr a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [fdb.invoke(java.lang.Object):java.lang.Object] */
    public /* synthetic */ fdm(fdr fdrVar) {
        this.a = fdrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdae
    public final Object invoke() {
        fdr fdrVar = this.a;
        juo juoVar = fdrVar.b;
        jyi jyiVarA = fdrVar.a();
        return Boolean.valueOf(fdbq.f(juoVar, jyiVarA != null ? jyiVarA.a.a : null));
    }
}
