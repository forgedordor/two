package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
final class hek {
    public float b;
    public int a = -1;
    public final List c = new ArrayList();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:43:0x009e */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:46:0x00ff */
    /* JADX DEBUG: Multi-variable search result rejected for r22v0, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r22v1, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r22v2, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r22v3, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r22v4, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r22v5, resolved type: boolean */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final List c(int i, float f, int i2, int i3, float f2, float f3, float f4, List list) {
        float f5;
        float f6;
        int i4;
        fcvy it;
        fcvy it2;
        hej hejVar = (hej) list.get(i);
        ArrayList arrayList = new ArrayList();
        float f7 = hejVar.a;
        float f8 = 2.0f;
        if (d(f7, f)) {
            f6 = f - (f7 / 2.0f);
        } else {
            if (!e(f7, f, f3)) {
                f5 = 0.0f;
                boolean z = false;
                if (i2 <= i || i > i3) {
                    i4 = 0;
                } else {
                    i4 = 0;
                    z = true;
                }
                int i5 = i4;
                arrayList.add(new hef(f7, f, f, z, hejVar.b, true, f5));
                float f9 = f2 / 2.0f;
                float f10 = (f - f9) - f4;
                it = new fddo(i - 1, i5, -1).iterator();
                float f11 = f10;
                while (((fddp) it).a) {
                    float f12 = f2 + f4;
                    int iA = it.a();
                    hej hejVar2 = (hej) list.get(iA);
                    float f13 = hejVar2.a;
                    float f14 = f13 / f8;
                    float f15 = f8;
                    float f16 = f10 - f14;
                    arrayList.add(i5, new hef(f13, f16, f11 - f9, (i2 > iA || iA > i3) ? i5 : 1, hejVar2.b, false, d(f13, f16) ? Math.abs(f16 - f14) : 0.0f));
                    f10 -= f13 + f4;
                    f11 -= f12;
                    f8 = f15;
                }
                float f17 = f8;
                float f18 = f + f9 + f4;
                it2 = fddu.r(i + 1, list.size()).iterator();
                float f19 = f18;
                while (((fddp) it2).a) {
                    float f20 = f2 + f4;
                    int iA2 = it2.a();
                    hej hejVar3 = (hej) list.get(iA2);
                    float f21 = hejVar3.a;
                    float f22 = f21 / f17;
                    float f23 = f18 + f22;
                    arrayList.add(new hef(f21, f23, f19 + f9, (i2 > iA2 || iA2 > i3) ? i5 : 1, hejVar3.b, false, e(f21, f23, f3) ? (f22 + f23) - f3 : 0.0f));
                    f18 += f21 + f4;
                    f19 += f20;
                }
                return arrayList;
            }
            f6 = ((f7 / 2.0f) + f) - f3;
        }
        f5 = f6;
        boolean z2 = false;
        if (i2 <= i) {
            i4 = 0;
        }
        int i52 = i4;
        arrayList.add(new hef(f7, f, f, z2, hejVar.b, true, f5));
        float f92 = f2 / 2.0f;
        float f102 = (f - f92) - f4;
        it = new fddo(i - 1, i52, -1).iterator();
        float f112 = f102;
        while (((fddp) it).a) {
        }
        float f172 = f8;
        float f182 = f + f92 + f4;
        it2 = fddu.r(i + 1, list.size()).iterator();
        float f192 = f182;
        while (((fddp) it2).a) {
        }
        return arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final boolean d(float f, float f2) {
        float f3 = f / 2.0f;
        return f2 - f3 < 0.0f && f2 + f3 > 0.0f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final boolean e(float f, float f2, float f3) {
        float f4 = f / 2.0f;
        return f2 - f4 < f3 && f2 + f4 > f3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int a() {
        int i = this.a;
        while (true) {
            List list = this.c;
            if (i >= fcva.e(list)) {
                break;
            }
            int i2 = i + 1;
            if (((hej) list.get(i2)).a != this.b) {
                break;
            }
            i = i2;
        }
        return i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(float f, boolean z) {
        hej hejVar = new hej(f, z);
        List list = this.c;
        list.add(hejVar);
        if (f > this.b) {
            this.a = fcva.e(list);
            this.b = f;
        }
    }
}
