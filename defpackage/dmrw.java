package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dmrw {
    public final List a;
    public final boolean b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dmrw() {
        this(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dmrw)) {
            return false;
        }
        dmrw dmrwVar = (dmrw) obj;
        return fdbq.f(this.a, dmrwVar.a) && this.b == dmrwVar.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a.hashCode() * 31) + (true != this.b ? 1237 : 1231);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "CameraEffectsState(effects=" + this.a + ", isInitializingEffect=" + this.b + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public dmrw(List list, boolean z) {
        this.a = list;
        this.b = z;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0003: CONSTRUCTOR (wrap:fcvo:0x0000: SGET  A[WRAPPED] (LINE:3) fcvo.a fcvo), false A[MD:(java.util.List, boolean):void (m)] (LINE:3) call: dmrw.<init>(java.util.List, boolean):void type: THIS */
    public /* synthetic */ dmrw(byte[] bArr) {
        this(fcvo.a, false);
    }
}
