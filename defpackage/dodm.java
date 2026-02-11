package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dodm implements dpxp {
    public final fduf a;
    public final boolean b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dodm() {
        this((fduf) null, 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dodm)) {
            return false;
        }
        dodm dodmVar = (dodm) obj;
        return fdbq.f(this.a, dodmVar.a) && this.b == dodmVar.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a.hashCode() * 31) + (true != this.b ? 1237 : 1231);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "MagicComposeConfiguration(uiState=" + this.a + ", useParentTheme=" + this.b + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public dodm(fduf fdufVar, boolean z) {
        fdufVar.getClass();
        this.a = fdufVar;
        this.b = z;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x000f: CONSTRUCTOR 
      (wrap:fduf:?: TERNARY null = ((wrap:int:0x0000: ARITH (r2v0 int) & (1 int) A[WRAPPED]) != (0 int)) ? (wrap:fduf:0x000a: INVOKE 
      (wrap:dofj:0x0007: CONSTRUCTOR (null byte[]) A[MD:(byte[]):void (m), WRAPPED] (LINE:3) call: dofj.<init>(byte[]):void type: CONSTRUCTOR)
     STATIC call: fdvf.a(java.lang.Object):fduf A[MD:(java.lang.Object):fduf (m), WRAPPED] (LINE:3)) : (r1v0 fduf))
      false
     A[MD:(fduf, boolean):void (m)] (LINE:4) call: dodm.<init>(fduf, boolean):void type: THIS */
    public /* synthetic */ dodm(fduf fdufVar, int i) {
        this((i & 1) != 0 ? fdvf.a(new dofj(null)) : fdufVar, false);
    }
}
