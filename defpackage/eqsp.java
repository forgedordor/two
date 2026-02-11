package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eqsp {
    private final ermi a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private eqsp(ermi ermiVar) {
        this.a = ermiVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eqsp b(eqso eqsoVar) {
        return new eqsp((ermi) eqsoVar.a.toBuilder());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized eqso a() {
        return eqso.d((erml) this.a.build());
    }
}
