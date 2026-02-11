package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dqay {
    public final dqax a;
    public final dqaw b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dqay(dqax dqaxVar, dqaw dqawVar) {
        this.a = dqaxVar;
        this.b = dqawVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dqay)) {
            return false;
        }
        dqay dqayVar = (dqay) obj;
        return fdbq.f(this.a, dqayVar.a) && fdbq.f(this.b, dqayVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        dqaw dqawVar = this.b;
        return iHashCode + (dqawVar == null ? 0 : dqawVar.hashCode());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "ReactiveSpanResolver(rowSpanCountResolver=" + this.a + ", itemSpanSizeResolver=" + this.b + ")";
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0001: CONSTRUCTOR (r2v0 dqax), (null dqaw) A[MD:(dqax, dqaw):void (m)] (LINE:2) call: dqay.<init>(dqax, dqaw):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ dqay(dqax dqaxVar) {
        this(dqaxVar, null);
    }
}
