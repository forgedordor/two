package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class jxx implements jui {
    public final khs a;
    public final long b;
    public final kcc c;
    public final kbw d;
    public final kbx e;
    public final kbj f;
    public final String g;
    public final long h;
    public final kgw i;
    public final kht j;
    public final kfu k;
    public final long l;
    public final khl m;
    public final iko n;
    public final jvs o;
    public final ina p;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public jxx(khs khsVar, long j, kcc kccVar, kbw kbwVar, kbx kbxVar, kbj kbjVar, String str, long j2, kgw kgwVar, kht khtVar, kfu kfuVar, long j3, khl khlVar, iko ikoVar, jvs jvsVar, ina inaVar) {
        this.a = khsVar;
        this.b = j;
        this.c = kccVar;
        this.d = kbwVar;
        this.e = kbxVar;
        this.f = kbjVar;
        this.g = str;
        this.h = j2;
        this.i = kgwVar;
        this.j = khtVar;
        this.k = kfuVar;
        this.l = j3;
        this.m = khlVar;
        this.n = ikoVar;
        this.o = jvsVar;
        this.p = inaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final float a() {
        return this.a.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long b() {
        return this.a.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final iiy c() {
        return this.a.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final jxx d(jxx jxxVar) {
        if (jxxVar == null) {
            return this;
        }
        khs khsVar = jxxVar.a;
        return jxz.b(this, khsVar.b(), khsVar.c(), khsVar.a(), jxxVar.b, jxxVar.c, jxxVar.d, jxxVar.e, jxxVar.f, jxxVar.g, jxxVar.h, jxxVar.i, jxxVar.j, jxxVar.k, jxxVar.l, jxxVar.m, jxxVar.n, jxxVar.o, jxxVar.p);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean e(jxx jxxVar) {
        if (this == jxxVar) {
            return true;
        }
        if (!kjl.e(this.b, jxxVar.b) || !fdbq.f(this.c, jxxVar.c) || !fdbq.f(this.d, jxxVar.d) || !fdbq.f(this.e, jxxVar.e) || !fdbq.f(this.f, jxxVar.f) || !fdbq.f(this.g, jxxVar.g) || !kjl.e(this.h, jxxVar.h) || !fdbq.f(this.i, jxxVar.i) || !fdbq.f(this.j, jxxVar.j) || !fdbq.f(this.k, jxxVar.k)) {
            return false;
        }
        long j = this.l;
        long j2 = jxxVar.l;
        long j3 = ije.a;
        return fcts.a(j, j2) && fdbq.f(this.o, jxxVar.o);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jxx)) {
            return false;
        }
        jxx jxxVar = (jxx) obj;
        return e(jxxVar) && f(jxxVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean f(jxx jxxVar) {
        return fdbq.f(this.a, jxxVar.a) && fdbq.f(this.m, jxxVar.m) && fdbq.f(this.n, jxxVar.n) && fdbq.f(this.p, jxxVar.p);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        long jB = b();
        long j = ije.a;
        int iA = fctr.a(jB);
        iiy iiyVarC = c();
        int iHashCode = (((iA * 31) + (iiyVarC != null ? iiyVarC.hashCode() : 0)) * 31) + Float.floatToIntBits(a());
        long j2 = this.b;
        long j3 = kjl.a;
        kcc kccVar = this.c;
        int iA2 = ((((iHashCode * 31) + kjk.a(j2)) * 31) + (kccVar != null ? kccVar.i : 0)) * 31;
        kbw kbwVar = this.d;
        int i = (iA2 + (kbwVar != null ? kbwVar.a : 0)) * 31;
        kbx kbxVar = this.e;
        int i2 = (i + (kbxVar != null ? kbxVar.a : 0)) * 31;
        kbj kbjVar = this.f;
        int iHashCode2 = (i2 + (kbjVar != null ? kbjVar.hashCode() : 0)) * 31;
        String str = this.g;
        int iHashCode3 = (((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + kjk.a(this.h)) * 31;
        kgw kgwVar = this.i;
        int iFloatToIntBits = (iHashCode3 + (kgwVar != null ? Float.floatToIntBits(kgwVar.a) : 0)) * 31;
        kht khtVar = this.j;
        int iHashCode4 = (iFloatToIntBits + (khtVar != null ? khtVar.hashCode() : 0)) * 31;
        kfu kfuVar = this.k;
        int iHashCode5 = (((iHashCode4 + (kfuVar != null ? kfuVar.hashCode() : 0)) * 31) + fctr.a(this.l)) * 31;
        khl khlVar = this.m;
        int i3 = (iHashCode5 + (khlVar != null ? khlVar.d : 0)) * 31;
        iko ikoVar = this.n;
        int iHashCode6 = (i3 + (ikoVar != null ? ikoVar.hashCode() : 0)) * 31;
        jvs jvsVar = this.o;
        int iHashCode7 = (iHashCode6 + (jvsVar != null ? jvsVar.hashCode() : 0)) * 31;
        ina inaVar = this.p;
        return iHashCode7 + (inaVar != null ? inaVar.hashCode() : 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "SpanStyle(color=" + ((Object) ije.g(b())) + ", brush=" + c() + ", alpha=" + a() + ", fontSize=" + ((Object) kjl.d(this.b)) + ", fontWeight=" + this.c + ", fontStyle=" + this.d + ", fontSynthesis=" + this.e + ", fontFamily=" + this.f + ", fontFeatureSettings=" + this.g + ", letterSpacing=" + ((Object) kjl.d(this.h)) + ", baselineShift=" + this.i + ", textGeometricTransform=" + this.j + ", localeList=" + this.k + ", background=" + ((Object) ije.g(this.l)) + ", textDecoration=" + this.m + ", shadow=" + this.n + ", platformStyle=" + this.o + ", drawStyle=" + this.p + ')';
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0093: CONSTRUCTOR 
      (wrap:long:?: TERNARY null = ((wrap:int:0x0002: ARITH (r37v0 int) & (1 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x0006: SGET  A[WRAPPED] (LINE:2) ije.h long) : (r19v0 long))
      (wrap:long:?: TERNARY null = ((wrap:int:0x000b: ARITH (r37v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x000f: SGET  A[WRAPPED] (LINE:3) kjl.a long) : (r21v0 long))
      (wrap:kcc:?: TERNARY null = ((wrap:int:0x0014: ARITH (r37v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (null kcc) : (r23v0 kcc))
      (wrap:kbw:?: TERNARY null = ((wrap:int:0x001c: ARITH (r37v0 int) & (8 int) A[WRAPPED]) != (0 int)) ? (null kbw) : (r24v0 kbw))
      (wrap:kbx:?: TERNARY null = ((wrap:int:0x0024: ARITH (r37v0 int) & (16 int) A[WRAPPED]) != (0 int)) ? (null kbx) : (r25v0 kbx))
      (wrap:kbj:?: TERNARY null = ((wrap:int:0x002c: ARITH (r37v0 int) & (32 int) A[WRAPPED]) != (0 int)) ? (null kbj) : (r26v0 kbj))
      (wrap:java.lang.String:?: TERNARY null = ((wrap:int:0x0034: ARITH (r37v0 int) & (64 int) A[WRAPPED]) != (0 int)) ? (null java.lang.String) : (r27v0 java.lang.String))
      (wrap:long:?: TERNARY null = ((wrap:int:0x003c: ARITH (r37v0 int) & (128 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x0040: SGET  A[WRAPPED] (LINE:4) kjl.a long) : (r28v0 long))
      (wrap:kgw:?: TERNARY null = ((wrap:int:0x0045: ARITH (r37v0 int) & (256 int) A[WRAPPED]) != (0 int)) ? (null kgw) : (r30v0 kgw))
      (wrap:kht:?: TERNARY null = ((wrap:int:0x004d: ARITH (r37v0 int) & (512 int) A[WRAPPED]) != (0 int)) ? (null kht) : (r31v0 kht))
      (wrap:kfu:?: TERNARY null = ((wrap:int:0x0055: ARITH (r37v0 int) & (1024 int) A[WRAPPED]) != (0 int)) ? (null kfu) : (r32v0 kfu))
      (wrap:long:?: TERNARY null = ((wrap:int:0x005d: ARITH (r37v0 int) & (2048 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x0061: SGET  A[WRAPPED] (LINE:5) ije.h long) : (r33v0 long))
      (wrap:khl:?: TERNARY null = ((wrap:int:0x0066: ARITH (r37v0 int) & (4096 int) A[WRAPPED]) != (0 int)) ? (null khl) : (r35v0 khl))
      (wrap:iko:?: TERNARY null = ((wrap:int:0x006e: ARITH (r37v0 int) & (8192 int) A[WRAPPED]) != (0 int)) ? (null iko) : (r36v0 iko))
     A[MD:(long, long, kcc, kbw, kbx, kbj, java.lang.String, long, kgw, kht, kfu, long, khl, iko):void (m)] (LINE:6) call: jxx.<init>(long, long, kcc, kbw, kbx, kbj, java.lang.String, long, kgw, kht, kfu, long, khl, iko):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ jxx(long j, long j2, kcc kccVar, kbw kbwVar, kbx kbxVar, kbj kbjVar, String str, long j3, kgw kgwVar, kht khtVar, kfu kfuVar, long j4, khl khlVar, iko ikoVar, int i) {
        this((i & 1) != 0 ? ije.h : j, (i & 2) != 0 ? kjl.a : j2, (i & 4) != 0 ? null : kccVar, (i & 8) != 0 ? null : kbwVar, (i & 16) != 0 ? null : kbxVar, (i & 32) != 0 ? null : kbjVar, (i & 64) != 0 ? null : str, (i & 128) != 0 ? kjl.a : j3, (i & 256) != 0 ? null : kgwVar, (i & 512) != 0 ? null : khtVar, (i & 1024) != 0 ? null : kfuVar, (i & 2048) != 0 ? ije.h : j4, (i & 4096) != 0 ? null : khlVar, (i & 8192) != 0 ? null : ikoVar);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0024: CONSTRUCTOR 
      (wrap:khs:0x0000: INVOKE (r21v0 long) STATIC call: khq.a(long):khs A[MD:(long):khs (m), WRAPPED] (LINE:7))
      (r23v0 long)
      (r25v0 kcc)
      (r26v0 kbw)
      (r27v0 kbx)
      (r28v0 kbj)
      (r29v0 java.lang.String)
      (r30v0 long)
      (r32v0 kgw)
      (r33v0 kht)
      (r34v0 kfu)
      (r35v0 long)
      (r37v0 khl)
      (r38v0 iko)
      (null jvs)
      (null ina)
     A[MD:(khs, long, kcc, kbw, kbx, kbj, java.lang.String, long, kgw, kht, kfu, long, khl, iko, jvs, ina):void (m)] (LINE:8) call: jxx.<init>(khs, long, kcc, kbw, kbx, kbj, java.lang.String, long, kgw, kht, kfu, long, khl, iko, jvs, ina):void type: THIS */
    public /* synthetic */ jxx(long j, long j2, kcc kccVar, kbw kbwVar, kbx kbxVar, kbj kbjVar, String str, long j3, kgw kgwVar, kht khtVar, kfu kfuVar, long j4, khl khlVar, iko ikoVar) {
        this(khq.a(j), j2, kccVar, kbwVar, kbxVar, kbjVar, str, j3, kgwVar, khtVar, kfuVar, j4, khlVar, ikoVar, null, null);
    }
}
