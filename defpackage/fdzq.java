package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public class fdzq {
    private final fdhx a = new fdhx(0, fdia.a);
    public fdzr[] b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void h(int i, int i2) {
        fdzr[] fdzrVarArr = this.b;
        fdzrVarArr.getClass();
        fdzr fdzrVar = fdzrVarArr[i2];
        fdzrVar.getClass();
        fdzr fdzrVar2 = fdzrVarArr[i];
        fdzrVar2.getClass();
        fdzrVarArr[i] = fdzrVar;
        fdzrVarArr[i2] = fdzrVar2;
        fdzrVar.e(i);
        fdzrVar2.e(i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int a() {
        return this.a.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final fdzr b() {
        fdzr[] fdzrVarArr = this.b;
        if (fdzrVarArr != null) {
            return fdzrVarArr[0];
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final fdzr c() {
        fdzr fdzrVarB;
        synchronized (this) {
            fdzrVarB = b();
        }
        return fdzrVarB;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final fdzr d(int i) {
        boolean z = fdkb.a;
        fdzr[] fdzrVarArr = this.b;
        fdzrVarArr.getClass();
        e(a() - 1);
        if (i < a()) {
            h(i, a());
            int i2 = i - 1;
            if (i > 0) {
                int i3 = i2 / 2;
                fdzr fdzrVar = fdzrVarArr[i];
                fdzrVar.getClass();
                fdzr fdzrVar2 = fdzrVarArr[i3];
                fdzrVar2.getClass();
                if (((Comparable) fdzrVar).compareTo(fdzrVar2) >= 0) {
                    while (true) {
                        int i4 = i + i;
                        int i5 = i4 + 1;
                        if (i5 >= a()) {
                            break;
                        }
                        fdzr[] fdzrVarArr2 = this.b;
                        fdzrVarArr2.getClass();
                        int i6 = i4 + 2;
                        if (i6 < a()) {
                            fdzr fdzrVar3 = fdzrVarArr2[i6];
                            fdzrVar3.getClass();
                            fdzr fdzrVar4 = fdzrVarArr2[i5];
                            fdzrVar4.getClass();
                            if (((Comparable) fdzrVar3).compareTo(fdzrVar4) >= 0) {
                                i6 = i5;
                            }
                            fdzr fdzrVar5 = fdzrVarArr2[i];
                            fdzrVar5.getClass();
                            fdzr fdzrVar6 = fdzrVarArr2[i6];
                            fdzrVar6.getClass();
                            if (((Comparable) fdzrVar5).compareTo(fdzrVar6) <= 0) {
                                break;
                            }
                            h(i, i6);
                            i = i6;
                        }
                    }
                } else {
                    h(i, i3);
                    f(i3);
                }
            }
        }
        fdzr fdzrVar7 = fdzrVarArr[a()];
        fdzrVar7.getClass();
        fdzrVar7.d(null);
        fdzrVar7.e(-1);
        fdzrVarArr[a()] = null;
        return fdzrVar7;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(int i) {
        this.a.c = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(int i) {
        while (i > 0) {
            fdzr[] fdzrVarArr = this.b;
            fdzrVarArr.getClass();
            int i2 = (i - 1) >> 1;
            fdzr fdzrVar = fdzrVarArr[i2];
            fdzrVar.getClass();
            fdzr fdzrVar2 = fdzrVarArr[i];
            fdzrVar2.getClass();
            if (((Comparable) fdzrVar).compareTo(fdzrVar2) <= 0) {
                return;
            }
            h(i, i2);
            i = i2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean g() {
        return a() == 0;
    }
}
