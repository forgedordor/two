package defpackage;

import androidx.compose.ui.focus.FocusTargetNode;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
final class feh extends fcyy implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ fej d;
    private /* synthetic */ Object e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public feh(fej fejVar, fcxy fcxyVar) {
        super(fcxyVar);
        this.d = fejVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((feh) c((ire) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x01c2, code lost:
    
        continue;
     */
    /* JADX WARN: Path cross not found for [B:24:0x009e, B:19:0x007e], limit reached: 194 */
    /* JADX WARN: Path cross not found for [B:27:0x00a5, B:30:0x00ab], limit reached: 194 */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x028a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x00f8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:198:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:199:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x013d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:136:0x025a -> B:138:0x025d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00c0 -> B:34:0x00c2). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ire ireVar;
        Object objA;
        boolean z;
        ire ireVar2;
        Object obj2;
        ise iseVar;
        Object obj3;
        Object objR;
        Object obj4;
        Object obj5;
        int size;
        int i;
        Object obj6;
        Object obj7;
        Object obj8;
        ise iseVar2;
        Object obj9;
        ire ireVar3;
        Object obj10;
        Object objR2;
        int size2;
        int i2;
        Object obj11;
        ise iseVar3;
        fcyl fcylVar = fcyl.a;
        int i3 = this.c;
        int i4 = 2;
        if (i3 == 0) {
            fctl.b(obj);
            ireVar = (ire) this.e;
            iru iruVar = iru.a;
            this.e = ireVar;
            this.c = 1;
            objA = dzm.a(ireVar, true, iruVar, this);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i3 != 1) {
                if (i3 != 2) {
                    obj9 = this.a;
                    ireVar3 = (ire) this.e;
                    fctl.b(obj);
                    obj10 = null;
                    objR2 = obj;
                    List list = ((irs) objR2).a;
                    size2 = list.size();
                    i2 = 0;
                    while (true) {
                        if (i2 >= size2) {
                            obj11 = obj10;
                            break;
                        }
                        obj11 = list.get(i2);
                        ise iseVar4 = (ise) obj11;
                        if (!iseVar4.c() && isd.b(iseVar4.a, ((ise) obj9).a) && iseVar4.d) {
                            break;
                        }
                        i2++;
                    }
                    iseVar3 = (ise) obj11;
                    if (iseVar3 != null) {
                        iseVar3.b();
                        iru iruVar2 = iru.a;
                        this.e = ireVar3;
                        this.a = obj9;
                        obj10 = null;
                        this.b = null;
                        this.c = 3;
                        objR2 = ireVar3.r(iruVar2, this);
                        if (objR2 == fcylVar) {
                            return fcylVar;
                        }
                        List list2 = ((irs) objR2).a;
                        size2 = list2.size();
                        i2 = 0;
                        while (true) {
                            if (i2 >= size2) {
                            }
                            i2++;
                        }
                        iseVar3 = (ise) obj11;
                        if (iseVar3 != null) {
                        }
                    }
                    return fctx.a;
                }
                Object obj12 = this.b;
                Object obj13 = this.a;
                ireVar2 = (ire) this.e;
                fctl.b(obj);
                objR = obj;
                iseVar = null;
                obj5 = obj12;
                obj4 = obj13;
                irs irsVar = (irs) objR;
                List list3 = irsVar.a;
                size = list3.size();
                i = 0;
                obj6 = obj4;
                while (true) {
                    if (i < size) {
                        obj7 = obj6;
                        obj8 = null;
                        break;
                    }
                    obj8 = list3.get(i);
                    ise iseVar5 = (ise) obj8;
                    if (!iseVar5.c()) {
                        obj7 = obj6;
                        if (isd.b(iseVar5.a, ((ise) obj6).a) && iseVar5.d) {
                            break;
                        }
                    } else {
                        obj7 = obj6;
                    }
                    i++;
                    obj6 = obj7;
                }
                iseVar2 = (ise) obj8;
                if (iseVar2 != null) {
                    ise iseVar6 = (ise) obj7;
                    if (iseVar2.b - iseVar6.b < ireVar2.q().f() && !dzn.a(irsVar)) {
                        if (ihs.a(ihs.d(iseVar2.c, iseVar6.c)) > ireVar2.q().b()) {
                            iseVar = iseVar2;
                        } else {
                            obj3 = obj7;
                            i4 = 2;
                            obj2 = obj5;
                            this.e = ireVar2;
                            this.a = obj3;
                            this.b = obj2;
                            this.c = i4;
                            objR = ireVar2.r((iru) obj2, this);
                            obj5 = obj2;
                            obj4 = obj3;
                            if (objR == fcylVar) {
                                return fcylVar;
                            }
                            irs irsVar2 = (irs) objR;
                            List list32 = irsVar2.a;
                            size = list32.size();
                            i = 0;
                            obj6 = obj4;
                            while (true) {
                                if (i < size) {
                                }
                                i++;
                                obj6 = obj7;
                            }
                            iseVar2 = (ise) obj8;
                            if (iseVar2 != null) {
                            }
                        }
                    }
                }
                if (iseVar != null) {
                    fej fejVar = this.d;
                    if (!fejVar.b) {
                        icr icrVarA = fejVar.s;
                        hum humVar = null;
                        while (true) {
                            if (icrVarA == null) {
                                if (!fejVar.s.C) {
                                    itw.d("visitChildren called on an unattached node");
                                }
                                hum humVar2 = new hum(new icr[16]);
                                icr icrVar = fejVar.s;
                                icr icrVar2 = icrVar.w;
                                if (icrVar2 == null) {
                                    jbg.j(humVar2, icrVar);
                                } else {
                                    humVar2.n(icrVar2);
                                }
                                while (true) {
                                    int i5 = humVar2.b;
                                    if (i5 == 0) {
                                        break;
                                    }
                                    icr icrVarA2 = (icr) humVar2.c(i5 - 1);
                                    if ((icrVarA2.u & 1024) == 0) {
                                        jbg.j(humVar2, icrVarA2);
                                    } else {
                                        while (true) {
                                            if (icrVarA2 == null) {
                                                break;
                                            }
                                            if ((icrVarA2.t & 1024) != 0) {
                                                hum humVar3 = null;
                                                while (icrVarA2 != null) {
                                                    if (icrVarA2 instanceof FocusTargetNode) {
                                                        FocusTargetNode focusTargetNode = (FocusTargetNode) icrVarA2;
                                                        if (((igo) focusTargetNode.e()).a) {
                                                            focusTargetNode.a(7);
                                                        } else {
                                                            ihl.b(focusTargetNode, 7, igv.a);
                                                        }
                                                    } else if ((icrVarA2.t & 1024) == 0 || !(icrVarA2 instanceof jbi)) {
                                                        icrVarA2 = jbg.a(humVar3);
                                                    } else {
                                                        int i6 = 0;
                                                        for (icr icrVar3 = ((jbi) icrVarA2).E; icrVar3 != null; icrVar3 = icrVar3.w) {
                                                            if ((icrVar3.t & 1024) != 0) {
                                                                i6++;
                                                                if (i6 == 1) {
                                                                    icrVarA2 = icrVar3;
                                                                } else {
                                                                    if (humVar3 == null) {
                                                                        humVar3 = new hum(new icr[16]);
                                                                    }
                                                                    if (icrVarA2 != null) {
                                                                        humVar3.n(icrVarA2);
                                                                    }
                                                                    humVar3.n(icrVar3);
                                                                    icrVarA2 = null;
                                                                }
                                                            }
                                                        }
                                                        if (i6 != 1) {
                                                            icrVarA2 = jbg.a(humVar3);
                                                        }
                                                    }
                                                }
                                            } else {
                                                icrVarA2 = icrVarA2.w;
                                            }
                                        }
                                    }
                                }
                            } else if (icrVarA instanceof FocusTargetNode) {
                                FocusTargetNode focusTargetNode2 = (FocusTargetNode) icrVarA;
                                if (((igo) focusTargetNode2.e()).a) {
                                    focusTargetNode2.a(7);
                                } else {
                                    ihl.b(focusTargetNode2, 7, igv.a);
                                }
                            } else {
                                if ((icrVarA.t & 1024) != 0 && (icrVarA instanceof jbi)) {
                                    int i7 = 0;
                                    for (icr icrVar4 = ((jbi) icrVarA).E; icrVar4 != null; icrVar4 = icrVar4.w) {
                                        if ((icrVar4.t & 1024) != 0) {
                                            i7++;
                                            if (i7 == 1) {
                                                icrVarA = icrVar4;
                                            } else {
                                                if (humVar == null) {
                                                    humVar = new hum(new icr[16]);
                                                }
                                                if (icrVarA != null) {
                                                    humVar.n(icrVarA);
                                                }
                                                humVar.n(icrVar4);
                                                icrVarA = null;
                                            }
                                        }
                                    }
                                    if (i7 != 1) {
                                    }
                                }
                                icrVarA = jbg.a(humVar);
                            }
                        }
                    }
                    fejVar.a.invoke();
                    iseVar.b();
                    obj9 = obj7;
                    ireVar3 = ireVar2;
                    iru iruVar22 = iru.a;
                    this.e = ireVar3;
                    this.a = obj9;
                    obj10 = null;
                    this.b = null;
                    this.c = 3;
                    objR2 = ireVar3.r(iruVar22, this);
                    if (objR2 == fcylVar) {
                    }
                    List list22 = ((irs) objR2).a;
                    size2 = list22.size();
                    i2 = 0;
                    while (true) {
                        if (i2 >= size2) {
                        }
                        i2++;
                    }
                    iseVar3 = (ise) obj11;
                    if (iseVar3 != null) {
                    }
                }
                return fctx.a;
            }
            ireVar = (ire) this.e;
            fctl.b(obj);
            objA = obj;
        }
        ise iseVar7 = (ise) objA;
        int i8 = iseVar7.i;
        if (ita.b(i8, 3) || ita.b(i8, 4)) {
            long j = iseVar7.c;
            int i9 = (int) (j >> 32);
            if (Float.intBitsToFloat(i9) >= 0.0f && Float.intBitsToFloat(i9) < ((int) (ireVar.b() >> 32))) {
                int i10 = (int) (j & 4294967295L);
                if (Float.intBitsToFloat(i10) >= 0.0f && Float.intBitsToFloat(i10) < ((int) (4294967295L & ireVar.b()))) {
                    z = true;
                }
                Object obj14 = (!this.d.b || z) ? iru.a : iru.b;
                ireVar2 = ireVar;
                obj2 = obj14;
                iseVar = null;
                obj3 = iseVar7;
                this.e = ireVar2;
                this.a = obj3;
                this.b = obj2;
                this.c = i4;
                objR = ireVar2.r((iru) obj2, this);
                obj5 = obj2;
                obj4 = obj3;
                if (objR == fcylVar) {
                }
                irs irsVar22 = (irs) objR;
                List list322 = irsVar22.a;
                size = list322.size();
                i = 0;
                obj6 = obj4;
                while (true) {
                    if (i < size) {
                    }
                    i++;
                    obj6 = obj7;
                }
                iseVar2 = (ise) obj8;
                if (iseVar2 != null) {
                }
                if (iseVar != null) {
                }
            }
            z = false;
            Object obj142 = (!this.d.b || z) ? iru.a : iru.b;
            ireVar2 = ireVar;
            obj2 = obj142;
            iseVar = null;
            obj3 = iseVar7;
            this.e = ireVar2;
            this.a = obj3;
            this.b = obj2;
            this.c = i4;
            objR = ireVar2.r((iru) obj2, this);
            obj5 = obj2;
            obj4 = obj3;
            if (objR == fcylVar) {
            }
            irs irsVar222 = (irs) objR;
            List list3222 = irsVar222.a;
            size = list3222.size();
            i = 0;
            obj6 = obj4;
            while (true) {
                if (i < size) {
                }
                i++;
                obj6 = obj7;
            }
            iseVar2 = (ise) obj8;
            if (iseVar2 != null) {
            }
            if (iseVar != null) {
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        feh fehVar = new feh(this.d, fcxyVar);
        fehVar.e = obj;
        return fehVar;
    }
}
