package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
final class dtt extends fcyy implements fdat {
    Object a;
    int b;
    int c;
    final /* synthetic */ fdce d;
    final /* synthetic */ fdci e;
    final /* synthetic */ fdci f;
    private /* synthetic */ Object g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dtt(fdce fdceVar, fdci fdciVar, fdci fdciVar2, fcxy fcxyVar) {
        super(fcxyVar);
        this.d = fdceVar;
        this.e = fdciVar;
        this.f = fdciVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dtt) c((ire) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0084, code lost:
    
        r2 = 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c2 A[EDGE_INSN: B:64:0x00c2->B:39:0x00c2 BREAK  A[LOOP:0: B:34:0x00af->B:38:0x00bf], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x005e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0033  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00a1 -> B:33:0x00a6). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ire ireVar;
        int i;
        Object objR;
        irs irsVar;
        int size;
        int i2;
        int size2;
        int i3;
        Object objR2;
        Object obj2;
        Object obj3;
        fcyl fcylVar = fcyl.a;
        int i4 = this.c;
        Object obj4 = null;
        int i5 = 0;
        if (i4 == 0) {
            fctl.b(obj);
            ireVar = (ire) this.g;
            i = 0;
            if (i != 0) {
            }
        } else {
            if (i4 == 1) {
                i = this.b;
                ireVar = (ire) this.g;
                fctl.b(obj);
                objR = obj;
                irsVar = (irs) objR;
                List list = irsVar.a;
                size = list.size();
                i2 = i5;
                while (true) {
                    if (i2 >= size) {
                    }
                    i2++;
                }
                size2 = list.size();
                while (i3 < size2) {
                }
                if (dzn.a(irsVar)) {
                }
                iru iruVar = iru.c;
                this.g = ireVar;
                this.a = irsVar;
                this.b = i;
                this.c = 2;
                objR2 = ireVar.r(iruVar, this);
                if (objR2 != fcylVar) {
                }
                return fcylVar;
            }
            i = this.b;
            Object obj5 = this.a;
            ire ireVar2 = (ire) this.g;
            fctl.b(obj);
            objR2 = obj;
            List list2 = ((irs) objR2).a;
            int size3 = list2.size();
            int i6 = i5;
            while (true) {
                if (i6 >= size3) {
                    break;
                }
                if (((ise) list2.get(i6)).c()) {
                    i = 1;
                    break;
                }
                i6++;
            }
            fdci fdciVar = this.e;
            irs irsVar2 = (irs) obj5;
            if (!duh.m(irsVar2, ((ise) fdciVar.a).a)) {
                List list3 = irsVar2.a;
                int size4 = list3.size();
                int i7 = i5;
                while (true) {
                    if (i7 >= size4) {
                        obj3 = obj4;
                        break;
                    }
                    obj3 = list3.get(i7);
                    if (((ise) obj3).d) {
                        break;
                    }
                    i7++;
                }
                ise iseVar = (ise) obj3;
                if (iseVar == null) {
                    i = 1;
                    ireVar = ireVar2;
                    if (i != 0) {
                        return fctx.a;
                    }
                    iru iruVar2 = iru.b;
                    this.g = ireVar;
                    this.a = obj4;
                    this.b = i5;
                    this.c = 1;
                    objR = ireVar.r(iruVar2, this);
                    if (objR != fcylVar) {
                        irsVar = (irs) objR;
                        List list4 = irsVar.a;
                        size = list4.size();
                        i2 = i5;
                        while (true) {
                            if (i2 >= size) {
                                i = 1;
                                break;
                            }
                            if (!irt.f((ise) list4.get(i2))) {
                                break;
                            }
                            i2++;
                        }
                        size2 = list4.size();
                        for (i3 = i5; i3 < size2; i3++) {
                            ise iseVar2 = (ise) list4.get(i3);
                            if (iseVar2.c() || irt.g(iseVar2, ireVar.b(), ireVar.a())) {
                                break;
                            }
                        }
                        if (dzn.a(irsVar)) {
                            this.d.a = true;
                            i = 1;
                        }
                        iru iruVar3 = iru.c;
                        this.g = ireVar;
                        this.a = irsVar;
                        this.b = i;
                        this.c = 2;
                        objR2 = ireVar.r(iruVar3, this);
                        if (objR2 != fcylVar) {
                            ireVar2 = ireVar;
                            obj5 = irsVar;
                            List list22 = ((irs) objR2).a;
                            int size32 = list22.size();
                            int i62 = i5;
                            while (true) {
                                if (i62 >= size32) {
                                }
                                i62++;
                            }
                            fdci fdciVar2 = this.e;
                            irs irsVar22 = (irs) obj5;
                            if (!duh.m(irsVar22, ((ise) fdciVar2.a).a)) {
                                fdci fdciVar3 = this.f;
                                List list5 = irsVar22.a;
                                int size5 = list5.size();
                                int i8 = i5;
                                while (true) {
                                    if (i8 >= size5) {
                                        obj2 = null;
                                        break;
                                    }
                                    obj2 = list5.get(i8);
                                    if (isd.b(((ise) obj2).a, ((ise) fdciVar2.a).a)) {
                                        break;
                                    }
                                    i8++;
                                }
                                fdciVar3.a = obj2;
                            }
                        }
                    }
                    return fcylVar;
                }
                fdciVar2.a = iseVar;
                this.f.a = fdciVar2.a;
            }
            ireVar = ireVar2;
            obj4 = null;
            i5 = 0;
            if (i != 0) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        dtt dttVar = new dtt(this.d, this.e, this.f, fcxyVar);
        dttVar.g = obj;
        return dttVar;
    }
}
