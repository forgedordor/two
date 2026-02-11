package defpackage;

import android.support.v7.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ql {
    final vn e;
    private final lcd f = new lce(30);
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public int d = 0;
    final uz c = new uz(this);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ql(vn vnVar) {
        this.e = vnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int m(int i, int i2) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            qk qkVar = (qk) arrayList.get(size);
            int i3 = qkVar.a;
            if (i3 == 8) {
                int i4 = qkVar.b;
                int i5 = qkVar.d;
                int i6 = i4 < i5 ? i5 : i4;
                int i7 = i4 < i5 ? i4 : i5;
                if (i < i7 || i > i6) {
                    if (i < i4) {
                        if (i2 == 1) {
                            qkVar.b = i4 + 1;
                            qkVar.d = i5 + 1;
                        } else if (i2 == 2) {
                            qkVar.b = i4 - 1;
                            qkVar.d = i5 - 1;
                        }
                    }
                } else if (i7 == i4) {
                    if (i2 == 1) {
                        qkVar.d = i5 + 1;
                    } else if (i2 == 2) {
                        qkVar.d = i5 - 1;
                    }
                    i++;
                } else {
                    if (i2 == 1) {
                        qkVar.b = i4 + 1;
                    } else if (i2 == 2) {
                        qkVar.b = i4 - 1;
                    }
                    i--;
                }
            } else {
                int i8 = qkVar.b;
                if (i8 <= i) {
                    if (i3 == 1) {
                        i -= qkVar.d;
                    } else if (i3 == 2) {
                        i += qkVar.d;
                    }
                } else if (i2 == 1) {
                    qkVar.b = i8 + 1;
                } else if (i2 == 2) {
                    qkVar.b = i8 - 1;
                }
            }
        }
        int size2 = arrayList.size();
        while (true) {
            size2--;
            if (size2 < 0) {
                return i;
            }
            qk qkVar2 = (qk) arrayList.get(size2);
            if (qkVar2.a == 8) {
                int i9 = qkVar2.d;
                if (i9 == qkVar2.b || i9 < 0) {
                    arrayList.remove(size2);
                    h(qkVar2);
                }
            } else if (qkVar2.d <= 0) {
                arrayList.remove(size2);
                h(qkVar2);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void n(qk qkVar) {
        int i;
        int i2 = qkVar.a;
        if (i2 == 1 || i2 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int iM = m(qkVar.b, i2);
        int i3 = qkVar.b;
        int i4 = qkVar.a;
        if (i4 == 2) {
            i = 0;
        } else {
            if (i4 != 4) {
                Objects.toString(qkVar);
                throw new IllegalArgumentException("op should be remove or update.".concat(String.valueOf(qkVar)));
            }
            i = 1;
        }
        int i5 = 1;
        for (int i6 = 1; i6 < qkVar.d; i6++) {
            int iM2 = m(qkVar.b + (i * i6), qkVar.a);
            int i7 = qkVar.a;
            if (i7 == 2 ? iM2 != iM : !(i7 == 4 && iM2 == iM + 1)) {
                qk qkVarC = c(i7, iM, i5, qkVar.c);
                f(qkVarC, i3);
                h(qkVarC);
                if (qkVar.a == 4) {
                    i3 += i5;
                }
                i5 = 1;
                iM = iM2;
            } else {
                i5++;
            }
        }
        Object obj = qkVar.c;
        h(qkVar);
        if (i5 > 0) {
            qk qkVarC2 = c(qkVar.a, iM, i5, obj);
            f(qkVarC2, i3);
            h(qkVarC2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void o(qk qkVar) {
        this.b.add(qkVar);
        int i = qkVar.a;
        if (i == 1) {
            this.e.d(qkVar.b, qkVar.d);
            return;
        }
        if (i == 2) {
            vn vnVar = this.e;
            int i2 = qkVar.b;
            int i3 = qkVar.d;
            RecyclerView recyclerView = vnVar.a;
            recyclerView.U(i2, i3, false);
            recyclerView.O = true;
            return;
        }
        if (i == 4) {
            this.e.c(qkVar.b, qkVar.d, qkVar.c);
        } else if (i == 8) {
            this.e.e(qkVar.b, qkVar.d);
        } else {
            Objects.toString(qkVar);
            throw new IllegalArgumentException("Unknown update op type for ".concat(String.valueOf(qkVar)));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean p(int i) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            int i3 = i2 + 1;
            qk qkVar = (qk) arrayList.get(i2);
            int i4 = qkVar.a;
            if (i4 == 8) {
                if (b(qkVar.d, i3) == i) {
                    return true;
                }
            } else if (i4 == 1) {
                int i5 = qkVar.b;
                int i6 = qkVar.d + i5;
                while (i5 < i6) {
                    if (b(i5, i3) == i) {
                        return true;
                    }
                    i5++;
                }
            } else {
                continue;
            }
            i2 = i3;
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final int a(int i) {
        return b(i, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final int b(int i, int i2) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        while (i2 < size) {
            qk qkVar = (qk) arrayList.get(i2);
            int i3 = qkVar.a;
            if (i3 == 8) {
                int i4 = qkVar.b;
                if (i4 == i) {
                    i = qkVar.d;
                } else {
                    if (i4 < i) {
                        i--;
                    }
                    if (qkVar.d <= i) {
                        i++;
                    }
                }
            } else {
                int i5 = qkVar.b;
                if (i5 > i) {
                    continue;
                } else if (i3 == 2) {
                    int i6 = qkVar.d;
                    if (i < i5 + i6) {
                        return -1;
                    }
                    i -= i6;
                } else if (i3 == 1) {
                    i += qkVar.d;
                }
            }
            i2++;
        }
        return i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final qk c(int i, int i2, int i3, Object obj) {
        qk qkVar = (qk) this.f.a();
        if (qkVar == null) {
            return new qk(i, i2, i3, obj);
        }
        qkVar.a = i;
        qkVar.b = i2;
        qkVar.d = i3;
        qkVar.c = obj;
        return qkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d() {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            this.e.b((qk) arrayList.get(i));
        }
        i(arrayList);
        this.d = 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e() {
        d();
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            qk qkVar = (qk) arrayList.get(i);
            int i2 = qkVar.a;
            if (i2 == 1) {
                vn vnVar = this.e;
                vnVar.b(qkVar);
                vnVar.d(qkVar.b, qkVar.d);
            } else if (i2 == 2) {
                vn vnVar2 = this.e;
                vnVar2.b(qkVar);
                vnVar2.f(qkVar.b, qkVar.d);
            } else if (i2 == 4) {
                vn vnVar3 = this.e;
                vnVar3.b(qkVar);
                vnVar3.c(qkVar.b, qkVar.d, qkVar.c);
            } else if (i2 == 8) {
                vn vnVar4 = this.e;
                vnVar4.b(qkVar);
                vnVar4.e(qkVar.b, qkVar.d);
            }
        }
        i(arrayList);
        this.d = 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void f(qk qkVar, int i) {
        vn vnVar = this.e;
        vnVar.b(qkVar);
        int i2 = qkVar.a;
        if (i2 == 2) {
            vnVar.f(i, qkVar.d);
        } else {
            if (i2 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            vnVar.c(i, qkVar.d, qkVar.c);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:184:0x009b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0118 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x010b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x00c9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0002 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g() {
        ArrayList arrayList;
        int i;
        boolean z;
        char c;
        qk qkVarC;
        int i2;
        int i3;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        qk qkVarC2;
        while (true) {
            arrayList = this.a;
            int size = arrayList.size() - 1;
            boolean z4 = false;
            while (true) {
                if (size < 0) {
                    size = -1;
                    break;
                }
                if (((qk) arrayList.get(size)).a != 8) {
                    z4 = true;
                } else if (z4) {
                    break;
                } else {
                    z4 = false;
                }
                size--;
            }
            qk qkVarC3 = null;
            if (size == -1) {
                break;
            }
            uz uzVar = this.c;
            int i6 = size + 1;
            qk qkVar = (qk) arrayList.get(size);
            qk qkVar2 = (qk) arrayList.get(i6);
            int i7 = qkVar2.a;
            if (i7 == 1) {
                int i8 = qkVar.d;
                int i9 = qkVar2.b;
                i = i8 >= i9 ? 0 : -1;
                int i10 = qkVar.b;
                if (i10 < i9) {
                    i++;
                }
                if (i9 <= i10) {
                    qkVar.b = i10 + qkVar2.d;
                }
                int i11 = qkVar2.b;
                if (i11 <= i8) {
                    qkVar.d = i8 + qkVar2.d;
                }
                qkVar2.b = i11 + i;
                arrayList.set(size, qkVar2);
                arrayList.set(i6, qkVar);
            } else if (i7 == 2) {
                int i12 = qkVar.b;
                int i13 = qkVar.d;
                if (i12 < i13) {
                    if (qkVar2.b == i12 && qkVar2.d == i13 - i12) {
                        z3 = true;
                        z2 = false;
                        i4 = qkVar2.b;
                        if (i13 >= i4) {
                        }
                        i5 = qkVar.b;
                        if (i5 > i4) {
                        }
                        qkVarC2 = null;
                        if (z3) {
                        }
                    } else {
                        z2 = false;
                        z3 = false;
                        i4 = qkVar2.b;
                        if (i13 >= i4) {
                            i4--;
                            qkVar2.b = i4;
                        } else {
                            int i14 = qkVar2.d;
                            if (i13 < i4 + i14) {
                                qkVar2.d = i14 - 1;
                                qkVar.a = 2;
                                qkVar.d = 1;
                                if (qkVar2.d == 0) {
                                    arrayList.remove(i6);
                                    uzVar.a.h(qkVar2);
                                }
                            }
                        }
                        i5 = qkVar.b;
                        if (i5 > i4) {
                            qkVar2.b = i4 + 1;
                        } else {
                            int i15 = i4 + qkVar2.d;
                            if (i5 < i15) {
                                qkVarC2 = uzVar.a.c(2, i5 + 1, i15 - i5, null);
                                qkVar2.d = qkVar.b - qkVar2.b;
                            }
                            if (z3) {
                                arrayList.set(size, qkVar2);
                                arrayList.remove(i6);
                                uzVar.a.h(qkVar);
                            } else {
                                if (z2) {
                                    if (qkVarC2 != null) {
                                        int i16 = qkVar.b;
                                        if (i16 > qkVarC2.b) {
                                            qkVar.b = i16 - qkVarC2.d;
                                        }
                                        int i17 = qkVar.d;
                                        if (i17 > qkVarC2.b) {
                                            qkVar.d = i17 - qkVarC2.d;
                                        }
                                        qkVarC3 = qkVarC2;
                                    }
                                    int i18 = qkVar.b;
                                    if (i18 > qkVar2.b) {
                                        qkVar.b = i18 - qkVar2.d;
                                    }
                                    int i19 = qkVar.d;
                                    if (i19 > qkVar2.b) {
                                        qkVar.d = i19 - qkVar2.d;
                                    }
                                } else {
                                    if (qkVarC2 != null) {
                                        int i20 = qkVar.b;
                                        if (i20 >= qkVarC2.b) {
                                            qkVar.b = i20 - qkVarC2.d;
                                        }
                                        int i21 = qkVar.d;
                                        if (i21 >= qkVarC2.b) {
                                            qkVar.d = i21 - qkVarC2.d;
                                        }
                                        qkVarC3 = qkVarC2;
                                    }
                                    int i22 = qkVar.b;
                                    if (i22 >= qkVar2.b) {
                                        qkVar.b = i22 - qkVar2.d;
                                    }
                                    int i23 = qkVar.d;
                                    if (i23 >= qkVar2.b) {
                                        qkVar.d = i23 - qkVar2.d;
                                    }
                                }
                                arrayList.set(size, qkVar2);
                                if (qkVar.b != qkVar.d) {
                                    arrayList.set(i6, qkVar);
                                } else {
                                    arrayList.remove(i6);
                                }
                                if (qkVarC3 != null) {
                                    arrayList.add(size, qkVarC3);
                                }
                            }
                        }
                        qkVarC2 = null;
                        if (z3) {
                        }
                    }
                } else if (qkVar2.b == i13 + 1 && qkVar2.d == i12 - i13) {
                    z2 = true;
                    z3 = true;
                    i4 = qkVar2.b;
                    if (i13 >= i4) {
                    }
                    i5 = qkVar.b;
                    if (i5 > i4) {
                    }
                    qkVarC2 = null;
                    if (z3) {
                    }
                } else {
                    z2 = true;
                    z3 = false;
                    i4 = qkVar2.b;
                    if (i13 >= i4) {
                    }
                    i5 = qkVar.b;
                    if (i5 > i4) {
                    }
                    qkVarC2 = null;
                    if (z3) {
                    }
                }
            } else if (i7 == 4) {
                int i24 = qkVar.d;
                int i25 = qkVar2.b;
                if (i24 < i25) {
                    qkVar2.b = i25 - 1;
                } else {
                    int i26 = qkVar2.d;
                    if (i24 < i25 + i26) {
                        qkVar2.d = i26 - 1;
                        qkVarC = uzVar.a.c(4, qkVar.b, 1, qkVar2.c);
                    }
                    i2 = qkVar.b;
                    i3 = qkVar2.b;
                    if (i2 > i3) {
                        qkVar2.b = i3 + 1;
                    } else {
                        int i27 = i3 + qkVar2.d;
                        if (i2 < i27) {
                            int i28 = i27 - i2;
                            qkVarC3 = uzVar.a.c(4, i2 + 1, i28, qkVar2.c);
                            qkVar2.d -= i28;
                        }
                    }
                    arrayList.set(i6, qkVar);
                    if (qkVar2.d <= 0) {
                        arrayList.set(size, qkVar2);
                    } else {
                        arrayList.remove(size);
                        uzVar.a.h(qkVar2);
                    }
                    if (qkVarC != null) {
                        arrayList.add(size, qkVarC);
                    }
                    if (qkVarC3 == null) {
                        arrayList.add(size, qkVarC3);
                    }
                }
                qkVarC = null;
                i2 = qkVar.b;
                i3 = qkVar2.b;
                if (i2 > i3) {
                }
                arrayList.set(i6, qkVar);
                if (qkVar2.d <= 0) {
                }
                if (qkVarC != null) {
                }
                if (qkVarC3 == null) {
                }
            }
        }
        int size2 = arrayList.size();
        int i29 = 0;
        while (i29 < size2) {
            qk qkVarC4 = (qk) arrayList.get(i29);
            int i30 = qkVarC4.a;
            if (i30 == 1) {
                o(qkVarC4);
            } else if (i30 == 2) {
                int i31 = qkVarC4.b;
                int i32 = qkVarC4.d + i31;
                int i33 = i31;
                int i34 = 0;
                char c2 = 65535;
                while (i33 < i32) {
                    if (this.e.a(i33) != null || p(i33)) {
                        if (c2 == 0) {
                            n(c(2, i31, i34, null));
                            z = true;
                        } else {
                            z = false;
                        }
                        c = 1;
                    } else {
                        if (c2 == 1) {
                            o(c(2, i31, i34, null));
                            z = true;
                        } else {
                            z = false;
                        }
                        c = 0;
                    }
                    if (z) {
                        i33 -= i34;
                        i32 -= i34;
                        i34 = 1;
                    } else {
                        i34++;
                    }
                    i33++;
                    c2 = c;
                }
                if (i34 != qkVarC4.d) {
                    h(qkVarC4);
                    qkVarC4 = c(2, i31, i34, null);
                }
                if (c2 == 0) {
                    n(qkVarC4);
                } else {
                    o(qkVarC4);
                }
            } else if (i30 == 4) {
                int i35 = qkVarC4.b;
                int i36 = qkVarC4.d + i35;
                int i37 = i35;
                int i38 = 0;
                while (i35 < i36) {
                    if (this.e.a(i35) != null || p(i35)) {
                        if (i == 0) {
                            n(c(4, i37, i38, qkVarC4.c));
                            i37 = i35;
                            i38 = 0;
                        }
                        i = 1;
                    } else {
                        if (i == 1) {
                            o(c(4, i37, i38, qkVarC4.c));
                            i37 = i35;
                            i38 = 0;
                        }
                        i = 0;
                    }
                    i38++;
                    i35++;
                }
                if (i38 != qkVarC4.d) {
                    Object obj = qkVarC4.c;
                    h(qkVarC4);
                    qkVarC4 = c(4, i37, i38, obj);
                }
                if (i == 0) {
                    n(qkVarC4);
                } else {
                    o(qkVarC4);
                }
            } else if (i30 == 8) {
                o(qkVarC4);
            }
            i29++;
            i = -1;
        }
        arrayList.clear();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h(qk qkVar) {
        qkVar.c = null;
        this.f.b(qkVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void i(List list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            h((qk) list.get(i));
        }
        list.clear();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void j() {
        i(this.a);
        i(this.b);
        this.d = 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean k(int i) {
        return (i & this.d) != 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean l() {
        return this.a.size() > 0;
    }
}
