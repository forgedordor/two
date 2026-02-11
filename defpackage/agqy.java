package defpackage;

import j$.util.Optional;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class agqy implements agqq {
    public final fcsu b;
    public final fcsu c;
    private final efwo d;
    private final addt e;
    private final egej f;
    private final fcsu g;
    private final fdjx h;
    private final fcsu i;
    private final fcsu j;
    private final fcsu k;
    private final fcsu l;
    private final fcsu m;
    private final fcsu n;
    private final fcsu o;
    private final fcsu p;
    private final aqts q;
    private final aqtr r;
    private final ekrg s;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public agqy(efwo efwoVar, addt addtVar, egej egejVar, fcsu fcsuVar, fcsu fcsuVar2, fdjx fdjxVar, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8, fcsu fcsuVar9, fcsu fcsuVar10, fcsu fcsuVar11, aqts aqtsVar, aqtr aqtrVar) {
        efwoVar.getClass();
        addtVar.getClass();
        egejVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fdjxVar.getClass();
        fcsuVar3.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        fcsuVar7.getClass();
        fcsuVar8.getClass();
        fcsuVar9.getClass();
        fcsuVar10.getClass();
        fcsuVar11.getClass();
        aqtsVar.getClass();
        aqtrVar.getClass();
        this.d = efwoVar;
        this.e = addtVar;
        this.f = egejVar;
        this.g = fcsuVar;
        this.b = fcsuVar2;
        this.h = fdjxVar;
        this.i = fcsuVar3;
        this.j = fcsuVar4;
        this.k = fcsuVar5;
        this.l = fcsuVar6;
        this.c = fcsuVar7;
        this.m = fcsuVar8;
        this.n = fcsuVar9;
        this.o = fcsuVar10;
        this.p = fcsuVar11;
        this.q = aqtsVar;
        this.r = aqtrVar;
        this.s = ekrg.c("com/google/android/apps/messaging/penpal/PenpalAvailabilityCheckerImpl");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void g(List list, boolean z) {
        List list2;
        if (list.isEmpty()) {
            list2 = list;
        } else {
            ekrw ekrwVarH = this.s.h();
            ekrwVarH.X(eksq.a, "BuglePenpal");
            list2 = list;
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/penpal/PenpalAvailabilityCheckerImpl", "logUnavailableReasons", 286, "PenpalAvailabilityCheckerImpl.kt")).t("Penpal availability check results: %s", fcva.aF(list2, ",", null, null, null, 62));
        }
        if (z) {
            ains ainsVar = (ains) this.n.b();
            if (list2.isEmpty()) {
                ainsVar.c("Bugle.Penpal.PenpalAvailabilityChecker.Success");
                return;
            }
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                ainsVar.c("Bugle.Penpal.PenpalAvailabilityChecker.".concat(String.valueOf(((agqp) it.next()).name())));
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v10, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r10v13, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r2v11, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r2v7, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r2v9, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r9v5, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0155, code lost:
    
        if (r11 != r1) goto L49;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0134 A[PHI: r2 r9 r10
      0x0134: PHI (r2v10 java.util.List) = (r2v12 java.util.List), (r2v13 java.util.List) binds: [B:43:0x0132, B:13:0x0037] A[DONT_GENERATE, DONT_INLINE]
      0x0134: PHI (r9v10 boolean) = (r9v7 boolean), (r9v11 boolean) binds: [B:43:0x0132, B:13:0x0037] A[DONT_GENERATE, DONT_INLINE]
      0x0134: PHI (r10v12 java.util.ArrayList) = (r10v19 java.util.ArrayList), (r10v20 java.util.ArrayList) binds: [B:43:0x0132, B:13:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0147 A[PHI: r9 r10
      0x0147: PHI (r9v9 boolean) = (r9v4 boolean), (r9v6 boolean), (r9v10 boolean) binds: [B:38:0x0109, B:15:0x004d, B:45:0x0144] A[DONT_GENERATE, DONT_INLINE]
      0x0147: PHI (r10v11 java.util.ArrayList) = (r10v4 java.util.ArrayList), (r10v21 java.util.ArrayList), (r10v22 java.util.ArrayList) binds: [B:38:0x0109, B:15:0x004d, B:45:0x0144] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.agqq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(List list, boolean z, fcxy fcxyVar) throws Throwable {
        agqx agqxVar;
        List list2;
        ArrayList arrayList;
        ArrayList arrayList2;
        boolean z2;
        ArrayList arrayList3;
        List list3;
        Object objF;
        ArrayList arrayList4;
        List list4;
        Object objB;
        ArrayList arrayList5;
        if (fcxyVar instanceof agqx) {
            agqxVar = (agqx) fcxyVar;
            int i = agqxVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                agqxVar.f = i - Integer.MIN_VALUE;
            } else {
                agqxVar = new agqx(this, fcxyVar);
            }
        }
        Object obj = agqxVar.d;
        Object obj2 = fcyl.a;
        switch (agqxVar.f) {
            case 0:
                fctl.b(obj);
                if (z) {
                    ((ains) this.n.b()).c("Bugle.Penpal.PenpalAvailabilityChecker.Attempt");
                }
                ArrayList arrayList6 = new ArrayList();
                agqxVar.a = list;
                agqxVar.b = arrayList6;
                agqxVar.c = z;
                agqxVar.f = 1;
                Object objC = this.e.c(agqxVar);
                if (objC != obj2) {
                    list2 = list;
                    arrayList = arrayList6;
                    obj = objC;
                    if (((Boolean) obj).booleanValue()) {
                        arrayList.add(agqp.a);
                        g(arrayList, z);
                        return new agqo(false, arrayList);
                    }
                    cljh cljhVar = (cljh) ((cliy) this.p.b()).h().c();
                    if ((this.q.a() || this.r.a()) ? cljhVar.c() : cljhVar.a()) {
                        ekrw ekrwVarE = this.s.e();
                        ekrwVarE.X(eksq.a, "BuglePenpal");
                        ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/penpal/PenpalAvailabilityCheckerImpl", "isPenpalAvailable", 93, "PenpalAvailabilityCheckerImpl.kt")).q("Penpal is not available on satellite [BugleSatellite]");
                        arrayList.add(agqp.i);
                        g(arrayList, z);
                        return new agqo(false, arrayList);
                    }
                    if (z) {
                        agqxVar.a = arrayList;
                        agqxVar.b = null;
                        agqxVar.c = true;
                        agqxVar.f = 2;
                        if (c(arrayList, agqxVar) != obj2) {
                            boolean z3 = z;
                            arrayList3 = arrayList;
                            z2 = z3;
                            agqxVar.a = arrayList3;
                            agqxVar.c = z2;
                            agqxVar.f = 6;
                            Object objD = d(arrayList3, agqxVar);
                            arrayList5 = arrayList3;
                            break;
                        }
                    } else {
                        agqxVar.a = list2;
                        agqxVar.b = arrayList;
                        agqxVar.c = false;
                        agqxVar.f = 3;
                        if (e(arrayList, agqxVar) != obj2) {
                            boolean z4 = z;
                            arrayList2 = arrayList;
                            z2 = z4;
                            list3 = list2;
                            agqxVar.a = list3;
                            agqxVar.b = arrayList2;
                            agqxVar.c = z2;
                            agqxVar.f = 4;
                            objF = f(arrayList2, agqxVar);
                            list4 = list3;
                            arrayList4 = arrayList2;
                            if (objF != obj2) {
                                agqxVar.a = arrayList4;
                                agqxVar.b = null;
                                agqxVar.c = z2;
                                agqxVar.f = 5;
                                objB = b(list4, arrayList4, agqxVar);
                                arrayList3 = arrayList4;
                                if (objB != obj2) {
                                    agqxVar.a = arrayList3;
                                    agqxVar.c = z2;
                                    agqxVar.f = 6;
                                    Object objD2 = d(arrayList3, agqxVar);
                                    arrayList5 = arrayList3;
                                }
                            }
                        }
                    }
                }
                return obj2;
            case 1:
                z = agqxVar.c;
                Object obj3 = agqxVar.b;
                Object obj4 = agqxVar.a;
                fctl.b(obj);
                list2 = obj4;
                arrayList = obj3;
                if (((Boolean) obj).booleanValue()) {
                }
                break;
            case 2:
            case 5:
                z2 = agqxVar.c;
                ArrayList arrayList7 = (ArrayList) agqxVar.a;
                fctl.b(obj);
                arrayList3 = arrayList7;
                agqxVar.a = arrayList3;
                agqxVar.c = z2;
                agqxVar.f = 6;
                Object objD22 = d(arrayList3, agqxVar);
                arrayList5 = arrayList3;
                break;
            case 3:
                z2 = agqxVar.c;
                Object obj5 = agqxVar.b;
                Object obj6 = agqxVar.a;
                fctl.b(obj);
                list3 = obj6;
                arrayList2 = obj5;
                agqxVar.a = list3;
                agqxVar.b = arrayList2;
                agqxVar.c = z2;
                agqxVar.f = 4;
                objF = f(arrayList2, agqxVar);
                list4 = list3;
                arrayList4 = arrayList2;
                if (objF != obj2) {
                }
                return obj2;
            case 4:
                z2 = agqxVar.c;
                Object obj7 = agqxVar.b;
                Object obj8 = agqxVar.a;
                fctl.b(obj);
                list4 = obj8;
                arrayList4 = obj7;
                agqxVar.a = arrayList4;
                agqxVar.b = null;
                agqxVar.c = z2;
                agqxVar.f = 5;
                objB = b(list4, arrayList4, agqxVar);
                arrayList3 = arrayList4;
                if (objB != obj2) {
                }
                return obj2;
            case 6:
                z2 = agqxVar.c;
                ArrayList arrayList8 = (ArrayList) agqxVar.a;
                fctl.b(obj);
                arrayList5 = arrayList8;
                boolean z5 = !((Boolean) this.i.b()).booleanValue() && (cqbe.e() || cqbe.j());
                g(arrayList5, z2);
                return new agqo(arrayList5.isEmpty() || z5, arrayList5);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:42:0x002f */
    /* JADX DEBUG: Multi-variable search result rejected for r0v34, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r2v10, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(List list, ArrayList arrayList, fcxy fcxyVar) throws Throwable {
        agqr agqrVar;
        List list2;
        List list3 = list;
        ArrayList arrayList2 = arrayList;
        if (fcxyVar instanceof agqr) {
            agqrVar = (agqr) fcxyVar;
            int i = agqrVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                agqrVar.e = i - Integer.MIN_VALUE;
            } else {
                agqrVar = new agqr(this, fcxyVar);
            }
        }
        Object objA = agqrVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = agqrVar.e;
        try {
        } catch (Exception e) {
            ekrw ekrwVarI = this.s.i();
            ekrwVarI.X(eksq.a, "BuglePenpal");
            ((ekrd) ekrwVarI.h("com/google/android/apps/messaging/penpal/PenpalAvailabilityCheckerImpl", "checkFeaturesAreAvailable", 208, "PenpalAvailabilityCheckerImpl.kt")).t("Error while getting feature availability: %s", e.toString());
            arrayList2.add(agqp.g);
        }
        if (i2 == 0) {
            fctl.b(objA);
            if (!list3.isEmpty()) {
                fcsu fcsuVar = this.j;
                if (((Optional) fcsuVar.b()).isEmpty()) {
                    ekrw ekrwVarJ = this.s.j();
                    ekrwVarJ.X(eksq.a, "BuglePenpal");
                    ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/penpal/PenpalAvailabilityCheckerImpl", "checkFeaturesAreAvailable", 196, "PenpalAvailabilityCheckerImpl.kt")).q("PenpalOnDeviceClient module is not available.");
                    arrayList2.add(agqp.g);
                    return fctx.a;
                }
                ejcj ejcjVar = (ejcj) ((Optional) fcsuVar.b()).get();
                agqrVar.a = list3;
                agqrVar.b = arrayList2;
                agqrVar.e = 1;
                objA = ejcjVar.a(list3, agqrVar);
                list2 = list3;
                arrayList2 = arrayList2;
                if (objA == fcylVar) {
                    return fcylVar;
                }
            }
            return fctx.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Object obj = agqrVar.b;
        Object obj2 = agqrVar.a;
        fctl.b(objA);
        list2 = obj2;
        arrayList2 = obj;
        List list4 = list2;
        if (((ejcd) objA) == ejcd.d) {
            arrayList2.add(agqp.g);
            ekrw ekrwVarJ2 = this.s.j();
            ekrwVarJ2.X(eksq.a, "BuglePenpal");
            ((ekrd) ekrwVarJ2.h("com/google/android/apps/messaging/penpal/PenpalAvailabilityCheckerImpl", "checkFeaturesAreAvailable", 205, "PenpalAvailabilityCheckerImpl.kt")).t("Feature(s) are unavailable: %s", fcva.aF(list4, ",", null, null, null, 62));
        }
        if (((Boolean) ((cczi) crbf.bI.get()).e()).booleanValue()) {
            try {
                ((ejcj) ((Optional) this.j.b()).get()).g();
            } catch (Throwable th) {
                ekrw ekrwVarJ3 = this.s.j();
                ekrwVarJ3.X(eksq.a, "BuglePenpal");
                ((ekrd) ((ekrd) ekrwVarJ3).g(th).h("com/google/android/apps/messaging/penpal/PenpalAvailabilityCheckerImpl", "checkFeaturesAreAvailable", 216, "PenpalAvailabilityCheckerImpl.kt")).q("Failed to close PenpalOnDeviceClient");
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(ArrayList arrayList, fcxy fcxyVar) throws Throwable {
        agqs agqsVar;
        Object obj;
        if (fcxyVar instanceof agqs) {
            agqsVar = (agqs) fcxyVar;
            int i = agqsVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                agqsVar.d = i - Integer.MIN_VALUE;
            } else {
                agqsVar = new agqs(this, fcxyVar);
            }
        }
        Object objC = agqsVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = agqsVar.d;
        if (i2 == 0) {
            fctl.b(objC);
            if (((Boolean) ((cczi) crbf.ak.get()).e()).booleanValue() && ((Boolean) crbf.aI.e()).booleanValue()) {
                eiju eijuVarA = ((abzv) this.g.b()).a(this.d, etfu.a.a);
                agqsVar.a = arrayList;
                agqsVar.d = 1;
                objC = fdxs.c(eijuVarA, agqsVar);
                obj = arrayList;
                if (objC == fcylVar) {
                    return fcylVar;
                }
            }
            return fctx.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Object obj2 = agqsVar.a;
        fctl.b(objC);
        obj = obj2;
        abzu abzuVar = (abzu) objC;
        if (abzuVar != null) {
            int iOrdinal = abzuVar.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    ((ArrayList) obj).add(agqp.e);
                } else if (iOrdinal != 2) {
                    if (iOrdinal != 3) {
                        throw new fctg();
                    }
                    ((ArrayList) obj).add(agqp.f);
                } else {
                    ((ArrayList) obj).add(agqp.a);
                }
            }
        } else {
            ((ArrayList) obj).add(agqp.f);
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(ArrayList arrayList, fcxy fcxyVar) throws Throwable {
        agqt agqtVar;
        Object obj;
        if (fcxyVar instanceof agqt) {
            agqtVar = (agqt) fcxyVar;
            int i = agqtVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                agqtVar.d = i - Integer.MIN_VALUE;
            } else {
                agqtVar = new agqt(this, fcxyVar);
            }
        }
        Object objC = agqtVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = agqtVar.d;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarA = ((abzv) this.g.b()).a(this.d, etfv.a.a);
            agqtVar.a = arrayList;
            agqtVar.d = 1;
            objC = fdxs.c(eijuVarA, agqtVar);
            obj = arrayList;
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = agqtVar.a;
            fctl.b(objC);
            obj = obj2;
        }
        abzu abzuVar = (abzu) objC;
        if (abzuVar != null) {
            int iOrdinal = abzuVar.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    ((ArrayList) obj).add(agqp.c);
                } else if (iOrdinal != 2) {
                    if (iOrdinal != 3) {
                        throw new fctg();
                    }
                    if (!((Boolean) crbf.ba.e()).booleanValue() || ((Boolean) crbf.bd.e()).booleanValue()) {
                        ((ArrayList) obj).add(agqp.d);
                    }
                } else {
                    ((ArrayList) obj).add(agqp.a);
                }
            }
        } else if (!((Boolean) crbf.ba.e()).booleanValue()) {
            ((ArrayList) obj).add(agqp.d);
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(ArrayList arrayList, fcxy fcxyVar) throws Throwable {
        agqu agquVar;
        Object obj;
        if (fcxyVar instanceof agqu) {
            agquVar = (agqu) fcxyVar;
            int i = agquVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                agquVar.d = i - Integer.MIN_VALUE;
            } else {
                agquVar = new agqu(this, fcxyVar);
            }
        }
        Object objA = agquVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = agquVar.d;
        if (i2 == 0) {
            fctl.b(objA);
            if (((Boolean) crbf.aQ.e()).booleanValue()) {
                addt addtVar = this.e;
                agquVar.a = arrayList;
                agquVar.d = 1;
                objA = addtVar.a(agquVar);
                obj = arrayList;
                if (objA == fcylVar) {
                    return fcylVar;
                }
            }
            return fctx.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Object obj2 = agquVar.a;
        fctl.b(objA);
        obj = obj2;
        egbs egbsVar = (egbs) objA;
        if (egbsVar == null || !this.f.f(egbsVar)) {
            ((ArrayList) obj).add(agqp.b);
        } else {
            evsl evslVarCheckIsLite = evsn.checkIsLite(egfn.a);
            egbsVar.d(evslVarCheckIsLite);
            Object objL = egbsVar.r.l(evslVarCheckIsLite.d);
            if (!((egfg) (objL == null ? evslVarCheckIsLite.b : evslVarCheckIsLite.c(objL))).c) {
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:52:0x0027 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v6, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(ArrayList arrayList, fcxy fcxyVar) throws Throwable {
        agqw agqwVar;
        if (fcxyVar instanceof agqw) {
            agqwVar = (agqw) fcxyVar;
            int i = agqwVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                agqwVar.d = i - Integer.MIN_VALUE;
            } else {
                agqwVar = new agqw(this, fcxyVar);
            }
        }
        Object objC = agqwVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = agqwVar.d;
        try {
        } catch (Exception e) {
            ekrw ekrwVarI = this.s.i();
            ekrwVarI.X(eksq.a, "BuglePenpal");
            ((ekrd) ((ekrd) ekrwVarI).g(e).h("com/google/android/apps/messaging/penpal/PenpalAvailabilityCheckerImpl", "checkSensitiveClassifierAvailable", 264, "PenpalAvailabilityCheckerImpl.kt")).q("Failed to get Sensitive classifier FileGroup");
            arrayList.add(agqp.h);
        }
        if (i2 == 0) {
            fctl.b(objC);
            if (((Boolean) this.k.b()).booleanValue() && ((Boolean) this.l.b()).booleanValue()) {
                cdte cdteVar = (cdte) this.b.b();
                String str = (String) this.c.b();
                eiju eijuVarH = cdteVar.h(str);
                eijuVarH.getClass();
                agqwVar.a = arrayList;
                agqwVar.d = 1;
                objC = fdxs.c(eijuVarH, agqwVar);
                arrayList = arrayList;
                if (objC == fcylVar) {
                    return fcylVar;
                }
            }
            return fctx.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Object obj = agqwVar.a;
        fctl.b(objC);
        arrayList = obj;
        Optional optional = (Optional) objC;
        if (optional.isEmpty() || (((dtma) optional.get()).b & 1) == 0) {
            ekrw ekrwVarJ = this.s.j();
            ekrwVarJ.X(eksq.a, "BuglePenpal");
            ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/penpal/PenpalAvailabilityCheckerImpl", "checkSensitiveClassifierAvailable", 246, "PenpalAvailabilityCheckerImpl.kt")).q("Sensitive classifier FileGroup not found");
            if (((Boolean) this.o.b()).booleanValue()) {
                try {
                    fdjx fdjxVar = this.h;
                    fcyi fcyiVar = fcyi.a;
                    fdin.b(fdjxVar, eicg.a(fcyiVar), fdjz.a, new agqv(null, this));
                } catch (Throwable th) {
                    ekrw ekrwVarJ2 = this.s.j();
                    ekrwVarJ2.X(eksq.a, "BuglePenpal");
                    ((ekrd) ((ekrd) ekrwVarJ2).g(th).h("com/google/android/apps/messaging/penpal/PenpalAvailabilityCheckerImpl", "checkSensitiveClassifierAvailable", 256, "PenpalAvailabilityCheckerImpl.kt")).q("Failed to trigger sensitive classifier download.");
                }
            }
            arrayList.add(agqp.h);
        } else {
            evtg evtgVar = ((dtma) optional.get()).h;
            evtgVar.getClass();
            if (!evtgVar.isEmpty()) {
                Iterator<E> it = evtgVar.iterator();
                while (it.hasNext()) {
                    if (fdbq.f(((dtlw) it.next()).c, this.m.b())) {
                        break;
                    }
                }
            }
            ekrw ekrwVarJ3 = this.s.j();
            ekrwVarJ3.X(eksq.a, "BuglePenpal");
            ((ekrd) ekrwVarJ3.h("com/google/android/apps/messaging/penpal/PenpalAvailabilityCheckerImpl", "checkSensitiveClassifierAvailable", 246, "PenpalAvailabilityCheckerImpl.kt")).q("Sensitive classifier FileGroup not found");
            if (((Boolean) this.o.b()).booleanValue()) {
            }
            arrayList.add(agqp.h);
        }
        return fctx.a;
    }
}
