package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class jyq {
    public static final jyq a = new jyq(0, 0, null, null, 0, 0, 0, 16777215);
    public final jxx b;
    public final jvn c;
    public final jvt d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public jyq(jxx jxxVar, jvn jvnVar, jvt jvtVar) {
        this.b = jxxVar;
        this.c = jvnVar;
        this.d = jvtVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ jyq y(jyq jyqVar, long j, long j2, kcc kccVar, kbw kbwVar, kbj kbjVar, String str, long j3, iko ikoVar, int i, int i2, long j4, jvt jvtVar, khi khiVar, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        ina inaVar;
        iko ikoVar2;
        long j5;
        khu khuVar;
        jvt jvtVar2;
        long j6;
        khi khiVar2;
        khi khiVar3;
        int i8;
        long jB = (i4 & 1) != 0 ? jyqVar.b.b() : j;
        long j7 = (i4 & 2) != 0 ? jyqVar.b.b : j2;
        kcc kccVar2 = (i4 & 4) != 0 ? jyqVar.b.c : kccVar;
        kbw kbwVar2 = (i4 & 8) != 0 ? jyqVar.b.d : kbwVar;
        kbx kbxVar = (i4 & 16) != 0 ? jyqVar.b.e : null;
        kbj kbjVar2 = (i4 & 32) != 0 ? jyqVar.b.f : kbjVar;
        String str2 = (i4 & 64) != 0 ? jyqVar.b.g : str;
        long j8 = (i4 & 128) != 0 ? jyqVar.b.h : j3;
        kgw kgwVar = (i4 & 256) != 0 ? jyqVar.b.i : null;
        kht khtVar = (i4 & 512) != 0 ? jyqVar.b.j : null;
        kfu kfuVar = (i4 & 1024) != 0 ? jyqVar.b.k : null;
        long j9 = j7;
        long j10 = (i4 & 2048) != 0 ? jyqVar.b.l : 0L;
        khl khlVar = (i4 & 4096) != 0 ? jyqVar.b.m : null;
        iko ikoVar3 = (i4 & 8192) != 0 ? jyqVar.b.n : ikoVar;
        khl khlVar2 = khlVar;
        ina inaVar2 = (i4 & 16384) != 0 ? jyqVar.b.p : null;
        int i9 = (i4 & 32768) != 0 ? jyqVar.c.a : i;
        if ((i4 & 65536) != 0) {
            i5 = i9;
            i6 = jyqVar.c.b;
        } else {
            i5 = i9;
            i6 = i2;
        }
        if ((i4 & 131072) != 0) {
            i7 = i6;
            inaVar = inaVar2;
            ikoVar2 = ikoVar3;
            j5 = jyqVar.c.c;
        } else {
            i7 = i6;
            inaVar = inaVar2;
            ikoVar2 = ikoVar3;
            j5 = j4;
        }
        khu khuVar2 = (i4 & 262144) != 0 ? jyqVar.c.d : null;
        if ((i4 & 524288) != 0) {
            khuVar = khuVar2;
            jvtVar2 = jyqVar.d;
        } else {
            khuVar = khuVar2;
            jvtVar2 = jvtVar;
        }
        if ((i4 & 1048576) != 0) {
            j6 = j5;
            khiVar2 = jyqVar.c.f;
        } else {
            j6 = j5;
            khiVar2 = khiVar;
        }
        int i10 = (i4 & 2097152) != 0 ? jyqVar.c.g : 0;
        if ((i4 & 4194304) != 0) {
            khiVar3 = khiVar2;
            i8 = jyqVar.c.h;
        } else {
            khiVar3 = khiVar2;
            i8 = i3;
        }
        khw khwVar = jyqVar.c.i;
        jxx jxxVar = jyqVar.b;
        int i11 = i10;
        kcc kccVar3 = kccVar2;
        long jB2 = jxxVar.b();
        long j11 = ije.a;
        ina inaVar3 = inaVar;
        return new jyq(new jxx(fcts.a(jB, jB2) ? jxxVar.a : khq.a(jB), j9, kccVar3, kbwVar2, kbxVar, kbjVar2, str2, j8, kgwVar, khtVar, kfuVar, j10, khlVar2, ikoVar2, jvtVar2 != null ? jvtVar2.a : null, inaVar3), new jvn(i5, i7, j6, khuVar, jvtVar2 != null ? jvtVar2.b : null, khiVar3, i11, i8, khwVar), jvtVar2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ jyq z(jyq jyqVar, long j, long j2, kcc kccVar, kbw kbwVar, long j3, int i, long j4, int i2) {
        long j5 = (i2 & 1) != 0 ? ije.h : j;
        long j6 = (i2 & 2) != 0 ? kjl.a : j2;
        kcc kccVar2 = (i2 & 4) != 0 ? null : kccVar;
        kbw kbwVar2 = (i2 & 8) != 0 ? null : kbwVar;
        long j7 = (i2 & 128) != 0 ? kjl.a : j3;
        long j8 = (i2 & 2048) != 0 ? ije.h : 0L;
        int i3 = (32768 & i2) != 0 ? Integer.MIN_VALUE : i;
        int i4 = (65536 & i2) == 0 ? 0 : Integer.MIN_VALUE;
        long j9 = (i2 & 131072) != 0 ? kjl.a : j4;
        jxx jxxVar = jyqVar.b;
        jxx jxxVarB = jxz.b(jxxVar, j5, null, Float.NaN, j6, kccVar2, kbwVar2, null, null, null, j7, null, null, null, j8, null, null, null, null);
        jvn jvnVar = jyqVar.c;
        jvn jvnVarA = jvo.a(jvnVar, i3, i4, j9, null, null, null, 0, Integer.MIN_VALUE, null);
        return (jxxVar == jxxVarB && jvnVar == jvnVarA) ? jyqVar : new jyq(jxxVarB, jvnVarA);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final float a() {
        return this.b.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int b() {
        return this.c.g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int c() {
        return this.c.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int d() {
        return this.c.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long e() {
        return this.b.l;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jyq)) {
            return false;
        }
        jyq jyqVar = (jyq) obj;
        return fdbq.f(this.b, jyqVar.b) && fdbq.f(this.c, jyqVar.c) && fdbq.f(this.d, jyqVar.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long f() {
        return this.b.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long g() {
        return this.b.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long h() {
        return this.b.h;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = (this.b.hashCode() * 31) + this.c.hashCode();
        jvt jvtVar = this.d;
        return (iHashCode * 31) + (jvtVar != null ? jvtVar.hashCode() : 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long i() {
        return this.c.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final iiy j() {
        return this.b.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final iko k() {
        return this.b.n;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ina l() {
        return this.b.p;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final jyq m(jyq jyqVar) {
        if (jyqVar == null || fdbq.f(jyqVar, a)) {
            return this;
        }
        return new jyq(this.b.d(jyqVar.b), this.c.a(jyqVar.c));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final kbj n() {
        return this.b.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final kbw o() {
        return this.b.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final kbx p() {
        return this.b.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final kcc q() {
        return this.b.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final kfu r() {
        return this.b.k;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final khi s() {
        return this.c.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final khl t() {
        return this.b.m;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        StringBuilder sb = new StringBuilder("TextStyle(color=");
        sb.append((Object) ije.g(f()));
        sb.append(", brush=");
        sb.append(j());
        sb.append(", alpha=");
        sb.append(a());
        sb.append(", fontSize=");
        sb.append((Object) kjl.d(g()));
        sb.append(", fontWeight=");
        sb.append(q());
        sb.append(", fontStyle=");
        sb.append(o());
        sb.append(", fontSynthesis=");
        sb.append(p());
        sb.append(", fontFamily=");
        sb.append(n());
        sb.append(", fontFeatureSettings=");
        jxx jxxVar = this.b;
        sb.append(jxxVar.g);
        sb.append(", letterSpacing=");
        sb.append((Object) kjl.d(h()));
        sb.append(", baselineShift=");
        sb.append(jxxVar.i);
        sb.append(", textGeometricTransform=");
        sb.append(jxxVar.j);
        sb.append(", localeList=");
        sb.append(r());
        sb.append(", background=");
        sb.append((Object) ije.g(e()));
        sb.append(", textDecoration=");
        sb.append(t());
        sb.append(", shadow=");
        sb.append(k());
        sb.append(", drawStyle=");
        sb.append(l());
        sb.append(", textAlign=");
        sb.append((Object) khk.a(c()));
        sb.append(", textDirection=");
        sb.append((Object) khm.a(d()));
        sb.append(", lineHeight=");
        sb.append((Object) kjl.d(i()));
        sb.append(", textIndent=");
        sb.append(u());
        sb.append(", platformStyle=");
        sb.append(this.d);
        sb.append(", lineHeightStyle=");
        sb.append(s());
        sb.append(", lineBreak=");
        sb.append((Object) khd.a(b()));
        sb.append(", hyphens=");
        sb.append((Object) kgz.a(this.c.h));
        sb.append(", textMotion=");
        sb.append(v());
        sb.append(')');
        return sb.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final khu u() {
        return this.c.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final khw v() {
        return this.c.i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean w(jyq jyqVar) {
        return this == jyqVar || this.b.f(jyqVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean x(jyq jyqVar) {
        if (this != jyqVar) {
            return fdbq.f(this.c, jyqVar.c) && this.b.e(jyqVar.b);
        }
        return true;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0092: CONSTRUCTOR 
      (wrap:jxx:0x006b: CONSTRUCTOR 
      (wrap:long:?: TERNARY null = ((wrap:int:0x0002: ARITH (r37v0 int) & (1 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x0008: SGET  A[WRAPPED] (LINE:2) ije.h long) : (r26v0 long))
      (wrap:long:?: TERNARY null = ((wrap:int:0x000c: ARITH (r37v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x0012: SGET  A[WRAPPED] (LINE:3) kjl.a long) : (r28v0 long))
      (wrap:kcc:?: TERNARY null = ((wrap:int:0x0016: ARITH (r37v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (null kcc) : (r30v0 kcc))
      (null kbw)
      (null kbx)
      (wrap:kbj:?: TERNARY null = ((wrap:int:0x001f: ARITH (r37v0 int) & (32 int) A[WRAPPED]) != (0 int)) ? (null kbj) : (r31v0 kbj))
      (null java.lang.String)
      (wrap:long:?: TERNARY null = ((wrap:int:0x0027: ARITH (r37v0 int) & (128 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x002d: SGET  A[WRAPPED] (LINE:4) kjl.a long) : (r32v0 long))
      (null kgw)
      (null kht)
      (null kfu)
      (wrap:long:0x003a: TERNARY null = ((wrap:int:0x0031: ARITH (r37v0 int) & (2048 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x0035: SGET  A[WRAPPED] (LINE:5) ije.h long) : (0 long))
      (null khl)
      (null iko)
     A[MD:(long, long, kcc, kbw, kbx, kbj, java.lang.String, long, kgw, kht, kfu, long, khl, iko):void (m), WRAPPED] (LINE:7) call: jxx.<init>(long, long, kcc, kbw, kbx, kbj, java.lang.String, long, kgw, kht, kfu, long, khl, iko):void type: CONSTRUCTOR)
      (wrap:jvn:0x008b: CONSTRUCTOR 
      (wrap:int:?: TERNARY null = ((wrap:int:0x003f: ARITH (32768 int) & (r37v0 int) A[WRAPPED]) != (0 int)) ? (Integer.MIN_VALUE int) : (r34v0 int))
      (wrap:int:0x004f: TERNARY null = ((wrap:int:0x004a: ARITH (65536 int) & (r37v0 int) A[WRAPPED]) == (0 int)) ? (0 int) : (Integer.MIN_VALUE int))
      (wrap:long:?: TERNARY null = ((wrap:int:0x0053: ARITH (r37v0 int) & (131072 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x0058: SGET  A[WRAPPED] (LINE:6) kjl.a long) : (r35v0 long))
      (null khu)
      (null jvr)
      (null khi)
      (0 int)
      (Integer.MIN_VALUE int)
      (null khw)
     A[MD:(int, int, long, khu, jvr, khi, int, int, khw):void (m), WRAPPED] (LINE:8) call: jvn.<init>(int, int, long, khu, jvr, khi, int, int, khw):void type: CONSTRUCTOR)
      (null jvt)
     A[MD:(jxx, jvn, jvt):void (m)] (LINE:9) call: jyq.<init>(jxx, jvn, jvt):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ jyq(long j, long j2, kcc kccVar, kbj kbjVar, long j3, int i, long j4, int i2) {
        this(new jxx((i2 & 1) != 0 ? ije.h : j, (i2 & 2) != 0 ? kjl.a : j2, (i2 & 4) != 0 ? null : kccVar, null, null, (i2 & 32) != 0 ? null : kbjVar, null, (i2 & 128) != 0 ? kjl.a : j3, null, null, null, (i2 & 2048) != 0 ? ije.h : 0L, null, null), new jvn((32768 & i2) != 0 ? Integer.MIN_VALUE : i, (65536 & i2) == 0 ? 0 : Integer.MIN_VALUE, (i2 & 131072) != 0 ? kjl.a : j4, null, null, null, 0, Integer.MIN_VALUE, null), null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public jyq(jxx jxxVar, jvn jvnVar) {
        jvs jvsVar = jxxVar.o;
        jvr jvrVar = jvnVar.e;
        this(jxxVar, jvnVar, (jvsVar == null && jvrVar == null) ? null : new jvt(jvsVar, jvrVar));
    }
}
