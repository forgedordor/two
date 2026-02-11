package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import j$.time.LocalDate;
import j$.time.MonthDay;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class aglv implements aglb {
    private static final eksp a = eksp.c("BugleNudge");
    private final agla b;
    private final aglr c;
    private final cogw d;
    private final tfh e;
    private final fcsu f;
    private final cohc g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aglv(agla aglaVar, aglr aglrVar, cogw cogwVar, cohc cohcVar, tfh tfhVar, fcsu fcsuVar) {
        aglrVar.getClass();
        cogwVar.getClass();
        fcsuVar.getClass();
        this.b = aglaVar;
        this.c = aglrVar;
        this.d = cogwVar;
        this.g = cohcVar;
        this.e = tfhVar;
        this.f = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r6v3, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x009a, code lost:
    
        if (r12 == r1) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00fc, code lost:
    
        if (r12 == r1) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x014a, code lost:
    
        if (b(r0) == r1) goto L50;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00fc -> B:36:0x00ff). Please report as a decompilation issue!!! */
    @Override // defpackage.aglb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        aglu agluVar;
        Object objB;
        LocalDate localDate;
        HashMap map;
        int iIntValue;
        int i;
        MonthDay monthDayFrom;
        HashMap map2;
        if (fcxyVar instanceof aglu) {
            agluVar = (aglu) fcxyVar;
            int i2 = agluVar.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                agluVar.f = i2 - Integer.MIN_VALUE;
            } else {
                agluVar = new aglu(this, fcxyVar);
            }
        }
        Object objC = agluVar.d;
        Object obj = fcyl.a;
        switch (agluVar.f) {
            case 0:
                fctl.b(objC);
                eiju eijuVarA = ((crkw) this.f.b()).a();
                eijuVarA.getClass();
                agluVar.f = 1;
                objC = fdxs.c(eijuVarA, agluVar);
                if (objC != obj) {
                    if (((Boolean) objC).booleanValue()) {
                        ((eksl) a.e()).q("Syncing birthdays");
                        agluVar.f = 2;
                        Object objA = this.e.a(agluVar);
                        if (objA != obj) {
                            objA = fctx.a;
                        }
                        if (objA != obj) {
                            agluVar.f = 3;
                            objB = this.e.b(agluVar);
                            if (objB != obj) {
                                objB = fctx.a;
                                break;
                            }
                        }
                    }
                    return fctx.a;
                }
                return obj;
            case 1:
                fctl.b(objC);
                if (((Boolean) objC).booleanValue()) {
                }
                return fctx.a;
            case 2:
                fctl.b(objC);
                agluVar.f = 3;
                objB = this.e.b(agluVar);
                if (objB != obj) {
                }
                break;
            case 3:
                fctl.b(objC);
                LocalDate localDate2 = this.d.f().atZone(this.g.a).toLocalDate();
                HashMap map3 = new HashMap();
                Integer num = (Integer) ((cczi) tet.e.get()).e();
                num.getClass();
                localDate = localDate2;
                map = map3;
                iIntValue = num.intValue();
                i = 0;
                if (i >= iIntValue) {
                    monthDayFrom = MonthDay.from(localDate.plusDays(i));
                    agla aglaVar = this.b;
                    monthDayFrom.getClass();
                    agluVar.g = localDate;
                    agluVar.a = map;
                    agluVar.h = monthDayFrom;
                    agluVar.b = i;
                    agluVar.c = iIntValue;
                    agluVar.f = 4;
                    agmd agmdVar = (agmd) aglaVar;
                    objC = fdin.a(eicg.a(agmdVar.b), new aglz(null, agmdVar, monthDayFrom), agluVar);
                    map2 = map;
                    break;
                } else {
                    agluVar.g = null;
                    agluVar.a = null;
                    agluVar.h = null;
                    agluVar.f = 5;
                    if (c(map, agluVar) != obj) {
                        if (((Boolean) ((cczi) tet.n.get()).e()).booleanValue()) {
                            agluVar.f = 6;
                            break;
                        }
                        return fctx.a;
                    }
                }
                return obj;
            case 4:
                iIntValue = agluVar.c;
                i = agluVar.b;
                monthDayFrom = agluVar.h;
                Object obj2 = agluVar.a;
                localDate = agluVar.g;
                fctl.b(objC);
                map2 = obj2;
                Iterator it = ((List) objC).iterator();
                while (it.hasNext()) {
                    map2.put(new Long(((Number) it.next()).longValue()), monthDayFrom);
                }
                i++;
                map = map2;
                if (i >= iIntValue) {
                }
                return obj;
            case 5:
                fctl.b(objC);
                if (((Boolean) ((cczi) tet.n.get()).e()).booleanValue()) {
                }
                return fctx.a;
            case 6:
                fctl.b(objC);
                return fctx.a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00c7, code lost:
    
        if (defpackage.fctx.a == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        agls aglsVar;
        Integer num;
        if (fcxyVar instanceof agls) {
            aglsVar = (agls) fcxyVar;
            int i = aglsVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                aglsVar.c = i - Integer.MIN_VALUE;
            } else {
                aglsVar = new agls(this, fcxyVar);
            }
        }
        Object objA = aglsVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = aglsVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            if (((Boolean) ((cczi) tet.k.get()).e()).booleanValue()) {
                agla aglaVar = this.b;
                aglsVar.c = 1;
                agmd agmdVar = (agmd) aglaVar;
                objA = fdin.a(eicg.a(agmdVar.b), new agly(null, agmdVar), aglsVar);
                if (objA != fcylVar) {
                    num = (Integer) objA;
                    if (num != null) {
                    }
                }
                return fcylVar;
            }
            return fctx.a;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
            return fctx.a;
        }
        fctl.b(objA);
        num = (Integer) objA;
        if (num != null) {
            tfh tfhVar = this.e;
            int iIntValue = num.intValue();
            aglsVar.c = 2;
            ellg ellgVar = (ellg) ellh.a.createBuilder();
            ellf ellfVar = ellf.BUGLE_CONTACTS_BIRTHDAY_COVERAGE_INFO;
            ellgVar.copyOnWrite();
            ellh ellhVar = (ellh) ellgVar.instance;
            ellhVar.j = ellfVar.f11do;
            ellhVar.b |= 1;
            emrh emrhVar = (emrh) emri.a.createBuilder();
            emrhVar.copyOnWrite();
            emri emriVar = (emri) emrhVar.instance;
            emriVar.b = 1 | emriVar.b;
            emriVar.c = iIntValue;
            ellgVar.copyOnWrite();
            ellh ellhVar2 = (ellh) ellgVar.instance;
            emri emriVar2 = (emri) emrhVar.build();
            emriVar2.getClass();
            ellhVar2.bd = emriVar2;
            ellhVar2.f |= 64;
            ((aill) tfhVar.a.b()).j(ellgVar);
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r6v5, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0043, code lost:
    
        if (r7 != r1) goto L18;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Map map, fcxy fcxyVar) throws Throwable {
        aglt agltVar;
        Iterator it;
        if (fcxyVar instanceof aglt) {
            agltVar = (aglt) fcxyVar;
            int i = agltVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                agltVar.d = i - Integer.MIN_VALUE;
            } else {
                agltVar = new aglt(this, fcxyVar);
            }
        }
        Object objB = agltVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = agltVar.d;
        if (i2 == 0) {
            fctl.b(objB);
            aglr aglrVar = this.c;
            agltVar.d = 1;
            objB = aglrVar.b(map, agltVar);
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj = agltVar.a;
                fctl.b(objB);
                it = obj;
                while (it.hasNext()) {
                    ConversationIdType conversationIdType = (ConversationIdType) it.next();
                    tfh tfhVar = this.e;
                    conversationIdType.getClass();
                    agltVar.a = it;
                    agltVar.d = 2;
                    Object objC = tfhVar.c(conversationIdType, 2, aukf.CONVERSATION_CLASSIFICATION_TYPE_BIRTHDAY, agltVar);
                    if (objC != fcylVar) {
                        objC = fctx.a;
                    }
                    if (objC == fcylVar) {
                        return fcylVar;
                    }
                }
                return fctx.a;
            }
            fctl.b(objB);
        }
        it = ((ekhx) objB).iterator();
        while (it.hasNext()) {
        }
        return fctx.a;
    }
}
