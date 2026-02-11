package defpackage;

import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import io.grpc.Status;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bzfe implements bzce {
    public static final /* synthetic */ int d = 0;
    private static final evrw e;
    public final cpmc a;
    public final cprh b;
    public final fcyh c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        evrv evrvVar = (evrv) evrw.a.createBuilder();
        evrvVar.a("extended_detail");
        evsn evsnVarBuild = evrvVar.build();
        evsnVarBuild.getClass();
        e = (evrw) evsnVarBuild;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bzfe(cpmc cpmcVar, cprh cprhVar, fcyh fcyhVar) {
        cpmcVar.getClass();
        cprhVar.getClass();
        fcyhVar.getClass();
        this.a = cpmcVar;
        this.b = cprhVar;
        this.c = fcyhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:57:0x0022 */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0116, code lost:
    
        if (r12 != r1) goto L46;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r10v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v0, types: [bzbz] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r9v0, types: [bzfe] */
    @Override // defpackage.bzce
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Map map, bzbz bzbzVar, fcxy fcxyVar) throws Throwable {
        bzev bzevVar;
        Exception e2;
        Map map2;
        List list;
        List list2;
        if (fcxyVar instanceof bzev) {
            bzevVar = (bzev) fcxyVar;
            int i = bzevVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                bzevVar.e = i - Integer.MIN_VALUE;
            } else {
                bzevVar = new bzev(this, fcxyVar);
            }
        }
        Object objD = bzevVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = bzevVar.e;
        try {
            if (i2 == 0) {
                fctl.b(objD);
                try {
                    List listAo = fcva.ao(map.entrySet());
                    ArrayList arrayList = new ArrayList(fcva.p(listAo, 10));
                    Iterator it = listAo.iterator();
                    while (it.hasNext()) {
                        arrayList.add((eqnl) ((Map.Entry) it.next()).getValue());
                    }
                    eiju eijuVarC = this.a.c(arrayList, cpxz.b(bzbzVar.c));
                    bzevVar.a = map;
                    bzevVar.b = listAo;
                    bzevVar.e = 1;
                    Object objC = fdxs.c(eijuVarC, bzevVar);
                    if (objC != fcylVar) {
                        map2 = map;
                        list = listAo;
                        objD = objC;
                    }
                    return fcylVar;
                } catch (Exception e3) {
                    e2 = e3;
                    LinkedHashMap linkedHashMap = new LinkedHashMap(fcwa.a(map.size()));
                    Iterator it2 = map.entrySet().iterator();
                    while (it2.hasNext()) {
                        linkedHashMap.put(((Map.Entry) it2.next()).getKey(), new fctk(fctl.a(e2)));
                    }
                    return linkedHashMap;
                }
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ?? r10 = bzevVar.b;
                Object obj = bzevVar.a;
                fctl.b(objD);
                list2 = r10;
                bzbzVar = obj;
                return bzhg.b(list2, (Map) objD);
            }
            ?? r102 = bzevVar.b;
            ?? r11 = bzevVar.a;
            fctl.b(objD);
            list = r102;
            map2 = r11;
            eqik eqikVar = (eqik) objD;
            ArrayList arrayList2 = new ArrayList(fcva.p(list, 10));
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                arrayList2.add((String) ((Map.Entry) it3.next()).getKey());
            }
            evtg evtgVar = eqikVar.b;
            evtgVar.getClass();
            evtg evtgVar2 = eqikVar.c;
            evtgVar2.getClass();
            List listA = bzhg.a(arrayList2, evtgVar, evtgVar2, new fdap() { // from class: bzeu
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj2) {
                    eqnl eqnlVar = (eqnl) obj2;
                    int i3 = bzfe.d;
                    eqnlVar.getClass();
                    String str = eqnlVar.c;
                    str.getClass();
                    return str;
                }
            });
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : listA) {
                if (((bzgw) obj2).c.getCode() == Status.Code.ALREADY_EXISTS) {
                    arrayList3.add(obj2);
                }
            }
            ArrayList arrayList4 = new ArrayList(fcva.p(arrayList3, 10));
            Iterator it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                arrayList4.add(((bzgw) it4.next()).a);
            }
            bzevVar.a = map2;
            bzevVar.b = listA;
            bzevVar.e = 2;
            objD = d(arrayList4, bzevVar);
            list2 = listA;
            bzbzVar = map2;
        } catch (Exception e4) {
            Map map3 = bzbzVar;
            e2 = e4;
            map = map3;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.bzce
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(String str, bzbz bzbzVar, fcxy fcxyVar) {
        bzew bzewVar;
        if (fcxyVar instanceof bzew) {
            bzewVar = (bzew) fcxyVar;
            int i = bzewVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bzewVar.c = i - Integer.MIN_VALUE;
            } else {
                bzewVar = new bzew(this, fcxyVar);
            }
        }
        Object objC = bzewVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bzewVar.c;
        try {
            if (i2 == 0) {
                fctl.b(objC);
                eiju eijuVarH = this.a.h(str, cpxz.b(bzbzVar.c));
                bzewVar.d = str;
                bzewVar.c = 1;
                objC = fdxs.c(eijuVarH, bzewVar);
                if (objC == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = bzewVar.d;
                fctl.b(objC);
            }
            return new bzcb(str, !((Boolean) objC).booleanValue());
        } catch (Throwable th) {
            return fctl.a(th);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bzce
    public final /* bridge */ /* synthetic */ Object c(Object obj, bzbz bzbzVar, EnumSet enumSet, fcxy fcxyVar) {
        return e((eqnl) obj, bzbzVar, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(Collection collection, fcxy fcxyVar) throws Throwable {
        bzex bzexVar;
        if (fcxyVar instanceof bzex) {
            bzexVar = (bzex) fcxyVar;
            int i = bzexVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bzexVar.c = i - Integer.MIN_VALUE;
            } else {
                bzexVar = new bzex(this, fcxyVar);
            }
        }
        Object objA = bzexVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bzexVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            LinkedHashMap linkedHashMap = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(collection, 10)), 16));
            for (Object obj : collection) {
                linkedHashMap.put(obj, new fctk(true));
            }
            bzey bzeyVar = new bzey(this);
            bzfa bzfaVar = new bzfa(this, null);
            bzexVar.c = 1;
            objA = bzfl.a(linkedHashMap, bzeyVar, bzfaVar, bzexVar);
            if (objA != fcylVar) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
            return objA;
        }
        fctl.b(objA);
        Map mapB = bzfl.b((Map) objA, new fdat() { // from class: bzet
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdat
            public final Object a(Object obj2, Object obj3) {
                ParticipantsTable.BindData bindData = (ParticipantsTable.BindData) obj3;
                ((String) obj2).getClass();
                bindData.getClass();
                return this.a.b.b(bindData.T(), Boolean.valueOf(bindData.r() == -1));
            }
        });
        bzfb bzfbVar = new bzfb(this);
        bzfc bzfcVar = new bzfc(this, null);
        bzexVar.c = 2;
        Object objA2 = bzfl.a(mapB, bzfbVar, bzfcVar, bzexVar);
        return objA2 == fcylVar ? fcylVar : objA2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(eqnl eqnlVar, bzbz bzbzVar, fcxy fcxyVar) {
        bzfd bzfdVar;
        if (fcxyVar instanceof bzfd) {
            bzfdVar = (bzfd) fcxyVar;
            int i = bzfdVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bzfdVar.c = i - Integer.MIN_VALUE;
            } else {
                bzfdVar = new bzfd(this, fcxyVar);
            }
        }
        Object objC = bzfdVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bzfdVar.c;
        try {
            if (i2 == 0) {
                fctl.b(objC);
                eiju eijuVarW = this.a.W(eqnlVar, e, cpxz.b(bzbzVar.c));
                bzfdVar.c = 1;
                objC = fdxs.c(eijuVarW, bzfdVar);
                if (objC == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objC);
            }
            String str = ((eqnl) objC).c;
            str.getClass();
            return new bzcd(str);
        } catch (Throwable th) {
            return fctl.a(th);
        }
    }
}
