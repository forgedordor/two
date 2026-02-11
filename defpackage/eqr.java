package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class eqr {
    public final Object[] a;
    public final int b;
    private final cve c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eqr(fddq fddqVar, enm enmVar) {
        eqp eqpVarB = enmVar.b();
        final int i = fddqVar.a;
        if (i < 0) {
            ebs.d("negative nearestRange.first");
        }
        final int iMin = Math.min(fddqVar.b, eqpVarB.b - 1);
        if (iMin < i) {
            this.c = cvf.a();
            this.a = new Object[0];
            this.b = 0;
            return;
        }
        int i2 = (iMin - i) + 1;
        this.a = new Object[i2];
        this.b = i;
        final cuq cuqVar = new cuq(i2);
        fdap fdapVar = new fdap() { // from class: eqq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Removed duplicated region for block: B:10:0x0043 A[LOOP:0: B:4:0x001f->B:10:0x0043, LOOP_END] */
            /* JADX WARN: Removed duplicated region for block: B:13:0x0046 A[EDGE_INSN: B:13:0x0046->B:11:0x0046 BREAK  A[LOOP:0: B:4:0x001f->B:10:0x0043], SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:7:0x002d  */
            @Override // defpackage.fdap
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invoke(Object obj) {
                Object emvVar;
                emx emxVar = (emx) obj;
                fdap fdapVarA = ((enl) emxVar.c).a();
                int i3 = emxVar.a;
                int iMax = Math.max(i, i3);
                int iMin2 = Math.min(iMin, (emxVar.b + i3) - 1);
                if (iMax <= iMin2) {
                    while (true) {
                        if (fdapVarA == null) {
                            emvVar = new emv(iMax);
                            eqr eqrVar = this;
                            cuqVar.c(emvVar, iMax);
                            eqrVar.a[iMax - eqrVar.b] = emvVar;
                            if (iMax != iMin2) {
                                break;
                            }
                            iMax++;
                        } else {
                            emvVar = fdapVarA.invoke(Integer.valueOf(iMax - i3));
                            if (emvVar == null) {
                            }
                            eqr eqrVar2 = this;
                            cuqVar.c(emvVar, iMax);
                            eqrVar2.a[iMax - eqrVar2.b] = emvVar;
                            if (iMax != iMin2) {
                            }
                        }
                    }
                }
                return fctx.a;
            }
        };
        if (i < 0 || i >= eqpVarB.b) {
            ebs.e("Index " + i + ", size " + eqpVarB.b);
        }
        if (iMin < 0 || iMin >= eqpVarB.b) {
            ebs.e("Index " + iMin + ", size " + eqpVarB.b);
        }
        if (iMin < i) {
            ebs.c("toIndex (" + iMin + ") should be not smaller than fromIndex (" + i + ')');
        }
        hum humVar = eqpVarB.a;
        int iA = emy.a(humVar, i);
        int i3 = ((emx) humVar.a[iA]).a;
        while (i3 <= iMin) {
            emx emxVar = (emx) humVar.a[iA];
            fdapVar.invoke(emxVar);
            i3 += emxVar.b;
            iA++;
        }
        this.c = cuqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int a(Object obj) {
        cve cveVar = this.c;
        int iE = cveVar.e(obj);
        if (iE >= 0) {
            return cveVar.c[iE];
        }
        return -1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object b(int i) {
        int i2 = i - this.b;
        if (i2 < 0) {
            return null;
        }
        Object[] objArr = this.a;
        if (i2 < objArr.length) {
            return objArr[i2];
        }
        return null;
    }
}
