package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dmrv {
    public final dzub a;
    public final String b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dmrv(dzub dzubVar, String str) {
        this.a = dzubVar;
        this.b = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dmrv)) {
            return false;
        }
        dmrv dmrvVar = (dmrv) obj;
        return fdbq.f(this.a, dmrvVar.a) && fdbq.f(this.b, dmrvVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "EffectsTimerEvent(timerEvent=" + this.a + ", effectId=" + this.b + ")";
    }
}
