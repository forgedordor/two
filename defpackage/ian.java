package defpackage;

import java.util.HashMap;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ian {
    public final fdap a;
    public Object b;
    public cuq c;
    public int d = -1;
    public final cuz e;
    public final cuz f;
    public final cva g;
    public final hum h;
    public final hnv i;
    public int j;
    public final cuz k;
    public final HashMap l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ian(fdap fdapVar) {
        this.a = fdapVar;
        long[] jArr = cvp.a;
        this.e = new cuz((byte[]) null);
        this.f = new cuz((byte[]) null);
        this.g = new cva((byte[]) null);
        this.h = new hum(new hnu[16]);
        this.i = new iam(this);
        this.k = new cuz((byte[]) null);
        this.l = new HashMap();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, int i, Object obj2, cuq cuqVar) {
        int i2;
        if (this.j > 0) {
            return;
        }
        int iD = cuqVar.d(obj, i);
        if ((obj instanceof hnu) && iD != i) {
            hns hnsVarF = ((hnu) obj).f();
            this.l.put(obj, hnsVarF.e);
            cve cveVar = hnsVarF.d;
            cuz cuzVar = this.k;
            huq.b(cuzVar, obj);
            Object[] objArr = cveVar.b;
            long[] jArr = cveVar.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i3 = 0;
                while (true) {
                    long j = jArr[i3];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i4 = ~(i3 - length);
                        int i5 = 0;
                        while (true) {
                            i2 = 8 - (i4 >>> 31);
                            if (i5 >= i2) {
                                break;
                            }
                            if ((j & 255) < 128) {
                                iaw iawVar = (iaw) objArr[(i3 << 3) + i5];
                                if (iawVar instanceof iax) {
                                    ((iax) iawVar).j(2);
                                }
                                huq.a(cuzVar, iawVar, obj);
                            }
                            j >>= 8;
                            i5++;
                        }
                        if (i2 != 8) {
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
        if (iD == -1) {
            if (obj instanceof iax) {
                ((iax) obj).j(2);
            }
            huq.a(this.e, obj, obj2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(Object obj, Object obj2) {
        cuz cuzVar = this.e;
        huq.c(cuzVar, obj2, obj);
        if (!(obj2 instanceof hnu) || cuzVar.h(obj2)) {
            return;
        }
        huq.b(this.k, obj2);
        this.l.remove(obj2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean c() {
        return this.f.k();
    }
}
