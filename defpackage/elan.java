package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
abstract class elan extends elat {
    private final int a;
    private final int[] b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public elan(int i, int[] iArr) {
        this.a = i;
        this.b = iArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.elat
    public final int c(int i) {
        return this.b[i];
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.elat
    public final int d() {
        return this.b.length;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.elat
    public final int e() {
        return this.a;
    }
}
