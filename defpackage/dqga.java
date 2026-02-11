package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dqga {
    public final fdvc a;
    public final List b;
    public final boolean c;
    public final fdvc d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dqga() {
        this(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dqga)) {
            return false;
        }
        dqga dqgaVar = (dqga) obj;
        return fdbq.f(this.a, dqgaVar.a) && fdbq.f(this.b, dqgaVar.b) && this.c == dqgaVar.c && fdbq.f(this.d, dqgaVar.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + (true != this.c ? 1237 : 1231)) * 31) + this.d.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "VoiceMoodConfiguration(enabled=" + this.a + ", voiceMoods=" + this.b + ", animateVoiceMoodOptions=" + this.c + ", isAnimationsSettingEnabled=" + this.d + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public dqga(fdvc fdvcVar, List list, boolean z, fdvc fdvcVar2) {
        fdvcVar.getClass();
        this.a = fdvcVar;
        this.b = list;
        this.c = z;
        this.d = fdvcVar2;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0014: CONSTRUCTOR 
      (wrap:fduf:0x0005: INVOKE false STATIC call: fdvf.a(java.lang.Object):fduf A[MD:(java.lang.Object):fduf (m), WRAPPED] (LINE:3))
      (wrap:fcvo:0x0009: SGET  A[WRAPPED] fcvo.a fcvo)
      false
      (wrap:fduf:0x0010: INVOKE true STATIC call: fdvf.a(java.lang.Object):fduf A[MD:(java.lang.Object):fduf (m), WRAPPED] (LINE:4))
     A[MD:(fdvc, java.util.List, boolean, fdvc):void (m)] (LINE:5) call: dqga.<init>(fdvc, java.util.List, boolean, fdvc):void type: THIS */
    public /* synthetic */ dqga(byte[] bArr) {
        this(fdvf.a(false), fcvo.a, false, fdvf.a(true));
    }
}
