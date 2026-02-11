package defpackage;

import java.util.UUID;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class aafw {
    public final String a;
    public final String b;
    public final String c;
    public final boolean d;
    public final fdae e;
    public final fdae f;
    public final int g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aafw(String str, String str2, String str3, boolean z, int i, fdae fdaeVar, fdae fdaeVar2) {
        str.getClass();
        if (i == 0) {
            throw null;
        }
        fdaeVar.getClass();
        fdaeVar2.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = z;
        this.g = i;
        this.e = fdaeVar;
        this.f = fdaeVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aafw)) {
            return false;
        }
        aafw aafwVar = (aafw) obj;
        return fdbq.f(this.a, aafwVar.a) && fdbq.f(this.b, aafwVar.b) && fdbq.f(this.c, aafwVar.c) && this.d == aafwVar.d && this.g == aafwVar.g && fdbq.f(this.e, aafwVar.e) && fdbq.f(this.f, aafwVar.f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = (this.a.hashCode() * 31) + this.b.hashCode();
        String str = this.c;
        return (((((((((iHashCode * 31) + (str == null ? 0 : str.hashCode())) * 31) + (true != this.d ? 1237 : 1231)) * 31) + this.g) * 31) + this.e.hashCode()) * 31) + this.f.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        StringBuilder sb = new StringBuilder("SnackbarUiData(id=");
        sb.append(this.a);
        sb.append(", text=");
        sb.append(this.b);
        sb.append(", actionLabel=");
        sb.append(this.c);
        sb.append(", withDismissAction=");
        sb.append(this.d);
        sb.append(", duration=");
        int i = this.g;
        sb.append((Object) (i != 1 ? i != 2 ? "Indefinite" : "Long" : "Short"));
        sb.append(", onDismissed=");
        sb.append(this.e);
        sb.append(", onActionPerformed=");
        sb.append(this.f);
        sb.append(")");
        return sb.toString();
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x003e: CONSTRUCTOR 
      (wrap:java.lang.String:?: TERNARY null = ((wrap:int:0x0000: ARITH (r16v0 int) & (1 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x000d: INVOKE 
      (wrap:java.util.UUID:0x0005: INVOKE  STATIC call: java.util.UUID.randomUUID():java.util.UUID A[MD:():java.util.UUID (c), WRAPPED] (LINE:2))
     VIRTUAL call: java.util.UUID.toString():java.lang.String A[MD:():java.lang.String (c), WRAPPED] (LINE:2)) : (null java.lang.String))
      (r11v0 java.lang.String)
      (wrap:java.lang.String:?: TERNARY null = ((wrap:int:0x0010: ARITH (r16v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (null java.lang.String) : (r12v0 java.lang.String))
      (wrap:boolean:0x001f: ARITH (wrap:boolean:?: TERNARY null = ((wrap:int:0x0017: ARITH (r16v0 int) & (8 int) A[WRAPPED]) == (0 int)) ? true : false) & (r13v0 boolean) A[WRAPPED])
      (wrap:int:?: TERNARY null = ((wrap:int:0x0021: ARITH (r16v0 int) & (16 int) A[WRAPPED]) != (0 int)) ? (1 int) : (r14v0 int))
      (wrap:fdae:0x0031: TERNARY null = ((wrap:int:0x0028: ARITH (r16v0 int) & (32 int) A[WRAPPED]) != (0 int)) ? (wrap:fdae:0x002e: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: aafu.<init>():void type: CONSTRUCTOR) : (null fdae))
      (wrap:fdae:?: TERNARY null = ((wrap:int:0x0032: ARITH (r16v0 int) & (64 int) A[WRAPPED]) != (0 int)) ? (wrap:fdae:0x0038: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: aafv.<init>():void type: CONSTRUCTOR) : (r15v0 fdae))
     A[MD:(java.lang.String, java.lang.String, java.lang.String, boolean, int, fdae, fdae):void (m)] (LINE:3) call: aafw.<init>(java.lang.String, java.lang.String, java.lang.String, boolean, int, fdae, fdae):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ aafw(String str, String str2, boolean z, int i, fdae fdaeVar, int i2) {
        this((i2 & 1) != 0 ? UUID.randomUUID().toString() : null, str, (i2 & 4) != 0 ? null : str2, ((i2 & 8) == 0) & z, (i2 & 16) != 0 ? 1 : i, (i2 & 32) != 0 ? new fdae() { // from class: aafu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return fctx.a;
            }
        } : null, (i2 & 64) != 0 ? new fdae() { // from class: aafv
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return fctx.a;
            }
        } : fdaeVar);
    }
}
