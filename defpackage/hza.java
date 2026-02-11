package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes.dex */
public class hza extends hzg {
    private static final int[] l = new int[0];
    public final fdap a;
    public final fdap b;
    public int c;
    public cva d;
    public hzn e;
    public int[] f;
    public boolean g;
    private List m;
    private int n;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public hza(long j, hzn hznVar, fdap fdapVar, fdap fdapVar2) {
        super(j, hznVar);
        this.a = fdapVar;
        this.b = fdapVar2;
        this.e = hzn.a;
        this.f = l;
        this.n = 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void F() {
        if (!this.g || this.k >= 0) {
            return;
        }
        hpq.b("Unsupported operation on a disposed or applied snapshot");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public hza a(fdap fdapVar, fdap fdapVar2) throws Throwable {
        C();
        F();
        q(v());
        synchronized (hzt.c) {
            try {
                long j = hzt.e;
                hzt.e = j + 1;
                hzt.d = hzt.d.d(j);
                hzn hznVarX = x();
                A(hznVarX.d(j));
                try {
                    hzb hzbVar = new hzb(j, hzt.d(hznVarX, v() + 1, j), hzt.p(fdapVar, k(), true), hzt.q(fdapVar2, m()), this);
                    if (this.g || this.j) {
                        return hzbVar;
                    }
                    long jV = v();
                    synchronized (hzt.c) {
                        long j2 = hzt.e;
                        hzt.e = j2 + 1;
                        B(j2);
                        hzt.d = hzt.d.d(v());
                    }
                    A(hzt.d(x(), jV + 1, v()));
                    return hzbVar;
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hzg
    public hzg b(fdap fdapVar) throws Throwable {
        C();
        F();
        long jV = v();
        q(v());
        synchronized (hzt.c) {
            try {
                long j = hzt.e;
                hzt.e = j + 1;
                hzt.d = hzt.d.d(j);
                try {
                    hzc hzcVar = new hzc(j, hzt.d(x(), jV + 1, j), hzt.p(fdapVar, k(), true), this);
                    if (this.g || this.j) {
                        return hzcVar;
                    }
                    long jV2 = v();
                    synchronized (hzt.c) {
                        long j2 = hzt.e;
                        hzt.e = j2 + 1;
                        B(j2);
                        hzt.d = hzt.d.d(v());
                    }
                    A(hzt.d(x(), jV2 + 1, v()));
                    return hzcVar;
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public hzj c() {
        Map mapO;
        List list;
        cva cvaVar;
        long j;
        long j2;
        cva cvaVarI = i();
        if (cvaVarI != null) {
            long j3 = hzt.i.i;
            mapO = hzt.o(j3, this, hzt.d.b(j3));
        } else {
            mapO = null;
        }
        fcvo fcvoVar = fcvo.a;
        synchronized (hzt.c) {
            hzt.w(this);
            if (cvaVarI == null || cvaVarI.d == 0) {
                o();
                hyz hyzVar = hzt.i;
                cva cvaVar2 = hyzVar.d;
                hzt.n(hyzVar, hzt.a);
                if (cvaVar2 == null || !cvaVar2.l()) {
                    list = fcvoVar;
                    cvaVar = null;
                } else {
                    list = hzt.g;
                    cvaVar = cvaVar2;
                }
            } else {
                hyz hyzVar2 = hzt.i;
                hzj hzjVarJ = j(hzt.e, cvaVarI, mapO, hzt.d.b(hyzVar2.i));
                if (!fdbq.f(hzjVarJ, hzi.a)) {
                    return hzjVarJ;
                }
                o();
                cvaVar = hyzVar2.d;
                hzt.n(hyzVar2, hzt.a);
                s(null);
                hyzVar2.d = null;
                list = hzt.g;
            }
            this.g = true;
            if (cvaVar != null) {
                hup hupVar = new hup(cvaVar);
                if (!hupVar.isEmpty()) {
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        ((fdat) list.get(i)).a(hupVar, this);
                    }
                }
            }
            if (cvaVarI != null && cvaVarI.l()) {
                hup hupVar2 = new hup(cvaVarI);
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ((fdat) list.get(i2)).a(hupVar2, this);
                }
            }
            synchronized (hzt.c) {
                r();
                hzt.s();
                if (cvaVar != null) {
                    Object[] objArr = cvaVar.b;
                    long[] jArr = cvaVar.a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i3 = 0;
                        j = 128;
                        while (true) {
                            long j4 = jArr[i3];
                            j2 = 255;
                            if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i4 = 8 - ((~(i3 - length)) >>> 31);
                                for (int i5 = 0; i5 < i4; i5++) {
                                    if ((j4 & 255) < 128) {
                                        hzt.u((iaw) objArr[(i3 << 3) + i5]);
                                    }
                                    j4 >>= 8;
                                }
                                if (i4 != 8) {
                                    break;
                                }
                                if (i3 == length) {
                                    break;
                                }
                                i3++;
                            }
                        }
                    } else {
                        j = 128;
                        j2 = 255;
                    }
                    if (cvaVarI != null) {
                        Object[] objArr2 = cvaVarI.b;
                        long[] jArr2 = cvaVarI.a;
                        int length2 = jArr2.length - 2;
                        if (length2 >= 0) {
                            int i6 = 0;
                            while (true) {
                                long j5 = jArr2[i6];
                                if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i7 = 8 - ((~(i6 - length2)) >>> 31);
                                    for (int i8 = 0; i8 < i7; i8++) {
                                        if ((j5 & j2) < j) {
                                            hzt.u((iaw) objArr2[(i6 << 3) + i8]);
                                        }
                                        j5 >>= 8;
                                    }
                                    if (i7 != 8) {
                                        break;
                                    }
                                    if (i6 == length2) {
                                        break;
                                    }
                                    i6++;
                                }
                            }
                        }
                    }
                    List list2 = this.m;
                    if (list2 != null) {
                        int size3 = list2.size();
                        for (int i9 = 0; i9 < size3; i9++) {
                            hzt.u((iaw) list2.get(i9));
                        }
                    }
                    this.m = null;
                }
            }
            return hzi.a;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hzg
    public void d() {
        if (this.j) {
            return;
        }
        super.d();
        g();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hzg
    public void e() {
        if (this.g || this.j) {
            return;
        }
        n();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hzg
    public void f() {
        this.n++;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008b  */
    @Override // defpackage.hzg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void g() {
        int i;
        if (this.n <= 0) {
            hpq.a("no pending nested snapshots");
        }
        int i2 = this.n - 1;
        this.n = i2;
        if (i2 != 0 || this.g) {
            return;
        }
        cva cvaVarI = i();
        if (cvaVarI != null) {
            if (this.g) {
                hpq.b("Unsupported operation on a snapshot that has been applied");
            }
            s(null);
            long jV = v();
            Object[] objArr = cvaVarI.b;
            long[] jArr = cvaVarI.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i3 = 0;
                while (true) {
                    long j = jArr[i3];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i4 = ~(i3 - length);
                        int i5 = 0;
                        while (true) {
                            i = 8 - (i4 >>> 31);
                            if (i5 >= i) {
                                break;
                            }
                            if ((255 & j) < 128) {
                                for (iay iayVarD = ((iaw) objArr[(i3 << 3) + i5]).d(); iayVarD != null; iayVarD = iayVarD.h) {
                                    long j2 = iayVarD.g;
                                    if (j2 == jV || fcva.az(this.e, Long.valueOf(j2))) {
                                        fdap fdapVar = hzt.a;
                                        iayVarD.g = 0L;
                                    }
                                }
                            }
                            j >>= 8;
                            i5++;
                        }
                        if (i != 8) {
                            break;
                        } else if (i3 == length) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                }
            }
        }
        y();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hzg
    public int h() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cva i() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final hzj j(long j, cva cvaVar, Map map, hzn hznVar) {
        List listAh;
        hzn hznVar2;
        Object[] objArr;
        long[] jArr;
        hzn hznVar3;
        long[] jArr2;
        int i;
        ArrayList arrayList;
        long j2;
        int i2;
        iay iayVarG;
        hzn hznVarC = x().d(v()).c(this.e);
        Object[] objArr2 = cvaVar.b;
        long[] jArr3 = cvaVar.a;
        int length = jArr3.length - 2;
        ArrayList arrayList2 = null;
        if (length >= 0) {
            listAh = null;
            int i3 = 0;
            while (true) {
                long j3 = jArr3[i3];
                ArrayList arrayList3 = arrayList2;
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = i3 - length;
                    objArr = objArr2;
                    arrayList2 = arrayList3;
                    int i5 = 0;
                    while (true) {
                        int i6 = 8 - ((~i4) >>> 31);
                        if (i5 >= i6) {
                            hznVar2 = hznVarC;
                            jArr = jArr3;
                            if (i6 != 8) {
                                break;
                            }
                        } else {
                            if ((j3 & 255) < 128) {
                                iaw iawVar = (iaw) objArr[(i3 << 3) + i5];
                                jArr2 = jArr3;
                                iay iayVarD = iawVar.d();
                                i = i4;
                                arrayList = arrayList2;
                                iay iayVarK = hzt.k(iayVarD, j, hznVar);
                                if (iayVarK != null) {
                                    j2 = j3;
                                    iay iayVarK2 = hzt.k(iayVarD, v(), hznVarC);
                                    if (iayVarK2 == null) {
                                        hznVar3 = hznVarC;
                                    } else {
                                        i2 = i5;
                                        if (iayVarK2.g == 1 || fdbq.f(iayVarK, iayVarK2)) {
                                            hznVar3 = hznVarC;
                                        } else {
                                            hznVar3 = hznVarC;
                                            iay iayVarK3 = hzt.k(iayVarD, v(), x());
                                            if (iayVarK3 == null) {
                                                hzt.z();
                                                throw new fcta();
                                            }
                                            if (map == null || (iayVarG = (iay) map.get(iayVarK)) == null) {
                                                iayVarG = iawVar.g(iayVarK2, iayVarK, iayVarK3);
                                            }
                                            if (iayVarG == null) {
                                                return new hzh();
                                            }
                                            if (!fdbq.f(iayVarG, iayVarK3)) {
                                                if (fdbq.f(iayVarG, iayVarK)) {
                                                    ArrayList arrayList4 = arrayList == null ? new ArrayList() : arrayList;
                                                    arrayList4.add(new fcti(iawVar, iayVarK.a(v())));
                                                    if (listAh == null) {
                                                        listAh = new ArrayList();
                                                    }
                                                    listAh.add(iawVar);
                                                    arrayList2 = arrayList4;
                                                } else {
                                                    arrayList2 = arrayList == null ? new ArrayList() : arrayList;
                                                    arrayList2.add(!fdbq.f(iayVarG, iayVarK2) ? new fcti(iawVar, iayVarG) : new fcti(iawVar, iayVarK2.a(v())));
                                                }
                                            }
                                            j3 = j2 >> 8;
                                            i5 = i2 + 1;
                                            jArr3 = jArr2;
                                            i4 = i;
                                            hznVarC = hznVar3;
                                        }
                                    }
                                } else {
                                    hznVar3 = hznVarC;
                                    j2 = j3;
                                }
                                i2 = i5;
                            } else {
                                hznVar3 = hznVarC;
                                jArr2 = jArr3;
                                i = i4;
                                arrayList = arrayList2;
                                j2 = j3;
                                i2 = i5;
                            }
                            arrayList2 = arrayList;
                            j3 = j2 >> 8;
                            i5 = i2 + 1;
                            jArr3 = jArr2;
                            i4 = i;
                            hznVarC = hznVar3;
                        }
                    }
                } else {
                    hznVar2 = hznVarC;
                    objArr = objArr2;
                    jArr = jArr3;
                    arrayList2 = arrayList3;
                }
                if (i3 == length) {
                    break;
                }
                i3++;
                objArr2 = objArr;
                jArr3 = jArr;
                hznVarC = hznVar2;
            }
        } else {
            listAh = null;
        }
        if (arrayList2 != null) {
            n();
            int size = arrayList2.size();
            for (int i7 = 0; i7 < size; i7++) {
                fcti fctiVar = (fcti) arrayList2.get(i7);
                iaw iawVar2 = (iaw) fctiVar.a;
                iay iayVar = (iay) fctiVar.b;
                iayVar.g = j;
                synchronized (hzt.c) {
                    iayVar.h = iawVar2.d();
                    iawVar2.e(iayVar);
                }
            }
        }
        if (listAh != null) {
            int size2 = listAh.size();
            for (int i8 = 0; i8 < size2; i8++) {
                cvaVar.i((iaw) listAh.get(i8));
            }
            List list = this.m;
            if (list != null) {
                listAh = fcva.ah(list, listAh);
            }
            this.m = listAh;
        }
        return hzi.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: k()Lfdap; */
    @Override // defpackage.hzg
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public fdap k() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hzg
    public fdap m() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void n() {
        q(v());
        if (this.g || this.j) {
            return;
        }
        long jV = v();
        synchronized (hzt.c) {
            long j = hzt.e;
            hzt.e = j + 1;
            B(j);
            hzt.d = hzt.d.d(v());
        }
        A(hzt.d(x(), jV + 1, v()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hzg
    public final void o() {
        hzt.d = hzt.d.b(v()).a(this.e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hzg
    public void p(iaw iawVar) {
        cva cvaVarI = i();
        if (cvaVarI == null) {
            int i = cvs.a;
            cvaVarI = new cva((byte[]) null);
            s(cvaVarI);
        }
        cvaVarI.g(iawVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void q(long j) {
        synchronized (hzt.c) {
            this.e = this.e.d(j);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hzg
    public final void r() {
        int length = this.f.length;
        for (int i = 0; i < length; i++) {
            hzt.v(this.f[i]);
        }
        z();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void s(cva cvaVar) {
        this.d = cvaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hzg
    public void t(int i) {
        this.c = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hzg
    public boolean u() {
        return false;
    }
}
