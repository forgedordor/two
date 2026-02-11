package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dljd {
    public final boolean a;
    public final fdae b;
    public final fdae c;
    public final fdae d;
    public final fdae e;
    public final fdae f;
    public final fdae g;
    public final fdae h;
    public final fdae i;
    public final fdae j;
    public final fdae k;
    public final fdae l;
    public final fdae m;
    public final fdae n;
    public final fdae o;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dljd() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 32767);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dljd)) {
            return false;
        }
        dljd dljdVar = (dljd) obj;
        boolean z = dljdVar.a;
        return fdbq.f(this.b, dljdVar.b) && fdbq.f(this.c, dljdVar.c) && fdbq.f(this.d, dljdVar.d) && fdbq.f(this.e, dljdVar.e) && fdbq.f(this.f, dljdVar.f) && fdbq.f(this.g, dljdVar.g) && fdbq.f(this.h, dljdVar.h) && fdbq.f(this.i, dljdVar.i) && fdbq.f(this.j, dljdVar.j) && fdbq.f(this.k, dljdVar.k) && fdbq.f(this.l, dljdVar.l) && fdbq.f(this.m, dljdVar.m) && fdbq.f(this.n, dljdVar.n) && fdbq.f(this.o, dljdVar.o);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((((((((((((((((((((((((((this.b.hashCode() + 38347) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g.hashCode()) * 31) + this.h.hashCode()) * 31) + this.i.hashCode()) * 31) + this.j.hashCode()) * 31) + this.k.hashCode()) * 31) + this.l.hashCode()) * 31) + this.m.hashCode()) * 31) + this.n.hashCode()) * 31) + this.o.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "AbcFlags(defaultFlagValue=false, enableAnnotationsTraversalFix=" + this.b + ", enableConversationCoolRanchPhase3=" + this.c + ", enableIsTalkbackRunningFix=" + this.d + ", enableReactionsTraversalFix=" + this.e + ", enableReplyReadReceiptFix=" + this.f + ", enableStatusUxUpdates=" + this.g + ", enableTextWithContentOptimizations=" + this.h + ", enableTwcRoundingFix=" + this.i + ", increaseMinComposeRowHeight=" + this.j + ", removeDialogHorizontalPadding=" + this.k + ", useAnnotatedTextInTwc=" + this.l + ", useExpressiveMaterial=" + this.m + ", useMonogramV2=" + this.n + ", useRevisedExtendedFab=" + this.o + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public dljd(fdae fdaeVar, fdae fdaeVar2, fdae fdaeVar3, fdae fdaeVar4, fdae fdaeVar5, fdae fdaeVar6, fdae fdaeVar7, fdae fdaeVar8, fdae fdaeVar9, fdae fdaeVar10, fdae fdaeVar11, fdae fdaeVar12, fdae fdaeVar13, fdae fdaeVar14) {
        fdaeVar.getClass();
        fdaeVar2.getClass();
        fdaeVar3.getClass();
        fdaeVar4.getClass();
        fdaeVar5.getClass();
        fdaeVar6.getClass();
        fdaeVar7.getClass();
        fdaeVar8.getClass();
        fdaeVar9.getClass();
        fdaeVar10.getClass();
        fdaeVar11.getClass();
        fdaeVar12.getClass();
        fdaeVar13.getClass();
        fdaeVar14.getClass();
        this.a = false;
        this.b = fdaeVar;
        this.c = fdaeVar2;
        this.d = fdaeVar3;
        this.e = fdaeVar4;
        this.f = fdaeVar5;
        this.g = fdaeVar6;
        this.h = fdaeVar7;
        this.i = fdaeVar8;
        this.j = fdaeVar9;
        this.k = fdaeVar10;
        this.l = fdaeVar11;
        this.m = fdaeVar12;
        this.n = fdaeVar13;
        this.o = fdaeVar14;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x00b8: CONSTRUCTOR 
      (wrap:fdae:?: TERNARY null = ((wrap:int:0x0002: ARITH (r30v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x000b: CONSTRUCTOR  A[MD:():void (m), WRAPPED] (LINE:3) call: dliu.<init>():void type: CONSTRUCTOR) : (r18v0 fdae))
      (wrap:fdae:?: TERNARY null = ((wrap:int:0x000f: ARITH (r30v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x0018: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: dliz.<init>():void type: CONSTRUCTOR) : (r19v0 fdae))
      (wrap:fdae:?: TERNARY null = ((wrap:int:0x001c: ARITH (r30v0 int) & (8 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x0025: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: dlja.<init>():void type: CONSTRUCTOR) : (r20v0 fdae))
      (wrap:fdae:?: TERNARY null = ((wrap:int:0x0029: ARITH (r30v0 int) & (16 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x0033: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: dljb.<init>():void type: CONSTRUCTOR) : (null fdae))
      (wrap:fdae:?: TERNARY null = ((wrap:int:0x0036: ARITH (r30v0 int) & (32 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x003f: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: dljc.<init>():void type: CONSTRUCTOR) : (r21v0 fdae))
      (wrap:fdae:?: TERNARY null = ((wrap:int:0x0043: ARITH (r30v0 int) & (64 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x004c: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: dlip.<init>():void type: CONSTRUCTOR) : (r22v0 fdae))
      (wrap:fdae:?: TERNARY null = ((wrap:int:0x0050: ARITH (r30v0 int) & (128 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x0059: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: dliq.<init>():void type: CONSTRUCTOR) : (r23v0 fdae))
      (wrap:fdae:?: TERNARY null = ((wrap:int:0x005d: ARITH (r30v0 int) & (256 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x0066: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: dlir.<init>():void type: CONSTRUCTOR) : (r24v0 fdae))
      (wrap:fdae:?: TERNARY null = ((wrap:int:0x006a: ARITH (r30v0 int) & (512 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x0073: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: dlis.<init>():void type: CONSTRUCTOR) : (r25v0 fdae))
      (wrap:fdae:?: TERNARY null = ((wrap:int:0x0077: ARITH (r30v0 int) & (1024 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x0080: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: dlit.<init>():void type: CONSTRUCTOR) : (r26v0 fdae))
      (wrap:fdae:?: TERNARY null = ((wrap:int:0x0084: ARITH (r30v0 int) & (2048 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x008d: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: dliv.<init>():void type: CONSTRUCTOR) : (r27v0 fdae))
      (wrap:fdae:?: TERNARY null = ((wrap:int:0x0091: ARITH (r30v0 int) & (4096 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x009a: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: dliw.<init>():void type: CONSTRUCTOR) : (r28v0 fdae))
      (wrap:fdae:0x00a7: TERNARY null = ((wrap:int:0x009e: ARITH (r30v0 int) & (8192 int) A[WRAPPED]) != (0 int)) ? (wrap:fdae:0x00a4: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: dlix.<init>():void type: CONSTRUCTOR) : (null fdae))
      (wrap:fdae:?: TERNARY null = ((wrap:int:0x00a8: ARITH (r30v0 int) & (16384 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x00b1: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: dliy.<init>():void type: CONSTRUCTOR) : (r29v0 fdae))
     A[MD:(fdae, fdae, fdae, fdae, fdae, fdae, fdae, fdae, fdae, fdae, fdae, fdae, fdae, fdae):void (m)] (LINE:3) call: dljd.<init>(fdae, fdae, fdae, fdae, fdae, fdae, fdae, fdae, fdae, fdae, fdae, fdae, fdae, fdae):void type: THIS */
    public /* synthetic */ dljd(fdae fdaeVar, fdae fdaeVar2, fdae fdaeVar3, fdae fdaeVar4, fdae fdaeVar5, fdae fdaeVar6, fdae fdaeVar7, fdae fdaeVar8, fdae fdaeVar9, fdae fdaeVar10, fdae fdaeVar11, fdae fdaeVar12, int i) {
        this((i & 2) != 0 ? new fdae() { // from class: dliu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return false;
            }
        } : fdaeVar, (i & 4) != 0 ? new fdae() { // from class: dliz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return false;
            }
        } : fdaeVar2, (i & 8) != 0 ? new fdae() { // from class: dlja
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return false;
            }
        } : fdaeVar3, (i & 16) != 0 ? new fdae() { // from class: dljb
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return false;
            }
        } : null, (i & 32) != 0 ? new fdae() { // from class: dljc
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return false;
            }
        } : fdaeVar4, (i & 64) != 0 ? new fdae() { // from class: dlip
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return false;
            }
        } : fdaeVar5, (i & 128) != 0 ? new fdae() { // from class: dliq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return false;
            }
        } : fdaeVar6, (i & 256) != 0 ? new fdae() { // from class: dlir
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return false;
            }
        } : fdaeVar7, (i & 512) != 0 ? new fdae() { // from class: dlis
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return false;
            }
        } : fdaeVar8, (i & 1024) != 0 ? new fdae() { // from class: dlit
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return false;
            }
        } : fdaeVar9, (i & 2048) != 0 ? new fdae() { // from class: dliv
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return false;
            }
        } : fdaeVar10, (i & 4096) != 0 ? new fdae() { // from class: dliw
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return false;
            }
        } : fdaeVar11, (i & 8192) != 0 ? new fdae() { // from class: dlix
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return false;
            }
        } : null, (i & 16384) != 0 ? new fdae() { // from class: dliy
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return false;
            }
        } : fdaeVar12);
    }
}
