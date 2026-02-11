package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class aaah {
    public final aaar a;
    public final fdae b;
    public final fdae c;
    public final fdap d;
    public final aaag e;
    public final fdap f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aaah(aaar aaarVar, fdae fdaeVar, fdae fdaeVar2, fdap fdapVar, aaag aaagVar, fdap fdapVar2) {
        fdaeVar.getClass();
        fdaeVar2.getClass();
        fdapVar.getClass();
        aaagVar.getClass();
        this.a = aaarVar;
        this.b = fdaeVar;
        this.c = fdaeVar2;
        this.d = fdapVar;
        this.e = aaagVar;
        this.f = fdapVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aaah)) {
            return false;
        }
        aaah aaahVar = (aaah) obj;
        return fdbq.f(this.a, aaahVar.a) && fdbq.f(this.b, aaahVar.b) && fdbq.f(this.c, aaahVar.c) && fdbq.f(this.d, aaahVar.d) && fdbq.f(this.e, aaahVar.e) && fdbq.f(this.f, aaahVar.f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = (((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode();
        fdap fdapVar = this.f;
        return (iHashCode * 31) + (fdapVar == null ? 0 : fdapVar.hashCode());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "ReactionBottomSheetPickerUiData(params=" + this.a + ", onDismiss=" + this.b + ", onCancel=" + this.c + ", onSelectEmoji=" + this.d + ", customStickerHandler=" + this.e + ", onCameraGalleryMediaSelected=" + this.f + ")";
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0030: CONSTRUCTOR 
      (r8v0 aaar)
      (wrap:fdae:0x0009: TERNARY null = ((wrap:int:0x0000: ARITH (r14v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (wrap:fdae:0x0006: CONSTRUCTOR  A[MD:():void (m), WRAPPED] (LINE:2) call: aaac.<init>():void type: CONSTRUCTOR) : (r9v0 fdae))
      (wrap:fdae:0x0013: TERNARY null = ((wrap:int:0x000a: ARITH (r14v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (wrap:fdae:0x0010: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: aaad.<init>():void type: CONSTRUCTOR) : (r10v0 fdae))
      (wrap:fdap:0x001d: TERNARY null = ((wrap:int:0x0014: ARITH (r14v0 int) & (8 int) A[WRAPPED]) != (0 int)) ? (wrap:fdap:0x001a: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: aaae.<init>():void type: CONSTRUCTOR) : (r11v0 fdap))
      (wrap:aaag:0x0027: TERNARY null = ((wrap:int:0x001e: ARITH (r14v0 int) & (16 int) A[WRAPPED]) != (0 int)) ? (wrap:aaag:0x0024: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: aaaf.<init>():void type: CONSTRUCTOR) : (r12v0 aaag))
      (wrap:fdap:?: TERNARY null = ((wrap:int:0x0028: ARITH (r14v0 int) & (32 int) A[WRAPPED]) != (0 int)) ? (null fdap) : (r13v0 fdap))
     A[MD:(aaar, fdae, fdae, fdap, aaag, fdap):void (m)] (LINE:2) call: aaah.<init>(aaar, fdae, fdae, fdap, aaag, fdap):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ aaah(aaar aaarVar, fdae fdaeVar, fdae fdaeVar2, fdap fdapVar, aaag aaagVar, fdap fdapVar2, int i) {
        this(aaarVar, (i & 2) != 0 ? new fdae() { // from class: aaac
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return fctx.a;
            }
        } : fdaeVar, (i & 4) != 0 ? new fdae() { // from class: aaad
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return fctx.a;
            }
        } : fdaeVar2, (i & 8) != 0 ? new fdap() { // from class: aaae
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                ((String) obj).getClass();
                return fctx.a;
            }
        } : fdapVar, (i & 16) != 0 ? new aaag() { // from class: aaaf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.aaag
            public final void a(dnvg dnvgVar) {
                dnvgVar.getClass();
            }
        } : aaagVar, (i & 32) != 0 ? null : fdapVar2);
    }
}
