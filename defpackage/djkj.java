package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class djkj {
    public final List a;
    public final fdap b;
    public final fdae c;
    public final fdae d;
    public final hsf e;
    public final djki f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public djkj() {
        this(null, 63);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof djkj)) {
            return false;
        }
        djkj djkjVar = (djkj) obj;
        return fdbq.f(this.a, djkjVar.a) && fdbq.f(this.b, djkjVar.b) && fdbq.f(this.c, djkjVar.c) && fdbq.f(this.d, djkjVar.d) && fdbq.f(this.e, djkjVar.e) && fdbq.f(this.f, djkjVar.f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "ContactBarUiData(chips=" + this.a + ", onSearchTextChange=" + this.b + ", onBackspaceInput=" + this.c + ", onDoneInput=" + this.d + ", searchText=" + this.e + ", flags=" + this.f + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public djkj(List list, fdap fdapVar, fdae fdaeVar, fdae fdaeVar2, hsf hsfVar, djki djkiVar) {
        list.getClass();
        fdapVar.getClass();
        fdaeVar.getClass();
        fdaeVar2.getClass();
        hsfVar.getClass();
        djkiVar.getClass();
        this.a = list;
        this.b = fdapVar;
        this.c = fdaeVar;
        this.d = fdaeVar2;
        this.e = hsfVar;
        this.f = djkiVar;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0049: CONSTRUCTOR 
      (wrap:fcvo:?: TERNARY null = ((wrap:int:0x0000: ARITH (r11v0 int) & (1 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x0007: SGET  A[WRAPPED] (LINE:3) fcvo.a fcvo) : (null fcvo))
      (wrap:fdap:?: TERNARY null = ((wrap:int:0x000a: ARITH (r11v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x0013: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: djke.<init>():void type: CONSTRUCTOR) : (null fdap))
      (wrap:fdae:?: TERNARY null = ((wrap:int:0x0016: ARITH (r11v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x001f: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: djkf.<init>():void type: CONSTRUCTOR) : (null fdae))
      (wrap:fdae:?: TERNARY null = ((wrap:int:0x0022: ARITH (r11v0 int) & (8 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x002b: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: djkg.<init>():void type: CONSTRUCTOR) : (null fdae))
      (wrap:hpl:?: TERNARY null = ((wrap:int:0x002e: ARITH (r11v0 int) & (16 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x003b: CONSTRUCTOR (""), (wrap:hsi:0x0032: SGET  A[WRAPPED] hsi.a hsi) A[MD:(java.lang.Object, hrn):void (m), WRAPPED] call: hpl.<init>(java.lang.Object, hrn):void type: CONSTRUCTOR) : (null hpl))
      (wrap:djki:?: TERNARY null = ((wrap:int:0x003e: ARITH (r11v0 int) & (32 int) A[WRAPPED]) != (0 int)) ? (wrap:djki:0x0044: CONSTRUCTOR (null byte[]) A[MD:(byte[]):void (m), WRAPPED] (LINE:4) call: djki.<init>(byte[]):void type: CONSTRUCTOR) : (r10v0 djki))
     A[MD:(java.util.List, fdap, fdae, fdae, hsf, djki):void (m)] (LINE:5) call: djkj.<init>(java.util.List, fdap, fdae, fdae, hsf, djki):void type: THIS */
    public /* synthetic */ djkj(djki djkiVar, int i) {
        this((i & 1) != 0 ? fcvo.a : null, (i & 2) != 0 ? new fdap() { // from class: djke
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                ((String) obj).getClass();
                return fctx.a;
            }
        } : null, (i & 4) != 0 ? new fdae() { // from class: djkf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return fctx.a;
            }
        } : null, (i & 8) != 0 ? new fdae() { // from class: djkg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return fctx.a;
            }
        } : null, (i & 16) != 0 ? new hpl("", hsi.a) : null, (i & 32) != 0 ? new djki(null) : djkiVar);
    }
}
