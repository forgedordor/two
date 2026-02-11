package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class ceak {
    public int a;
    public int b;
    final /* synthetic */ ceal c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ceak(ceal cealVar) {
        this.c = cealVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final int a() {
        int i = this.b;
        ceal cealVar = this.c;
        if (i == cealVar.c.a) {
            return cealVar.b - this.a;
        }
        throw new RuntimeException("BUG: Invalid call to getLength()");
    }
}
