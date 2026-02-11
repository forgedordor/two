package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversationId;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cdof extends fcyz implements fdat {
    int a;
    final /* synthetic */ cdoj b;
    final /* synthetic */ ConversationIdType c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cdof(fcxy fcxyVar, cdoj cdojVar, ConversationIdType conversationIdType) {
        super(2, fcxyVar);
        this.b = cdojVar;
        this.c = conversationIdType;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cdof) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f5  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        List list;
        String strO;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            eiju eijuVarB = this.b.f.e(new BugleConversationId(this.c)).b();
            this.a = 1;
            obj = fdxs.c(eijuVarB, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            list = (List) this.d;
            fctl.b(obj);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                if (((Boolean) entry.getValue()).booleanValue()) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Set<alqm> setKeySet = linkedHashMap.keySet();
            List<alqm> listAf = fcva.af(list, setKeySet);
            ArrayList arrayList = new ArrayList(fcva.p(setKeySet, 10));
            for (alqm alqmVar : setKeySet) {
                arrayList.add(this.b.h.a() ? cdmm.b(alqmVar) : alqmVar.o());
            }
            Set setAv = fcva.av(arrayList);
            ArrayList arrayList2 = new ArrayList(fcva.p(listAf, 10));
            for (alqm alqmVar2 : listAf) {
                if (this.b.h.a()) {
                    alqmVar2.getClass();
                    strO = cdmm.b(alqmVar2);
                } else {
                    strO = alqmVar2.o();
                }
                arrayList2.add(strO);
            }
            return new cdoe(setAv, fcva.av(arrayList2));
        }
        fctl.b(obj);
        ekgb ekgbVar = (ekgb) obj;
        ekgbVar.getClass();
        ArrayList arrayList3 = new ArrayList(fcva.p(ekgbVar, 10));
        Iterator<E> it = ekgbVar.iterator();
        while (it.hasNext()) {
            arrayList3.add(((ResolvedRecipient) it.next()).g());
        }
        cdoj cdojVar = this.b;
        Set setAv2 = fcva.av(arrayList3);
        this.d = arrayList3;
        this.a = 2;
        obj = cdojVar.g.c(setAv2, this);
        if (obj != fcylVar) {
            list = arrayList3;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            while (r6.hasNext()) {
            }
            Set<alqm> setKeySet2 = linkedHashMap2.keySet();
            List<alqm> listAf2 = fcva.af(list, setKeySet2);
            ArrayList arrayList4 = new ArrayList(fcva.p(setKeySet2, 10));
            while (r6.hasNext()) {
            }
            Set setAv3 = fcva.av(arrayList4);
            ArrayList arrayList22 = new ArrayList(fcva.p(listAf2, 10));
            while (r0.hasNext()) {
            }
            return new cdoe(setAv3, fcva.av(arrayList22));
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        cdof cdofVar = new cdof(fcxyVar, this.b, this.c);
        cdofVar.d = obj;
        return cdofVar;
    }
}
