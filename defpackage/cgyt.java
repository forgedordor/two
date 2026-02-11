package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class cgyt extends fcyz implements fdat {
    int a;
    final /* synthetic */ cgzi b;
    final /* synthetic */ cgyi c;
    final /* synthetic */ chbd d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cgyt(cgzi cgziVar, cgyi cgyiVar, chbd chbdVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = cgziVar;
        this.c = cgyiVar;
        this.d = chbdVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cgyt) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0050, code lost:
    
        if (r8.m(r1, r2.a, r7) == r0) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c8, code lost:
    
        if (r8.i(r7) != r0) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00be  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        cgyg cgygVar;
        cgzi cgziVar;
        fcyl fcylVar = fcyl.a;
        try {
        } catch (Throwable unused) {
            cgygVar = new cgyg(3, null, 6);
        }
        switch (this.a) {
            case 0:
                fctl.b(obj);
                cgzi cgziVar2 = this.b;
                cgyi cgyiVar = this.c;
                chbd chbdVar = this.d;
                this.a = 1;
                obj = cgziVar2.o(cgyiVar.b, cgyiVar.a, chbdVar, this);
                if (obj != fcylVar) {
                    if (((chah) obj) == chah.b) {
                        cgzi cgziVar3 = this.b;
                        chbd chbdVar2 = this.d;
                        cgyi cgyiVar2 = this.c;
                        this.a = 2;
                        break;
                    } else {
                        cgzi cgziVar4 = this.b;
                        chbd chbdVar3 = this.d;
                        cgyi cgyiVar3 = this.c;
                        cgxy cgxyVar = chbdVar3.b;
                        this.a = 3;
                        obj = cgziVar4.j(cgxyVar, cgyiVar3.a, cgyiVar3.b, this);
                        if (obj != fcylVar) {
                            obj = (cgyg) obj;
                            cgxy cgxyVar2 = this.d.b;
                            obj.getClass();
                            this.a = 4;
                            if (obj == fcylVar) {
                            }
                            cgzi cgziVar5 = this.b;
                            chbd chbdVar4 = this.d;
                            cgygVar = cgziVar5.g((cgyg) obj, chbdVar4.g, chbdVar4.b);
                            if (cgygVar.c == 2) {
                                cgzi cgziVar6 = this.b;
                                chbd chbdVar5 = this.d;
                                cgyi cgyiVar4 = this.c;
                                this.a = 5;
                                if (cgziVar6.n(chbdVar5, cgyiVar4.a, this) != fcylVar) {
                                    cgzi cgziVar7 = this.b;
                                    this.a = 8;
                                    break;
                                }
                            } else {
                                cgzi cgziVar8 = this.b;
                                cgzx cgzxVar = this.d.a;
                                this.a = 6;
                                if (cgziVar8.f.f(cgzxVar, this) != fcylVar) {
                                    cgziVar = this.b;
                                    this.a = 7;
                                    if (cgzi.s(cgziVar, this) != fcylVar) {
                                    }
                                }
                            }
                        }
                    }
                }
                return fcylVar;
            case 1:
                fctl.b(obj);
                if (((chah) obj) == chah.b) {
                }
                return fcylVar;
            case 2:
            default:
                fctl.b(obj);
                return fctx.a;
            case 3:
                fctl.b(obj);
                obj = (cgyg) obj;
                cgxy cgxyVar22 = this.d.b;
                obj.getClass();
                this.a = 4;
                if (obj == fcylVar) {
                }
                cgzi cgziVar52 = this.b;
                chbd chbdVar42 = this.d;
                cgygVar = cgziVar52.g((cgyg) obj, chbdVar42.g, chbdVar42.b);
                if (cgygVar.c == 2) {
                }
                return fcylVar;
            case 4:
                fctl.b(obj);
                cgzi cgziVar522 = this.b;
                chbd chbdVar422 = this.d;
                cgygVar = cgziVar522.g((cgyg) obj, chbdVar422.g, chbdVar422.b);
                if (cgygVar.c == 2) {
                }
                return fcylVar;
            case 5:
            case 7:
                fctl.b(obj);
                cgzi cgziVar72 = this.b;
                this.a = 8;
                break;
            case 6:
                fctl.b(obj);
                cgziVar = this.b;
                this.a = 7;
                if (cgzi.s(cgziVar, this) != fcylVar) {
                }
                return fcylVar;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cgyt(this.b, this.c, this.d, fcxyVar);
    }
}
