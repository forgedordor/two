package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ekns extends eknj {
    final Object a;
    int b;
    final /* synthetic */ eknt c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ekns(eknt ekntVar, int i) {
        this.c = ekntVar;
        this.a = ekntVar.a[i];
        this.b = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    @Override // defpackage.eknh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a() {
        int i = this.b;
        if (i != -1) {
            eknt ekntVar = this.c;
            if (i >= ekntVar.c || !ejwh.a(this.a, ekntVar.a[i])) {
                this.b = this.c.d(this.a);
            }
        }
        int i2 = this.b;
        if (i2 == -1) {
            return 0;
        }
        return this.c.b[i2];
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eknh
    public final Object b() {
        return this.a;
    }
}
