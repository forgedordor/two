package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class clli implements clhc {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/satelliteapi/outgoing/OutgoingSatelliteApiImpl");
    public final dbfa b;
    public final dbeh c;
    public final dber d;
    private final fcyh e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public clli(fcyh fcyhVar, dbfa dbfaVar, dbeh dbehVar, dber dberVar) {
        fcyhVar.getClass();
        this.e = fcyhVar;
        this.b = dbfaVar;
        this.c = dbehVar;
        this.d = dberVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final dbeu k(int i, evqs evqsVar) {
        dbet dbetVar = (dbet) dbeu.a.createBuilder();
        dbetVar.getClass();
        dbetVar.copyOnWrite();
        dbeu dbeuVar = (dbeu) dbetVar.instance;
        dbeuVar.b |= 1;
        dbeuVar.c = i;
        dbetVar.copyOnWrite();
        dbeu dbeuVar2 = (dbeu) dbetVar.instance;
        dbeuVar2.b |= 2;
        dbeuVar2.d = evqsVar;
        dbetVar.copyOnWrite();
        dbeu dbeuVar3 = (dbeu) dbetVar.instance;
        dbeuVar3.e = 1;
        dbeuVar3.b |= 4;
        evsn evsnVarBuild = dbetVar.build();
        evsnVarBuild.getClass();
        return (dbeu) evsnVarBuild;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.clhc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        clld clldVar;
        Object objF;
        if (fcxyVar instanceof clld) {
            clldVar = (clld) fcxyVar;
            int i = clldVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                clldVar.c = i - Integer.MIN_VALUE;
            } else {
                clldVar = new clld(this, fcxyVar);
            }
        }
        Object obj = clldVar.a;
        Object obj2 = fcyl.a;
        int i2 = clldVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            clldVar.c = 1;
            objF = f(clldVar);
            if (objF == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            objF = ((fctk) obj).a;
        }
        if (fctk.d(objF)) {
            dbdd dbddVar = (dbdd) objF;
            int i3 = dbddVar.b;
            if (i3 <= 0) {
                throw new IllegalArgumentException(a.e(i3, "Invalid maxDatagramSize [", "] in get capabilities response."));
            }
            clmz clmzVar = (clmz) clna.a.createBuilder();
            clmzVar.getClass();
            cloo clooVar = (cloo) cloq.a.createBuilder();
            clooVar.getClass();
            clor.b(clop.SUCCESS, clooVar);
            clnb.b(clor.a(clooVar), clmzVar);
            int i4 = dbddVar.b;
            clmzVar.copyOnWrite();
            clna clnaVar = (clna) clmzVar.instance;
            clnaVar.b |= 2;
            clnaVar.d = i4;
            objF = clnb.a(clmzVar);
        }
        if (fctk.c(objF) == null) {
            return objF;
        }
        clmz clmzVar2 = (clmz) clna.a.createBuilder();
        clmzVar2.getClass();
        cloo clooVar2 = (cloo) cloq.a.createBuilder();
        clooVar2.getClass();
        clor.b(clop.FAILURE, clooVar2);
        clnb.b(clor.a(clooVar2), clmzVar2);
        return clnb.a(clmzVar2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.clhc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        clle clleVar;
        Object objG;
        if (fcxyVar instanceof clle) {
            clleVar = (clle) fcxyVar;
            int i = clleVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                clleVar.c = i - Integer.MIN_VALUE;
            } else {
                clleVar = new clle(this, fcxyVar);
            }
        }
        Object obj = clleVar.a;
        Object obj2 = fcyl.a;
        int i2 = clleVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            clleVar.c = 1;
            objG = g(clleVar);
            if (objG == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            objG = ((fctk) obj).a;
        }
        if (fctk.d(objG)) {
            clnc clncVar = (clnc) clnd.a.createBuilder();
            clncVar.getClass();
            cloo clooVar = (cloo) cloq.a.createBuilder();
            clooVar.getClass();
            clor.b(clop.SUCCESS, clooVar);
            clne.b(clor.a(clooVar), clncVar);
            clob clobVar = (clob) clod.a.createBuilder();
            clobVar.getClass();
            int iB = dbes.b(((dbdl) objG).b);
            cloe.b(clhu.a(iB != 0 ? iB : 1), clobVar);
            clod clodVarA = cloe.a(clobVar);
            clncVar.copyOnWrite();
            clnd clndVar = (clnd) clncVar.instance;
            clndVar.d = clodVarA;
            clndVar.b |= 2;
            objG = clne.a(clncVar);
        }
        if (fctk.c(objG) == null) {
            return objG;
        }
        clnc clncVar2 = (clnc) clnd.a.createBuilder();
        clncVar2.getClass();
        cloo clooVar2 = (cloo) cloq.a.createBuilder();
        clooVar2.getClass();
        clor.b(clop.FAILURE, clooVar2);
        clne.b(clor.a(clooVar2), clncVar2);
        return clne.a(clncVar2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x03c4, code lost:
    
        if (r1 != r3) goto L128;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // defpackage.clhc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fcxy fcxyVar) throws Throwable {
        cllf cllfVar;
        Object objH;
        if (fcxyVar instanceof cllf) {
            cllfVar = (cllf) fcxyVar;
            int i = cllfVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cllfVar.c = i - Integer.MIN_VALUE;
            } else {
                cllfVar = new cllf(this, fcxyVar);
            }
        }
        Object objA = cllfVar.a;
        Object obj = fcyl.a;
        int i2 = cllfVar.c;
        int i3 = 2;
        int i4 = 1;
        if (i2 == 0) {
            fctl.b(objA);
            cllfVar.c = 1;
            objH = h(cllfVar);
            if (objH != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
            return (clnv) objA;
        }
        fctl.b(objA);
        objH = ((fctk) objA).a;
        if (fctk.c(objH) != null) {
            clnu clnuVar = (clnu) clnv.a.createBuilder();
            clnuVar.getClass();
            cloo clooVar = (cloo) cloq.a.createBuilder();
            clooVar.getClass();
            clor.b(clop.FAILURE, clooVar);
            clnw.b(clor.a(clooVar), clnuVar);
            return clnw.a(clnuVar);
        }
        dbdh dbdhVar = (dbdh) objH;
        cllfVar.c = 2;
        clnu clnuVar2 = (clnu) clnv.a.createBuilder();
        clnuVar2.getClass();
        cloo clooVar2 = (cloo) cloq.a.createBuilder();
        clooVar2.getClass();
        clor.b(clop.SUCCESS, clooVar2);
        clnw.b(clor.a(clooVar2), clnuVar2);
        DesugarCollections.unmodifiableList(((clnv) clnuVar2.instance).d).getClass();
        evtg evtgVar = dbdhVar.b;
        evtgVar.getClass();
        ArrayList<dbea> arrayList = new ArrayList();
        for (Object obj2 : evtgVar) {
            if (((dbea) obj2).b == 1) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList(fcva.p(arrayList, 10));
        for (dbea dbeaVar : arrayList) {
            dbeaVar.getClass();
            String str = dbeaVar.e;
            if (str == null || str.length() == 0) {
                throw new IllegalArgumentException("Failed to process QuestionnaireEntry, missing datagramId.");
            }
            evtg evtgVar2 = (dbeaVar.b == i4 ? (dbee) dbeaVar.c : dbee.a).b;
            if (evtgVar2 == null || evtgVar2.isEmpty()) {
                throw new IllegalArgumentException("Failed to process QuestionnaireEntry, missing question answer list.");
            }
            clmo clmoVar = (clmo) clmr.a.createBuilder();
            clmoVar.getClass();
            clmi clmiVar = (clmi) clmj.a.createBuilder();
            clmiVar.getClass();
            String str2 = dbeaVar.e;
            str2.getClass();
            clmk.b(str2, clmiVar);
            clmj clmjVarA = clmk.a(clmiVar);
            clmoVar.copyOnWrite();
            clmr clmrVar = (clmr) clmoVar.instance;
            clmrVar.c = clmjVarA;
            clmrVar.b |= i4;
            evvp evvpVar = dbeaVar.d;
            if (evvpVar == null) {
                evvpVar = evvp.a;
            }
            evvpVar.getClass();
            clmoVar.copyOnWrite();
            clmr clmrVar2 = (clmr) clmoVar.instance;
            clmrVar2.e = evvpVar;
            clmrVar2.b |= i3;
            dbek dbekVar = dbeaVar.f;
            if (dbekVar == null) {
                dbekVar = dbek.a;
            }
            dbekVar.getClass();
            clnz clnzVarA = clht.a(dbekVar);
            clmoVar.copyOnWrite();
            clmr clmrVar3 = (clmr) clmoVar.instance;
            clmrVar3.f = clnzVarA;
            clmrVar3.b = 4 | clmrVar3.b;
            DesugarCollections.unmodifiableList(clmrVar3.d).getClass();
            evtg<dbed> evtgVar3 = (dbeaVar.b == i4 ? (dbee) dbeaVar.c : dbee.a).b;
            evtgVar3.getClass();
            ArrayList arrayList3 = new ArrayList(fcva.p(evtgVar3, 10));
            for (dbed dbedVar : evtgVar3) {
                clmp clmpVar = (clmp) clmq.a.createBuilder();
                clmpVar.getClass();
                String str3 = dbedVar.b;
                str3.getClass();
                clmpVar.copyOnWrite();
                int i5 = i3;
                clmq clmqVar = (clmq) clmpVar.instance;
                int i6 = i4;
                clmqVar.b |= 1;
                clmqVar.c = str3;
                String str4 = dbedVar.c;
                str4.getClass();
                clmpVar.copyOnWrite();
                clmq clmqVar2 = (clmq) clmpVar.instance;
                clmqVar2.b |= 2;
                clmqVar2.d = str4;
                evsn evsnVarBuild = clmpVar.build();
                evsnVarBuild.getClass();
                arrayList3.add((clmq) evsnVarBuild);
                i3 = i5;
                i4 = i6;
            }
            int i7 = i3;
            int i8 = i4;
            clmoVar.copyOnWrite();
            clmr clmrVar4 = (clmr) clmoVar.instance;
            evtg evtgVar4 = clmrVar4.d;
            if (!evtgVar4.c()) {
                clmrVar4.d = evsn.mutableCopy(evtgVar4);
            }
            evpz.addAll(arrayList3, clmrVar4.d);
            int iA = dbdz.a(dbeaVar.g);
            if (iA == 0) {
                iA = i8;
            }
            clnt clntVarA = clkr.a(iA);
            clntVarA.getClass();
            clmoVar.copyOnWrite();
            clmr clmrVar5 = (clmr) clmoVar.instance;
            clmrVar5.g = clntVarA.a();
            clmrVar5.b |= 8;
            evsn evsnVarBuild2 = clmoVar.build();
            evsnVarBuild2.getClass();
            arrayList2.add((clmr) evsnVarBuild2);
            i3 = i7;
            i4 = i8;
        }
        int i9 = i3;
        int i10 = i4;
        clnuVar2.copyOnWrite();
        clnv clnvVar = (clnv) clnuVar2.instance;
        evtg evtgVar5 = clnvVar.d;
        if (!evtgVar5.c()) {
            clnvVar.d = evsn.mutableCopy(evtgVar5);
        }
        evpz.addAll(arrayList2, clnvVar.d);
        DesugarCollections.unmodifiableList(((clnv) clnuVar2.instance).e).getClass();
        evtg evtgVar6 = dbdhVar.b;
        evtgVar6.getClass();
        ArrayList<dbea> arrayList4 = new ArrayList();
        for (Object obj3 : evtgVar6) {
            if (((dbea) obj3).b == 5) {
                arrayList4.add(obj3);
            }
        }
        ArrayList arrayList5 = new ArrayList(fcva.p(arrayList4, 10));
        for (dbea dbeaVar2 : arrayList4) {
            dbeaVar2.getClass();
            clmx clmxVar = (clmx) clmy.a.createBuilder();
            clmxVar.getClass();
            String str5 = dbeaVar2.e;
            str5.getClass();
            if (str5.length() <= 0) {
                throw new IllegalArgumentException("Failed to process QuestionnaireEntry, missing datagramId.");
            }
            if (((dbeaVar2.b == 5 ? (dbcz) dbeaVar2.c : dbcz.a).b & 1) == 0) {
                throw new IllegalArgumentException("Failed to process QuestionnaireEntry, missing helpState.");
            }
            int iA2 = dbdz.a(dbeaVar2.g);
            if (iA2 == 0) {
                iA2 = i10;
            }
            clnt clntVarA2 = clkr.a(iA2);
            clntVarA2.getClass();
            clmxVar.copyOnWrite();
            clmy clmyVar = (clmy) clmxVar.instance;
            clmyVar.f = clntVarA2.a();
            clmyVar.b |= 16;
            clmi clmiVar2 = (clmi) clmj.a.createBuilder();
            clmiVar2.getClass();
            String str6 = dbeaVar2.e;
            str6.getClass();
            clmk.b(str6, clmiVar2);
            clmj clmjVarA2 = clmk.a(clmiVar2);
            clmxVar.copyOnWrite();
            clmy clmyVar2 = (clmy) clmxVar.instance;
            clmyVar2.c = clmjVarA2;
            clmyVar2.b |= 1;
            evvp evvpVar2 = dbeaVar2.d;
            if (evvpVar2 == null) {
                evvpVar2 = evvp.a;
            }
            evvpVar2.getClass();
            clmxVar.copyOnWrite();
            clmy clmyVar3 = (clmy) clmxVar.instance;
            clmyVar3.e = evvpVar2;
            clmyVar3.b |= 4;
            clms clmsVar = (clms) clmu.a.createBuilder();
            clmsVar.getClass();
            int i11 = (dbeaVar2.b == 5 ? (dbcz) dbeaVar2.c : dbcz.a).c;
            int i12 = i11 != 0 ? i11 != i10 ? i11 != i9 ? 0 : 4 : 3 : 2;
            if (i12 == 0) {
                i12 = 1;
            }
            int i13 = i12 - 2;
            clmt clmtVar = i13 != 0 ? i13 != 1 ? i13 != 2 ? clmt.UNRECOGNIZED : clmt.WAITING_FOR_HELP : clmt.HELP_NOT_LONGER_NEED : clmt.HELP_STATE_UNSPECIFIED;
            clmtVar.getClass();
            clmsVar.copyOnWrite();
            clmu clmuVar = (clmu) clmsVar.instance;
            clmuVar.c = clmtVar.a();
            i10 = 1;
            clmuVar.b |= 1;
            evsn evsnVarBuild3 = clmsVar.build();
            evsnVarBuild3.getClass();
            clmxVar.copyOnWrite();
            clmy clmyVar4 = (clmy) clmxVar.instance;
            clmyVar4.d = (clmu) evsnVarBuild3;
            clmyVar4.b |= 2;
            evsn evsnVarBuild4 = clmxVar.build();
            evsnVarBuild4.getClass();
            arrayList5.add((clmy) evsnVarBuild4);
            i9 = 2;
        }
        clnuVar2.copyOnWrite();
        clnv clnvVar2 = (clnv) clnuVar2.instance;
        evtg evtgVar7 = clnvVar2.e;
        if (!evtgVar7.c()) {
            clnvVar2.e = evsn.mutableCopy(evtgVar7);
        }
        evpz.addAll(arrayList5, clnvVar2.e);
        objA = clnw.a(clnuVar2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.clhc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(clog clogVar, fcxy fcxyVar) throws Throwable {
        cllg cllgVar;
        dbeu dbeuVarK;
        Object objI;
        int i;
        if (fcxyVar instanceof cllg) {
            cllgVar = (cllg) fcxyVar;
            int i2 = cllgVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cllgVar.c = i2 - Integer.MIN_VALUE;
            } else {
                cllgVar = new cllg(this, fcxyVar);
            }
        }
        Object obj = cllgVar.a;
        Object obj2 = fcyl.a;
        int i3 = cllgVar.c;
        if (i3 == 0) {
            fctl.b(obj);
            int i4 = clogVar.b;
            if (i4 == 2) {
                clnz clnzVar = ((clmm) clogVar.c).e;
                if (clnzVar == null) {
                    clnzVar = clnz.a;
                }
                int iA = clny.a(clnzVar.c);
                if (iA == 0) {
                    iA = 1;
                }
                int i5 = iA - 2;
                if (i5 == 1) {
                    i = 9;
                } else {
                    if (i5 != 2) {
                        throw new IllegalArgumentException("SatelliteEndpoint cannot be unknown.");
                    }
                    i = 2;
                }
                dbfj dbfjVar = (dbfj) dbfk.a.createBuilder();
                dbfjVar.getClass();
                boolean z = (clogVar.b == 2 ? (clmm) clogVar.c : clmm.a).d;
                dbfjVar.copyOnWrite();
                dbfk dbfkVar = (dbfk) dbfjVar.instance;
                dbfkVar.b |= 1;
                dbfkVar.c = z;
                String str = (clogVar.b == 2 ? (clmm) clogVar.c : clmm.a).c;
                str.getClass();
                dbfjVar.copyOnWrite();
                dbfk dbfkVar2 = (dbfk) dbfjVar.instance;
                dbfkVar2.b |= 2;
                dbfkVar2.d = str;
                evsn evsnVarBuild = dbfjVar.build();
                evsnVarBuild.getClass();
                dbeuVarK = k(i, ((dbfk) evsnVarBuild).toByteString());
            } else {
                int i6 = 3;
                if (i4 != 3) {
                    throw new IllegalArgumentException("SendSatelliteMessageRequest contained unknown payload type.");
                }
                dbff dbffVar = (dbff) dbfg.a.createBuilder();
                dbffVar.getClass();
                clmt clmtVarB = clmt.b((clogVar.b == 3 ? (clmu) clogVar.c : clmu.a).c);
                if (clmtVarB == null) {
                    clmtVarB = clmt.UNRECOGNIZED;
                }
                clmtVarB.getClass();
                int iOrdinal = clmtVarB.ordinal();
                if (iOrdinal == 0) {
                    i6 = 2;
                } else if (iOrdinal != 1) {
                    if (iOrdinal == 2) {
                        i6 = 4;
                    } else {
                        if (iOrdinal != 3) {
                            throw new fctg();
                        }
                        i6 = 1;
                    }
                }
                dbffVar.copyOnWrite();
                dbfg dbfgVar = (dbfg) dbffVar.instance;
                if (i6 == 1) {
                    throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
                }
                dbfgVar.c = i6 - 2;
                dbfgVar.b |= 1;
                evsn evsnVarBuild2 = dbffVar.build();
                evsnVarBuild2.getClass();
                dbeuVarK = k(7, ((dbfg) evsnVarBuild2).toByteString());
            }
            cllgVar.c = 1;
            objI = i(dbeuVarK, cllgVar);
            if (objI == obj2) {
                return obj2;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            objI = ((fctk) obj).a;
        }
        if (fctk.c(objI) != null) {
            cloi cloiVar = (cloi) cloj.a.createBuilder();
            cloiVar.getClass();
            cloo clooVar = (cloo) cloq.a.createBuilder();
            clooVar.getClass();
            clor.b(clop.FAILURE, clooVar);
            clok.b(clor.a(clooVar), cloiVar);
            return clok.a(cloiVar);
        }
        cloi cloiVar2 = (cloi) cloj.a.createBuilder();
        cloiVar2.getClass();
        cloo clooVar2 = (cloo) cloq.a.createBuilder();
        clooVar2.getClass();
        clor.b(clop.SUCCESS, clooVar2);
        clok.b(clor.a(clooVar2), cloiVar2);
        clmi clmiVar = (clmi) clmj.a.createBuilder();
        clmiVar.getClass();
        String str2 = ((dbew) objI).b;
        str2.getClass();
        clmk.b(str2, clmiVar);
        clmj clmjVarA = clmk.a(clmiVar);
        cloiVar2.copyOnWrite();
        cloj clojVar = (cloj) cloiVar2.instance;
        clojVar.d = clmjVarA;
        clojVar.b |= 2;
        return clok.a(cloiVar2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.clhc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(fcxy fcxyVar) throws Throwable {
        cllh cllhVar;
        Object objJ;
        if (fcxyVar instanceof cllh) {
            cllhVar = (cllh) fcxyVar;
            int i = cllhVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cllhVar.c = i - Integer.MIN_VALUE;
            } else {
                cllhVar = new cllh(this, fcxyVar);
            }
        }
        Object obj = cllhVar.a;
        Object obj2 = fcyl.a;
        int i2 = cllhVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            cllhVar.c = 1;
            objJ = j(cllhVar);
            if (objJ == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            objJ = ((fctk) obj).a;
        }
        if (fctk.d(objJ)) {
            clol clolVar = (clol) clom.a.createBuilder();
            clolVar.getClass();
            cloo clooVar = (cloo) cloq.a.createBuilder();
            clooVar.getClass();
            clor.b(clop.SUCCESS, clooVar);
            clon.b(clor.a(clooVar), clolVar);
            objJ = clon.a(clolVar);
        }
        if (fctk.c(objJ) == null) {
            return objJ;
        }
        clol clolVar2 = (clol) clom.a.createBuilder();
        clolVar2.getClass();
        cloo clooVar2 = (cloo) cloq.a.createBuilder();
        clooVar2.getClass();
        clor.b(clop.FAILURE, clooVar2);
        clon.b(clor.a(clooVar2), clolVar2);
        return clon.a(clolVar2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(fcxy fcxyVar) {
        clks clksVar;
        if (fcxyVar instanceof clks) {
            clksVar = (clks) fcxyVar;
            int i = clksVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                clksVar.c = i - Integer.MIN_VALUE;
            } else {
                clksVar = new clks(this, fcxyVar);
            }
        }
        Object objA = clksVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = clksVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.e);
            clkt clktVar = new clkt(null, this);
            clksVar.c = 1;
            objA = fdin.a(fcyhVarA, clktVar, clksVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        return ((fctk) objA).a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(fcxy fcxyVar) throws Throwable {
        clku clkuVar;
        if (fcxyVar instanceof clku) {
            clkuVar = (clku) fcxyVar;
            int i = clkuVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                clkuVar.c = i - Integer.MIN_VALUE;
            } else {
                clkuVar = new clku(this, fcxyVar);
            }
        }
        Object objA = clkuVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = clkuVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.e);
            clkv clkvVar = new clkv(null, this);
            clkuVar.c = 1;
            objA = fdin.a(fcyhVarA, clkvVar, clkuVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        return ((fctk) objA).a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(fcxy fcxyVar) throws Throwable {
        clkw clkwVar;
        if (fcxyVar instanceof clkw) {
            clkwVar = (clkw) fcxyVar;
            int i = clkwVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                clkwVar.c = i - Integer.MIN_VALUE;
            } else {
                clkwVar = new clkw(this, fcxyVar);
            }
        }
        Object objA = clkwVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = clkwVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.e);
            clky clkyVar = new clky(null, this);
            clkwVar.c = 1;
            objA = fdin.a(fcyhVarA, clkyVar, clkwVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        return ((fctk) objA).a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(dbeu dbeuVar, fcxy fcxyVar) throws Throwable {
        clkz clkzVar;
        if (fcxyVar instanceof clkz) {
            clkzVar = (clkz) fcxyVar;
            int i = clkzVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                clkzVar.c = i - Integer.MIN_VALUE;
            } else {
                clkzVar = new clkz(this, fcxyVar);
            }
        }
        Object objA = clkzVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = clkzVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.e);
            clla cllaVar = new clla(null, this, dbeuVar);
            clkzVar.c = 1;
            objA = fdin.a(fcyhVarA, cllaVar, clkzVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        return ((fctk) objA).a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(fcxy fcxyVar) throws Throwable {
        cllb cllbVar;
        if (fcxyVar instanceof cllb) {
            cllbVar = (cllb) fcxyVar;
            int i = cllbVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cllbVar.c = i - Integer.MIN_VALUE;
            } else {
                cllbVar = new cllb(this, fcxyVar);
            }
        }
        Object objA = cllbVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cllbVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.e);
            cllc cllcVar = new cllc(null, this);
            cllbVar.c = 1;
            objA = fdin.a(fcyhVarA, cllcVar, cllbVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        return ((fctk) objA).a;
    }
}
