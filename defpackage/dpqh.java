package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dpqh {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(djrr djrrVar, final String str, final fdae fdaeVar, ics icsVar, hml hmlVar, final int i, final int i2) {
        int i3;
        String str2;
        fdae fdaeVar2;
        ics icsVar2;
        djrr djrrVar2;
        final ics icsVar3;
        hpx hpxVarL;
        djrrVar.getClass();
        str.getClass();
        int i4 = i2 & 1;
        hml hmlVarC = hmlVar.c(1610476330);
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (true != hmlVarC.B(djrrVar.ordinal()) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
            str2 = str;
        } else {
            str2 = str;
            if ((i & 48) == 0) {
                i3 |= true != hmlVarC.D(str2) ? 16 : 32;
            }
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
            fdaeVar2 = fdaeVar;
        } else {
            fdaeVar2 = fdaeVar;
            if ((i & 384) == 0) {
                i3 |= true != hmlVarC.F(fdaeVar2) ? 128 : 256;
            }
        }
        int i5 = i2 & 8;
        if (i5 == 0) {
            if ((i & 3072) == 0) {
                icsVar2 = icsVar;
                i3 |= true != hmlVarC.D(icsVar2) ? 1024 : 2048;
            }
            if ((i3 & 1171) == 1170 || !hmlVarC.I()) {
                ics icsVar4 = i5 == 0 ? ics.e : icsVar2;
                ics icsVarA = iex.a(egq.k(efy.d(icsVar4, 10.0f), 28.0f), evn.a);
                long j = ije.a;
                djrrVar2 = djrrVar;
                dkfd.a(idb.a(dkl.a(icsVarA, ijg.f(ije.d(j), ije.c(j), ije.b(j), 0.52f, ije.f(j)), ikj.a), 2.0f), egq.k(ics.e, 18.0f), 0.0f, djrs.b(djrrVar2, hmlVarC), str2, dljt.a(hmlVarC).j, fdaeVar2, hmlVarC, ((i3 << 9) & 57344) | 48 | ((i3 << 12) & 3670016), 4);
                icsVar3 = icsVar4;
            } else {
                hmlVarC.s();
                djrrVar2 = djrrVar;
                icsVar3 = icsVar2;
            }
            hpxVarL = hmlVarC.L();
            if (hpxVarL == null) {
                final djrr djrrVar3 = djrrVar2;
                hpxVarL.d = new fdat() { // from class: dpqg
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdat
                    public final Object a(Object obj, Object obj2) {
                        ((Integer) obj2).intValue();
                        djrr djrrVar4 = djrrVar3;
                        String str3 = str;
                        fdae fdaeVar3 = fdaeVar;
                        dpqh.a(djrrVar4, str3, fdaeVar3, icsVar3, (hml) obj, hpy.a(i | 1), i2);
                        return fctx.a;
                    }
                };
                return;
            }
            return;
        }
        i3 |= 3072;
        icsVar2 = icsVar;
        if ((i3 & 1171) == 1170) {
            if (i5 == 0) {
            }
            ics icsVarA2 = iex.a(egq.k(efy.d(icsVar4, 10.0f), 28.0f), evn.a);
            long j2 = ije.a;
            djrrVar2 = djrrVar;
            dkfd.a(idb.a(dkl.a(icsVarA2, ijg.f(ije.d(j2), ije.c(j2), ije.b(j2), 0.52f, ije.f(j2)), ikj.a), 2.0f), egq.k(ics.e, 18.0f), 0.0f, djrs.b(djrrVar2, hmlVarC), str2, dljt.a(hmlVarC).j, fdaeVar2, hmlVarC, ((i3 << 9) & 57344) | 48 | ((i3 << 12) & 3670016), 4);
            icsVar3 = icsVar4;
        }
        hpxVarL = hmlVarC.L();
        if (hpxVarL == null) {
        }
    }
}
