package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cucx {
    public final boolean a;
    public final dlcn b;
    public final dlbt c;
    public final cucw d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cucx(boolean z, dlcn dlcnVar, dlbt dlbtVar, cucw cucwVar) {
        this.a = z;
        this.b = dlcnVar;
        this.c = dlbtVar;
        this.d = cucwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cucx)) {
            return false;
        }
        cucx cucxVar = (cucx) obj;
        return this.a == cucxVar.a && fdbq.f(this.b, cucxVar.b) && fdbq.f(this.c, cucxVar.c) && fdbq.f(this.d, cucxVar.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        dlcn dlcnVar = this.b;
        int iHashCode = ((true != this.a ? 1237 : 1231) * 31) + (dlcnVar == null ? 0 : dlcnVar.hashCode());
        dlbt dlbtVar = this.c;
        return (((iHashCode * 31) + (dlbtVar != null ? dlbtVar.hashCode() : 0)) * 31) + this.d.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "SimSelectorRowUiData(visible=" + this.a + ", simBarUiData=" + this.b + ", simBar2UiData=" + this.c + ", flags=" + this.d + ")";
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0007: CONSTRUCTOR 
      false
      (null dlcn)
      (null dlbt)
      (wrap:cucw:0x0003: CONSTRUCTOR (wrap:byte[]:?: CAST (byte[]) (null byte[])) A[MD:(byte[]):void (m), WRAPPED] (LINE:2) call: cucw.<init>(byte[]):void type: CONSTRUCTOR)
     A[MD:(boolean, dlcn, dlbt, cucw):void (m)] (LINE:3) call: cucx.<init>(boolean, dlcn, dlbt, cucw):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ cucx() {
        this(false, null, null, new cucw((byte[]) null));
    }
}
