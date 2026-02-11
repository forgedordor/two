package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cpkp {
    public final fcsu a;
    private final fcsu b;
    private final fcsu c;
    private final fcsu d;
    private final fcsu e;
    private final fdjx f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cpkp(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fdjx fdjxVar) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fdjxVar.getClass();
        this.b = fcsuVar;
        this.a = fcsuVar2;
        this.c = fcsuVar3;
        this.d = fcsuVar4;
        this.e = fcsuVar5;
        this.f = fdjxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final ParticipantsTable.BindData e(MessageCoreData messageCoreData, List list, Map map) {
        Object objQ;
        if (messageCoreData == null) {
            return null;
        }
        if (map.containsKey(messageCoreData.aB())) {
            return (ParticipantsTable.BindData) map.get(messageCoreData.aB());
        }
        if (messageCoreData.ah().isPresent()) {
            objQ = messageCoreData.ah().get();
        } else {
            ParticipantsTable.BindData bindDataB = ((bbca) this.b.b()).b(messageCoreData.aB());
            if (bindDataB == null) {
                return null;
            }
            objQ = ((alrj) this.e.b()).q(bindDataB);
        }
        if (list.contains(objQ)) {
            return null;
        }
        return ((bbca) this.b.b()).b(messageCoreData.aB());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final List f(List list, List list2) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ParticipantsTable.BindData bindData = (ParticipantsTable.BindData) it.next();
            if (!list2.contains(((alrj) this.e.b()).q(bindData))) {
                arrayList.add(bindData);
            }
        }
        return arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju a(ConversationIdType conversationIdType) {
        conversationIdType.getClass();
        return auvw.c(this.f, fcyi.a, fdjz.a, new cpkm(this, conversationIdType, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(ConversationIdType conversationIdType, fcxy fcxyVar) {
        cpkl cpklVar;
        ParticipantsTable.BindData bindDataE;
        if (fcxyVar instanceof cpkl) {
            cpklVar = (cpkl) fcxyVar;
            int i = cpklVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cpklVar.c = i - Integer.MIN_VALUE;
            } else {
                cpklVar = new cpkl(this, fcxyVar);
            }
        }
        Object objC = cpklVar.a;
        Object obj = fcyl.a;
        int i2 = cpklVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            ecem.b();
            cpklVar.d = conversationIdType;
            cpklVar.c = 1;
            objC = c(cpklVar);
            if (objC == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            conversationIdType = cpklVar.d;
            fctl.b(objC);
        }
        List list = (List) objC;
        List listK = ((bakt) this.a.b()).K(conversationIdType);
        listK.getClass();
        List listF = f(listK, list);
        ArrayList<ParticipantsTable.BindData> arrayList = new ArrayList();
        for (Object obj2 : listF) {
            ParticipantsTable.BindData bindData = (ParticipantsTable.BindData) obj2;
            if (!bindData.X() || !bindData.aa() || !csdm.a(bindData.o()).e()) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Map linkedHashMap = new LinkedHashMap();
        for (ParticipantsTable.BindData bindData2 : arrayList) {
            String strR = bindData2.R();
            if (strR != null && !fdgn.H(strR)) {
                String strR2 = bindData2.R();
                strR2.getClass();
                linkedHashMap.put(strR2, bindData2);
                if (bindData2.aa()) {
                    csdn csdnVarA = csdm.a(bindData2.o());
                    if (csdnVarA.e()) {
                        return bindData2;
                    }
                    if (csdnVarA.d()) {
                        arrayList2.add(bindData2);
                    }
                } else {
                    continue;
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            return arrayList2.get(0);
        }
        fcsu fcsuVar = this.c;
        ParticipantsTable.BindData bindDataE2 = e(((baxe) fcsuVar.b()).j(conversationIdType), list, linkedHashMap);
        if (bindDataE2 != null) {
            return bindDataE2;
        }
        MessageCoreData messageCoreDataK = ((baxe) fcsuVar.b()).k(conversationIdType, 0L);
        if (messageCoreDataK != null && (bindDataE = e(messageCoreDataK, list, linkedHashMap)) != null) {
            return bindDataE;
        }
        ekgb ekgbVarH = ((baxe) fcsuVar.b()).H(conversationIdType, 1);
        ParticipantsTable.BindData bindDataE3 = e(ekgbVarH != null ? (MessageCoreData) fcva.Y(ekgbVarH) : null, list, linkedHashMap);
        return bindDataE3 != null ? bindDataE3 : fcva.P(arrayList);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fcxy fcxyVar) throws Throwable {
        cpkn cpknVar;
        if (fcxyVar instanceof cpkn) {
            cpknVar = (cpkn) fcxyVar;
            int i = cpknVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cpknVar.c = i - Integer.MIN_VALUE;
            } else {
                cpknVar = new cpkn(this, fcxyVar);
            }
        }
        Object objC = cpknVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cpknVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarB = ((aofc) this.d.b()).d().b();
            eijuVarB.getClass();
            cpknVar.c = 1;
            objC = fdxs.c(eijuVarB, cpknVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        objC.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = ((Iterable) objC).iterator();
        while (it.hasNext()) {
            alqm alqmVar = (alqm) fdct.b(((aoer) it.next()).o());
            if (alqmVar != null) {
                arrayList.add(alqmVar);
            }
        }
        return arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r8v13, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(List list, fcxy fcxyVar) throws Throwable {
        cpko cpkoVar;
        cpkp cpkpVar;
        List list2;
        if (fcxyVar instanceof cpko) {
            cpkoVar = (cpko) fcxyVar;
            int i = cpkoVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cpkoVar.d = i - Integer.MIN_VALUE;
            } else {
                cpkoVar = new cpko(this, fcxyVar);
            }
        }
        Object objC = cpkoVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = cpkoVar.d;
        if (i2 == 0) {
            fctl.b(objC);
            cpkoVar.e = this;
            cpkoVar.a = list;
            cpkoVar.d = 1;
            objC = c(cpkoVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
            cpkpVar = this;
            list2 = list;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj = cpkoVar.a;
            cpkp cpkpVar2 = cpkoVar.e;
            fctl.b(objC);
            cpkpVar = cpkpVar2;
            list2 = obj;
        }
        List<ParticipantsTable.BindData> listF = cpkpVar.f(list2, (List) objC);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int size = listF.size();
        for (ParticipantsTable.BindData bindData : listF) {
            if (bindData.X()) {
                arrayList.add(bindData);
            }
            if (bindData.aa()) {
                csdn csdnVarA = csdm.a(bindData.o());
                if (csdnVarA.e()) {
                    arrayList2.add(bindData);
                } else if (csdnVarA.f()) {
                    arrayList3.add(bindData);
                }
            }
        }
        if (size == 1 && !arrayList.isEmpty()) {
            return (ParticipantsTable.BindData) arrayList.get(0);
        }
        if (!arrayList2.isEmpty()) {
            return (ParticipantsTable.BindData) arrayList2.get(0);
        }
        if (arrayList3.isEmpty()) {
            return null;
        }
        return (ParticipantsTable.BindData) arrayList3.get(0);
    }
}
