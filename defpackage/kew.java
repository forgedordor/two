package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class kew {
    public static final hyr a = new hyu(new fdat() { // from class: keu
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdat
        public final Object a(Object obj, Object obj2) {
            hya hyaVar = (hya) obj;
            kew kewVar = (kew) obj2;
            return fcva.f(jxp.a(kewVar.b, jxp.a, hyaVar), jxp.a(new jyo(kewVar.c), jxp.p, hyaVar));
        }
    }, new fdap() { // from class: kev
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdap
        public final Object invoke(Object obj) {
            obj.getClass();
            List list = (List) obj;
            Object obj2 = list.get(0);
            jyo jyoVar = null;
            juo juoVar = (fdbq.f(obj2, false) || obj2 == null) ? null : (juo) jxp.a.a(obj2);
            juoVar.getClass();
            Object obj3 = list.get(1);
            long j = jyo.a;
            hyr hyrVar = jxp.p;
            if (!fdbq.f(obj3, false) && obj3 != null) {
                jyoVar = (jyo) hyrVar.a(obj3);
            }
            jyoVar.getClass();
            return new kew(juoVar, jyoVar.b);
        }
    });
    public final juo b;
    public final long c;
    public final jyo d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public kew(juo juoVar, long j, jyo jyoVar) {
        this.b = juoVar;
        this.c = jyp.b(j, a().length());
        this.d = jyoVar != null ? new jyo(jyp.b(jyoVar.b, a().length())) : null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ kew b(kew kewVar, juo juoVar, long j, int i) {
        if ((i & 1) != 0) {
            juoVar = kewVar.b;
        }
        if ((i & 2) != 0) {
            j = kewVar.c;
        }
        return new kew(juoVar, j, (i & 4) != 0 ? kewVar.d : null);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x000b: CONSTRUCTOR 
      (wrap:juo:0x0008: CONSTRUCTOR (r5v0 java.lang.String) A[MD:(java.lang.String):void (m), WRAPPED] (LINE:9) call: juo.<init>(java.lang.String):void type: CONSTRUCTOR)
      (wrap:long:0x0000: IGET (r4v0 kew) A[WRAPPED] (LINE:1) kew.c long)
      (wrap:jyo:0x0002: IGET (r4v0 kew) A[WRAPPED] (LINE:3) kew.d jyo)
     A[MD:(juo, long, jyo):void (m)] (LINE:12) call: kew.<init>(juo, long, jyo):void type: CONSTRUCTOR */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ kew c(kew kewVar, String str) {
        return new kew(new juo(str), kewVar.c, kewVar.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String a() {
        return this.b.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kew)) {
            return false;
        }
        kew kewVar = (kew) obj;
        return jyo.h(this.c, kewVar.c) && fdbq.f(this.d, kewVar.d) && fdbq.f(this.b, kewVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        long j = jyo.a;
        jyo jyoVar = this.d;
        return ((iHashCode + jyn.a(this.c)) * 31) + (jyoVar != null ? jyn.a(jyoVar.b) : 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "TextFieldValue(text='" + ((Object) this.b) + "', selection=" + ((Object) jyo.f(this.c)) + ", composition=" + this.d + ')';
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0001: CONSTRUCTOR (r2v0 juo), (r3v0 long), (wrap:jyo:?: CAST (jyo) (null jyo)) A[MD:(juo, long, jyo):void (m)] (LINE:3) call: kew.<init>(juo, long, jyo):void type: THIS */
    public /* synthetic */ kew(juo juoVar, long j) {
        this(juoVar, j, (jyo) null);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0012: CONSTRUCTOR 
      (wrap:juo:0x000e: CONSTRUCTOR 
      (wrap:java.lang.String:?: TERNARY null = ((1 int) == (wrap:int:0x0007: ARITH (r5v0 int) & (1 int) A[WRAPPED])) ? ("") : (r2v0 java.lang.String))
     A[MD:(java.lang.String):void (m), WRAPPED] (LINE:5) call: juo.<init>(java.lang.String):void type: CONSTRUCTOR)
      (wrap:long:?: TERNARY null = ((wrap:int:0x0000: ARITH (r5v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (wrap:long:0x0004: SGET  A[WRAPPED] (LINE:4) jyo.a long) : (r3v0 long))
      (wrap:jyo:?: CAST (jyo) (null jyo))
     A[MD:(juo, long, jyo):void (m)] (LINE:6) call: kew.<init>(juo, long, jyo):void type: THIS */
    public /* synthetic */ kew(String str, long j, int i) {
        this(new juo(1 == (i & 1) ? "" : str), (i & 2) != 0 ? jyo.a : j, (jyo) null);
    }
}
