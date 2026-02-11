package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class egmp extends egmt {
    public final evuh a;
    public final int b;
    public final long c;
    public final int d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public egmp(evuh evuhVar, int i, long j, int i2) {
        this.a = evuhVar;
        this.b = i;
        this.c = j;
        this.d = i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egmt
    public final int a() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egmt
    public final long b() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egmt
    public final evuh c() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egmt
    public final int d() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof egmt) {
            egmt egmtVar = (egmt) obj;
            if (this.a.equals(egmtVar.c()) && this.b == egmtVar.a()) {
                egmtVar.e();
                if (this.c == egmtVar.b() && this.d == egmtVar.d()) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode() ^ 1000003;
        long j = this.c;
        return (((((iHashCode * 1000003) ^ this.b) * (-721379959)) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "KeyValueCacheConfig{valueDefaultInstance=" + this.a.toString() + ", maxSizeBytes=" + this.b + ", maxEntryCount=0, filterAfterWriteMs=" + this.c + ", storage=" + ehvi.a(this.d) + "}";
    }

    @Override // defpackage.egmt
    public final void e() {
    }
}
