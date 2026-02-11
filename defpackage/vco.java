package defpackage;

import j$.util.Optional;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class vco extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    int d;
    final /* synthetic */ vcq e;
    final /* synthetic */ List f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vco(vcq vcqVar, List list, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.e = vcqVar;
        this.f = list;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((vco) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:16:0x003b */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x016e, code lost:
    
        if (r0 == r7) goto L99;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:60:0x019b A[Catch: all -> 0x003b, Exception -> 0x003e, CancellationException -> 0x0041, ejde -> 0x0044, TryCatch #9 {all -> 0x003b, blocks: (B:8:0x001a, B:58:0x0193, B:60:0x019b, B:64:0x01a7, B:65:0x01ab, B:66:0x01ac, B:83:0x01d1, B:85:0x01db, B:86:0x01dc, B:90:0x01e0, B:91:0x01e2, B:95:0x01e6, B:96:0x01ec, B:11:0x0028, B:50:0x0170, B:14:0x0034, B:43:0x0130, B:45:0x0142, B:47:0x0150, B:48:0x0162), top: B:103:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01ac A[Catch: all -> 0x003b, Exception -> 0x003e, CancellationException -> 0x0041, ejde -> 0x0044, TRY_LEAVE, TryCatch #9 {all -> 0x003b, blocks: (B:8:0x001a, B:58:0x0193, B:60:0x019b, B:64:0x01a7, B:65:0x01ab, B:66:0x01ac, B:83:0x01d1, B:85:0x01db, B:86:0x01dc, B:90:0x01e0, B:91:0x01e2, B:95:0x01e6, B:96:0x01ec, B:11:0x0028, B:50:0x0170, B:14:0x0034, B:43:0x0130, B:45:0x0142, B:47:0x0150, B:48:0x0162), top: B:103:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01db A[Catch: all -> 0x003b, TryCatch #9 {all -> 0x003b, blocks: (B:8:0x001a, B:58:0x0193, B:60:0x019b, B:64:0x01a7, B:65:0x01ab, B:66:0x01ac, B:83:0x01d1, B:85:0x01db, B:86:0x01dc, B:90:0x01e0, B:91:0x01e2, B:95:0x01e6, B:96:0x01ec, B:11:0x0028, B:50:0x0170, B:14:0x0034, B:43:0x0130, B:45:0x0142, B:47:0x0150, B:48:0x0162), top: B:103:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01dc A[Catch: all -> 0x003b, TryCatch #9 {all -> 0x003b, blocks: (B:8:0x001a, B:58:0x0193, B:60:0x019b, B:64:0x01a7, B:65:0x01ab, B:66:0x01ac, B:83:0x01d1, B:85:0x01db, B:86:0x01dc, B:90:0x01e0, B:91:0x01e2, B:95:0x01e6, B:96:0x01ec, B:11:0x0028, B:50:0x0170, B:14:0x0034, B:43:0x0130, B:45:0x0142, B:47:0x0150, B:48:0x0162), top: B:103:0x000c }] */
    /* JADX WARN: Type inference failed for: r0v60, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v62, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v24, types: [java.lang.Object] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        agrr agrrVarA;
        Object objA;
        vcq vcqVar;
        ezdx ezdxVar;
        dzub dzubVarD;
        dzua dzuaVar;
        Object obj2;
        boolean zBooleanValue;
        epix epixVarA;
        Object objE;
        Object objG;
        Object obj3;
        ezdx ezdxVar2;
        vcq vcqVar2;
        Object objF;
        vcq vcqVar3;
        fcyl fcylVar = fcyl.a;
        int i = this.d;
        ?? r1 = 2;
        int i2 = 1;
        try {
            try {
            } catch (Throwable th) {
                th = th;
            }
        } catch (ejde e) {
            e = e;
        } catch (CancellationException e2) {
            e = e2;
        } catch (Exception e3) {
            e = e3;
        }
        try {
            try {
                if (i == 0) {
                    fctl.b(obj);
                    vcq vcqVar4 = this.e;
                    List list = this.f;
                    fcyh fcyhVarA = eicg.a(vcqVar4.d);
                    vcn vcnVar = new vcn(null, vcqVar4, list);
                    this.d = 1;
                    objA = fdin.a(fcyhVarA, vcnVar, this);
                    if (objA != fcylVar) {
                    }
                    return fcylVar;
                }
                if (i == 1) {
                    fctl.b(obj);
                    objA = obj;
                } else if (i == 2) {
                    obj3 = this.b;
                    obj2 = this.a;
                    fctl.b(obj);
                    objG = obj;
                    ezdxVar2 = (ezdx) objG;
                    vcqVar2 = this.e;
                    if (((Boolean) vcqVar2.j.b()).booleanValue() && !((Optional) vcqVar2.c.b()).isEmpty()) {
                        fdjx fdjxVar = vcqVar2.e;
                        fcyi fcyiVar = fcyi.a;
                        fdin.b(fdjxVar, eicg.a(fcyiVar), fdjz.a, new vcm(null, vcqVar2, ezdxVar2));
                    }
                    this.a = obj2;
                    this.b = obj3;
                    this.c = vcqVar2;
                    this.d = 3;
                    objF = vcqVar2.f(ezdxVar2, this);
                } else if (i != 3) {
                    ?? r0 = this.c;
                    ?? r12 = this.b;
                    obj2 = this.a;
                    fctl.b(obj);
                    dzuaVar = r12;
                    objE = obj;
                    vcqVar3 = r0;
                    try {
                        epixVarA = vcqVar3.b((epix) objE);
                        obj3 = dzuaVar;
                        if (epixVarA.b.size() != 0) {
                            fbrb fbrbVar = agrd.a;
                            int iC = eqqv.c(epixVarA.c);
                            if (iC != 0) {
                                i2 = iC;
                            }
                            throw agrd.b(i2);
                        }
                        evtg evtgVar = epixVarA.b;
                        vcq vcqVar5 = this.e;
                        vcqVar5.b.f((dzub) obj2, new dzfh("SmarterReplyRequestToServer"), null, (dzua) obj3);
                        evtgVar.getClass();
                        return evtgVar;
                    } catch (ejde e4) {
                        e = e4;
                        dzua dzuaVar2 = dzua.ERROR;
                        throw agre.a(e);
                    } catch (CancellationException e5) {
                        e = e5;
                        dzua dzuaVar3 = dzua.CANCEL;
                        throw e;
                    } catch (Exception e6) {
                        e = e6;
                        dzua dzuaVar4 = dzua.ERROR;
                        fbrb fbrbVar2 = agrd.a;
                        agrrVarA = agrd.a(e);
                        if (agrrVarA == null) {
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        r1 = dzuaVar;
                        vcq vcqVar6 = this.e;
                        vcqVar6.b.f((dzub) obj2, new dzfh("SmarterReplyRequestToServer"), null, (dzua) r1);
                        throw th;
                    }
                } else {
                    ?? r02 = this.c;
                    obj3 = this.b;
                    obj2 = this.a;
                    fctl.b(obj);
                    vcqVar2 = r02;
                    objF = obj;
                    epixVarA = vcqVar2.b((epix) objF);
                    if (epixVarA.b.size() != 0) {
                    }
                }
                evtg evtgVar2 = ezdxVar.b;
                evtgVar2.getClass();
                if (((Boolean) vcqVar.h.b()).booleanValue()) {
                    try {
                        zBooleanValue = ((uwn) vcqVar.g.b()).b(evtgVar2);
                    } catch (Exception e7) {
                        ekrw ekrwVarJ = vcqVar.n.j();
                        ekrwVarJ.X(eksq.a, "BuglePenpal");
                        ((ekrd) ((ekrd) ekrwVarJ).g(e7).h("com/google/android/apps/messaging/conversation/suggestions/smarterreplies/SmarterRepliesUiHandlerWithAccountImpl", "shouldBlockInput", 179, "SmarterRepliesUiHandlerWithAccountImpl.kt")).q("Exception running sensitive classifier");
                        Object objB = vcqVar.i.b();
                        objB.getClass();
                        zBooleanValue = ((Boolean) objB).booleanValue();
                    }
                    if (zBooleanValue) {
                        epiw epiwVar = (epiw) epix.a.createBuilder();
                        epiwVar.getClass();
                        epiy.c(11, epiwVar);
                        epixVarA = epiy.a(epiwVar);
                        obj2 = dzubVarD;
                        obj3 = dzuaVar;
                        if (epixVarA.b.size() != 0) {
                        }
                    }
                }
                vcq vcqVar7 = this.e;
                if (((Boolean) crbf.bd.e()).booleanValue() && ((Optional) vcqVar7.f.b()).isPresent()) {
                    Object objB2 = vcqVar7.l.b();
                    objB2.getClass();
                    long jLongValue = ((Number) objB2).longValue();
                    Object objB3 = vcqVar7.m.b();
                    objB3.getClass();
                    long jLongValue2 = ((Number) objB3).longValue();
                    this.a = dzubVarD;
                    this.b = dzuaVar;
                    this.d = 2;
                    objG = vcqVar7.g(ezdxVar, jLongValue, jLongValue2, this);
                    if (objG != fcylVar) {
                        obj2 = dzubVarD;
                        obj3 = dzuaVar;
                        ezdxVar2 = (ezdx) objG;
                        vcqVar2 = this.e;
                        if (((Boolean) vcqVar2.j.b()).booleanValue()) {
                            fdjx fdjxVar2 = vcqVar2.e;
                            fcyi fcyiVar2 = fcyi.a;
                            fdin.b(fdjxVar2, eicg.a(fcyiVar2), fdjz.a, new vcm(null, vcqVar2, ezdxVar2));
                        }
                        this.a = obj2;
                        this.b = obj3;
                        this.c = vcqVar2;
                        this.d = 3;
                        objF = vcqVar2.f(ezdxVar2, this);
                    }
                } else {
                    this.a = dzubVarD;
                    this.b = dzuaVar;
                    this.c = vcqVar7;
                    this.d = 4;
                    objE = vcqVar7.e(ezdxVar, this);
                    if (objE != fcylVar) {
                        obj2 = dzubVarD;
                        vcqVar3 = vcqVar7;
                        epixVarA = vcqVar3.b((epix) objE);
                        obj3 = dzuaVar;
                        if (epixVarA.b.size() != 0) {
                        }
                    }
                }
                return fcylVar;
            } catch (Throwable th3) {
                th = th3;
                obj2 = dzubVarD;
                r1 = dzuaVar;
                vcq vcqVar62 = this.e;
                vcqVar62.b.f((dzub) obj2, new dzfh("SmarterReplyRequestToServer"), null, (dzua) r1);
                throw th;
            }
        } catch (ejde e8) {
            e = e8;
            dzua dzuaVar22 = dzua.ERROR;
            throw agre.a(e);
        } catch (CancellationException e9) {
            e = e9;
            dzua dzuaVar32 = dzua.CANCEL;
            throw e;
        } catch (Exception e10) {
            e = e10;
            dzua dzuaVar42 = dzua.ERROR;
            fbrb fbrbVar22 = agrd.a;
            agrrVarA = agrd.a(e);
            if (agrrVarA == null) {
                throw agrrVarA;
            }
            throw e;
        }
        vcqVar = this.e;
        ezdxVar = (ezdx) objA;
        dzubVarD = vcqVar.b.d();
        dzuaVar = dzua.SUCCESS;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new vco(this.e, this.f, fcxyVar);
    }
}
