package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ooc extends ovn {
    final /* synthetic */ oog a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ooc(oog oogVar, fcyh fcyhVar) {
        super(fcyhVar, null);
        this.a = oogVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.ovn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ovg ovgVar, fcxy fcxyVar) throws Throwable {
        ooa ooaVar;
        ovf ovfVar;
        oog oogVar;
        if (fcxyVar instanceof ooa) {
            ooaVar = (ooa) fcxyVar;
            int i = ooaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ooaVar.c = i - Integer.MIN_VALUE;
            } else {
                ooaVar = new ooa(this, fcxyVar);
            }
        }
        Object obj = ooaVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ooaVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            if (ovgVar instanceof ovf) {
                oog oogVar2 = this.a;
                ovfVar = (ovf) ovgVar;
                owg owgVar = ovfVar.b;
                if (owgVar.f() == 0) {
                    owg owgVar2 = ovfVar.a;
                    if (owgVar2.f() > 0) {
                        oogVar2.b.b(0, owgVar2.f());
                    }
                } else if (ovfVar.a.f() == 0) {
                    owg owgVar3 = ovfVar.b;
                    if (owgVar3.f() > 0) {
                        oogVar2.b.d(0, owgVar3.f());
                    }
                } else {
                    oogVar2.f.set(owgVar);
                    try {
                        fcyh fcyhVar = oogVar2.c;
                        oob oobVar = new oob(ovfVar, oogVar2, null);
                        ooaVar.d = oogVar2;
                        ooaVar.e = ovfVar;
                        ooaVar.c = 1;
                        Object objA = fdin.a(fcyhVar, oobVar, ooaVar);
                        if (objA == fcylVar) {
                            return fcylVar;
                        }
                        oogVar = oogVar2;
                        obj = objA;
                    } catch (Throwable th) {
                        th = th;
                        oogVar = oogVar2;
                        oogVar.f.set(null);
                        throw th;
                    }
                }
            } else if (ovgVar instanceof ove) {
                oog oogVar3 = this.a;
                ove oveVar = (ove) ovgVar;
                int size = oveVar.a.size();
                int i3 = oveVar.c;
                int iMin = Math.min(i3, size);
                int i4 = i3 - iMin;
                int i5 = size - iMin;
                if (iMin > 0) {
                    oogVar3.b.a(i4, iMin, null);
                }
                if (i5 > 0) {
                    oogVar3.b.b(0, i5);
                }
                int i6 = (oveVar.b - i3) + iMin;
                if (i6 > 0) {
                    oogVar3.b.b(0, i6);
                } else if (i6 < 0) {
                    oogVar3.b.d(0, -i6);
                }
            } else if (ovgVar instanceof ovb) {
                oog oogVar4 = this.a;
                ovb ovbVar = (ovb) ovgVar;
                int size2 = ovbVar.b.size();
                int i7 = ovbVar.d;
                int iMin2 = Math.min(i7, size2);
                int i8 = ovbVar.a;
                int i9 = size2 - iMin2;
                int i10 = i8 + iMin2;
                if (iMin2 > 0) {
                    oogVar4.b.a(i8, iMin2, null);
                }
                if (i9 > 0) {
                    oogVar4.b.b(i10, i9);
                }
                int i11 = ovbVar.c;
                int i12 = (i11 - i7) + iMin2;
                int i13 = i8 + size2 + i11;
                if (i12 > 0) {
                    oogVar4.b.b(i13 - i12, i12);
                } else if (i12 < 0) {
                    oogVar4.b.d(i13, -i12);
                }
            } else if (ovgVar instanceof ovd) {
                oog oogVar5 = this.a;
                ovd ovdVar = (ovd) ovgVar;
                int i14 = ovdVar.b;
                int i15 = i14 - ovdVar.a;
                int i16 = ovdVar.c;
                int i17 = i15 - i16;
                if (i17 > 0) {
                    oogVar5.b.b(0, i17);
                } else if (i17 < 0) {
                    oogVar5.b.d(0, -i17);
                }
                int iMax = Math.max(0, i16 + i17);
                int i18 = i14 - iMax;
                if (i18 > 0) {
                    oogVar5.b.a(iMax, i18, null);
                }
            } else {
                if (!(ovgVar instanceof ovc)) {
                    throw new fctg();
                }
                oog oogVar6 = this.a;
                ovc ovcVar = (ovc) ovgVar;
                int i19 = ovcVar.c;
                int i20 = i19 - ovcVar.b;
                int i21 = ovcVar.d;
                int i22 = i20 - i21;
                int i23 = ovcVar.a;
                int i24 = i23 + i19;
                if (i22 > 0) {
                    oogVar6.b.b(i24 - i22, i22);
                } else if (i22 < 0) {
                    oogVar6.b.d(i24, -i22);
                }
                int iMin3 = (i19 - i21) + (i22 < 0 ? Math.min(i21, -i22) : 0);
                if (iMin3 > 0) {
                    oogVar6.b.a(i23, iMin3, null);
                }
            }
            return fctx.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ovfVar = ooaVar.e;
        oogVar = ooaVar.d;
        try {
            fctl.b(obj);
        } catch (Throwable th2) {
            th = th2;
            oogVar.f.set(null);
            throw th;
        }
        owf owfVar = (owf) obj;
        oogVar.f.set(null);
        owg owgVar4 = ovfVar.b;
        mw mwVar = oogVar.b;
        owg owgVar5 = ovfVar.a;
        owi.c(owgVar4, mwVar, owgVar5, owfVar);
        int iA = owi.a(owgVar4, owfVar, owgVar5, oogVar.e);
        oogVar.e = iA;
        d(iA);
        return fctx.a;
    }
}
