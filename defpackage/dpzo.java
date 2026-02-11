package defpackage;

import j$.time.Duration;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dpzo {
    public final dpzk a;
    public final Duration b;
    public final long c;
    public final jyq d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dpzo(dpzk dpzkVar, Duration duration, long j, jyq jyqVar) {
        jyqVar.getClass();
        this.a = dpzkVar;
        this.b = duration;
        this.c = j;
        this.d = jyqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dpzo)) {
            return false;
        }
        dpzo dpzoVar = (dpzo) obj;
        if (!fdbq.f(this.a, dpzoVar.a) || !fdbq.f(this.b, dpzoVar.b)) {
            return false;
        }
        long j = this.c;
        long j2 = dpzoVar.c;
        long j3 = ije.a;
        return fcts.a(j, j2) && fdbq.f(this.d, dpzoVar.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        dpzk dpzkVar = this.a;
        int iHashCode = ((dpzkVar == null ? 0 : dpzkVar.hashCode()) * 31) + this.b.hashCode();
        long j = this.c;
        long j2 = ije.a;
        return (((iHashCode * 31) + fctr.a(j)) * 31) + this.d.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "TimerData(dotData=" + this.a + ", time=" + this.b + ", textColor=" + ije.g(this.c) + ", textStyle=" + this.d + ")";
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0005: CONSTRUCTOR (null dpzk), (r7v0 j$.time.Duration), (r8v0 long), (r10v0 jyq) A[MD:(dpzk, j$.time.Duration, long, jyq):void (m)] (LINE:2) call: dpzo.<init>(dpzk, j$.time.Duration, long, jyq):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ dpzo(Duration duration, long j, jyq jyqVar) {
        this(null, duration, j, jyqVar);
    }
}
