package defpackage;

import android.net.Uri;
import com.google.android.apps.messaging.shared.api.messaging.Conversation;
import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.api.messaging.recipient.DefaultRecipient;
import com.google.android.apps.messaging.shared.api.messaging.recipient.Recipient;
import j$.util.Optional;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ctxr implements ctxf {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/startchat/starter/ChatStarterImpl");
    public final fcyh b;
    public final fcsu c;
    public final fcsu d;
    public final fcsu e;
    public final ctxw f;
    public final asdt g;
    public final ardj h;
    public final ards i;
    public final ctuu j;
    public final apvx k;
    public final cogw l;
    public final ctxu m;
    private final fcsu n;
    private final fcsu o;
    private final fcsu p;
    private final feav q;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ctxr(fcyh fcyhVar, ctxu ctxuVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, ctxw ctxwVar, asdt asdtVar, ardj ardjVar, ards ardsVar, ctuu ctuuVar, apvx apvxVar, cogw cogwVar) {
        fcyhVar.getClass();
        ctxuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        fcsuVar7.getClass();
        ardjVar.getClass();
        ctuuVar.getClass();
        cogwVar.getClass();
        this.b = fcyhVar;
        this.m = ctxuVar;
        this.n = fcsuVar;
        this.c = fcsuVar2;
        this.d = fcsuVar3;
        this.o = fcsuVar5;
        this.p = fcsuVar6;
        this.e = fcsuVar7;
        this.f = ctxwVar;
        this.g = asdtVar;
        this.h = ardjVar;
        this.i = ardsVar;
        this.j = ctuuVar;
        this.k = apvxVar;
        this.l = cogwVar;
        this.q = new feaz();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ctxf
    public final Object a(alqm alqmVar, aoer aoerVar, fcxy fcxyVar) throws Throwable {
        Object objG = g(new ctxj(this, alqmVar, aoerVar, null), fcxyVar);
        return objG == fcyl.a ? objG : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ctxf
    public final Object b(List list, aoer aoerVar, String str, Uri uri, fcxy fcxyVar) throws Throwable {
        Object objG = g(new ctxm(this, list, aoerVar, str, uri, null), fcxyVar);
        return objG == fcyl.a ? objG : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ctxf
    public final void c(ConversationId conversationId) {
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "BugleContacts");
        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/startchat/starter/ChatStarterImpl", "openChat", 102, "ChatStarterImpl.kt")).q("Opening the conversation");
        fcsu fcsuVar = this.d;
        ((dzuc) fcsuVar.b()).e(ajfo.n);
        ((dzuc) fcsuVar.b()).e(cqjd.n);
        h(conversationId);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v16, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r2v19, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r7v9, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r8v3, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0072, code lost:
    
        if (r11 != r1) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00ab, code lost:
    
        if (r11 == r1) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x013a, code lost:
    
        if (r11 != r1) goto L51;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00ab -> B:30:0x00af). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(List list, fcxy fcxyVar) throws Throwable {
        ctxh ctxhVar;
        List list2;
        List list3;
        ArrayList arrayList;
        Iterator it;
        if (fcxyVar instanceof ctxh) {
            ctxhVar = (ctxh) fcxyVar;
            int i = ctxhVar.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                ctxhVar.g = i - Integer.MIN_VALUE;
            } else {
                ctxhVar = new ctxh(this, fcxyVar);
            }
        }
        Object objC = ctxhVar.e;
        fcyl fcylVar = fcyl.a;
        int i2 = ctxhVar.g;
        boolean z = false;
        if (i2 == 0) {
            fctl.b(objC);
            if (list.size() < 2) {
                return false;
            }
            eiju eijuVarB = ((aofc) this.p.b()).a().b();
            eijuVarB.getClass();
            ctxhVar.a = list;
            ctxhVar.g = 1;
            objC = fdxs.c(eijuVarB, ctxhVar);
            list2 = list;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    fctl.b(objC);
                    ctxg.b((List) objC);
                    Iterable<anyy> iterable = (Iterable) objC;
                    if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
                        z = true;
                    } else {
                        for (anyy anyyVar : iterable) {
                            if (!anyyVar.q() || !anyyVar.r()) {
                                break;
                            }
                        }
                        z = true;
                    }
                    return Boolean.valueOf(z);
                }
                Object next = ctxhVar.d;
                Object obj = ctxhVar.c;
                Object obj2 = ctxhVar.b;
                Object obj3 = ctxhVar.a;
                fctl.b(objC);
                Iterator it2 = obj;
                ArrayList arrayList2 = obj2;
                List list4 = obj3;
                it = it2;
                arrayList = arrayList2;
                list3 = list4;
                if (((aoio) objC).a()) {
                    arrayList2.add(next);
                    it = it2;
                    arrayList = arrayList2;
                    list3 = list4;
                }
                if (it.hasNext()) {
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        alqm alqmVar = (alqm) fdct.b(((aoer) it3.next()).o());
                        if (alqmVar != null) {
                            arrayList3.add(alqmVar);
                        }
                    }
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj4 : list3) {
                        if (!arrayList3.contains(((DefaultRecipient) ((ctxe) obj4).a).c)) {
                            arrayList4.add(obj4);
                        }
                    }
                    ArrayList arrayList5 = new ArrayList(fcva.p(arrayList4, 10));
                    Iterator it4 = arrayList4.iterator();
                    while (it4.hasNext()) {
                        arrayList5.add(auvw.e(((ctxe) it4.next()).b));
                    }
                    ctxhVar.a = null;
                    ctxhVar.b = null;
                    ctxhVar.c = null;
                    ctxhVar.d = null;
                    ctxhVar.g = 3;
                    objC = fdii.a(arrayList5, ctxhVar);
                } else {
                    next = it.next();
                    eiju eijuVarB2 = ((aoer) next).f().b();
                    eijuVarB2.getClass();
                    ctxhVar.a = list3;
                    ctxhVar.b = arrayList;
                    ctxhVar.c = it;
                    ctxhVar.d = next;
                    ctxhVar.g = 2;
                    objC = fdxs.c(eijuVarB2, ctxhVar);
                    it2 = it;
                    arrayList2 = arrayList;
                    list4 = list3;
                }
                return fcylVar;
            }
            Object obj5 = ctxhVar.a;
            fctl.b(objC);
            list2 = obj5;
        }
        objC.getClass();
        list3 = list2;
        arrayList = new ArrayList();
        it = ((Iterable) objC).iterator();
        if (it.hasNext()) {
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(alqm alqmVar, aoer aoerVar, fcxy fcxyVar) throws Throwable {
        ctxi ctxiVar;
        if (fcxyVar instanceof ctxi) {
            ctxiVar = (ctxi) fcxyVar;
            int i = ctxiVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ctxiVar.c = i - Integer.MIN_VALUE;
            } else {
                ctxiVar = new ctxi(this, fcxyVar);
            }
        }
        Object obj = ctxiVar.a;
        Object obj2 = fcyl.a;
        int i2 = ctxiVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            if (!alqmVar.z()) {
                return false;
            }
            Recipient recipientH = ((anty) this.o.b()).h(alqmVar);
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleContacts");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/startchat/starter/ChatStarterImpl", "mayStartPenpalBotChat", 336, "ChatStarterImpl.kt")).q("Starting a 1-1 Penpal bot conversation");
            ekgb ekgbVarR = ekgb.r(recipientH);
            ekgbVarR.getClass();
            ctxiVar.c = 1;
            if (f(ekgbVarR, aoerVar, ctxiVar) == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(ekgb ekgbVar, aoer aoerVar, fcxy fcxyVar) throws Throwable {
        ctxp ctxpVar;
        Throwable th;
        eieu eieuVar;
        boolean z;
        if (fcxyVar instanceof ctxp) {
            ctxpVar = (ctxp) fcxyVar;
            int i = ctxpVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ctxpVar.d = i - Integer.MIN_VALUE;
            } else {
                ctxpVar = new ctxp(this, fcxyVar);
            }
        }
        Object obj = ctxpVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = ctxpVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            boolean zA = ((Recipient) ekgbVar.get(0)).g().A();
            eieu eieuVarH = eiiy.h("ChatStarterImpl.getOrCreateConversation");
            try {
                ekrw ekrwVarH = a.h();
                ekrwVarH.X(eksq.a, "BugleContacts");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/startchat/starter/ChatStarterImpl", "startOneToOneChat", 302, "ChatStarterImpl.kt")).t("Opening conversation (creating if doesn't exist), RBM: %s", Boolean.valueOf(zA));
                eiju eijuVarO = ((ajln) this.c.b()).o(Optional.ofNullable(aoerVar), ekgbVar, null);
                eijuVarO.getClass();
                ctxpVar.e = eieuVarH;
                ctxpVar.a = zA;
                ctxpVar.d = 1;
                Object objC = fdxs.c(eijuVarO, ctxpVar);
                if (objC == fcylVar) {
                    return fcylVar;
                }
                obj = objC;
                z = zA;
                eieuVar = eieuVarH;
            } catch (Throwable th2) {
                th = th2;
                eieuVar = eieuVarH;
                throw th;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = ctxpVar.a;
            eieuVar = ctxpVar.e;
            try {
                fctl.b(obj);
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    fczl.a(eieuVar, th);
                    throw th4;
                }
            }
        }
        Conversation conversation = (Conversation) obj;
        fczl.a(eieuVar, null);
        ekrg ekrgVar = a;
        ekrw ekrwVarH2 = ekrgVar.h();
        ekrz ekrzVar = eksq.a;
        ekrwVarH2.X(ekrzVar, "BugleContacts");
        ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/startchat/starter/ChatStarterImpl", "startOneToOneChat", 312, "ChatStarterImpl.kt")).E("Navigating to conversation: %s, RBM: %s", conversation.d(), z);
        if (!((afzc) this.n.b()).j(new agbq(new agbs(conversation.d(), !z, true, 2, null, z, false, 738)))) {
            ekrw ekrwVarJ = ekrgVar.j();
            ekrwVarJ.X(ekrzVar, "BugleContacts");
            ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/startchat/starter/ChatStarterImpl", "startOneToOneChat", 323, "ChatStarterImpl.kt")).t("Failed to navigate to conversation: %s", conversation.d());
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(fdap fdapVar, fcxy fcxyVar) throws Throwable {
        ctxq ctxqVar;
        if (fcxyVar instanceof ctxq) {
            ctxqVar = (ctxq) fcxyVar;
            int i = ctxqVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ctxqVar.c = i - Integer.MIN_VALUE;
            } else {
                ctxqVar = new ctxq(this, fcxyVar);
            }
        }
        Object obj = ctxqVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ctxqVar.c;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                if (!this.q.c()) {
                    ekrw ekrwVarE = a.e();
                    ekrwVarE.X(eksq.a, "BugleContacts");
                    ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/startchat/starter/ChatStarterImpl", "tryWithLock", 349, "ChatStarterImpl.kt")).q("Failed to acquire lock for start chat");
                    return fctx.a;
                }
                ctxqVar.c = 1;
                if (fdapVar.invoke(ctxqVar) == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj);
            }
            return fctx.a;
        } finally {
            this.q.d();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h(ConversationId conversationId) {
        ekrg ekrgVar = a;
        ekrw ekrwVarH = ekrgVar.h();
        ekrz ekrzVar = eksq.a;
        ekrwVarH.X(ekrzVar, "BugleContacts");
        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/startchat/starter/ChatStarterImpl", "navigateToConversation", 274, "ChatStarterImpl.kt")).t("Navigating to conversation: %s", conversationId);
        if (((afzc) this.n.b()).j(new agbq(new agbs(conversationId, true, false, 2, null, false, false, 994)))) {
            return;
        }
        ekrw ekrwVarJ = ekrgVar.j();
        ekrwVarJ.X(ekrzVar, "BugleContacts");
        ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/startchat/starter/ChatStarterImpl", "navigateToConversation", 290, "ChatStarterImpl.kt")).t("Failed to navigate to conversation: %s", conversationId);
    }
}
