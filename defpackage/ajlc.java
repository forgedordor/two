package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ajlc implements fcsu {
    private final fcsu a;
    private final fcsu b;
    private final eygg c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ajlc(fcsu fcsuVar, final fcsu fcsuVar2) {
        this.a = fcsuVar;
        this.b = fcsuVar2;
        fcsuVar2.getClass();
        final ejxr ejxrVarA = ejxx.a(new ejxr() { // from class: ajla
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return fcsuVar2.b();
            }
        });
        ejxrVarA.getClass();
        this.c = new eygg() { // from class: ajlb
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eygg
            public final Object b() {
                return ejxrVarA.get();
            }
        };
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcsu
    public final Object b() {
        return ((Boolean) this.a.b()).booleanValue() ? this.c.b() : this.b.b();
    }
}
