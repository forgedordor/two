package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dsgy implements dsgs {
    public static final eksp a = eksp.c("GnpSdk");
    private static final dsjq e = new dsjq();
    public final String b;
    public final eygg c;
    public final dsah d;
    private final fcyh f;
    private final dxqr g;
    private final dxgy h;
    private final dxrk i;
    private final dxrk j;
    private final dxgg k;
    private final dxnh l;
    private final dxui m;
    private final fcsu n;
    private final dxpd o;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dsgy(fcyh fcyhVar, dxqr dxqrVar, dxgy dxgyVar, dxrk dxrkVar, dxrk dxrkVar2, dxpd dxpdVar, dxgg dxggVar, dxnh dxnhVar, dxui dxuiVar, fcsu fcsuVar, String str, eygg eyggVar, dsah dsahVar) {
        fcyhVar.getClass();
        dxqrVar.getClass();
        dxrkVar.getClass();
        dxrkVar2.getClass();
        dxggVar.getClass();
        dxnhVar.getClass();
        dxuiVar.getClass();
        fcsuVar.getClass();
        str.getClass();
        eyggVar.getClass();
        dsahVar.getClass();
        this.f = fcyhVar;
        this.g = dxqrVar;
        this.h = dxgyVar;
        this.i = dxrkVar;
        this.j = dxrkVar2;
        this.o = dxpdVar;
        this.k = dxggVar;
        this.l = dxnhVar;
        this.m = dxuiVar;
        this.n = fcsuVar;
        this.b = str;
        this.c = eyggVar;
        this.d = dsahVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dsgs
    public final Object a(ethh ethhVar, String str, evje evjeVar, fcxy fcxyVar) {
        return fdin.a(this.f, new dsgu(this, ethhVar, str, evjeVar, null), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0228  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(evgm evgmVar, String str, fcxy fcxyVar) throws Throwable {
        dsgt dsgtVar;
        etgz etgzVar;
        int i;
        ethi ethiVar;
        ethk ethkVar;
        if (fcxyVar instanceof dsgt) {
            dsgtVar = (dsgt) fcxyVar;
            int i2 = dsgtVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dsgtVar.c = i2 - Integer.MIN_VALUE;
            } else {
                dsgtVar = new dsgt(this, fcxyVar);
            }
        }
        Object objC = dsgtVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = dsgtVar.c;
        int i4 = 1;
        if (i3 == 0) {
            fctl.b(objC);
            ethi ethiVar2 = (ethi) ethn.a.createBuilder();
            ethiVar2.getClass();
            etgz etgzVar2 = new etgz(ethiVar2);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            ethi ethiVar3 = etgzVar2.a;
            DesugarCollections.unmodifiableList(((ethn) ethiVar3.instance).b).getClass();
            evtg<evjg> evtgVar = evgmVar.b;
            evtgVar.getClass();
            ArrayList arrayList = new ArrayList();
            for (evjg evjgVar : evtgVar) {
                if (evjgVar.c == 25) {
                    evlb evlbVar = evjgVar.i;
                    if (evlbVar == null) {
                        evlbVar = evlb.a;
                    }
                    evkx evkxVar = evlbVar.d;
                    if (evkxVar == null) {
                        evkxVar = evkx.a;
                    }
                    ethj ethjVar = (ethj) ethk.a.createBuilder();
                    etht ethtVar = etht.a;
                    eths ethsVar = (eths) ethtVar.createBuilder();
                    evkt evktVar = evkxVar.i;
                    if (evktVar == null) {
                        evktVar = evkt.a;
                    }
                    i = i4;
                    ethiVar = ethiVar3;
                    int i5 = (int) evktVar.c;
                    ethsVar.copyOnWrite();
                    ((etht) ethsVar.instance).b = i5;
                    ethjVar.copyOnWrite();
                    ethk ethkVar2 = (ethk) ethjVar.instance;
                    etht ethtVar2 = (etht) ethsVar.build();
                    ethtVar2.getClass();
                    ethkVar2.c = ethtVar2;
                    ethkVar2.b |= 1;
                    if (((evjgVar.c == 25 ? (evji) evjgVar.d : evji.a).b & 1) != 0) {
                        evmx evmxVar = (evjgVar.c == 25 ? (evji) evjgVar.d : evji.a).c;
                        if (evmxVar == null) {
                            evmxVar = evmx.a;
                        }
                        etht ethtVar3 = ((ethk) ethjVar.instance).c;
                        if (ethtVar3 != null) {
                            ethtVar = ethtVar3;
                        }
                        eths ethsVar2 = (eths) ethtVar.toBuilder();
                        evsx evsxVar = evmxVar.h;
                        ethsVar2.copyOnWrite();
                        etht ethtVar4 = (etht) ethsVar2.instance;
                        evsx evsxVar2 = ethtVar4.c;
                        if (!evsxVar2.c()) {
                            ethtVar4.c = evsn.mutableCopy(evsxVar2);
                        }
                        evpz.addAll(evsxVar, ethtVar4.c);
                        ethjVar.copyOnWrite();
                        ethk ethkVar3 = (ethk) ethjVar.instance;
                        etht ethtVar5 = (etht) ethsVar2.build();
                        ethtVar5.getClass();
                        ethkVar3.c = ethtVar5;
                        ethkVar3.b |= 1;
                        if (evmu.a(evmxVar.c) != 7) {
                            etnj etnjVarA = dskd.a.apply(evmxVar);
                            ethjVar.copyOnWrite();
                            ethk ethkVar4 = (ethk) ethjVar.instance;
                            etnjVarA.getClass();
                            ethkVar4.f = etnjVarA;
                            ethkVar4.b |= 8;
                        }
                    }
                    if ((evjgVar.b & 32) != 0) {
                        long j = evjgVar.f;
                        ethjVar.copyOnWrite();
                        ethk ethkVar5 = (ethk) ethjVar.instance;
                        ethkVar5.b |= 512;
                        ethkVar5.k = j;
                    }
                    evlb evlbVar2 = evjgVar.i;
                    if (evlbVar2 == null) {
                        evlbVar2 = evlb.a;
                    }
                    if (evlbVar2.c.isEmpty()) {
                        int i6 = evkxVar.b;
                        if ((i6 & 1) != 0 || (i6 & 16) != 0 || (i6 & 4) != 0 || !evkxVar.g.isEmpty()) {
                            evlb evlbVar3 = evjgVar.i;
                            if (evlbVar3 == null) {
                                evlbVar3 = evlb.a;
                            }
                            etoi etoiVar = (etoi) etop.a.createBuilder();
                            Iterator<E> it = evlbVar3.c.iterator();
                            while (it.hasNext()) {
                                Object objApply = dsjy.a.apply((evla) it.next());
                                etoiVar.copyOnWrite();
                                etop etopVar = (etop) etoiVar.instance;
                                objApply.getClass();
                                evtg evtgVar2 = etopVar.c;
                                if (!evtgVar2.c()) {
                                    etopVar.c = evsn.mutableCopy(evtgVar2);
                                }
                                etopVar.c.add(objApply);
                            }
                            if ((evlbVar3.b & 1) != 0) {
                                ejvr ejvrVar = dsjy.b;
                                evkx evkxVar2 = evlbVar3.d;
                                if (evkxVar2 == null) {
                                    evkxVar2 = evkx.a;
                                }
                                Object objApply2 = ejvrVar.apply(evkxVar2);
                                etoiVar.copyOnWrite();
                                etop etopVar2 = (etop) etoiVar.instance;
                                objApply2.getClass();
                                etopVar2.d = (etom) objApply2;
                                etopVar2.b |= 1;
                            }
                            etop etopVar3 = (etop) etoiVar.build();
                            ethjVar.copyOnWrite();
                            ethk ethkVar6 = (ethk) ethjVar.instance;
                            etopVar3.getClass();
                            ethkVar6.e = etopVar3;
                            ethkVar6.b |= 4;
                        }
                        evkt evktVar2 = evkxVar.i;
                        if (((evktVar2 == null ? evkt.a : evktVar2).b & 2) == 0) {
                            if (((evktVar2 == null ? evkt.a : evktVar2).b & 4) != 0) {
                                if (evktVar2 == null) {
                                    evktVar2 = evkt.a;
                                }
                                ethq ethqVar = (ethq) ethr.a.createBuilder();
                                boolean z = evktVar2.f;
                                ethqVar.copyOnWrite();
                                ethr ethrVar = (ethr) ethqVar.instance;
                                ethrVar.b |= 2;
                                ethrVar.e = z;
                                evrj evrjVar = evwy.a;
                                if ((evktVar2.b & 4) != 0) {
                                    ethp ethpVar = ethp.a;
                                    etho ethoVar = (etho) ethpVar.createBuilder();
                                    etjv etjvVar = etjv.ACKNOWLEDGE_RESPONSE;
                                    ethoVar.copyOnWrite();
                                    ((ethp) ethoVar.instance).c = etjvVar.a();
                                    evrj evrjVar2 = evktVar2.e;
                                    if (evrjVar2 == null) {
                                        evrjVar2 = evrj.a;
                                    }
                                    ethoVar.copyOnWrite();
                                    ethp ethpVar2 = (ethp) ethoVar.instance;
                                    evrjVar2.getClass();
                                    ethpVar2.d = evrjVar2;
                                    ethpVar2.b |= 1;
                                    ethqVar.a(ethoVar);
                                    etho ethoVar2 = (etho) ethpVar.createBuilder();
                                    etjv etjvVar2 = etjv.DISMISSED;
                                    ethoVar2.copyOnWrite();
                                    ((ethp) ethoVar2.instance).c = etjvVar2.a();
                                    evrj evrjVar3 = evktVar2.e;
                                    if (evrjVar3 == null) {
                                        evrjVar3 = evrj.a;
                                    }
                                    ethoVar2.copyOnWrite();
                                    ethp ethpVar3 = (ethp) ethoVar2.instance;
                                    evrjVar3.getClass();
                                    ethpVar3.d = evrjVar3;
                                    ethpVar3.b |= 1;
                                    ethqVar.a(ethoVar2);
                                    evrjVar = evktVar2.e;
                                    if (evrjVar == null) {
                                        evrjVar = evrj.a;
                                    }
                                }
                                if ((evktVar2.b & 2) != 0) {
                                    etho ethoVar3 = (etho) ethp.a.createBuilder();
                                    etjv etjvVar3 = etjv.POSITIVE_RESPONSE;
                                    ethoVar3.copyOnWrite();
                                    ((ethp) ethoVar3.instance).c = etjvVar3.a();
                                    evrj evrjVar4 = evktVar2.d;
                                    if (evrjVar4 == null) {
                                        evrjVar4 = evrj.a;
                                    }
                                    ethoVar3.copyOnWrite();
                                    ethp ethpVar4 = (ethp) ethoVar3.instance;
                                    evrjVar4.getClass();
                                    ethpVar4.d = evrjVar4;
                                    ethpVar4.b |= 1;
                                    ethqVar.a(ethoVar3);
                                    if ((evktVar2.b & 4) == 0) {
                                        evrj evrjVar5 = evktVar2.d;
                                        if (evrjVar5 == null) {
                                            evrjVar5 = evrj.a;
                                        }
                                        evrjVar = evrjVar5;
                                    } else {
                                        evrj evrjVar6 = evktVar2.d;
                                        if (evrjVar6 == null) {
                                            evrjVar6 = evrj.a;
                                        }
                                        if (evwy.a(evrjVar, evrjVar6) > 0) {
                                        }
                                    }
                                }
                                ethqVar.copyOnWrite();
                                ethr ethrVar2 = (ethr) ethqVar.instance;
                                evrjVar.getClass();
                                ethrVar2.d = evrjVar;
                                ethrVar2.b |= 1;
                                ethr ethrVar3 = (ethr) ethqVar.build();
                                ethjVar.copyOnWrite();
                                ethk ethkVar7 = (ethk) ethjVar.instance;
                                ethrVar3.getClass();
                                ethkVar7.j = ethrVar3;
                                ethkVar7.b |= 256;
                            }
                            if ((evkxVar.b & 8) != 0) {
                                eviy eviyVar = evkxVar.f;
                                if (eviyVar == null) {
                                    eviyVar = eviy.a;
                                }
                                etkm etkmVar = (etkm) etks.a.createBuilder();
                                Iterator<E> it2 = eviyVar.b.iterator();
                                while (it2.hasNext()) {
                                    Object objApply3 = dsiy.a.apply((eviu) it2.next());
                                    etkmVar.copyOnWrite();
                                    etks etksVar = (etks) etkmVar.instance;
                                    objApply3.getClass();
                                    evtg evtgVar3 = etksVar.b;
                                    if (!evtgVar3.c()) {
                                        etksVar.b = evsn.mutableCopy(evtgVar3);
                                    }
                                    etksVar.b.add(objApply3);
                                }
                                etks etksVar2 = (etks) etkmVar.build();
                                ethjVar.copyOnWrite();
                                ethk ethkVar8 = (ethk) ethjVar.instance;
                                etksVar2.getClass();
                                ethkVar8.d = etksVar2;
                                ethkVar8.b |= 2;
                            }
                            if ((evjgVar.b & 16384) != 0) {
                                long j2 = evjgVar.h;
                                evvp evvpVarF = evxc.f(j2 / 1000000, (int) ((j2 % 1000000) * 1000));
                                ethjVar.copyOnWrite();
                                ethk ethkVar9 = (ethk) ethjVar.instance;
                                evvpVarF.getClass();
                                ethkVar9.i = evvpVarF;
                                ethkVar9.b |= 64;
                            }
                            ethkVar = (ethk) ethjVar.build();
                            evjgVar.getClass();
                            evhu evhuVar = (evhu) evhv.a.createBuilder();
                            evhuVar.getClass();
                            String str2 = evjgVar.e;
                            str2.getClass();
                            evhw.b(str2, evhuVar);
                            if ((evjgVar.b & 512) != 0) {
                                evhw.c(evjgVar.g, evhuVar);
                            }
                            if ((evjgVar.b & 32) != 0) {
                                long j3 = evjgVar.f;
                                evhuVar.copyOnWrite();
                                evhv evhvVar = (evhv) evhuVar.instance;
                                evhvVar.b |= 4;
                                evhvVar.e = j3;
                            }
                            if ((evjgVar.b & 1048576) != 0) {
                                evqs evqsVar = evjgVar.j;
                                evqsVar.getClass();
                                evhuVar.copyOnWrite();
                                evhv evhvVar2 = (evhv) evhuVar.instance;
                                evhvVar2.b |= 8;
                                evhvVar2.f = evqsVar;
                            }
                            linkedHashMap.put(dskj.a(ethkVar), evhw.a(evhuVar));
                        }
                    }
                } else {
                    i = i4;
                    ethiVar = ethiVar3;
                    ethkVar = null;
                }
                if (ethkVar != null) {
                    arrayList.add(ethkVar);
                }
                i4 = i;
                ethiVar3 = ethiVar;
            }
            int i7 = i4;
            ethi ethiVar4 = ethiVar3;
            ethiVar4.copyOnWrite();
            ethn ethnVar = (ethn) ethiVar4.instance;
            evtg evtgVar4 = ethnVar.b;
            if (!evtgVar4.c()) {
                ethnVar.b = evsn.mutableCopy(evtgVar4);
            }
            evpz.addAll(arrayList, ethnVar.b);
            ListenableFuture listenableFutureB = ((dski) this.k.a(str)).b(linkedHashMap);
            listenableFutureB.getClass();
            dsgtVar.d = etgzVar2;
            dsgtVar.c = i7;
            objC = fdxs.c(listenableFutureB, dsgtVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
            etgzVar = etgzVar2;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            etgzVar = dsgtVar.d;
            fctl.b(objC);
        }
        evsn evsnVarBuild = etgzVar.a.build();
        evsnVarBuild.getClass();
        return (ethn) evsnVarBuild;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x010a, code lost:
    
        if (r15 == r0) goto L64;
     */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(ethh ethhVar, String str, evje evjeVar, fcxy fcxyVar) {
        dsgv dsgvVar;
        String str2;
        Object objC;
        dxvi dxviVarA;
        dsgy dsgyVar;
        String str3;
        String str4;
        dxft dxftVar;
        dxft dxftVar2;
        if (fcxyVar instanceof dsgv) {
            dsgvVar = (dsgv) fcxyVar;
            int i = dsgvVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                dsgvVar.e = i - Integer.MIN_VALUE;
            } else {
                dsgvVar = new dsgv(this, fcxyVar);
            }
        }
        dsgv dsgvVar2 = dsgvVar;
        Object objB = dsgvVar2.c;
        fcyl fcylVar = fcyl.a;
        int i2 = dsgvVar2.e;
        if (i2 == 0) {
            fctl.b(objB);
            if (str == null) {
                etgy etgyVar = ethhVar.c;
                if (etgyVar == null) {
                    etgyVar = etgy.a;
                }
                String str5 = etgyVar.c;
                str5.getClass();
                if (str5.length() == 0) {
                    return new dxfp("Syncing signed-out user, yet no Zwieback cookie is provided.", 8);
                }
                etgy etgyVar2 = ethhVar.c;
                if (etgyVar2 == null) {
                    etgyVar2 = etgy.a;
                }
                str2 = etgyVar2.c;
            } else {
                str2 = null;
            }
            ListenableFuture listenableFutureC = ((dski) this.k.a(str)).c();
            listenableFutureC.getClass();
            dsgvVar2.a = ethhVar;
            dsgvVar2.f = str;
            dsgvVar2.b = evjeVar;
            dsgvVar2.g = str2;
            dsgvVar2.e = 1;
            objC = fdxs.c(listenableFutureC, dsgvVar2);
            if (objC == fcylVar) {
            }
            return fcylVar;
        }
        if (i2 == 1) {
            String str6 = dsgvVar2.g;
            evjeVar = (evje) dsgvVar2.b;
            str = dsgvVar2.f;
            ethh ethhVar2 = (ethh) dsgvVar2.a;
            fctl.b(objB);
            str2 = str6;
            ethhVar = ethhVar2;
            objC = objB;
        } else {
            if (i2 == 2) {
                dxvi dxviVar = (dxvi) dsgvVar2.b;
                str4 = dsgvVar2.f;
                String str7 = (String) dsgvVar2.a;
                fctl.b(objB);
                dsgyVar = this;
                dxviVarA = dxviVar;
                str3 = str7;
                dxftVar = (dxft) objB;
                if (dxftVar instanceof dxfx) {
                    if (dxftVar instanceof dxfo) {
                        return (dxfo) dxftVar;
                    }
                    throw new fctg();
                }
                evgj evgjVar = (evgj) ((dxfx) dxftVar).a;
                dxqr dxqrVar = dsgyVar.g;
                dsgvVar2.a = str3;
                dsgvVar2.f = null;
                dsgvVar2.b = null;
                dsgvVar2.e = 3;
                objB = dxqrVar.b(dxviVarA, str4, evgjVar, dsgvVar2);
                if (objB != fcylVar) {
                    dxftVar2 = (dxft) objB;
                    if (dxftVar2 instanceof dxfx) {
                    }
                }
                return fcylVar;
            }
            if (i2 != 3) {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objB);
                return new dxfx(objB);
            }
            str3 = (String) dsgvVar2.a;
            fctl.b(objB);
            dxftVar2 = (dxft) objB;
            if (dxftVar2 instanceof dxfx) {
                if (dxftVar2 instanceof dxfo) {
                    return (dxfo) dxftVar2;
                }
                throw new fctg();
            }
            evgm evgmVar = (evgm) ((dxfx) dxftVar2).a;
            dsgvVar2.a = null;
            dsgvVar2.e = 4;
            objB = b(evgmVar, str3, dsgvVar2);
        }
        evje evjeVar2 = evjeVar;
        Map map = (Map) objC;
        dxviVarA = dxvj.a(str);
        map.getClass();
        dsgvVar2.a = str;
        dsgvVar2.f = str2;
        dsgvVar2.b = dxviVarA;
        dsgvVar2.g = null;
        dsgvVar2.e = 2;
        dsgyVar = this;
        Object objD = dsgyVar.d(ethhVar, dxviVarA, map, evjeVar2, dsgvVar2);
        if (objD != fcylVar) {
            String str8 = str2;
            objB = objD;
            str3 = str;
            str4 = str8;
            dxftVar = (dxft) objB;
            if (dxftVar instanceof dxfx) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x03de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(ethh ethhVar, dxvi dxviVar, Map map, evje evjeVar, fcxy fcxyVar) throws Throwable {
        dsgw dsgwVar;
        evgk evgkVar;
        dxha dxhaVar;
        ethh ethhVar2;
        evje evjeVar2;
        Object objB;
        dxvi dxviVar2;
        Map map2;
        evgk evgkVar2;
        evhf evhfVar;
        evgk evgkVar3;
        ethh ethhVar3;
        evje evjeVar3;
        Map map3;
        evgk evgkVar4;
        dxft dxftVar;
        int i;
        evhv evhvVarA;
        if (fcxyVar instanceof dsgw) {
            dsgwVar = (dsgw) fcxyVar;
            int i2 = dsgwVar.h;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dsgwVar.h = i2 - Integer.MIN_VALUE;
            } else {
                dsgwVar = new dsgw(this, fcxyVar);
            }
        }
        Object objE = dsgwVar.f;
        Object obj = fcyl.a;
        int i3 = dsgwVar.h;
        int i4 = 1;
        if (i3 == 0) {
            fctl.b(objE);
            evgi evgiVar = (evgi) evgj.b.createBuilder();
            evgiVar.getClass();
            evgkVar = new evgk(evgiVar);
            dxhaVar = ((Boolean) this.n.b()).booleanValue() ? dxha.b : dxha.c;
            dxui dxuiVar = this.m;
            Set setB = fcwm.b(dxwd.b);
            ethhVar2 = ethhVar;
            dsgwVar.i = ethhVar2;
            dsgwVar.a = dxviVar;
            dsgwVar.b = map;
            evjeVar2 = evjeVar;
            dsgwVar.c = evjeVar2;
            dsgwVar.j = evgkVar;
            dsgwVar.d = evgkVar;
            dsgwVar.e = dxhaVar;
            dsgwVar.h = 1;
            objB = dxuiVar.b(dxviVar, setB, dxhaVar, dsgwVar);
            if (objB != obj) {
                dxviVar2 = dxviVar;
                map2 = map;
                evgkVar2 = evgkVar;
            }
            return obj;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            evgkVar4 = (evgk) dsgwVar.e;
            evhfVar = (evhf) dsgwVar.d;
            evgkVar = dsgwVar.j;
            evgkVar3 = (evgk) dsgwVar.c;
            evjeVar3 = (evje) dsgwVar.b;
            map3 = (Map) dsgwVar.a;
            ethhVar3 = dsgwVar.i;
            fctl.b(objE);
            dxftVar = (dxft) objE;
            if (dxftVar instanceof dxfx) {
                if (dxftVar instanceof dxfo) {
                    return (dxfo) dxftVar;
                }
                throw new fctg();
            }
            evhn evhnVar = (evhn) ((dxfx) dxftVar).a;
            evhnVar.getClass();
            evgi evgiVar2 = evgkVar4.a;
            evgiVar2.copyOnWrite();
            evgj evgjVar = (evgj) evgiVar2.instance;
            evsy evsyVar = evgj.a;
            evgjVar.e = evhnVar;
            evgjVar.c |= 2;
            evgi evgiVar3 = evgkVar.a;
            new evsz(((evgj) evgiVar3.instance).i, evgj.a);
            evjs evjsVar = evjs.IN_APP;
            evjsVar.getClass();
            evgiVar3.copyOnWrite();
            evgj evgjVar2 = (evgj) evgiVar3.instance;
            evsx evsxVar = evgjVar2.i;
            if (!evsxVar.c()) {
                evgjVar2.i = evsn.mutableCopy(evsxVar);
            }
            evgjVar2.i.h(evjsVar.d);
            evjeVar3.getClass();
            evgiVar3.copyOnWrite();
            evgj evgjVar3 = (evgj) evgiVar3.instance;
            evgjVar3.h = evjeVar3.p;
            evgjVar3.c |= 32;
            evgiVar3.copyOnWrite();
            evgj evgjVar4 = (evgj) evgiVar3.instance;
            evgjVar4.j = 2;
            evgjVar4.c |= 512;
            evhfVar.getClass();
            evgiVar3.copyOnWrite();
            evgj evgjVar5 = (evgj) evgiVar3.instance;
            evgjVar5.g = evhfVar;
            evgjVar5.c |= 16;
            String str = ((dxgw) this.h).a;
            if (str.length() == 0) {
                ((eksl) a.j()).q("No client ID is found when syncing using Chime, sync might fail.");
            } else {
                evgiVar3.copyOnWrite();
                evgj evgjVar6 = (evgj) evgiVar3.instance;
                evgjVar6.c |= 1;
                evgjVar6.d = str;
            }
            DesugarCollections.unmodifiableList(((evgj) evgiVar3.instance).f).getClass();
            evtg evtgVar = ethhVar3.d;
            evtgVar.getClass();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj2 : evtgVar) {
                etjv etjvVarB = etjv.b(((ethg) obj2).d);
                if (etjvVarB == null) {
                    etjvVarB = etjv.UNRECOGNIZED;
                }
                Object arrayList = linkedHashMap.get(etjvVarB);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(etjvVarB, arrayList);
                }
                ((List) arrayList).add(obj2);
            }
            ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                Object key = entry.getKey();
                key.getClass();
                etjv etjvVar = (etjv) key;
                List<ethg> list = (List) entry.getValue();
                evhp evhpVar = (evhp) evhq.a.createBuilder();
                evhpVar.getClass();
                evki evkiVar = (evki) evkj.a.createBuilder();
                evkiVar.getClass();
                evkiVar.copyOnWrite();
                evkj evkjVar = (evkj) evkiVar.instance;
                evkjVar.c = 4;
                evkjVar.b |= i4;
                evsn evsnVarBuild = evkiVar.build();
                evsnVarBuild.getClass();
                evhpVar.copyOnWrite();
                evhq evhqVar = (evhq) evhpVar.instance;
                evhqVar.d = (evkj) evsnVarBuild;
                evhqVar.b |= i4;
                evep evepVar = (evep) evew.a.createBuilder();
                evepVar.getClass();
                evet evetVar = (evet) evev.a.createBuilder();
                evetVar.getClass();
                int iOrdinal = etjvVar.ordinal();
                int i5 = 6;
                if (iOrdinal == 0) {
                    i = i4;
                } else if (iOrdinal != i4) {
                    i = i4;
                    if (iOrdinal == 2) {
                        i5 = 3;
                    } else if (iOrdinal == 3) {
                        i5 = 8;
                    } else if (iOrdinal == 4) {
                        i5 = 9;
                    } else {
                        if (iOrdinal != 6) {
                            throw new IllegalArgumentException("unknown enum value: ".concat(etjvVar.toString()));
                        }
                        i5 = 7;
                    }
                } else {
                    i = i4;
                    i5 = 4;
                }
                evetVar.copyOnWrite();
                evev evevVar = (evev) evetVar.instance;
                evevVar.c = i5 - 1;
                evevVar.b |= 1;
                evetVar.copyOnWrite();
                evev evevVar2 = (evev) evetVar.instance;
                evevVar2.d = 4;
                evevVar2.b |= 4;
                evsn evsnVarBuild2 = evetVar.build();
                evsnVarBuild2.getClass();
                evepVar.copyOnWrite();
                evew evewVar = (evew) evepVar.instance;
                evewVar.c = (evev) evsnVarBuild2;
                evewVar.b = 4;
                evsn evsnVarBuild3 = evepVar.build();
                evsnVarBuild3.getClass();
                evhpVar.copyOnWrite();
                evhq evhqVar2 = (evhq) evhpVar.instance;
                evhqVar2.e = (evew) evsnVarBuild3;
                evhqVar2.b |= 2;
                DesugarCollections.unmodifiableList(evhqVar2.c).getClass();
                ArrayList arrayList3 = new ArrayList(fcva.p(list, 10));
                for (ethg ethgVar : list) {
                    ethf ethfVar = ethgVar.f;
                    if (ethfVar == null) {
                        ethfVar = ethf.a;
                    }
                    ethf ethfVar2 = ethf.a;
                    ethe etheVar = (ethe) ethfVar2.createBuilder();
                    etheVar.getClass();
                    evsn evsnVarBuild4 = etheVar.build();
                    evsnVarBuild4.getClass();
                    if (fdbq.f(ethfVar, (ethf) evsnVarBuild4)) {
                        etht ethtVar = ethgVar.c;
                        if (ethtVar == null) {
                            ethtVar = etht.a;
                        }
                        evhvVarA = (evhv) map3.get(dskj.b(ethtVar));
                    } else {
                        ejvj ejvjVarFH = e.fH();
                        ethf ethfVar3 = ethgVar.f;
                        if (ethfVar3 != null) {
                            ethfVar2 = ethfVar3;
                        }
                        evhvVarA = (evhv) ejvjVarFH.fM(ethfVar2);
                    }
                    if (evhvVarA == null) {
                        evhu evhuVar = (evhu) evhv.a.createBuilder();
                        evhuVar.getClass();
                        etht ethtVar2 = ethgVar.c;
                        if (ethtVar2 == null) {
                            ethtVar2 = etht.a;
                        }
                        evhw.b(String.valueOf(ethtVar2.b), evhuVar);
                        evhvVarA = evhw.a(evhuVar);
                    }
                    evhu evhuVar2 = (evhu) evhvVarA.toBuilder();
                    evhuVar2.getClass();
                    evvp evvpVar = ethgVar.e;
                    if (evvpVar == null) {
                        evvpVar = evvp.a;
                    }
                    evxc.i(evvpVar);
                    evhw.c(eolp.b(eolp.c(evvpVar.b, 1000000L), evvpVar.c / 1000), evhuVar2);
                    arrayList3.add(evhw.a(evhuVar2));
                }
                evhpVar.copyOnWrite();
                evhq evhqVar3 = (evhq) evhpVar.instance;
                evtg evtgVar2 = evhqVar3.c;
                if (!evtgVar2.c()) {
                    evhqVar3.c = evsn.mutableCopy(evtgVar2);
                }
                evpz.addAll(arrayList3, evhqVar3.c);
                evsn evsnVarBuild5 = evhpVar.build();
                evsnVarBuild5.getClass();
                arrayList2.add((evhq) evsnVarBuild5);
                i4 = i;
            }
            evgiVar3.copyOnWrite();
            evgj evgjVar7 = (evgj) evgiVar3.instance;
            evtg evtgVar3 = evgjVar7.f;
            if (!evtgVar3.c()) {
                evgjVar7.f = evsn.mutableCopy(evtgVar3);
            }
            evpz.addAll(arrayList2, evgjVar7.f);
            evsn evsnVarBuild6 = evgkVar3.a.build();
            evsnVarBuild6.getClass();
            return new dxfx((evgj) evsnVarBuild6);
        }
        dxha dxhaVar2 = (dxha) dsgwVar.e;
        evgkVar = (evgk) dsgwVar.d;
        evgk evgkVar5 = dsgwVar.j;
        evje evjeVar4 = (evje) dsgwVar.c;
        Map map4 = (Map) dsgwVar.b;
        dxviVar2 = (dxvi) dsgwVar.a;
        ethh ethhVar4 = dsgwVar.i;
        fctl.b(objE);
        dxhaVar = dxhaVar2;
        map2 = map4;
        ethhVar2 = ethhVar4;
        evjeVar2 = evjeVar4;
        evgkVar2 = evgkVar5;
        objB = objE;
        evhf evhfVar2 = (evhf) objB;
        dsgwVar.i = ethhVar2;
        dsgwVar.a = map2;
        dsgwVar.b = evjeVar2;
        dsgwVar.c = evgkVar2;
        dsgwVar.j = evgkVar;
        dsgwVar.d = evhfVar2;
        dsgwVar.e = evgkVar;
        dsgwVar.h = 2;
        objE = e(dxviVar2, ethhVar2, dxhaVar, dsgwVar);
        if (objE != obj) {
            evhfVar = evhfVar2;
            evgkVar3 = evgkVar2;
            ethhVar3 = ethhVar2;
            evjeVar3 = evjeVar2;
            map3 = map2;
            evgkVar4 = evgkVar;
            dxftVar = (dxft) objE;
            if (dxftVar instanceof dxfx) {
            }
        }
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(dxvi dxviVar, ethh ethhVar, dxha dxhaVar, fcxy fcxyVar) throws Throwable {
        dsgx dsgxVar;
        evhl evhlVarA;
        evhl evhlVar;
        evho evhoVar;
        evho evhoVar2;
        String strP;
        if (fcxyVar instanceof dsgx) {
            dsgxVar = (dsgx) fcxyVar;
            int i = dsgxVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dsgxVar.c = i - Integer.MIN_VALUE;
            } else {
                dsgxVar = new dsgx(this, fcxyVar);
            }
        }
        Object objB = dsgxVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dsgxVar.c;
        if (i2 == 0) {
            fctl.b(objB);
            evhm evhmVar = (evhm) evhn.a.createBuilder();
            evhmVar.getClass();
            evho evhoVar3 = new evho(evhmVar);
            etgy etgyVar = ethhVar.c;
            if (etgyVar == null) {
                etgyVar = etgy.a;
            }
            etgm etgmVar = etgyVar.d;
            if (etgmVar == null) {
                etgmVar = etgm.a;
            }
            etgf etgfVar = etgmVar.e;
            if (etgfVar == null) {
                etgfVar = etgf.a;
            }
            String str = etgfVar.c == 4 ? (String) etgfVar.d : "";
            str.getClass();
            evhm evhmVar2 = evhoVar3.a;
            evhmVar2.copyOnWrite();
            evhn evhnVar = (evhn) evhmVar2.instance;
            evhnVar.b |= 1;
            evhnVar.e = str;
            evhlVarA = evhk.a((evhi) evhj.a.createBuilder());
            evhlVarA.c();
            dxnh dxnhVar = this.l;
            dxpd dxpdVar = this.o;
            dxft dxftVarA = dxnhVar.a(new dxng(dxpdVar.e(), dxhaVar.b(), !dxviVar.b()));
            if (!(dxftVarA instanceof dxfx)) {
                if (dxftVarA instanceof dxfo) {
                    return (dxfo) dxftVarA;
                }
                throw new fctg();
            }
            evhlVarA.b((evff) ((dxfx) dxftVarA).a);
            dsgxVar.d = evhoVar3;
            dsgxVar.e = evhlVarA;
            dsgxVar.f = evhlVarA;
            dsgxVar.g = evhoVar3;
            dsgxVar.c = 1;
            objB = (dxpdVar.e() ? this.j : this.i).b(dxviVar, dsgxVar);
            if (objB == fcylVar) {
                return fcylVar;
            }
            evhlVar = evhlVarA;
            evhoVar = evhoVar3;
            evhoVar2 = evhoVar;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            evhoVar = dsgxVar.g;
            evhlVarA = dsgxVar.f;
            evhlVar = dsgxVar.e;
            evhoVar2 = dsgxVar.d;
            fctl.b(objB);
        }
        dxft dxftVar = (dxft) objB;
        if (!(dxftVar instanceof dxfx)) {
            if (dxftVar instanceof dxfo) {
                return (dxfo) dxftVar;
            }
            throw new fctg();
        }
        dxhe dxheVar = (dxhe) ((dxfx) dxftVar).a;
        if (dxheVar != null && (strP = dxheVar.p()) != null && strP.length() != 0) {
            evhi evhiVar = evhlVarA.a;
            evhiVar.copyOnWrite();
            evhj evhjVar = (evhj) evhiVar.instance;
            evhj evhjVar2 = evhj.a;
            evhjVar.b |= 4;
            evhjVar.e = strP;
        }
        evhj evhjVarA = evhlVar.a();
        evhm evhmVar3 = evhoVar.a;
        evhmVar3.copyOnWrite();
        evhn evhnVar2 = (evhn) evhmVar3.instance;
        evhn evhnVar3 = evhn.a;
        evhnVar2.d = evhjVarA;
        evhnVar2.c = 1;
        evsn evsnVarBuild = evhoVar2.a.build();
        evsnVarBuild.getClass();
        return new dxfx((evhn) evsnVarBuild);
    }
}
