package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import j$.util.DesugarCollections;
import j$.util.Optional;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class uzu implements uzp {
    public final dzuc a;
    public final fcsu b;
    private final ejcf c;
    private final fdjx d;
    private final fcsu e;
    private final fcsu f;
    private final fcsu g;
    private final fcsu h;
    private final fcsu i;
    private final ekrg j;
    private final cczi k;
    private String l;
    private final Map m;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public uzu(ejcf ejcfVar, dzuc dzucVar, fdjx fdjxVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6) {
        dzucVar.getClass();
        fdjxVar.getClass();
        fcsuVar2.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        this.c = ejcfVar;
        this.a = dzucVar;
        this.d = fdjxVar;
        this.b = fcsuVar;
        this.e = fcsuVar2;
        this.f = fcsuVar3;
        this.g = fcsuVar4;
        this.h = fcsuVar5;
        this.i = fcsuVar6;
        this.j = ekrg.c("com/google/android/apps/messaging/conversation/suggestions/magicrewrite/MagicRewriteUiHandlerWithAccountImpl");
        this.k = cdag.n(280308823);
        this.m = new LinkedHashMap();
    }

    /* JADX DEBUG: Class process forced to load method for inline: epit.a(epip):epis */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final epis e(epis episVar) {
        if (!((Boolean) this.h.b()).booleanValue() || episVar.b.size() <= 0) {
            return episVar;
        }
        try {
            evtg evtgVar = episVar.b;
            evtgVar.getClass();
            ArrayList arrayList = new ArrayList();
            for (Object obj : evtgVar) {
                uwn uwnVar = (uwn) this.f.b();
                String str = ((epir) obj).b;
                str.getClass();
                if (!uwnVar.a(str)) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.isEmpty()) {
                epip epipVar = (epip) epis.a.createBuilder();
                epipVar.getClass();
                epit.c(10, epipVar);
                return epit.a(epipVar);
            }
            epip epipVar2 = (epip) epis.a.createBuilder();
            epipVar2.getClass();
            DesugarCollections.unmodifiableList(((epis) epipVar2.instance).b).getClass();
            epit.b(arrayList, epipVar2);
            return epit.a(epipVar2);
        } catch (Exception e) {
            ekrw ekrwVarJ = this.j.j();
            ekrwVarJ.X(eksq.a, "BuglePenpal");
            ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/apps/messaging/conversation/suggestions/magicrewrite/MagicRewriteUiHandlerWithAccountImpl", "filterSensitiveOutput", 255, "MagicRewriteUiHandlerWithAccountImpl.kt")).q("Exception running sensitive classifier");
            if (!((Boolean) this.i.b()).booleanValue()) {
                return episVar;
            }
            epip epipVar3 = (epip) epis.a.createBuilder();
            epipVar3.getClass();
            epit.c(10, epipVar3);
            return epit.a(epipVar3);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.uzp
    public final eiju a(String str, epiv epivVar) {
        return auvw.c(this.d, fcyi.a, fdjz.a, new uzt(this, str, epivVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(String str, epiv epivVar, fcxy fcxyVar) throws Throwable {
        uzq uzqVar;
        if (fcxyVar instanceof uzq) {
            uzqVar = (uzq) fcxyVar;
            int i = uzqVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                uzqVar.c = i - Integer.MIN_VALUE;
            } else {
                uzqVar = new uzq(this, fcxyVar);
            }
        }
        Object objC = uzqVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = uzqVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            ejcf ejcfVar = this.c;
            epig epigVar = (epig) epih.a.createBuilder();
            epigVar.getClass();
            str.getClass();
            epigVar.copyOnWrite();
            ((epih) epigVar.instance).b = str;
            int iA = epivVar.a();
            epigVar.copyOnWrite();
            ((epih) epigVar.instance).c = iA;
            Object objE = crbf.aT.e();
            objE.getClass();
            int iB = epik.b((String) objE);
            epigVar.copyOnWrite();
            ((epih) epigVar.instance).d = epik.a(iB);
            evsn evsnVarBuild = epigVar.build();
            evsnVarBuild.getClass();
            exsq exsqVar = (exsq) exsr.a.createBuilder();
            evqd evqdVar = (evqd) evqe.a.createBuilder();
            evqdVar.copyOnWrite();
            ((evqe) evqdVar.instance).b = "type.googleapis.com/communication.messages.penpal.MagicRewriteInput";
            evqs byteString = ((epih) evsnVarBuild).toByteString();
            evqdVar.copyOnWrite();
            ((evqe) evqdVar.instance).c = byteString;
            evqe evqeVar = (evqe) evqdVar.build();
            exsqVar.copyOnWrite();
            exsr exsrVar = (exsr) exsqVar.instance;
            evqeVar.getClass();
            exsrVar.c = evqeVar;
            exsrVar.b = 3;
            ejci ejciVar = (ejci) ejcfVar;
            eiju eijuVarI = eiju.g(ejciVar.a().b(ejciVar.b((exsr) exsqVar.build(), 4))).i(new eooz() { // from class: ejcg
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.eooz
                public final ListenableFuture a(Object obj) {
                    epij epijVar;
                    evqe evqeVarC = ejci.c((exte) obj);
                    if (evqeVarC != null) {
                        epijVar = (epij) evsn.parseFrom(epij.a, evqeVarC.c, evrr.a());
                    } else {
                        epijVar = null;
                    }
                    return eork.i(epijVar);
                }
            }, eoqg.a);
            uzqVar.d = epivVar;
            uzqVar.c = 1;
            objC = fdxs.c(eijuVarI, uzqVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            epivVar = uzqVar.d;
            fctl.b(objC);
        }
        epij epijVar = (epij) objC;
        if (epijVar == null) {
            epip epipVar = (epip) epis.a.createBuilder();
            epipVar.getClass();
            return epit.a(epipVar);
        }
        epip epipVar2 = (epip) epis.a.createBuilder();
        epipVar2.getClass();
        DesugarCollections.unmodifiableList(((epis) epipVar2.instance).b).getClass();
        evtg<ezgi> evtgVar = epijVar.b;
        evtgVar.getClass();
        ArrayList arrayList = new ArrayList();
        for (ezgi ezgiVar : evtgVar) {
            epiq epiqVar = (epiq) epir.a.createBuilder();
            epiqVar.getClass();
            String str2 = (ezgiVar.c == 2 ? (ezgk) ezgiVar.d : ezgk.a).c;
            str2.getClass();
            epiu.b(str2, epiqVar);
            epiu.c(epivVar.a(), epiqVar);
            arrayList.add(epiu.a(epiqVar));
        }
        epit.b(arrayList, epipVar2);
        int iC = eqqv.c(epijVar.c);
        epit.c(iC != 0 ? iC : 1, epipVar2);
        return epit.a(epipVar2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, epiv epivVar, fcxy fcxyVar) throws Throwable {
        uzr uzrVar;
        if (fcxyVar instanceof uzr) {
            uzrVar = (uzr) fcxyVar;
            int i = uzrVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                uzrVar.c = i - Integer.MIN_VALUE;
            } else {
                uzrVar = new uzr(this, fcxyVar);
            }
        }
        uzr uzrVar2 = uzrVar;
        Object objC = uzrVar2.a;
        fcyl fcylVar = fcyl.a;
        int i2 = uzrVar2.c;
        if (i2 == 0) {
            fctl.b(objC);
            ejcj ejcjVar = (ejcj) ((Optional) this.b.b()).get();
            int iLongValue = (int) ((Number) crbf.bb.e()).longValue();
            int iLongValue2 = (int) ((Number) this.e.b()).longValue();
            cczi ccziVar = crbf.bc;
            Integer num = ((Number) ccziVar.e()).longValue() > 0 ? new Integer((int) ((Number) ccziVar.e()).longValue()) : null;
            uzrVar2.c = 1;
            objC = ejcjVar.c(str, epivVar, iLongValue, iLongValue2, num, 10L, uzrVar2);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        List<ejce> list = (List) objC;
        epip epipVar = (epip) epis.a.createBuilder();
        epipVar.getClass();
        DesugarCollections.unmodifiableList(((epis) epipVar.instance).b).getClass();
        ArrayList arrayList = new ArrayList(fcva.p(list, 10));
        for (ejce ejceVar : list) {
            epiq epiqVar = (epiq) epir.a.createBuilder();
            epiqVar.getClass();
            epiu.b(ejceVar.a, epiqVar);
            epiu.c(ejceVar.b.a(), epiqVar);
            arrayList.add(epiu.a(epiqVar));
        }
        epit.b(arrayList, epipVar);
        return epit.a(epipVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(String str, epiv epivVar, boolean z, fcxy fcxyVar) throws Throwable {
        uzs uzsVar;
        boolean zBooleanValue;
        epis episVarA;
        Object obj;
        boolean z2;
        epiv epivVar2;
        uzu uzuVar;
        Object obj2;
        uzu uzuVar2;
        epis episVarE;
        if (fcxyVar instanceof uzs) {
            uzsVar = (uzs) fcxyVar;
            int i = uzsVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                uzsVar.d = i - Integer.MIN_VALUE;
            } else {
                uzsVar = new uzs(this, fcxyVar);
            }
        }
        Object obj3 = uzsVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = uzsVar.d;
        if (i2 == 0) {
            fctl.b(obj3);
            if (((Boolean) this.k.e()).booleanValue()) {
                if (fdbq.f(str, this.l)) {
                    Map map = this.m;
                    if (map.containsKey(epivVar)) {
                        Object obj4 = map.get(epivVar);
                        if (obj4 != null) {
                            return obj4;
                        }
                        throw new IllegalArgumentException("Required value was null.");
                    }
                } else {
                    this.m.clear();
                }
            }
            if (((Boolean) this.g.b()).booleanValue()) {
                try {
                    zBooleanValue = ((uwn) this.f.b()).a(str);
                } catch (Exception e) {
                    ekrw ekrwVarJ = this.j.j();
                    ekrwVarJ.X(eksq.a, "BuglePenpal");
                    ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/apps/messaging/conversation/suggestions/magicrewrite/MagicRewriteUiHandlerWithAccountImpl", "shouldBlockInput", 234, "MagicRewriteUiHandlerWithAccountImpl.kt")).q("Exception running sensitive classifier");
                    Object objB = this.i.b();
                    objB.getClass();
                    zBooleanValue = ((Boolean) objB).booleanValue();
                }
                if (zBooleanValue) {
                    epip epipVar = (epip) epis.a.createBuilder();
                    epipVar.getClass();
                    epit.c(11, epipVar);
                    episVarA = epit.a(epipVar);
                    if (episVarA.b.size() != 0) {
                        fbrb fbrbVar = agrd.a;
                        int iC = eqqv.c(episVarA.c);
                        throw agrd.b(iC != 0 ? iC : 1);
                    }
                    if (((Boolean) this.k.e()).booleanValue()) {
                        this.l = str;
                        if (!z) {
                            this.m.put(epivVar, episVarA);
                            return episVarA;
                        }
                        evtg evtgVar = episVarA.b;
                        evtgVar.getClass();
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Object obj5 : evtgVar) {
                            epiv epivVarB = epiv.b(((epir) obj5).c);
                            if (epivVarB == null) {
                                epivVarB = epiv.UNRECOGNIZED;
                            }
                            Object arrayList = linkedHashMap.get(epivVarB);
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                                linkedHashMap.put(epivVarB, arrayList);
                            }
                            ((List) arrayList).add(obj5);
                        }
                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                            epip epipVar2 = (epip) epis.a.createBuilder();
                            epipVar2.getClass();
                            DesugarCollections.unmodifiableList(((epis) epipVar2.instance).b).getClass();
                            epit.b((Iterable) entry.getValue(), epipVar2);
                            this.m.put(entry.getKey(), epit.a(epipVar2));
                        }
                    } else if (!z) {
                        return episVarA;
                    }
                    epis episVar = (epis) this.m.get(epivVar);
                    if (episVar != null) {
                        return episVar;
                    }
                    fbrb fbrbVar2 = agrd.a;
                    int iC2 = eqqv.c(episVarA.c);
                    throw agrd.b(iC2 != 0 ? iC2 : 1);
                }
            }
            if (z) {
                uzsVar.e = str;
                uzsVar.f = epivVar;
                uzsVar.g = this;
                uzsVar.a = true;
                uzsVar.d = 1;
                Object objC = c(str, epivVar, uzsVar);
                if (objC != fcylVar) {
                    obj2 = objC;
                    z2 = z;
                    epivVar2 = epivVar;
                    uzuVar2 = this;
                    episVarE = uzuVar2.e((epis) obj2);
                }
            } else {
                uzsVar.e = str;
                uzsVar.f = epivVar;
                uzsVar.g = this;
                uzsVar.a = false;
                uzsVar.d = 2;
                Object objB2 = b(str, epivVar, uzsVar);
                if (objB2 != fcylVar) {
                    obj = objB2;
                    z2 = z;
                    epivVar2 = epivVar;
                    uzuVar = this;
                    episVarE = uzuVar.e((epis) obj);
                }
            }
            return fcylVar;
        }
        if (i2 == 1) {
            boolean z3 = uzsVar.a;
            uzuVar2 = uzsVar.g;
            epivVar2 = uzsVar.f;
            String str2 = uzsVar.e;
            fctl.b(obj3);
            z2 = z3;
            str = str2;
            obj2 = obj3;
            episVarE = uzuVar2.e((epis) obj2);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            boolean z4 = uzsVar.a;
            uzuVar = uzsVar.g;
            epivVar2 = uzsVar.f;
            String str3 = uzsVar.e;
            fctl.b(obj3);
            z2 = z4;
            str = str3;
            obj = obj3;
            episVarE = uzuVar.e((epis) obj);
        }
        boolean z5 = z2;
        episVarA = episVarE;
        epivVar = epivVar2;
        z = z5;
        if (episVarA.b.size() != 0) {
        }
    }
}
