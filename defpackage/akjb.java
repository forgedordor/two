package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversation;
import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.DefaultConversation;
import java.util.ArrayList;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class akjb implements cbzl {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/api/messaging/conversation/mls/MlsStateChangeHandler");
    public final ajvr b;
    private final aofc c;
    private final awjh d;
    private final fdjx e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public akjb(ajvr ajvrVar, aofc aofcVar, awjh awjhVar, fdjx fdjxVar) {
        ajvrVar.getClass();
        aofcVar.getClass();
        awjhVar.getClass();
        fdjxVar.getClass();
        this.b = ajvrVar;
        this.c = aofcVar;
        this.d = awjhVar;
        this.e = fdjxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r7v7, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x007e, code lost:
    
        if (defpackage.fdxs.c(r6, r0) == r1) goto L27;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(BugleConversation bugleConversation, aoer aoerVar, String str, fcxy fcxyVar) throws Throwable {
        akiw akiwVar;
        aoer aoerVar2;
        if (fcxyVar instanceof akiw) {
            akiwVar = (akiw) fcxyVar;
            int i = akiwVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                akiwVar.d = i - Integer.MIN_VALUE;
            } else {
                akiwVar = new akiw(this, fcxyVar);
            }
        }
        Object objC = akiwVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = akiwVar.d;
        if (i2 == 0) {
            fctl.b(objC);
            DefaultConversation defaultConversation = (DefaultConversation) bugleConversation;
            eiju eijuVarB = defaultConversation.f.b();
            eijuVarB.getClass();
            akiwVar.f = defaultConversation;
            akiwVar.a = aoerVar;
            akiwVar.e = str;
            akiwVar.d = 1;
            objC = fdxs.c(eijuVarB, akiwVar);
            aoerVar2 = aoerVar;
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            return fctx.a;
        }
        str = akiwVar.e;
        Object obj = akiwVar.a;
        bugleConversation = akiwVar.f;
        fctl.b(objC);
        aoerVar2 = obj;
        if (!((ajts) objC).j().e()) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleE2eeMls");
            ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/api/messaging/conversation/mls/MlsStateChangeHandler", "downgradeConversation", 110, "MlsStateChangeHandler.kt")).D("Conversation %s associated with MLS group %s is already not MLS, cannot downgrade", ((DefaultConversation) bugleConversation).a, str);
            return fctx.a;
        }
        eiju eijuVarN = this.b.N(((DefaultConversation) bugleConversation).a, cbqz.c, aoerVar2);
        akiwVar.f = null;
        akiwVar.a = null;
        akiwVar.e = null;
        akiwVar.d = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r7v6, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(ezol ezolVar, fcxy fcxyVar) {
        akix akixVar;
        ajvr ajvrVar;
        if (fcxyVar instanceof akix) {
            akixVar = (akix) fcxyVar;
            int i = akixVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                akixVar.d = i - Integer.MIN_VALUE;
            } else {
                akixVar = new akix(this, fcxyVar);
            }
        }
        Object obj = akixVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = akixVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            ajvr ajvrVar2 = this.b;
            awjh awjhVar = this.d;
            akixVar.a = ajvrVar2;
            akixVar.d = 1;
            Object objG = awjhVar.g(ezolVar, akixVar);
            if (objG != fcylVar) {
                obj = objG;
                ajvrVar = ajvrVar2;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            return obj;
        }
        Object obj2 = akixVar.a;
        fctl.b(obj);
        ajvrVar = obj2;
        eiju eijuVarI = ajvrVar.i((awjl) obj);
        akixVar.a = null;
        akixVar.d = 2;
        Object objC = fdxs.c(eijuVarI, akixVar);
        return objC == fcylVar ? fcylVar : objC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(ccpl ccplVar, fcxy fcxyVar) {
        akiy akiyVar;
        String strB;
        String str;
        boolean zF;
        if (fcxyVar instanceof akiy) {
            akiyVar = (akiy) fcxyVar;
            int i = akiyVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                akiyVar.d = i - Integer.MIN_VALUE;
            } else {
                akiyVar = new akiy(this, fcxyVar);
            }
        }
        Object objC = akiyVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = akiyVar.d;
        if (i2 == 0) {
            fctl.b(objC);
            akiyVar.a = ccplVar;
            akiyVar.d = 1;
            objC = ccplVar.c();
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            strB = akiyVar.e;
            str = (String) akiyVar.a;
            fctl.b(objC);
            objC.getClass();
            ArrayList arrayList = new ArrayList();
            for (Object obj : (Iterable) objC) {
                aoer aoerVar = (aoer) obj;
                try {
                    if (fdbq.f(aoerVar.k().b().b(), strB)) {
                        zF = true;
                    } else {
                        alqm alqmVar = (alqm) fdct.b(aoerVar.o());
                        if (!fdbq.f(alqmVar != null ? alqmVar.l() : null, str)) {
                            zF = false;
                        }
                    }
                } catch (UnsupportedOperationException unused) {
                    alqm alqmVar2 = (alqm) fdct.b(aoerVar.o());
                    zF = fdbq.f(alqmVar2 != null ? alqmVar2.l() : null, str);
                }
                if (zF) {
                    arrayList.add(obj);
                }
            }
            return fcva.P(arrayList);
        }
        ccplVar = (ccpl) akiyVar.a;
        fctl.b(objC);
        aofc aofcVar = this.c;
        String str2 = (String) objC;
        strB = ccplVar.b();
        eiju eijuVarB = aofcVar.a().b();
        eijuVarB.getClass();
        akiyVar.a = str2;
        akiyVar.e = strB;
        akiyVar.d = 2;
        Object objC2 = fdxs.c(eijuVarB, akiyVar);
        if (objC2 != fcylVar) {
            str = str2;
            objC = objC2;
            objC.getClass();
            ArrayList arrayList2 = new ArrayList();
            while (r10.hasNext()) {
            }
            return fcva.P(arrayList2);
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cbzl
    public final void d(ccep ccepVar, ccpl ccplVar, akim akimVar) {
        ccepVar.getClass();
        ccplVar.getClass();
        akimVar.getClass();
        auvw.k(this.e, null, null, new akiz(this, ccplVar, ccepVar, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cbzl
    public final void e(ccep ccepVar, ezol ezolVar, ccpl ccplVar) {
        ccepVar.getClass();
        ccplVar.getClass();
        auvw.k(this.e, null, null, new akja(this, ezolVar, ccepVar, ccplVar, null), 3);
    }
}
