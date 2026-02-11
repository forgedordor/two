package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dpfy {
    static final /* synthetic */ fdeh[] a;
    public final List b;
    public final dpfv c;
    public final dnhm d;
    public final dpfe e;
    public final dnih f;
    public final fdcz g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        fdbv fdbvVar = new fdbv(dpfy.class, "textControl", "getTextControl()Lcom/google/android/libraries/compose/ui/composable/text/HugoDraftTextUiData$TextControl;", 0);
        int i = fdcj.a;
        a = new fdeh[]{fdbvVar};
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dpfy() {
        this(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(dpfw dpfwVar) {
        this.g.d(a[0], dpfwVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dpfy)) {
            return false;
        }
        dpfy dpfyVar = (dpfy) obj;
        return fdbq.f(this.b, dpfyVar.b) && fdbq.f(this.c, dpfyVar.c) && fdbq.f(this.d, dpfyVar.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        dpfv dpfvVar = this.c;
        int iHashCode2 = (iHashCode + (dpfvVar == null ? 0 : dpfvVar.hashCode())) * 31;
        dnhm dnhmVar = this.d;
        return iHashCode2 + (dnhmVar != null ? dnhmVar.hashCode() : 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "HugoDraftTextUiData(textChangeListeners=" + this.b + ", contentInsertionListener=" + this.c + ", emojiUsageListener=" + this.d + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public dpfy(dnjl dnjlVar, dpfv dpfvVar, dnhm dnhmVar) {
        this(dnjlVar != null ? fcva.b(dnjlVar) : fcvo.a, dpfvVar, dnhmVar);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0006: CONSTRUCTOR 
      (r2v0 dnjl)
      (wrap:dpfv:?: CAST (dpfv) (null dpfv))
      (wrap:dnhm:?: TERNARY null = ((wrap:int:0x0000: ARITH (r4v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (null dnhm) : (r3v0 dnhm))
     A[MD:(dnjl, dpfv, dnhm):void (m)] (LINE:4) call: dpfy.<init>(dnjl, dpfv, dnhm):void type: THIS */
    public /* synthetic */ dpfy(dnjl dnjlVar, dnhm dnhmVar, int i) {
        this(dnjlVar, (dpfv) null, (i & 4) != 0 ? null : dnhmVar);
    }

    public dpfy(List list, dpfv dpfvVar, dnhm dnhmVar) {
        this.b = list;
        this.c = dpfvVar;
        this.d = dnhmVar;
        dpfe dpfeVar = new dpfe();
        this.e = dpfeVar;
        this.f = dpfeVar;
        this.g = new dpfx(this);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0003: CONSTRUCTOR 
      (wrap:fcvo:0x0000: SGET  A[WRAPPED] (LINE:6) fcvo.a fcvo)
      (wrap:dpfv:?: CAST (dpfv) (null dpfv))
      (wrap:dnhm:?: CAST (dnhm) (null dnhm))
     A[MD:(java.util.List, dpfv, dnhm):void (m)] (LINE:6) call: dpfy.<init>(java.util.List, dpfv, dnhm):void type: THIS */
    public /* synthetic */ dpfy(byte[] bArr) {
        this(fcvo.a, (dpfv) null, (dnhm) null);
    }
}
