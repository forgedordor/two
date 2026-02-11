package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class afvt {
    public final String a;
    public final List b;
    public final fdae c;
    public final afvs d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public afvt() {
        this(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof afvt)) {
            return false;
        }
        afvt afvtVar = (afvt) obj;
        return fdbq.f(this.a, afvtVar.a) && fdbq.f(this.b, afvtVar.b) && fdbq.f(this.c, afvtVar.c) && fdbq.f(this.d, afvtVar.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "SuggestionListUiData(id=" + this.a + ", suggestionList=" + this.b + ", onSuggestionListInteractive=" + this.c + ", flags=" + this.d + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public afvt(String str, List list, fdae fdaeVar, afvs afvsVar) {
        this.a = str;
        this.b = list;
        this.c = fdaeVar;
        this.d = afvsVar;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x000f: CONSTRUCTOR 
      ("")
      (wrap:fcvo:0x0000: SGET  A[WRAPPED] (LINE:3) fcvo.a fcvo)
      (wrap:fdae:0x0004: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: afvr.<init>():void type: CONSTRUCTOR)
      (wrap:afvs:0x000a: CONSTRUCTOR (wrap:byte[]:?: CAST (byte[]) (null byte[])) A[MD:(byte[]):void (m), WRAPPED] call: afvs.<init>(byte[]):void type: CONSTRUCTOR)
     A[MD:(java.lang.String, java.util.List, fdae, afvs):void (m)] (LINE:4) call: afvt.<init>(java.lang.String, java.util.List, fdae, afvs):void type: THIS */
    public /* synthetic */ afvt(byte[] bArr) {
        this("", fcvo.a, new fdae() { // from class: afvr
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return fctx.a;
            }
        }, new afvs((byte[]) null));
    }
}
