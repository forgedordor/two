package defpackage;

import androidx.car.app.hardware.info.EnergyProfile;
import j$.util.Optional;
import java.util.Objects;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class chgl implements cgxk {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/pipeline/rcs/send/report/PassToChatApiInterceptor");
    private final fcsu b;
    private final fcsu c;
    private final fcsu d;
    private final fcsu e;
    private final fcsu f;
    private final fcsu g;
    private final fcsu h;
    private final fcsu i;
    private final cgxm j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public chgl(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fcsuVar7.getClass();
        fcsuVar8.getClass();
        this.b = fcsuVar;
        this.c = fcsuVar2;
        this.d = fcsuVar3;
        this.e = fcsuVar4;
        this.f = fcsuVar5;
        this.g = fcsuVar6;
        this.h = fcsuVar7;
        this.i = fcsuVar8;
        this.j = new cgxm("PassToChatApiInterceptor");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgxk
    public final cgxm a() {
        return this.j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00ee, code lost:
    
        if (r6 == r4) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0120, code lost:
    
        if (r2 == r4) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0148, code lost:
    
        if (r2 == r4) goto L72;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(chgt chgtVar, fcxy fcxyVar) throws Throwable {
        chgh chghVar;
        chbs chbsVar;
        awpx awpxVar;
        Object objE;
        chgt chgtVar2;
        int i;
        chbs chbsVar2;
        awpx awpxVar2;
        aubq aubqVar;
        String str;
        augx augxVar;
        chgt chgtVar3;
        awpx awpxVar3;
        augx augxVar2;
        augx augxVar3;
        int i2;
        Object objD;
        Object obj;
        chbs chbsVar3;
        awpx awpxVar4;
        int i3;
        augx augxVar4;
        int iOrdinal;
        aufx aufxVarA;
        augx augxVar5;
        augx augxVar6;
        awpx awpxVar5;
        chgt chgtVar4 = chgtVar;
        if (fcxyVar instanceof chgh) {
            chghVar = (chgh) fcxyVar;
            int i4 = chghVar.i;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                chghVar.i = i4 - Integer.MIN_VALUE;
            } else {
                chghVar = new chgh(this, fcxyVar);
            }
        }
        Object objH = chghVar.g;
        Object obj2 = fcyl.a;
        switch (chghVar.i) {
            case 0:
                fctl.b(objH);
                chbsVar = chgtVar4.e;
                awpxVar = chbsVar.b;
                if (awpxVar != null) {
                    awjh awjhVar = (awjh) this.h.b();
                    awjl awjlVar = chbsVar.a;
                    chghVar.a = chgtVar4;
                    chghVar.b = chbsVar;
                    chghVar.c = awpxVar;
                    chghVar.i = 1;
                    objE = awjhVar.e(awjlVar, chghVar);
                    break;
                }
                chgtVar2 = chgtVar4;
                i = 0;
                chbsVar2 = chbsVar;
                awpxVar2 = awpxVar;
                if (awpxVar2 == null) {
                    awnf awnfVar = (awnf) this.i.b();
                    chghVar.a = chgtVar2;
                    chghVar.b = chbsVar2;
                    chghVar.c = awpxVar2;
                    chghVar.f = i;
                    chghVar.i = 3;
                    objH = awnfVar.h(awpxVar2, chghVar);
                    break;
                } else {
                    awjh awjhVar2 = (awjh) this.h.b();
                    awjl awjlVar2 = chbsVar2.a;
                    chghVar.a = chgtVar2;
                    chghVar.b = chbsVar2;
                    chghVar.c = null;
                    chghVar.f = i;
                    chghVar.i = 2;
                    objH = awjhVar2.i(awjlVar2, chghVar);
                    break;
                }
                return obj2;
            case 1:
                awpx awpxVar6 = (awpx) chghVar.c;
                chbsVar = (chbs) chghVar.b;
                chgt chgtVar5 = (chgt) chghVar.a;
                fctl.b(objH);
                awpxVar = awpxVar6;
                chgtVar4 = chgtVar5;
                objE = objH;
                if (((awjb) objE).b.equals(awja.c)) {
                    chgtVar2 = chgtVar4;
                    i = 0;
                } else {
                    chgtVar2 = chgtVar4;
                    i = 1;
                }
                chbsVar2 = chbsVar;
                awpxVar2 = awpxVar;
                if (awpxVar2 == null) {
                }
                return obj2;
            case 2:
                i = chghVar.f;
                awpxVar2 = (awpx) chghVar.c;
                chbsVar2 = (chbs) chghVar.b;
                chgtVar2 = (chgt) chghVar.a;
                fctl.b(objH);
                aubq aubqVar2 = (aubq) objH;
                String strA = asrd.a(aubqVar2);
                strA.getClass();
                aubqVar = aubqVar2;
                str = strA;
                awpx awpxVar7 = awpxVar2;
                augv augvVar = (augv) augw.a.createBuilder();
                augvVar.getClass();
                augxVar = new augx(augvVar);
                chghVar.a = chgtVar2;
                chghVar.b = chbsVar2;
                chghVar.c = awpxVar7;
                chghVar.d = aubqVar;
                chghVar.e = str;
                chghVar.j = augxVar;
                chghVar.k = augxVar;
                chghVar.l = augxVar;
                chghVar.f = i;
                chghVar.i = 4;
                objH = f(chgtVar2, chghVar);
                if (objH != obj2) {
                    chgtVar3 = chgtVar2;
                    awpxVar3 = awpxVar7;
                    augxVar2 = augxVar;
                    augxVar3 = augxVar2;
                    aubq aubqVar3 = (aubq) objH;
                    aubqVar3.getClass();
                    augv augvVar2 = augxVar.a;
                    augvVar2.copyOnWrite();
                    augw augwVar = (augw) augvVar2.instance;
                    augw augwVar2 = augw.a;
                    augwVar.c = aubqVar3;
                    augwVar.b |= 1;
                    aubqVar.getClass();
                    augv augvVar3 = augxVar2.a;
                    augvVar3.copyOnWrite();
                    augw augwVar3 = (augw) augvVar3.instance;
                    augwVar3.d = aubqVar;
                    i2 = 2;
                    augwVar3.b |= 2;
                    awky awkyVarB = awjj.b(chbsVar2.a);
                    augvVar3.copyOnWrite();
                    augw augwVar4 = (augw) augvVar3.instance;
                    augwVar4.f = awkyVarB;
                    augwVar4.b |= 8;
                    String strE = basd.e(chgtVar3.i);
                    augvVar3.copyOnWrite();
                    augw augwVar5 = (augw) augvVar3.instance;
                    augwVar5.b |= 32;
                    augwVar5.h = strE;
                    str.getClass();
                    augvVar3.copyOnWrite();
                    augw augwVar6 = (augw) augvVar3.instance;
                    augwVar6.b |= 64;
                    augwVar6.i = str;
                    aubt aubtVar = chgtVar3.l;
                    aubtVar.getClass();
                    augvVar3.copyOnWrite();
                    augw augwVar7 = (augw) augvVar3.instance;
                    augwVar7.k = aubtVar;
                    augwVar7.b |= 256;
                    augvVar3.copyOnWrite();
                    augw augwVar8 = (augw) augvVar3.instance;
                    augwVar8.j = chgtVar3.f;
                    augwVar8.b |= 128;
                    chghVar.a = chgtVar3;
                    chghVar.b = chbsVar2;
                    chghVar.c = awpxVar3;
                    chghVar.d = augxVar3;
                    chghVar.e = augxVar2;
                    chghVar.j = augxVar2;
                    chghVar.k = null;
                    chghVar.l = null;
                    chghVar.f = i;
                    chghVar.i = 5;
                    objD = d(chgtVar3, str, aubqVar, chghVar);
                    if (objD != obj2) {
                        obj = objD;
                        chbsVar3 = chbsVar2;
                        awpxVar4 = awpxVar3;
                        i3 = i;
                        augxVar4 = augxVar2;
                        evqs byteString = ((auhf) obj).toByteString();
                        augv augvVar4 = augxVar2.a;
                        augvVar4.copyOnWrite();
                        augw augwVar9 = (augw) augvVar4.instance;
                        augw augwVar10 = augw.a;
                        augwVar9.b |= 512;
                        augwVar9.l = byteString;
                        auhk auhkVar = chgtVar3.h;
                        iOrdinal = auhkVar.ordinal();
                        if (iOrdinal != 0) {
                            Objects.toString(auhkVar);
                            throw new IllegalArgumentException("Unsupported receipt type: ".concat(auhkVar.toString()));
                        }
                        if (iOrdinal == 1) {
                            aufs aufsVar = (aufs) aufx.a.createBuilder();
                            aufsVar.getClass();
                            aufy.c(aufw.CONTROL, aufsVar);
                            aufy.b(aufu.HIGH, aufsVar);
                            aufy.d(aufsVar);
                            aufxVarA = aufy.a(aufsVar);
                        } else if (iOrdinal == i2) {
                            aufs aufsVar2 = (aufs) aufx.a.createBuilder();
                            aufsVar2.getClass();
                            aufy.c(aufw.CONTROL, aufsVar2);
                            aufy.b(aufu.NORMAL, aufsVar2);
                            aufy.d(aufsVar2);
                            aufxVarA = aufy.a(aufsVar2);
                        } else {
                            if (iOrdinal != 3) {
                                throw new fctg();
                            }
                            aufs aufsVar3 = (aufs) aufx.a.createBuilder();
                            aufsVar3.getClass();
                            aufy.c(aufw.CONTROL, aufsVar3);
                            aufy.b(aufu.HIGH, aufsVar3);
                            aufy.d(aufsVar3);
                            aufxVarA = aufy.a(aufsVar3);
                        }
                        augv augvVar5 = augxVar4.a;
                        augvVar5.copyOnWrite();
                        augw augwVar11 = (augw) augvVar5.instance;
                        augwVar11.m = aufxVarA;
                        augwVar11.b |= 1024;
                        auib auibVar = chgtVar3.a;
                        augvVar5.copyOnWrite();
                        augw augwVar12 = (augw) augvVar5.instance;
                        augwVar12.n = auibVar;
                        augwVar12.b |= 2048;
                        if (i3 != 0) {
                            awjh awjhVar3 = (awjh) this.h.b();
                            awjl awjlVar3 = chbsVar3.a;
                            chghVar.a = awpxVar4;
                            chghVar.b = augxVar3;
                            chghVar.c = augxVar4;
                            chghVar.d = augxVar4;
                            chghVar.e = null;
                            chghVar.j = null;
                            chghVar.i = 6;
                            objH = awjhVar3.i(awjlVar3, chghVar);
                            if (objH != obj2) {
                                augxVar5 = augxVar4;
                                augxVar6 = augxVar3;
                                awpxVar5 = awpxVar4;
                                aubq aubqVar4 = (aubq) objH;
                                aubqVar4.getClass();
                                augv augvVar6 = augxVar4.a;
                                augvVar6.copyOnWrite();
                                augw augwVar13 = (augw) augvVar6.instance;
                                augw augwVar14 = augw.a;
                                augwVar13.e = aubqVar4;
                                augwVar13.b |= 4;
                                awpxVar4 = awpxVar5;
                                augxVar4 = augxVar5;
                                augxVar3 = augxVar6;
                            }
                        }
                        if (awpxVar4 != null) {
                            awso awsoVarB = awou.b(awpxVar4);
                            augv augvVar7 = augxVar4.a;
                            augvVar7.copyOnWrite();
                            augw augwVar15 = (augw) augvVar7.instance;
                            augwVar15.g = awsoVarB;
                            augwVar15.b |= 16;
                        }
                        evsn evsnVarBuild = augxVar3.a.build();
                        evsnVarBuild.getClass();
                        return (augw) evsnVarBuild;
                    }
                }
                return obj2;
            case 3:
                i = chghVar.f;
                awpxVar2 = (awpx) chghVar.c;
                chbsVar2 = (chbs) chghVar.b;
                chgtVar2 = (chgt) chghVar.a;
                fctl.b(objH);
                awmp awmpVar = (awmp) objH;
                aubq aubqVar5 = awmpVar.a().d;
                if (aubqVar5 == null) {
                    aubqVar5 = aubq.a;
                }
                aubqVar5.getClass();
                String str2 = awmpVar.a().c;
                str2.getClass();
                str = str2;
                aubqVar = aubqVar5;
                awpx awpxVar72 = awpxVar2;
                augv augvVar8 = (augv) augw.a.createBuilder();
                augvVar8.getClass();
                augxVar = new augx(augvVar8);
                chghVar.a = chgtVar2;
                chghVar.b = chbsVar2;
                chghVar.c = awpxVar72;
                chghVar.d = aubqVar;
                chghVar.e = str;
                chghVar.j = augxVar;
                chghVar.k = augxVar;
                chghVar.l = augxVar;
                chghVar.f = i;
                chghVar.i = 4;
                objH = f(chgtVar2, chghVar);
                if (objH != obj2) {
                }
                return obj2;
            case 4:
                i = chghVar.f;
                augxVar = chghVar.l;
                augxVar2 = chghVar.k;
                augxVar3 = chghVar.j;
                str = (String) chghVar.e;
                aubqVar = (aubq) chghVar.d;
                awpx awpxVar8 = (awpx) chghVar.c;
                chbsVar2 = (chbs) chghVar.b;
                chgt chgtVar6 = (chgt) chghVar.a;
                fctl.b(objH);
                chgtVar3 = chgtVar6;
                awpxVar3 = awpxVar8;
                aubq aubqVar32 = (aubq) objH;
                aubqVar32.getClass();
                augv augvVar22 = augxVar.a;
                augvVar22.copyOnWrite();
                augw augwVar16 = (augw) augvVar22.instance;
                augw augwVar22 = augw.a;
                augwVar16.c = aubqVar32;
                augwVar16.b |= 1;
                aubqVar.getClass();
                augv augvVar32 = augxVar2.a;
                augvVar32.copyOnWrite();
                augw augwVar32 = (augw) augvVar32.instance;
                augwVar32.d = aubqVar;
                i2 = 2;
                augwVar32.b |= 2;
                awky awkyVarB2 = awjj.b(chbsVar2.a);
                augvVar32.copyOnWrite();
                augw augwVar42 = (augw) augvVar32.instance;
                augwVar42.f = awkyVarB2;
                augwVar42.b |= 8;
                String strE2 = basd.e(chgtVar3.i);
                augvVar32.copyOnWrite();
                augw augwVar52 = (augw) augvVar32.instance;
                augwVar52.b |= 32;
                augwVar52.h = strE2;
                str.getClass();
                augvVar32.copyOnWrite();
                augw augwVar62 = (augw) augvVar32.instance;
                augwVar62.b |= 64;
                augwVar62.i = str;
                aubt aubtVar2 = chgtVar3.l;
                aubtVar2.getClass();
                augvVar32.copyOnWrite();
                augw augwVar72 = (augw) augvVar32.instance;
                augwVar72.k = aubtVar2;
                augwVar72.b |= 256;
                augvVar32.copyOnWrite();
                augw augwVar82 = (augw) augvVar32.instance;
                augwVar82.j = chgtVar3.f;
                augwVar82.b |= 128;
                chghVar.a = chgtVar3;
                chghVar.b = chbsVar2;
                chghVar.c = awpxVar3;
                chghVar.d = augxVar3;
                chghVar.e = augxVar2;
                chghVar.j = augxVar2;
                chghVar.k = null;
                chghVar.l = null;
                chghVar.f = i;
                chghVar.i = 5;
                objD = d(chgtVar3, str, aubqVar, chghVar);
                if (objD != obj2) {
                }
                return obj2;
            case 5:
                int i5 = chghVar.f;
                augx augxVar7 = chghVar.j;
                augx augxVar8 = (augx) chghVar.e;
                augxVar3 = (augx) chghVar.d;
                awpxVar4 = (awpx) chghVar.c;
                chbsVar3 = (chbs) chghVar.b;
                chgtVar3 = (chgt) chghVar.a;
                fctl.b(objH);
                i3 = i5;
                augxVar4 = augxVar8;
                augxVar2 = augxVar7;
                obj = objH;
                i2 = 2;
                evqs byteString2 = ((auhf) obj).toByteString();
                augv augvVar42 = augxVar2.a;
                augvVar42.copyOnWrite();
                augw augwVar92 = (augw) augvVar42.instance;
                augw augwVar102 = augw.a;
                augwVar92.b |= 512;
                augwVar92.l = byteString2;
                auhk auhkVar2 = chgtVar3.h;
                iOrdinal = auhkVar2.ordinal();
                if (iOrdinal != 0) {
                }
                break;
            case 6:
                augxVar4 = (augx) chghVar.d;
                augxVar5 = (augx) chghVar.c;
                augxVar6 = (augx) chghVar.b;
                awpxVar5 = (awpx) chghVar.a;
                fctl.b(objH);
                aubq aubqVar42 = (aubq) objH;
                aubqVar42.getClass();
                augv augvVar62 = augxVar4.a;
                augvVar62.copyOnWrite();
                augw augwVar132 = (augw) augvVar62.instance;
                augw augwVar142 = augw.a;
                augwVar132.e = aubqVar42;
                augwVar132.b |= 4;
                awpxVar4 = awpxVar5;
                augxVar4 = augxVar5;
                augxVar3 = augxVar6;
                if (awpxVar4 != null) {
                }
                evsn evsnVarBuild2 = augxVar3.a.build();
                evsnVarBuild2.getClass();
                return (augw) evsnVarBuild2;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(chgt chgtVar, String str, aubq aubqVar, fcxy fcxyVar) throws Throwable {
        chgi chgiVar;
        auhh auhhVarA;
        Object obj;
        auhh auhhVar;
        auhh auhhVar2;
        if (fcxyVar instanceof chgi) {
            chgiVar = (chgi) fcxyVar;
            int i = chgiVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chgiVar.c = i - Integer.MIN_VALUE;
            } else {
                chgiVar = new chgi(this, fcxyVar);
            }
        }
        Object obj2 = chgiVar.a;
        Object obj3 = fcyl.a;
        int i2 = chgiVar.c;
        if (i2 == 0) {
            fctl.b(obj2);
            auhhVarA = auhg.a((auhe) auhf.a.createBuilder());
            auhhVarA.b(chgtVar.i.f());
            auhi auhiVar = (auhi) auhl.a.createBuilder();
            auhiVar.getClass();
            String strF = chgtVar.g.f();
            auhiVar.copyOnWrite();
            auhl auhlVar = (auhl) auhiVar.instance;
            auhlVar.b |= 1;
            auhlVar.c = strF;
            auhk auhkVar = chgtVar.h;
            auhiVar.copyOnWrite();
            auhl auhlVar2 = (auhl) auhiVar.instance;
            auhlVar2.d = auhkVar.e;
            auhlVar2.b |= 2;
            evsn evsnVarBuild = auhiVar.build();
            evsnVarBuild.getClass();
            auhe auheVar = auhhVarA.a;
            auheVar.copyOnWrite();
            auhf auhfVar = (auhf) auheVar.instance;
            auhfVar.d = (auhl) evsnVarBuild;
            auhfVar.c = 5;
            auhhVarA.e(chgtVar.a);
            str.getClass();
            auheVar.copyOnWrite();
            auhf auhfVar2 = (auhf) auheVar.instance;
            auhfVar2.b |= 2;
            auhfVar2.f = str;
            chgiVar.d = aubqVar;
            chgiVar.e = auhhVarA;
            chgiVar.f = auhhVarA;
            chgiVar.g = auhhVarA;
            chgiVar.c = 1;
            Object objF = f(chgtVar, chgiVar);
            if (objF == obj3) {
                return obj3;
            }
            obj = objF;
            auhhVar = auhhVarA;
            auhhVar2 = auhhVar;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            auhhVar = chgiVar.g;
            auhhVar2 = chgiVar.f;
            auhh auhhVar3 = chgiVar.e;
            aubq aubqVar2 = chgiVar.d;
            fctl.b(obj2);
            auhhVarA = auhhVar3;
            aubqVar = aubqVar2;
            obj = obj2;
        }
        aubq aubqVar3 = (aubq) obj;
        aubqVar3.getClass();
        auhe auheVar2 = auhhVar.a;
        auheVar2.copyOnWrite();
        auhf auhfVar3 = (auhf) auheVar2.instance;
        auhf auhfVar4 = auhf.a;
        auhfVar3.i = aubqVar3;
        auhfVar3.b |= 16;
        aubqVar.getClass();
        auhe auheVar3 = auhhVar2.a;
        auheVar3.copyOnWrite();
        auhf auhfVar5 = (auhf) auheVar3.instance;
        auhfVar5.h = aubqVar;
        auhfVar5.b |= 8;
        return auhhVarA.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: c(Ljava/lang/Object;Lfcxy;)Ljava/lang/Object; */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00ef, code lost:
    
        if (r13 == r1) goto L74;
     */
    /* JADX WARN: Removed duplicated region for block: B:57:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cgxk
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(chhb chhbVar, fcxy fcxyVar) throws Throwable {
        chgj chgjVar;
        chhb chhbVar2;
        chgt chgtVar;
        aubk aubkVarB;
        aubk aubkVar;
        aubi aubiVarB;
        aubk aubkVarB2;
        chwo chwoVar;
        if (fcxyVar instanceof chgj) {
            chgjVar = (chgj) fcxyVar;
            int i = chgjVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chgjVar.c = i - Integer.MIN_VALUE;
            } else {
                chgjVar = new chgj(this, fcxyVar);
            }
        }
        Object objB = chgjVar.a;
        Object obj = fcyl.a;
        int i2 = chgjVar.c;
        if (i2 == 0) {
            fctl.b(objB);
            if (chhbVar instanceof chgz) {
                ekrw ekrwVarH = cgxj.a.h();
                ekrwVarH.X(eksq.a, "BuglePipeline");
                ekrd ekrdVar = (ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/pipeline/Interceptor$Companion", "checkSubjectType", EnergyProfile.EVCONNECTOR_TYPE_OTHER, "Interceptor.kt");
                cgxm cgxmVar = this.j;
                int i3 = fdcj.a;
                ekrdVar.D("Running Interceptor %s. Subject is expected type %s", cgxmVar.a, new fdbi(chgz.class).c());
                chhbVar2 = chhbVar;
            } else {
                ekrw ekrwVarH2 = cgxj.a.h();
                ekrwVarH2.X(eksq.a, "BuglePipeline");
                ekrd ekrdVar2 = (ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/pipeline/Interceptor$Companion", "checkSubjectType", 110, "Interceptor.kt");
                cgxm cgxmVar2 = this.j;
                int i4 = fdcj.a;
                ekrdVar2.I("Skipping Interceptor %s. Expected type is %s but received subject of type %s", cgxmVar2.a, new fdbi(chgz.class).c(), new fdbi(chhbVar.getClass()).c());
                chhbVar2 = null;
            }
            chgz chgzVar = (chgz) chhbVar2;
            if (chgzVar == null) {
                return chhbVar;
            }
            chgtVar = chgzVar.a;
            if (chgtVar.l == null) {
                throw new IllegalArgumentException("serializedContent must be set as input, or by prior interceptor, before PassToChatApiInterceptor executes");
            }
            assc asscVar = (assc) this.c.b();
            auib auibVar = chgtVar.a;
            asscVar.c(Optional.of(auibVar), chgtVar.i);
            chgjVar.d = chgtVar;
            chgjVar.c = 1;
            objB = b(chgtVar, chgjVar);
            if (objB != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            chgtVar = chgjVar.d;
            fctl.b(objB);
            chgt chgtVar2 = chgtVar;
            augz augzVar = (augz) objB;
            ((assc) this.c.b()).d(Optional.of(chgtVar2.a), chgtVar2.i);
            augzVar.getClass();
            elpg elpgVar = augzVar.h;
            if (elpgVar == null) {
                elpgVar = elpg.b;
            }
            enyw enywVarB = enyw.b(elpgVar.Y);
            if (enywVarB == null) {
                enywVarB = enyw.UNKNOWN_RCS_TYPE;
            }
            enywVarB.getClass();
            aubl aublVar = augzVar.c;
            if (aublVar == null) {
                aublVar = aubl.a;
            }
            aublVar.getClass();
            aubk aubkVarB3 = aubk.b(aublVar.c);
            if (aubkVarB3 == null) {
                aubkVarB3 = aubk.UNKNOWN_STATUS;
            }
            int iOrdinal = aubkVarB3.ordinal();
            if (iOrdinal == 0) {
                aubkVarB = aubk.b(aublVar.c);
                if (aubkVarB == null) {
                    aubkVarB = aubk.UNKNOWN_STATUS;
                }
                aubkVar = aubk.UNKNOWN_STATUS;
                if (aubkVarB == aubkVar) {
                    ekrw ekrwVarJ = a.j();
                    ekrwVarJ.X(eksq.a, "BugleSending");
                    ekrd ekrdVar3 = (ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/pipeline/rcs/send/report/PassToChatApiInterceptor", "responseToInvocationResultAndDiagnostics", 210, "PassToChatApiInterceptor.kt");
                    aubk aubkVarB4 = aubk.b(aublVar.c);
                    if (aubkVarB4 == null) {
                        aubkVarB4 = aubkVar;
                    }
                    ekrdVar3.t("Received unknown status: %s while sending message. MessageType=MESSAGE_RECEIPT", aubkVarB4.name());
                }
                enxt enxtVar = (enxt) enxu.a.createBuilder();
                enxtVar.getClass();
                enxv enxvVar = (enxv) enxw.a.createBuilder();
                enxvVar.getClass();
                enye.d(2, enxvVar);
                atah atahVar = (atah) this.d.b();
                aubiVarB = aubi.b(aublVar.d);
                if (aubiVarB == null) {
                    aubiVarB = aubi.UNKNOWN_CAUSE;
                }
                Object objFM = atahVar.fM(aubiVarB);
                objFM.getClass();
                enye.b((enxi) objFM, enxvVar);
                asry asryVar = (asry) this.e.b();
                aubkVarB2 = aubk.b(aublVar.c);
                if (aubkVarB2 != null) {
                    aubkVar = aubkVarB2;
                }
                Object objFM2 = asryVar.fM(aubkVar);
                objFM2.getClass();
                enye.c((enxk) objFM2, enxvVar);
                enxb.b(enye.a(enxvVar), enxtVar);
                chwoVar = new chwo(false, enxb.a(enxtVar), enywVarB);
            } else if (iOrdinal == 1 || iOrdinal == 2) {
                chwoVar = new chwo(true, enxu.a, enywVarB);
            } else {
                if (iOrdinal != 3 && iOrdinal != 4) {
                    throw new fctg();
                }
                aubkVarB = aubk.b(aublVar.c);
                if (aubkVarB == null) {
                }
                aubkVar = aubk.UNKNOWN_STATUS;
                if (aubkVarB == aubkVar) {
                }
                enxt enxtVar2 = (enxt) enxu.a.createBuilder();
                enxtVar2.getClass();
                enxv enxvVar2 = (enxv) enxw.a.createBuilder();
                enxvVar2.getClass();
                enye.d(2, enxvVar2);
                atah atahVar2 = (atah) this.d.b();
                aubiVarB = aubi.b(aublVar.d);
                if (aubiVarB == null) {
                }
                Object objFM3 = atahVar2.fM(aubiVarB);
                objFM3.getClass();
                enye.b((enxi) objFM3, enxvVar2);
                asry asryVar2 = (asry) this.e.b();
                aubkVarB2 = aubk.b(aublVar.c);
                if (aubkVarB2 != null) {
                }
                Object objFM22 = asryVar2.fM(aubkVar);
                objFM22.getClass();
                enye.c((enxk) objFM22, enxvVar2);
                enxb.b(enye.a(enxvVar2), enxtVar2);
                chwoVar = new chwo(false, enxb.a(enxtVar2), enywVarB);
            }
            return new chgz(chgt.a(chgtVar2, null, null, augzVar, chwoVar, 16383));
        }
        chgtVar = chgjVar.d;
        fctl.b(objB);
        eiju eijuVarE = ((asre) this.b.b()).e((augw) objB);
        eijuVarE.getClass();
        chgjVar.d = chgtVar;
        chgjVar.c = 2;
        objB = fdxs.c(eijuVarE, chgjVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(chgt chgtVar, fcxy fcxyVar) throws Throwable {
        chgk chgkVar;
        final axcm axcmVar;
        if (fcxyVar instanceof chgk) {
            chgkVar = (chgk) fcxyVar;
            int i = chgkVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chgkVar.c = i - Integer.MIN_VALUE;
            } else {
                chgkVar = new chgk(this, fcxyVar);
            }
        }
        Object objD = chgkVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = chgkVar.c;
        if (i2 == 0) {
            fctl.b(objD);
            if (!((aryo) this.g.b()).a()) {
                aubq aubqVar = chgtVar.b;
                if (aubqVar != null) {
                    return aubqVar;
                }
                throw new IllegalStateException("Required value was null.");
            }
            axcmVar = chgtVar.c;
            if (axcmVar == null) {
                throw new IllegalStateException("Required value was null.");
            }
            awxu awxuVar = (awxu) this.f.b();
            chgkVar.d = axcmVar;
            chgkVar.c = 1;
            objD = awxuVar.d(axcmVar, chgkVar);
            if (objD == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            axcmVar = chgkVar.d;
            fctl.b(objD);
        }
        if (objD == null) {
            throw new IllegalStateException(a.h(axcmVar, "myIdentity ", " doesn't have a phone number"));
        }
        Object objOrElseThrow = ((alqm) objD).e().orElseThrow(new Supplier() { // from class: chgg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Supplier
            public final Object get() {
                return new IllegalArgumentException("myIdentity " + axcmVar + " doesn't have an Rcs address");
            }
        });
        objOrElseThrow.getClass();
        return objOrElseThrow;
    }
}
