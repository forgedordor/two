package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vvr implements vvs, dlti {
    public final dltd a;
    public final vvq b;
    public final vvl c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vvr(dltd dltdVar, vvq vvqVar) {
        dltdVar.getClass();
        this.a = dltdVar;
        this.b = vvqVar;
        this.c = vvqVar.a;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0004: CONSTRUCTOR (wrap:dltd:0x0000: IGET (r1v0 vvr) A[WRAPPED] (LINE:1) vvr.a dltd), (r2v0 vvq) A[MD:(dltd, vvq):void (m)] (LINE:5) call: vvr.<init>(dltd, vvq):void type: CONSTRUCTOR */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ vvr b(vvr vvrVar, vvq vvqVar) {
        return new vvr(vvrVar.a, vvqVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vvs
    public final vvl a() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vvr)) {
            return false;
        }
        vvr vvrVar = (vvr) obj;
        return fdbq.f(this.a, vvrVar.a) && fdbq.f(this.b, vvrVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dlti
    public final Object fp() {
        return this.a.fp();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Processed(attachment=" + this.a.fq() + ", metadata=" + this.b + ")";
    }
}
