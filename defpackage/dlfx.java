package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dlfx implements kel {
    final /* synthetic */ int a;
    final /* synthetic */ juo b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dlfx(int i, juo juoVar) {
        this.a = i;
        this.b = juoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kel
    public final int a(int i) {
        return i + this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kel
    public final int b(int i) {
        return fddu.i(i - this.a, 0, this.b.b.length());
    }
}
