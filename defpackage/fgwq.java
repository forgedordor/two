package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fgwq implements fgwp {
    final int a;
    final fgyu b;
    final int c;
    final int d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fgwq(fgyu fgyuVar, int i, fgzo fgzoVar, int i2, long j) {
        this.b = fgyuVar;
        this.a = i;
        long j2 = fgzoVar != null ? fgzoVar.b : 0L;
        this.c = i2;
        this.d = fgwr.a(j2, j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgwp
    public final int a(int i) {
        return this.c - i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgwp
    public final boolean b() {
        return ((int) (System.currentTimeMillis() / 1000)) >= this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgwp
    public final int c() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        int i = this.a;
        if (i == 0) {
            StringBuffer stringBuffer2 = new StringBuffer("NXDOMAIN ");
            stringBuffer2.append(this.b);
            stringBuffer.append(stringBuffer2.toString());
        } else {
            StringBuffer stringBuffer3 = new StringBuffer("NXRRSET ");
            stringBuffer3.append(this.b);
            stringBuffer3.append(" ");
            stringBuffer3.append(fhag.a(i));
            stringBuffer.append(stringBuffer3.toString());
        }
        stringBuffer.append(" cl = ");
        stringBuffer.append(this.c);
        return stringBuffer.toString();
    }
}
