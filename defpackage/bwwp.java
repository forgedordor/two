package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class bwwp extends bwzx {
    public final Thread a;
    public final dqsb b;
    public final long c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bwwp(Thread thread, dqsb dqsbVar, long j) {
        this.a = thread;
        this.b = dqsbVar;
        this.c = j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bwzx
    public final long a() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bwzx
    public final dqsb b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bwzx
    public final Thread c() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bwzx) {
            bwzx bwzxVar = (bwzx) obj;
            if (this.a.equals(bwzxVar.c()) && this.b.equals(bwzxVar.b()) && this.c == bwzxVar.a()) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
        long j = this.c;
        return (iHashCode * 1000003) ^ ((int) (j ^ (j >>> 32)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        dqsb dqsbVar = this.b;
        return "WriteLockHolder{thread=" + this.a.toString() + ", loggingTag=" + dqsbVar.toString() + ", startTime=" + this.c + "}";
    }
}
