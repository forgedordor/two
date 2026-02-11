package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class axfv {
    public final int a;
    public final String b;
    public final alqm c;
    public final String d;
    public final String e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public axfv(int i, String str, alqm alqmVar, String str2, String str3) {
        str2.getClass();
        this.a = i;
        this.b = str;
        this.c = alqmVar;
        this.d = str2;
        this.e = str3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String a() {
        alqm alqmVar = this.c;
        if (alqmVar == null) {
            return null;
        }
        String strO = alqmVar.o();
        if (strO.length() == 0) {
            return null;
        }
        return strO;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof axfv)) {
            return false;
        }
        axfv axfvVar = (axfv) obj;
        return this.a == axfvVar.a && fdbq.f(this.b, axfvVar.b) && fdbq.f(this.c, axfvVar.c) && fdbq.f(this.d, axfvVar.d) && fdbq.f(this.e, axfvVar.e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = (this.a * 31) + this.b.hashCode();
        alqm alqmVar = this.c;
        return (((((iHashCode * 31) + (alqmVar == null ? 0 : alqmVar.hashCode())) * 31) + this.d.hashCode()) * 31) + this.e.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "TelephonySubscription(subId=" + this.a + ", simSerialNumber=" + this.b + ", telephonyPhoneNumber=" + this.c + ", displayName=" + this.d + ", provisioningId=" + this.e + ")";
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x000d: CONSTRUCTOR 
      (r7v0 int)
      (r8v0 java.lang.String)
      (r9v0 alqm)
      (wrap:java.lang.String:?: TERNARY null = ((wrap:int:0x0000: ARITH (r11v0 int) & (8 int) A[WRAPPED]) != (0 int)) ? ("") : (r10v0 java.lang.String))
      ("")
     A[MD:(int, java.lang.String, alqm, java.lang.String, java.lang.String):void (m)] (LINE:2) call: axfv.<init>(int, java.lang.String, alqm, java.lang.String, java.lang.String):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ axfv(int i, String str, alqm alqmVar, String str2, int i2) {
        this(i, str, alqmVar, (i2 & 8) != 0 ? "" : str2, "");
    }
}
