package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class ygs {
    public final aprn a;
    public final aqkb b;
    private final fcsu c;
    private final aptj d;
    private final fcsu e;
    private final fcsu f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ygs(fcsu fcsuVar, aptj aptjVar, aprn aprnVar, aqkb aqkbVar, fcsu fcsuVar2, fcsu fcsuVar3) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        this.c = fcsuVar;
        this.d = aptjVar;
        this.a = aprnVar;
        this.b = aqkbVar;
        this.e = fcsuVar2;
        this.f = fcsuVar3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0026, code lost:
    
        if (r0.b("mapi_conversation_id") == null) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final fdpl a() {
        if (this.d.a()) {
            if (this.a.a()) {
                lwn lwnVar = (lwn) ((eyig) this.f).a;
                if (lwnVar.b("open_conversation2_arguments") == null) {
                }
            }
            Object objB = this.c.b();
            objB.getClass();
            return new fdua((fdpl) objB, ((cpfu) this.e.b()).b, new ygr(this, null));
        }
        return new auxs(new fdae() { // from class: ygq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return false;
            }
        });
    }
}
