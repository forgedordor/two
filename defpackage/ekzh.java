package defpackage;

import java.util.ArrayList;
import java.util.PriorityQueue;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ekzh {
    public final ekzg a;
    int b = 0;
    public final ArrayList c = new ArrayList();
    public final PriorityQueue d = new PriorityQueue(10, new ekzk());
    public final /* synthetic */ ekzm e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ekzh(ekzm ekzmVar, ekzg ekzgVar) {
        this.e = ekzmVar;
        this.a = ekzgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ekzj a(ekxo ekxoVar) throws Throwable {
        ekyh ekyhVar = (ekyh) this.a;
        ekya ekyaVarA = ekyhVar.b.a();
        int iE = ekxy.e(ekyaVarA, ekxoVar.d);
        if (iE == 3) {
            return null;
        }
        if (iE != 2 && ekxy.a(ekyaVarA, ekxoVar.d) != 0 && !ekyhVar.n(ekyaVarA, ekxoVar) && !ekyhVar.o(ekyaVarA, ekxoVar.a())) {
            return null;
        }
        byte b = ekxoVar.b;
        boolean z = false;
        if (b >= 0) {
            if (b + 1 <= 30) {
                ekya ekyaVarA2 = ekyhVar.b.a();
                if (ekxy.e(ekyaVarA2, ekxoVar.d) == 1 && !ekyhVar.n(ekyaVarA2, ekxoVar) && ekyhVar.o(ekyaVarA2, ekxoVar.a())) {
                    z = true;
                }
            }
        }
        ekzj ekzjVar = new ekzj();
        ekzjVar.a = ekxoVar;
        ekzjVar.b = z;
        if (!z) {
            ekzjVar.d = new ekzj[4];
        }
        this.b++;
        return ekzjVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(ekzj ekzjVar) throws Throwable {
        ekxp ekxpVar;
        if (ekzjVar == null) {
            return;
        }
        if (ekzjVar.b) {
            this.c.add(ekzjVar.a.d);
            return;
        }
        ekxo ekxoVar = ekzjVar.a;
        byte b = ekxoVar.b;
        ekxo[] ekxoVarArr = new ekxo[4];
        for (int i = 0; i < 4; i++) {
            ekxoVarArr[i] = new ekxo();
        }
        if (!ekxoVar.d.G()) {
            long j = ekxoVar.d.d;
            long jLowestOneBit = Long.lowestOneBit(j);
            ekxp ekxpVar2 = new ekxp((j - jLowestOneBit) + (jLowestOneBit >>> 2));
            long j2 = ekxoVar.d.j();
            ekxg ekxgVar = new ekxg(ekzf.c(ekzf.b(ekxp.f(j2))), ekzf.c(ekzf.b((int) j2)));
            double d = ekxgVar.a;
            double d2 = ekxgVar.b;
            for (int i2 = 0; i2 < 4; i2++) {
                ekxo ekxoVar2 = ekxoVarArr[i2];
                ekxoVar2.a = ekxoVar.a;
                ekxoVar2.b = (byte) (ekxoVar.b + 1);
                ekxoVar2.c = (byte) (ekxoVar.c ^ ekxm.b(i2));
                ekxoVar2.d = ekxpVar2;
                int iA = ekxm.a(ekxoVar.c, i2);
                if ((iA & 2) != 0) {
                    ekxoVar2.e = d;
                    ekxpVar = ekxpVar2;
                    ekxoVar2.f = ekxoVar.f;
                } else {
                    ekxpVar = ekxpVar2;
                    ekxoVar2.e = ekxoVar.e;
                    ekxoVar2.f = d;
                }
                if ((iA & 1) != 0) {
                    ekxoVar2.g = d2;
                    ekxoVar2.h = ekxoVar.h;
                } else {
                    ekxoVar2.g = ekxoVar.g;
                    ekxoVar2.h = d2;
                }
                ekxpVar2 = ekxpVar.v();
            }
        }
        int i3 = 0;
        for (int i4 = 0; i4 < 4; i4++) {
            ekzj ekzjVarA = a(ekxoVarArr[i4]);
            if (ekzjVarA != null) {
                ekzj[] ekzjVarArr = ekzjVar.d;
                int i5 = ekzjVar.c;
                ekzjVar.c = i5 + 1;
                ekzjVarArr[i5] = ekzjVarA;
                if (ekzjVarA.b) {
                    i3++;
                }
            }
        }
        int i6 = ekzjVar.c;
        if (i6 != 0) {
            if (i3 != 4 || ekzjVar.a.b < 0) {
                this.d.add(new ekzl(-((((ekzjVar.a.b << 2) + i6) << 2) + i3), ekzjVar));
            } else {
                ekzjVar.b = true;
                b(ekzjVar);
            }
        }
    }
}
