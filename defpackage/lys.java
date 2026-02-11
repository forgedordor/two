package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class lys extends lyp {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public lys() {
        this((byte[]) null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lyp
    public final Object a(lyo lyoVar) {
        return this.b.get(lyoVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(lyo lyoVar, Object obj) {
        this.b.put(lyoVar, obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public lys(lyp lypVar) {
        lypVar.getClass();
        this.b.putAll(lypVar.b);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0002: CONSTRUCTOR (wrap:lyn:0x0000: SGET  A[WRAPPED] (LINE:5) lyn.a lyn) A[MD:(lyp):void (m)] (LINE:6) call: lys.<init>(lyp):void type: THIS */
    public /* synthetic */ lys(byte[] bArr) {
        this(lyn.a);
    }
}
