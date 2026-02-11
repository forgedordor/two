package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class irq extends irr {
    public final icr a;
    private ivy g;
    private irs h;
    private boolean i;
    public final itq b = new itq();
    private final ctz f = new ctz(2);
    public boolean c = true;
    private boolean j = true;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public irq(icr icrVar) {
        this.a = icrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:34:0x005a */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:37:0x0018 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:39:0x0018 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:42:0x0055 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v2, types: [icr] */
    /* JADX WARN: Type inference failed for: r0v3, types: [icr] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [icr] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [hum] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [hum] */
    public final void a() {
        hum humVar = this.d;
        Object[] objArr = humVar.a;
        int i = humVar.b;
        for (int i2 = 0; i2 < i; i2++) {
            ((irq) objArr[i2]).a();
        }
        jbi jbiVarA = this.a;
        ?? humVar2 = 0;
        while (jbiVarA != 0) {
            if (jbiVarA instanceof jfv) {
                ((jfv) jbiVarA).dV();
            } else if ((jbiVarA.t & 16) != 0 && (jbiVarA instanceof jbi)) {
                icr icrVar = jbiVarA.E;
                int i3 = 0;
                jbiVarA = jbiVarA;
                humVar2 = humVar2;
                while (icrVar != null) {
                    if ((icrVar.t & 16) != 0) {
                        i3++;
                        humVar2 = humVar2;
                        if (i3 == 1) {
                            jbiVarA = icrVar;
                        } else {
                            if (humVar2 == 0) {
                                humVar2 = new hum(new icr[16]);
                            }
                            if (jbiVarA != 0) {
                                humVar2.n(jbiVarA);
                            }
                            humVar2.n(icrVar);
                            jbiVarA = 0;
                        }
                    }
                    icrVar = icrVar.w;
                    jbiVarA = jbiVarA;
                    humVar2 = humVar2;
                }
                if (i3 != 1) {
                }
            }
            jbiVarA = jbg.a(humVar2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(long j, cuu cuuVar) {
        itq itqVar = this.b;
        if (itqVar.a(j) && !cuuVar.n(this)) {
            itqVar.c(j);
            this.f.i(j);
        }
        hum humVar = this.d;
        Object[] objArr = humVar.a;
        int i = humVar.b;
        for (int i2 = 0; i2 < i; i2++) {
            ((irq) objArr[i2]).b(j, cuuVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:157:0x0058 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:160:0x0014 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:162:0x0014 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:165:0x0053 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:123:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02ea  */
    /* JADX WARN: Type inference failed for: r5v0, types: [icr] */
    /* JADX WARN: Type inference failed for: r5v1, types: [icr] */
    /* JADX WARN: Type inference failed for: r5v47 */
    /* JADX WARN: Type inference failed for: r5v48, types: [icr] */
    /* JADX WARN: Type inference failed for: r5v49, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v50 */
    /* JADX WARN: Type inference failed for: r5v51 */
    /* JADX WARN: Type inference failed for: r5v52 */
    /* JADX WARN: Type inference failed for: r5v53 */
    /* JADX WARN: Type inference failed for: r5v54 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19, types: [hum] */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22, types: [hum] */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    @Override // defpackage.irr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(ctz ctzVar, ivy ivyVar, irn irnVar, boolean z) {
        Object obj;
        boolean z2;
        irs irsVar;
        boolean z3;
        int i;
        boolean z4;
        int i2;
        boolean z5;
        int i3;
        int i4;
        long j;
        ivy ivyVar2 = ivyVar;
        boolean zC = super.c(ctzVar, ivyVar, irnVar, z);
        jbi jbiVarA = this.a;
        boolean z6 = true;
        if (jbiVarA.C) {
            ?? humVar = 0;
            while (jbiVarA != 0) {
                if (jbiVarA instanceof jfv) {
                    this.g = jbg.e((jfv) jbiVarA, 16);
                } else if ((jbiVarA.t & 16) != 0 && (jbiVarA instanceof jbi)) {
                    icr icrVar = jbiVarA.E;
                    int i5 = 0;
                    jbiVarA = jbiVarA;
                    humVar = humVar;
                    while (icrVar != null) {
                        if ((icrVar.t & 16) != 0) {
                            i5++;
                            humVar = humVar;
                            if (i5 == 1) {
                                jbiVarA = icrVar;
                            } else {
                                if (humVar == 0) {
                                    humVar = new hum(new icr[16]);
                                }
                                if (jbiVarA != 0) {
                                    humVar.n(jbiVarA);
                                }
                                humVar.n(icrVar);
                                jbiVarA = 0;
                            }
                        }
                        icrVar = icrVar.w;
                        jbiVarA = jbiVarA;
                        humVar = humVar;
                    }
                    if (i5 != 1) {
                    }
                }
                jbiVarA = jbg.a(humVar);
            }
            if (this.g != null) {
                int iB = ctzVar.b();
                int i6 = 0;
                while (i6 < iB) {
                    long jC = ctzVar.c(i6);
                    ise iseVar = (ise) ctzVar.e(i6);
                    if (this.b.a(jC)) {
                        long j2 = iseVar.g;
                        boolean z7 = z6;
                        long j3 = iseVar.c;
                        if ((((j2 & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0 && (((j3 & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0) {
                            z5 = z7;
                            ArrayList arrayList = new ArrayList(iseVar.a().size());
                            List listA = iseVar.a();
                            z4 = zC;
                            int size = listA.size();
                            i2 = iB;
                            int i7 = 0;
                            while (i7 < size) {
                                int i8 = size;
                                irg irgVar = (irg) listA.get(i7);
                                int i9 = i6;
                                List list = listA;
                                long j4 = irgVar.b;
                                if ((((j4 & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0) {
                                    j = jC;
                                    long j5 = irgVar.a;
                                    i4 = i7;
                                    ivy ivyVar3 = this.g;
                                    ivyVar3.getClass();
                                    arrayList.add(new irg(j5, ivyVar3.h(ivyVar2, j4), irgVar.c));
                                } else {
                                    i4 = i7;
                                    j = jC;
                                }
                                i7 = i4 + 1;
                                listA = list;
                                size = i8;
                                i6 = i9;
                                jC = j;
                            }
                            i3 = i6;
                            long j6 = jC;
                            ctz ctzVar2 = this.f;
                            ivy ivyVar4 = this.g;
                            ivyVar4.getClass();
                            long jH = ivyVar4.h(ivyVar2, j2);
                            ivy ivyVar5 = this.g;
                            ivyVar5.getClass();
                            ise iseVar2 = new ise(iseVar.a, iseVar.b, ivyVar5.h(ivyVar2, j3), iseVar.d, iseVar.e, iseVar.f, jH, iseVar.h, iseVar.i, arrayList, iseVar.j, iseVar.k);
                            ise iseVar3 = iseVar.l;
                            if (iseVar3 == null) {
                                iseVar3 = iseVar;
                            }
                            iseVar2.l = iseVar3;
                            ise iseVar4 = iseVar.l;
                            if (iseVar4 != null) {
                                iseVar = iseVar4;
                            }
                            iseVar2.l = iseVar;
                            ctzVar2.h(j6, iseVar2);
                        } else {
                            z4 = zC;
                            i2 = iB;
                            i3 = i6;
                            z5 = z7;
                        }
                    } else {
                        z4 = zC;
                        i2 = iB;
                        z5 = z6;
                        i3 = i6;
                    }
                    i6 = i3 + 1;
                    ivyVar2 = ivyVar;
                    z6 = z5;
                    zC = z4;
                    iB = i2;
                }
                boolean z8 = zC;
                boolean z9 = z6;
                ctz ctzVar3 = this.f;
                if (ctzVar3.k()) {
                    this.b.a = 0;
                    this.d.g();
                    return z9;
                }
                itq itqVar = this.b;
                int i10 = itqVar.a;
                while (true) {
                    i10--;
                    if (i10 < 0) {
                        break;
                    }
                    if (!ctzVar.j(itqVar.b[i10]) && i10 < (i = itqVar.a)) {
                        int i11 = i - 1;
                        int i12 = i10;
                        while (i12 < i11) {
                            long[] jArr = itqVar.b;
                            int i13 = i12 + 1;
                            jArr[i12] = jArr[i13];
                            i12 = i13;
                        }
                        itqVar.a--;
                    }
                }
                ArrayList arrayList2 = new ArrayList(ctzVar3.b());
                int iB2 = ctzVar3.b();
                for (int i14 = 0; i14 < iB2; i14++) {
                    arrayList2.add(ctzVar3.e(i14));
                }
                irs irsVar2 = new irs(arrayList2, irnVar);
                List list2 = irsVar2.a;
                int size2 = list2.size();
                int i15 = 0;
                while (true) {
                    if (i15 >= size2) {
                        obj = null;
                        break;
                    }
                    obj = list2.get(i15);
                    if (irnVar.a(((ise) obj).a)) {
                        break;
                    }
                    i15++;
                }
                ise iseVar5 = (ise) obj;
                if (iseVar5 != null) {
                    if (z) {
                        boolean z10 = this.c;
                        if (z10 || !(iseVar5.d || iseVar5.h)) {
                            z3 = z10;
                        } else {
                            ivy ivyVar6 = this.g;
                            ivyVar6.getClass();
                            long j7 = iseVar5.c;
                            long jG = ivyVar6.g();
                            long j8 = jG >> 32;
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (j7 >> 32));
                            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j7 & 4294967295L));
                            z3 = !((fIntBitsToFloat < 0.0f ? z9 : false) | (fIntBitsToFloat > ((float) ((int) j8)) ? z9 : false) | (fIntBitsToFloat2 < 0.0f ? z9 : false) | (fIntBitsToFloat2 > ((float) ((int) (jG & 4294967295L))) ? z9 : false));
                            this.c = z3;
                        }
                    } else {
                        z3 = false;
                        this.c = false;
                    }
                    boolean z11 = this.i;
                    if (z3 != z11) {
                        int i16 = irsVar2.e;
                        if (irw.a(i16, 3) || irw.a(i16, 4) || irw.a(i16, 5)) {
                            irsVar2.e = z9 == z3 ? 4 : 5;
                        } else {
                            int i17 = irsVar2.e;
                            if ((irw.a(i17, 4) && z11 && !this.j) || (irw.a(i17, 5) && z3 && iseVar5.d)) {
                                irsVar2.e = 3;
                            }
                        }
                    }
                }
                if (z8 || !irw.a(irsVar2.e, 3) || (irsVar = this.h) == null) {
                    z2 = true;
                    break;
                }
                List list3 = irsVar.a;
                if (list3.size() == list2.size()) {
                    int size3 = list2.size();
                    for (int i18 = 0; i18 < size3; i18++) {
                        if (!ihs.h(((ise) list3.get(i18)).c, ((ise) list2.get(i18)).c)) {
                            z2 = true;
                            break;
                        }
                    }
                    z2 = false;
                }
                this.h = irsVar2;
                return z2;
            }
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:58:0x0068 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:61:0x0024 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:63:0x0024 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:66:0x0063 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000a  */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [icr] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [icr] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [hum] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [hum] */
    /* JADX WARN: Type inference failed for: r8v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(irn irnVar) {
        boolean z;
        ctz ctzVar = this.f;
        if (ctzVar.k()) {
            z = false;
        } else {
            icr icrVar = this.a;
            if (icrVar.C) {
                irs irsVar = this.h;
                irsVar.getClass();
                ivy ivyVar = this.g;
                ivyVar.getClass();
                long jG = ivyVar.g();
                jbi jbiVarA = icrVar;
                ?? humVar = 0;
                while (true) {
                    z = true;
                    if (jbiVarA == 0) {
                        break;
                    }
                    if (jbiVarA instanceof jfv) {
                        ((jfv) jbiVarA).dW(irsVar, iru.c, jG);
                    } else if ((jbiVarA.t & 16) != 0 && (jbiVarA instanceof jbi)) {
                        icr icrVar2 = jbiVarA.E;
                        int i = 0;
                        jbiVarA = jbiVarA;
                        humVar = humVar;
                        while (icrVar2 != null) {
                            if ((icrVar2.t & 16) != 0) {
                                i++;
                                humVar = humVar;
                                if (i == 1) {
                                    jbiVarA = icrVar2;
                                } else {
                                    if (humVar == 0) {
                                        humVar = new hum(new icr[16]);
                                    }
                                    if (jbiVarA != 0) {
                                        humVar.n(jbiVarA);
                                    }
                                    humVar.n(icrVar2);
                                    jbiVarA = 0;
                                }
                            }
                            icrVar2 = icrVar2.w;
                            jbiVarA = jbiVarA;
                            humVar = humVar;
                        }
                        if (i != 1) {
                        }
                    }
                    jbiVarA = jbg.a(humVar);
                }
                if (icrVar.C) {
                    hum humVar2 = this.d;
                    Object[] objArr = humVar2.a;
                    int i2 = humVar2.b;
                    for (int i3 = 0; i3 < i2; i3++) {
                        ((irq) objArr[i3]).d(irnVar);
                    }
                }
            }
        }
        super.f();
        irs irsVar2 = this.h;
        if (irsVar2 != null) {
            this.i = this.c;
            List list = irsVar2.a;
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                ise iseVar = (ise) list.get(i4);
                boolean z2 = iseVar.d;
                long j = iseVar.a;
                boolean zA = irnVar.a(j);
                boolean z3 = this.c;
                if (!z2 && (!zA || !z3)) {
                    this.b.c(j);
                }
            }
            this.c = false;
            this.j = irw.a(irsVar2.e, 5);
        }
        ctzVar.g();
        this.g = null;
        return z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:67:0x0066 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:70:0x0022 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:72:0x0022 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:75:0x0061 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:80:0x00cd */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:83:0x008c */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:85:0x008c */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:88:0x00c8 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v2, types: [icr] */
    /* JADX WARN: Type inference failed for: r0v3, types: [icr] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [icr] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5, types: [hum] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8, types: [hum] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [icr] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11, types: [icr] */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10, types: [hum] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [hum] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    public final boolean e(irn irnVar, boolean z) {
        if (this.f.k()) {
            return false;
        }
        jbi jbiVarA = this.a;
        if (!jbiVarA.C) {
            return false;
        }
        irs irsVar = this.h;
        irsVar.getClass();
        ivy ivyVar = this.g;
        ivyVar.getClass();
        long jG = ivyVar.g();
        jbi jbiVarA2 = jbiVarA;
        ?? humVar = 0;
        while (jbiVarA2 != 0) {
            if (jbiVarA2 instanceof jfv) {
                ((jfv) jbiVarA2).dW(irsVar, iru.a, jG);
            } else if ((jbiVarA2.t & 16) != 0 && (jbiVarA2 instanceof jbi)) {
                icr icrVar = jbiVarA2.E;
                int i = 0;
                jbiVarA2 = jbiVarA2;
                humVar = humVar;
                while (icrVar != null) {
                    if ((icrVar.t & 16) != 0) {
                        i++;
                        humVar = humVar;
                        if (i == 1) {
                            jbiVarA2 = icrVar;
                        } else {
                            if (humVar == 0) {
                                humVar = new hum(new icr[16]);
                            }
                            if (jbiVarA2 != 0) {
                                humVar.n(jbiVarA2);
                            }
                            humVar.n(icrVar);
                            jbiVarA2 = 0;
                        }
                    }
                    icrVar = icrVar.w;
                    jbiVarA2 = jbiVarA2;
                    humVar = humVar;
                }
                if (i != 1) {
                }
            }
            jbiVarA2 = jbg.a(humVar);
        }
        if (jbiVarA.C) {
            hum humVar2 = this.d;
            Object[] objArr = humVar2.a;
            int i2 = humVar2.b;
            for (int i3 = 0; i3 < i2; i3++) {
                irq irqVar = (irq) objArr[i3];
                this.g.getClass();
                irqVar.e(irnVar, z);
            }
        }
        if (jbiVarA.C) {
            ?? humVar3 = 0;
            while (jbiVarA != 0) {
                if (jbiVarA instanceof jfv) {
                    ((jfv) jbiVarA).dW(irsVar, iru.b, jG);
                } else if ((jbiVarA.t & 16) != 0 && (jbiVarA instanceof jbi)) {
                    icr icrVar2 = jbiVarA.E;
                    int i4 = 0;
                    jbiVarA = jbiVarA;
                    humVar3 = humVar3;
                    while (icrVar2 != null) {
                        if ((icrVar2.t & 16) != 0) {
                            i4++;
                            humVar3 = humVar3;
                            if (i4 == 1) {
                                jbiVarA = icrVar2;
                            } else {
                                if (humVar3 == 0) {
                                    humVar3 = new hum(new icr[16]);
                                }
                                if (jbiVarA != 0) {
                                    humVar3.n(jbiVarA);
                                }
                                humVar3.n(icrVar2);
                                jbiVarA = 0;
                            }
                        }
                        icrVar2 = icrVar2.w;
                        jbiVarA = jbiVarA;
                        humVar3 = humVar3;
                    }
                    if (i4 != 1) {
                    }
                }
                jbiVarA = jbg.a(humVar3);
            }
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Node(modifierNode=" + this.a + ", children=" + this.d + ", pointerIds=" + this.b + ')';
    }
}
