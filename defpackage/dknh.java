package defpackage;

import com.android.vcard.VCardConstants;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dknh {
    public final dknr a;
    public final dkng b;
    public final int c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dknh(int i, dknr dknrVar, dkng dkngVar) {
        this.c = i;
        this.a = dknrVar;
        this.b = dkngVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dknh)) {
            return false;
        }
        dknh dknhVar = (dknh) obj;
        return this.c == dknhVar.c && fdbq.f(this.a, dknhVar.a) && fdbq.f(this.b, dknhVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (((this.c * 31) + this.a.hashCode()) * 31) + 1231;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        StringBuilder sb = new StringBuilder("ProgressBarOverlayUiData(progressBarPosition=");
        int i = this.c;
        sb.append((Object) (i != 1 ? i != 2 ? "CENTER" : VCardConstants.PROPERTY_END : "START"));
        sb.append(", progressBarUiData=");
        sb.append(this.a);
        sb.append(", flags=");
        sb.append(this.b);
        sb.append(")");
        return sb.toString();
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0006: CONSTRUCTOR 
      (r3v0 int)
      (r4v0 dknr)
      (wrap:dkng:0x0003: CONSTRUCTOR (null byte[]) A[MD:(byte[]):void (m), WRAPPED] (LINE:2) call: dkng.<init>(byte[]):void type: CONSTRUCTOR)
     A[MD:(int, dknr, dkng):void (m)] (LINE:3) call: dknh.<init>(int, dknr, dkng):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ dknh(int i, dknr dknrVar) {
        this(i, dknrVar, new dkng(null));
    }
}
