package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.Conversation;
import j$.util.Optional;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class asoq {
    public static final egyj a = new egyb("RbmDeepLinkingMetadata");
    public static final eksp b = eksp.c("BugleRbmDeepLinking");
    public final fdjx c;
    public final fcsu d;
    public final fcsu e;
    public final fcsu f;
    public final fcsu g;
    public final fcsu h;
    public final fcsu i;
    public final fcsu j;
    public final fcsu k;
    public final awhr l;
    public final ConcurrentMap m;
    private final fcsu n;
    private final fcsu o;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public asoq(fdjx fdjxVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8, fcsu fcsuVar9, fcsu fcsuVar10, awhr awhrVar) {
        fdjxVar.getClass();
        fcsuVar.getClass();
        fcsuVar6.getClass();
        fcsuVar7.getClass();
        fcsuVar8.getClass();
        fcsuVar10.getClass();
        awhrVar.getClass();
        this.c = fdjxVar;
        this.d = fcsuVar;
        this.e = fcsuVar2;
        this.n = fcsuVar3;
        this.o = fcsuVar4;
        this.f = fcsuVar5;
        this.g = fcsuVar6;
        this.h = fcsuVar7;
        this.i = fcsuVar8;
        this.j = fcsuVar9;
        this.k = fcsuVar10;
        this.l = awhrVar;
        this.m = new ConcurrentHashMap();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ekgb ekgbVar, fcxy fcxyVar) throws Throwable {
        asoo asooVar;
        Throwable th;
        eieu eieuVar;
        if (fcxyVar instanceof asoo) {
            asooVar = (asoo) fcxyVar;
            int i = asooVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                asooVar.c = i - Integer.MIN_VALUE;
            } else {
                asooVar = new asoo(this, fcxyVar);
            }
        }
        Object obj = asooVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = asooVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            eieu eieuVarH = eiiy.h("RbmBusinessInfoMetadataDataService.getOrCreateConversation");
            try {
                eiju eijuVarM = ((ajln) this.o.b()).m(ekgbVar, null);
                eijuVarM.getClass();
                asooVar.d = eieuVarH;
                asooVar.c = 1;
                Object objC = fdxs.c(eijuVarM, asooVar);
                if (objC == fcylVar) {
                    return fcylVar;
                }
                obj = objC;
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
            eieuVar = asooVar.d;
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
        conversation.getClass();
        return conversation;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        asop asopVar;
        if (fcxyVar instanceof asop) {
            asopVar = (asop) fcxyVar;
            int i = asopVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                asopVar.c = i - Integer.MIN_VALUE;
            } else {
                asopVar = new asop(this, fcxyVar);
            }
        }
        Object objC = asopVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = asopVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarF = ((aofc) this.n.b()).f();
            asopVar.c = 1;
            objC = fdxs.c(eijuVarF, asopVar);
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
        return fdct.b((Optional) objC);
    }
}
