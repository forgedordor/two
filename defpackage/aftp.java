package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class aftp {
    public final aftb a;
    public final List b;
    public final boolean c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aftp() {
        this(false, 7);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aftp)) {
            return false;
        }
        aftp aftpVar = (aftp) obj;
        return fdbq.f(this.a, aftpVar.a) && fdbq.f(this.b, aftpVar.b) && this.c == aftpVar.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        aftb aftbVar = this.a;
        return ((((aftbVar == null ? 0 : aftbVar.hashCode()) * 31) + this.b.hashCode()) * 31) + (true != this.c ? 1237 : 1231);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "ConversationUiData(loadText=" + this.a + ", entries=" + this.b + ", loaded=" + this.c + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public aftp(aftb aftbVar, List list, boolean z) {
        list.getClass();
        this.a = aftbVar;
        this.b = list;
        this.c = z;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0011: CONSTRUCTOR 
      (null aftb)
      (wrap:fcvo:?: TERNARY null = ((wrap:int:0x0000: ARITH (r4v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x0005: SGET  A[WRAPPED] (LINE:3) fcvo.a fcvo) : (null fcvo))
      (wrap:boolean:0x0010: ARITH (r3v0 boolean) & (wrap:boolean:?: TERNARY null = ((wrap:int:0x0009: ARITH (r4v0 int) & (4 int) A[WRAPPED]) == (0 int)) ? true : false) A[WRAPPED])
     A[MD:(aftb, java.util.List, boolean):void (m)] (LINE:3) call: aftp.<init>(aftb, java.util.List, boolean):void type: THIS */
    public /* synthetic */ aftp(boolean z, int i) {
        this(null, (i & 2) != 0 ? fcvo.a : null, z & ((i & 4) == 0));
    }
}
