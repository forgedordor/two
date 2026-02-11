package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class jyx {
    private final jzj a;
    private int b = -1;
    private float c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public jyx(jzj jzjVar) {
        this.a = jzjVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final float e(int i, boolean z, boolean z2, boolean z3) {
        boolean z4;
        int i2 = 1;
        if (z) {
            jzj jzjVar = this.a;
            int iA = jyz.a(jzjVar.e, i);
            z4 = i == jzjVar.n(iA) || i == jzjVar.k(iA);
        }
        int i3 = i * 4;
        if (!z3) {
            i2 = z4 ? 2 : 3;
        } else if (z4) {
            i2 = 0;
        }
        int i4 = i3 + i2;
        if (this.b == i4) {
            return this.c;
        }
        float f = z3 ? this.a.f(i, z) : this.a.g(i, z);
        if (z2) {
            this.b = i4;
            this.c = f;
        }
        return f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final float a(int i) {
        return e(i, false, false, true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final float b(int i) {
        return e(i, true, true, true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final float c(int i) {
        return e(i, false, false, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final float d(int i) {
        return e(i, true, true, false);
    }
}
