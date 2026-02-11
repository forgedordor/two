package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cbwn implements ccuq {
    public final cbvk a;
    private final dqsn b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cbwn(dqsn dqsnVar, cbvk cbvkVar) {
        this.b = dqsnVar;
        this.a = cbvkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ccuq
    public final Object a(String str, final fdap fdapVar) {
        return this.b.c("TransactionalMls::run::".concat(str), new ejxr() { // from class: cbwl
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return fdapVar.invoke(this.a);
            }
        });
    }
}
