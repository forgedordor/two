package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class diww {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final ede edeVar, final diwx diwxVar, ije ijeVar, ics icsVar, hml hmlVar, final int i, final int i2) {
        int i3;
        ije ijeVar2;
        Object objS;
        final ics icsVar2;
        final ije ijeVar3;
        hpx hpxVarL;
        int i4 = i & 6;
        hml hmlVarC = hmlVar.c(-1142894655);
        if (i4 == 0) {
            i3 = (true != hmlVarC.D(edeVar) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 1) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= true != hmlVarC.D(diwxVar) ? 16 : 32;
        }
        int i5 = i2 & 2;
        if (i5 == 0) {
            if ((i & 384) == 0) {
                ijeVar2 = ijeVar;
                i3 |= true != hmlVarC.D(ijeVar2) ? 128 : 256;
            }
            if (((i3 | 3072) & 1171) == 1170 || !hmlVarC.I()) {
                ije ijeVar4 = i5 == 0 ? null : ijeVar2;
                ico icoVar = ics.e;
                ics icsVarA = edeVar.a(icoVar, ibw.c);
                hmlVarC.v(1189871992);
                long j = ijeVar4 != null ? glz.a(hmlVarC).G : ijeVar4.i;
                hmw hmwVar = (hmw) hmlVarC;
                hmwVar.ab();
                evm evmVar = evn.a;
                ics icsVarA2 = dkl.a(icsVarA, j, evmVar);
                hmlVarC.v(1189877016);
                long j2 = ijeVar4 != null ? glz.a(hmlVarC).G : ijeVar4.i;
                hmwVar.ab();
                ics icsVarD = efy.d(dkr.c(icsVarA2, 2.0f, j2, evmVar), 1.0f);
                hmlVarC.v(1849434622);
                objS = hmwVar.S();
                if (objS == hmk.a) {
                    objS = new ebk();
                    hmwVar.af(objS);
                }
                ebk ebkVar = (ebk) objS;
                hmwVar.ab();
                dihd dihdVar = diwxVar.a;
                dtfn.a(djrs.b(djrr.ab, hmlVarC), dihdVar.a, dli.c(icsVarD, ebkVar, null, false, null, null, dihdVar.b, 28), glz.a(hmlVarC).s, hmlVarC, 0, 0);
                icsVar2 = icoVar;
                ijeVar3 = ijeVar4;
            } else {
                hmlVarC.s();
                icsVar2 = icsVar;
                ijeVar3 = ijeVar2;
            }
            hpxVarL = hmlVarC.L();
            if (hpxVarL == null) {
                hpxVarL.d = new fdat() { // from class: diwv
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdat
                    public final Object a(Object obj, Object obj2) {
                        ((Integer) obj2).intValue();
                        ede edeVar2 = edeVar;
                        diwx diwxVar2 = diwxVar;
                        ije ijeVar5 = ijeVar3;
                        diww.a(edeVar2, diwxVar2, ijeVar5, icsVar2, (hml) obj, hpy.a(i | 1), i2);
                        return fctx.a;
                    }
                };
                return;
            }
            return;
        }
        i3 |= 384;
        ijeVar2 = ijeVar;
        if (((i3 | 3072) & 1171) == 1170) {
            if (i5 == 0) {
            }
            ico icoVar2 = ics.e;
            ics icsVarA3 = edeVar.a(icoVar2, ibw.c);
            hmlVarC.v(1189871992);
            if (ijeVar4 != null) {
            }
            hmw hmwVar2 = (hmw) hmlVarC;
            hmwVar2.ab();
            evm evmVar2 = evn.a;
            ics icsVarA22 = dkl.a(icsVarA3, j, evmVar2);
            hmlVarC.v(1189877016);
            if (ijeVar4 != null) {
            }
            hmwVar2.ab();
            ics icsVarD2 = efy.d(dkr.c(icsVarA22, 2.0f, j2, evmVar2), 1.0f);
            hmlVarC.v(1849434622);
            objS = hmwVar2.S();
            if (objS == hmk.a) {
            }
            ebk ebkVar2 = (ebk) objS;
            hmwVar2.ab();
            dihd dihdVar2 = diwxVar.a;
            dtfn.a(djrs.b(djrr.ab, hmlVarC), dihdVar2.a, dli.c(icsVarD2, ebkVar2, null, false, null, null, dihdVar2.b, 28), glz.a(hmlVarC).s, hmlVarC, 0, 0);
            icsVar2 = icoVar2;
            ijeVar3 = ijeVar4;
        }
        hpxVarL = hmlVarC.L();
        if (hpxVarL == null) {
        }
    }
}
