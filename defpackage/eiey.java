package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eiey extends eiez implements eiex {
    public static final eiez a = new eiey(null, new cvw(0)).f();
    static final eiez b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: eiex */
    /* JADX WARN: Multi-variable type inference failed */
    static {
        eiex eiexVarB = eiez.b();
        eiexVarB.a(eiez.c, true);
        b = ((eiez) eiexVarB).f();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eiey(eiez eiezVar, cvw cvwVar) {
        super(eiezVar, cvwVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eiex
    public final void a(eiew eiewVar, Object obj) {
        ejwl.m(!this.e, "Can't mutate after handing to trace");
        obj.getClass();
        ejwl.m(!h(eiewVar), "Key already present");
        this.d.put(eiewVar, obj);
    }
}
