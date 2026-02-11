package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class nsa extends nrs {
    public final long a;
    public final long b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public nsa(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static long d(mfr mfrVar, long j) {
        long j2 = mfrVar.j();
        if ((128 & j2) != 0) {
            return 8589934591L & ((((j2 & 1) << 32) | mfrVar.r()) + j);
        }
        return -9223372036854775807L;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nrs
    public final String toString() {
        return "SCTE-35 TimeSignalCommand { ptsTime=" + this.a + ", playbackPositionUs= " + this.b + " }";
    }
}
