package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class erx {
    public final int a;
    public final List b;
    public final long c;
    public final Object d;
    public final boolean e;
    public final int f;
    public final int[] g;
    public int h;
    public int i;
    private final ibx j;
    private final kji k;
    private final icc l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public erx(int i, List list, long j, Object obj, dwm dwmVar, ibx ibxVar, icc iccVar, kji kjiVar) {
        this.a = i;
        this.b = list;
        this.c = j;
        this.d = obj;
        this.j = ibxVar;
        this.l = iccVar;
        this.k = kjiVar;
        this.e = dwmVar == dwm.a;
        int size = list.size();
        int iMax = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iyl iylVar = (iyl) list.get(i2);
            iMax = Math.max(iMax, !this.e ? iylVar.b : iylVar.a);
        }
        this.f = iMax;
        int size2 = this.b.size();
        this.g = new int[size2 + size2];
        this.i = Integer.MIN_VALUE;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(int i) {
        this.h += i;
        int i2 = 0;
        while (true) {
            int[] iArr = this.g;
            if (i2 >= iArr.length) {
                return;
            }
            if (this.e) {
                if (i2 % 2 == 1) {
                    iArr[i2] = iArr[i2] + i;
                }
            } else if (i2 % 2 == 0) {
            }
            i2++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(int i, int i2, int i3) {
        int i4;
        this.h = i;
        boolean z = this.e;
        this.i = true != z ? i2 : i3;
        List list = this.b;
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            iyl iylVar = (iyl) list.get(i5);
            int i6 = i5 + i5;
            if (z) {
                int[] iArr = this.g;
                ibx ibxVar = this.j;
                if (ibxVar == null) {
                    ebs.a("null horizontalAlignment");
                    throw new fcta();
                }
                iArr[i6] = ibxVar.a(iylVar.a, i2, this.k);
                iArr[i6 + 1] = i;
                i4 = iylVar.b;
            } else {
                int i7 = i6 + 1;
                int[] iArr2 = this.g;
                iArr2[i6] = i;
                icc iccVar = this.l;
                if (iccVar == null) {
                    ebs.a("null verticalAlignment");
                    throw new fcta();
                }
                iArr2[i7] = iccVar.a(iylVar.b, i3);
                i4 = iylVar.a;
            }
            i += i4;
        }
    }
}
