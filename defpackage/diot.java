package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class diot implements dkgq {
    public final dilm a;
    public final dios b;
    public final String c;
    public final boolean d;
    public final fdae e;
    private final fdae f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public diot(dilm dilmVar, dios diosVar, String str, boolean z, fdae fdaeVar, fdae fdaeVar2) {
        fdaeVar.getClass();
        this.a = dilmVar;
        this.b = diosVar;
        this.c = str;
        this.d = z;
        this.f = fdaeVar;
        this.e = fdaeVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ diot e(diot diotVar, dilm dilmVar, String str, boolean z, int i) {
        if ((i & 1) != 0) {
            dilmVar = diotVar.a;
        }
        dilm dilmVar2 = dilmVar;
        dios diosVar = (i & 2) != 0 ? diotVar.b : null;
        if ((i & 4) != 0) {
            str = diotVar.c;
        }
        String str2 = str;
        if ((i & 8) != 0) {
            z = diotVar.d;
        }
        fdae fdaeVar = diotVar.f;
        fdae fdaeVar2 = diotVar.e;
        dilmVar2.getClass();
        diosVar.getClass();
        return new diot(dilmVar2, diosVar, str2, z, fdaeVar, fdaeVar2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dkgq
    public final String a() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dkgq
    public final fdae b() {
        return this.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dkgq
    public final fdae c() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dkgq
    public final boolean d() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof diot)) {
            return false;
        }
        diot diotVar = (diot) obj;
        return fdbq.f(this.a, diotVar.a) && fdbq.f(this.b, diotVar.b) && fdbq.f(this.c, diotVar.c) && this.d == diotVar.d && fdbq.f(this.f, diotVar.f) && fdbq.f(this.e, diotVar.e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = (this.a.hashCode() * 31) + this.b.hashCode();
        String str = this.c;
        return (((((((iHashCode * 31) + (str == null ? 0 : str.hashCode())) * 31) + (true != this.d ? 1237 : 1231)) * 31) + this.f.hashCode()) * 31) + this.e.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "AttachmentBubbleUiData(info=" + this.a + ", flags=" + this.b + ", contentDescription=" + this.c + ", isHighlighted=" + this.d + ", onClick=" + this.f + ", onLayout=" + this.e + ")";
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0026: CONSTRUCTOR 
      (r9v0 dilm)
      (wrap:dios:0x000a: TERNARY null = ((wrap:int:0x0000: ARITH (r14v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (wrap:dios:0x0007: CONSTRUCTOR (null byte[]) A[MD:(byte[]):void (m), WRAPPED] (LINE:2) call: dios.<init>(byte[]):void type: CONSTRUCTOR) : (r10v0 dios))
      (r11v0 java.lang.String)
      (wrap:boolean:0x0012: ARITH (wrap:boolean:?: TERNARY null = ((wrap:int:0x000b: ARITH (r14v0 int) & (8 int) A[WRAPPED]) == (0 int)) ? true : false) & (r12v0 boolean) A[WRAPPED])
      (wrap:fdae:?: TERNARY null = ((wrap:int:0x0014: ARITH (r14v0 int) & (16 int) A[WRAPPED]) != (0 int)) ? (wrap:fdae:0x001a: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: diop.<init>():void type: CONSTRUCTOR) : (r13v0 fdae))
      (wrap:fdae:0x0020: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: dioq.<init>():void type: CONSTRUCTOR)
     A[MD:(dilm, dios, java.lang.String, boolean, fdae, fdae):void (m)] (LINE:3) call: diot.<init>(dilm, dios, java.lang.String, boolean, fdae, fdae):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ diot(dilm dilmVar, dios diosVar, String str, boolean z, fdae fdaeVar, int i) {
        this(dilmVar, (i & 2) != 0 ? new dios(null) : diosVar, str, ((i & 8) == 0) & z, (i & 16) != 0 ? new fdae() { // from class: diop
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return false;
            }
        } : fdaeVar, new fdae() { // from class: dioq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return fctx.a;
            }
        });
    }
}
