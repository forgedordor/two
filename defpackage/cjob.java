package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.recipient.Recipient;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import java.util.concurrent.Callable;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cjob implements bayf, baxy, baxx {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/rcs/participant/ConversationDraftingUpdater");
    public final fcsu b;
    public final fcsu c;
    public final fcsu d;
    public final fcsu e;
    public final fcsu f;
    public final fcsu g;
    public final fdjx h;
    public final cjoh i;
    public final aqnx j;
    public final cjoi k;
    private final fdjx l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cjob(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fdjx fdjxVar, fdjx fdjxVar2, cjoh cjohVar, cjoi cjoiVar, aqnx aqnxVar) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        fdjxVar.getClass();
        fdjxVar2.getClass();
        this.b = fcsuVar;
        this.c = fcsuVar2;
        this.d = fcsuVar3;
        this.e = fcsuVar4;
        this.f = fcsuVar5;
        this.g = fcsuVar6;
        this.h = fdjxVar;
        this.l = fdjxVar2;
        this.i = cjohVar;
        this.k = cjoiVar;
        this.j = aqnxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean f(bojh bojhVar) {
        return bvdi.c(bojhVar.k()) && !bojhVar.an();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void h(ConversationIdType conversationIdType, Recipient recipient) {
        auvw.m(this.h, null, new cjoa(this, conversationIdType, recipient, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.baxx
    public final void a(axcm axcmVar, ConversationIdType conversationIdType, awjl awjlVar) {
        auvw.c(this.l, fcyi.a, fdjz.a, new cjnx(this, axcmVar, conversationIdType, awjlVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.baxy
    public final void b(ConversationIdType conversationIdType, Recipient recipient) {
        h(conversationIdType, recipient);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bayf
    public final void c(ConversationIdType conversationIdType, Recipient recipient) {
        conversationIdType.getClass();
        h(conversationIdType, recipient);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(final ConversationIdType conversationIdType, fcxy fcxyVar) throws Throwable {
        cjnu cjnuVar;
        if (fcxyVar instanceof cjnu) {
            cjnuVar = (cjnu) fcxyVar;
            int i = cjnuVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cjnuVar.c = i - Integer.MIN_VALUE;
            } else {
                cjnuVar = new cjnu(this, fcxyVar);
            }
        }
        Object objC = cjnuVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cjnuVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            final cteb ctebVar = (cteb) this.c.b();
            eiju eijuVarG = eijx.g(new Callable() { // from class: ctea
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return Boolean.valueOf(ctebVar.c(conversationIdType, 11));
                }
            }, ctebVar.c);
            eijuVarG.getClass();
            cjnuVar.c = 1;
            objC = fdxs.c(eijuVarG, cjnuVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(bojh bojhVar, Recipient recipient, fcxy fcxyVar) {
        cjnv cjnvVar;
        Object obj;
        boolean z;
        if (fcxyVar instanceof cjnv) {
            cjnvVar = (cjnv) fcxyVar;
            int i = cjnvVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cjnvVar.d = i - Integer.MIN_VALUE;
            } else {
                cjnvVar = new cjnv(this, fcxyVar);
            }
        }
        Object objC = cjnvVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = cjnvVar.d;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarB = recipient.E(2).b();
            eijuVarB.getClass();
            cjnvVar.a = bojhVar;
            cjnvVar.d = 1;
            objC = fdxs.c(eijuVarB, cjnvVar);
            obj = bojhVar;
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = cjnvVar.a;
            fctl.b(objC);
            obj = obj2;
        }
        if (((anyy) objC).q()) {
            bojh bojhVar2 = (bojh) obj;
            z = bojhVar2.r() == 0 && f(bojhVar2);
        }
        return Boolean.valueOf(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(ConversationIdType conversationIdType, awjl awjlVar, fcxy fcxyVar) throws Throwable {
        cjnw cjnwVar;
        if (fcxyVar instanceof cjnw) {
            cjnwVar = (cjnw) fcxyVar;
            int i = cjnwVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cjnwVar.c = i - Integer.MIN_VALUE;
            } else {
                cjnwVar = new cjnw(this, fcxyVar);
            }
        }
        Object obj = cjnwVar.a;
        Object obj2 = fcyl.a;
        int i2 = cjnwVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            cjnwVar.d = conversationIdType;
            cjnwVar.e = awjlVar;
            cjnwVar.c = 1;
            if (d(conversationIdType, cjnwVar) == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            awjlVar = cjnwVar.e;
            conversationIdType = cjnwVar.d;
            fctl.b(obj);
        }
        auvw.m(this.h, null, new cjny(this, conversationIdType, awjlVar, null), 3);
        return fctx.a;
    }
}
