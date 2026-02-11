package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import j$.util.Map;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cdoa extends cayv {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/kids/handler/ParentAllowlistUpdateHandler");
    public final fcsu b;
    public final fcsu c;
    public final fcsu d;
    public final fcsu e;
    public final cdmo f;
    public final fcsu g;
    public final fcsu h;
    public final fcsu i;
    public final fcsu j;
    public final egzh k;
    public final dzuc l;
    public final aptm m;
    private final fcsu n;
    private final fcsu o;
    private final fcsu p;
    private final eygg q;
    private final fcsu r;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cdoa(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, cdmo cdmoVar, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8, fcsu fcsuVar9, fcsu fcsuVar10, egzh egzhVar, fcsu fcsuVar11, dzuc dzucVar, eygg eyggVar, aptm aptmVar, fcsu fcsuVar12, aptl aptlVar, akbs akbsVar) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        cdmoVar.getClass();
        fcsuVar6.getClass();
        fcsuVar7.getClass();
        fcsuVar8.getClass();
        fcsuVar9.getClass();
        fcsuVar10.getClass();
        egzhVar.getClass();
        fcsuVar11.getClass();
        dzucVar.getClass();
        eyggVar.getClass();
        aptmVar.getClass();
        fcsuVar12.getClass();
        aptlVar.getClass();
        akbsVar.getClass();
        this.n = fcsuVar;
        this.b = fcsuVar2;
        this.c = fcsuVar3;
        this.d = fcsuVar4;
        this.e = fcsuVar5;
        this.f = cdmoVar;
        this.g = fcsuVar6;
        this.h = fcsuVar7;
        this.i = fcsuVar8;
        this.o = fcsuVar9;
        this.j = fcsuVar10;
        this.k = egzhVar;
        this.p = fcsuVar11;
        this.l = dzucVar;
        this.q = eyggVar;
        this.m = aptmVar;
        this.r = fcsuVar12;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv, defpackage.cazg
    public final caya a() {
        fcsu fcsuVar = this.o;
        caxz caxzVarL = caya.l();
        Object objB = fcsuVar.b();
        objB.getClass();
        caxzVarL.g(((Number) objB).longValue());
        caxzVarL.b(caze.WORKMANAGER_ONLY);
        return caxzVarL.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final eieu b() {
        return eiiy.a("ParentAllowlistUpdateHandler");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final evuo d() {
        evuo parserForType = cdmq.a.getParserForType();
        parserForType.getClass();
        return parserForType;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv
    public final /* bridge */ /* synthetic */ eiju j(cayy cayyVar, evuh evuhVar) {
        cdmq cdmqVar = (cdmq) evuhVar;
        cdmqVar.getClass();
        Object objB = this.n.b();
        objB.getClass();
        return auvw.c((fdjx) objB, fcyi.a, fdjz.a, new cdnv(this, cdmqVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(Map map, Set set, fcxy fcxyVar) throws Throwable {
        cdnm cdnmVar;
        if (fcxyVar instanceof cdnm) {
            cdnmVar = (cdnm) fcxyVar;
            int i = cdnmVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cdnmVar.c = i - Integer.MIN_VALUE;
            } else {
                cdnmVar = new cdnm(this, fcxyVar);
            }
        }
        Object objA = cdnmVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cdnmVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            LinkedHashMap linkedHashMap = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(set, 10)), 16));
            for (Object obj : set) {
                Boolean bool = (Boolean) Map.EL.getOrDefault(map, (alqm) obj, false);
                bool.booleanValue();
                linkedHashMap.put(obj, bool);
            }
            cdml cdmlVar = (cdml) this.r.b();
            cdnmVar.c = 1;
            objA = cdmlVar.a(linkedHashMap, cdnmVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        return new akbj((akbk) objA);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object l(fcxy fcxyVar) {
        Object objB = this.c.b();
        objB.getClass();
        Object objA = eicj.a((fcyh) objB, new cdnr(this, null), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Duplicate block (B:30:0x00a1) to fix multi-entry loop: BACK_EDGE: B:30:0x00a1 -> B:17:0x005b */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:33:0x005b */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x007e, code lost:
    
        if (r10.a() != r1) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x005b, code lost:
    
        r9 = r2;
        r2 = r5;
        r5 = r6;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Iterable, java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v10, types: [java.lang.Object, java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r9v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(cdnl cdnlVar, fcxy fcxyVar) throws Throwable {
        cdns cdnsVar;
        ?? r5;
        ?? KeySet;
        ?? it;
        cdoc cdocVar;
        Object obj;
        Collection collection;
        Object obj2;
        if (fcxyVar instanceof cdns) {
            cdnsVar = (cdns) fcxyVar;
            int i = cdnsVar.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                cdnsVar.g = i - Integer.MIN_VALUE;
            } else {
                cdnsVar = new cdns(this, fcxyVar);
            }
        }
        Object obj3 = cdnsVar.e;
        fcyl fcylVar = fcyl.a;
        int i2 = cdnsVar.g;
        if (i2 == 0) {
            fctl.b(obj3);
            r5 = cdnlVar.a;
            KeySet = cdnlVar.b.keySet();
            it = ((Set) this.q.b()).iterator();
        } else if (i2 == 1) {
            ?? r9 = cdnsVar.d;
            obj2 = cdnsVar.c;
            ?? r52 = cdnsVar.b;
            obj = cdnsVar.a;
            fctl.b(obj3);
            collection = r52;
            cdocVar = r9;
            if (collection.isEmpty()) {
                List listAo = fcva.ao(collection);
                cdnsVar.a = obj;
                cdnsVar.b = collection;
                cdnsVar.c = obj2;
                cdnsVar.d = null;
                cdnsVar.g = 2;
                if (cdocVar.b(listAo) != fcylVar) {
                    it = obj2;
                    KeySet = collection;
                    r5 = obj;
                }
                return fcylVar;
            }
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = cdnsVar.c;
            KeySet = cdnsVar.b;
            r5 = cdnsVar.a;
            fctl.b(obj3);
        }
        if (!it.hasNext()) {
            cdoc cdocVar2 = (cdoc) it.next();
            if (!r5.isEmpty()) {
                fcva.ao(r5);
                cdnsVar.a = r5;
                cdnsVar.b = KeySet;
                cdnsVar.c = it;
                cdnsVar.d = cdocVar2;
                cdnsVar.g = 1;
            }
            obj = r5;
            collection = KeySet;
            obj2 = it;
            cdocVar = cdocVar2;
            if (collection.isEmpty()) {
            }
            if (!it.hasNext()) {
                return fctx.a;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r8v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x008e -> B:17:0x0055). Please report as a decompilation issue!!! */
    @fcsv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(Set set, Set set2, fcxy fcxyVar) throws Throwable {
        cdnt cdntVar;
        Object obj;
        Iterator it;
        ?? r9;
        cdoc cdocVar;
        ?? r5;
        ?? r2;
        List listAo;
        Set set3;
        if (fcxyVar instanceof cdnt) {
            cdntVar = (cdnt) fcxyVar;
            int i = cdntVar.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                cdntVar.g = i - Integer.MIN_VALUE;
            } else {
                cdntVar = new cdnt(this, fcxyVar);
            }
        }
        Object obj2 = cdntVar.e;
        fcyl fcylVar = fcyl.a;
        int i2 = cdntVar.g;
        if (i2 == 0) {
            fctl.b(obj2);
            obj = set;
            it = ((Set) this.q.b()).iterator();
            set3 = set2;
        } else {
            if (i2 == 1) {
                ?? r8 = cdntVar.d;
                r9 = cdntVar.c;
                r2 = cdntVar.b;
                Object obj3 = cdntVar.a;
                fctl.b(obj2);
                r5 = obj3;
                cdocVar = r8;
                listAo = fcva.ao(r5);
                cdntVar.a = r5;
                cdntVar.b = r2;
                cdntVar.c = r9;
                cdntVar.d = null;
                cdntVar.g = 2;
                if (cdocVar.b(listAo) != fcylVar) {
                    it = r9;
                    set3 = r2;
                    obj = r5;
                }
                return fcylVar;
            }
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ?? r82 = cdntVar.c;
            ?? r92 = cdntVar.b;
            obj = cdntVar.a;
            fctl.b(obj2);
            it = r82;
            set3 = r92;
        }
        if (!it.hasNext()) {
            return fctx.a;
        }
        cdoc cdocVar2 = (cdoc) it.next();
        fcva.ao(set3);
        cdntVar.a = obj;
        cdntVar.b = set3;
        cdntVar.c = it;
        cdntVar.d = cdocVar2;
        cdntVar.g = 1;
        if (cdocVar2.a() != fcylVar) {
            r5 = obj;
            r2 = set3;
            r9 = it;
            cdocVar = cdocVar2;
            listAo = fcva.ao(r5);
            cdntVar.a = r5;
            cdntVar.b = r2;
            cdntVar.c = r9;
            cdntVar.d = null;
            cdntVar.g = 2;
            if (cdocVar.b(listAo) != fcylVar) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object o(cdnl cdnlVar, fcxy fcxyVar) {
        Object objB = this.c.b();
        objB.getClass();
        Object objA = eicj.a((fcyh) objB, new cdnu(this, cdnlVar, null), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object p(cdnl cdnlVar, fcxy fcxyVar) {
        Object objB = this.c.b();
        objB.getClass();
        Object objA = eicj.a((fcyh) objB, new cdnz(this, cdnlVar, null), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void q(Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ConversationIdType conversationIdType = (ConversationIdType) it.next();
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleTrustedContacts");
            ekrd ekrdVar = (ekrd) ekrwVarH;
            ekrdVar.X(cqnc.S, "ParentAllowlistUpdateHandler");
            ekrdVar.X(cqnc.s, conversationIdType);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/kids/handler/ParentAllowlistUpdateHandler", "cancelDisallowedConversationsNotification", 654, "ParentAllowlistUpdateHandler.kt")).t("Conversation is disallowed. Canceling IM notification.", conversationIdType.a());
            ((cgpi) this.p.b()).a(conversationIdType);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void r(dzub dzubVar, dzfh dzfhVar, dzua dzuaVar) {
        this.l.f(dzubVar, dzfhVar, null, dzuaVar);
    }
}
