package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fddq extends fddo implements fddn {
    public static final fddq d = new fddq(1, 0);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fddq(int i, int i2) {
        super(i, i2, 1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fddo, defpackage.fddn
    public final boolean a() {
        return this.a > this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fddn
    public final /* bridge */ /* synthetic */ Comparable b() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fddn
    public final /* bridge */ /* synthetic */ Comparable c() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Integer e() {
        return Integer.valueOf(this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fddo
    public final boolean equals(Object obj) {
        if (obj instanceof fddq) {
            if (a() && ((fddq) obj).a()) {
                return true;
            }
            fddq fddqVar = (fddq) obj;
            return this.a == fddqVar.a && this.b == fddqVar.b;
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Integer f() {
        return Integer.valueOf(this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean g(int i) {
        return this.a <= i && i <= this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fddo
    public final int hashCode() {
        if (a()) {
            return -1;
        }
        return (this.a * 31) + this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fddo
    public final String toString() {
        return this.a + ".." + this.b;
    }
}
