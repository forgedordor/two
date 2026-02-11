package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eaxm extends eayt {
    private final long a;
    private final ekgb b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eaxm(long j, ekgb ekgbVar) {
        this.a = j;
        if (ekgbVar == null) {
            throw new NullPointerException("Null reportIds");
        }
        this.b = ekgbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eayt
    public final long a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eayt
    public final ekgb b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof eayt) {
            eayt eaytVar = (eayt) obj;
            if (this.a == eaytVar.a() && ekjz.h(this.b, eaytVar.b())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        long j = this.a;
        return ((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "MetricAndReportIds{metricId=" + this.a + ", reportIds=" + this.b.toString() + "}";
    }
}
