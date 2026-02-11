package defpackage;

import java.net.URL;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cdsf {
    public final String a;
    public final String b;
    public final String c;
    public final URL d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cdsf(String str, String str2, String str3, URL url) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        url.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = url;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cdsf)) {
            return false;
        }
        cdsf cdsfVar = (cdsf) obj;
        return fdbq.f(this.a, cdsfVar.a) && fdbq.f(this.b, cdsfVar.b) && fdbq.f(this.c, cdsfVar.c) && fdbq.f(this.d, cdsfVar.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "LinkMetadata(title=" + this.a + ", description=" + this.b + ", imageUrl=" + this.c + ", canonicalUrl=" + this.d + ")";
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0015: CONSTRUCTOR 
      (wrap:java.lang.String:?: TERNARY null = ((1 int) != (wrap:int:0x0000: ARITH (r7v0 int) & (1 int) A[WRAPPED])) ? (null java.lang.String) : (""))
      (wrap:java.lang.String:?: TERNARY null = ((wrap:int:0x000b: ARITH (r7v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? ("") : (null java.lang.String))
      (wrap:java.lang.String:?: TERNARY null = ((wrap:int:0x0010: ARITH (r7v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? ("") : (r5v0 java.lang.String))
      (r6v0 java.net.URL)
     A[MD:(java.lang.String, java.lang.String, java.lang.String, java.net.URL):void (m)] (LINE:2) call: cdsf.<init>(java.lang.String, java.lang.String, java.lang.String, java.net.URL):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ cdsf(String str, URL url, int i) {
        this(1 != (i & 1) ? null : "", (i & 2) != 0 ? "" : null, (i & 4) != 0 ? "" : str, url);
    }
}
