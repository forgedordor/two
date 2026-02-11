package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wmv {
    public static final wmu a = new wmu();
    public final doin b;
    public final doht c;
    public final Long d;
    public final boolean e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wmv() {
        this(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wmv)) {
            return false;
        }
        wmv wmvVar = (wmv) obj;
        return this.b == wmvVar.b && fdbq.f(this.c, wmvVar.c) && fdbq.f(this.d, wmvVar.d) && this.e == wmvVar.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = (this.b.hashCode() * 31) + this.c.hashCode();
        Long l = this.d;
        return (((iHashCode * 31) + (l == null ? 0 : l.hashCode())) * 31) + (true != this.e ? 1237 : 1231);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "ConvertOptions(quality=" + this.b + ", capabilities=" + this.c + ", maxAttachmentSizeBytes=" + this.d + ", download=" + this.e + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public wmv(wnn wnnVar, boolean z) {
        this(wnnVar.a, wnnVar.b, wnnVar.c, z);
    }

    public wmv(doin doinVar, doht dohtVar, Long l, boolean z) {
        doinVar.getClass();
        this.b = doinVar;
        this.c = dohtVar;
        this.d = l;
        this.e = z;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x000a: CONSTRUCTOR 
      (wrap:doin:0x0000: SGET  A[WRAPPED] (LINE:4) doin.d doin)
      (wrap:doht:0x0006: CONSTRUCTOR (null dogm), (7 int) A[MD:(dogm, int):void (m), WRAPPED] call: doht.<init>(dogm, int):void type: CONSTRUCTOR)
      (null java.lang.Long)
      false
     A[MD:(doin, doht, java.lang.Long, boolean):void (m)] (LINE:5) call: wmv.<init>(doin, doht, java.lang.Long, boolean):void type: THIS */
    public /* synthetic */ wmv(byte[] bArr) {
        this(doin.d, new doht(null, 7), null, false);
    }
}
