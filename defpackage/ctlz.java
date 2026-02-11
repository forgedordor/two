package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ctlz {
    public final fdae a;
    public final fdae b;
    private final cueh c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ctlz() {
        this(null, 7);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean a() {
        return this.c.d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ctlz)) {
            return false;
        }
        ctlz ctlzVar = (ctlz) obj;
        return this.c == ctlzVar.c && fdbq.f(this.a, ctlzVar.a) && fdbq.f(this.b, ctlzVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (((this.c.hashCode() * 31) + this.a.hashCode()) * 31) + this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "CreateGroupUiData(selectionMode=" + this.c + ", onRenderCreateGroupButton=" + this.a + ", onCreateGroupButton=" + this.b + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ctlz(cueh cuehVar, fdae fdaeVar, fdae fdaeVar2) {
        cuehVar.getClass();
        this.c = cuehVar;
        this.a = fdaeVar;
        this.b = fdaeVar2;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0010: CONSTRUCTOR 
      (wrap:cueh:?: TERNARY null = ((wrap:int:0x0000: ARITH (r3v0 int) & (1 int) A[WRAPPED]) != (0 int)) ? (wrap:cueh:0x0004: SGET  A[WRAPPED] (LINE:3) cueh.c cueh) : (r2v0 cueh))
      (wrap:fdae:0x0008: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: ctlx.<init>():void type: CONSTRUCTOR)
      (wrap:fdae:0x000d: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: ctly.<init>():void type: CONSTRUCTOR)
     A[MD:(cueh, fdae, fdae):void (m)] (LINE:3) call: ctlz.<init>(cueh, fdae, fdae):void type: THIS */
    public /* synthetic */ ctlz(cueh cuehVar, int i) {
        this((i & 1) != 0 ? cueh.c : cuehVar, new fdae() { // from class: ctlx
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return fctx.a;
            }
        }, new fdae() { // from class: ctly
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return fctx.a;
            }
        });
    }
}
