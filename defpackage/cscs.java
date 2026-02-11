package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cscs {
    public final fcsu a;
    public final fcsu b;
    public final fcsu c;
    public final fcsu d;
    public final fcsu e;
    public final fcsu f;
    public final fcsu g;
    public final fcsu h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cscs(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        fcsuVar7.getClass();
        fcsuVar8.getClass();
        this.a = fcsuVar;
        this.b = fcsuVar2;
        this.c = fcsuVar3;
        this.d = fcsuVar4;
        this.e = fcsuVar5;
        this.f = fcsuVar6;
        this.g = fcsuVar7;
        this.h = fcsuVar8;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(MessageCoreData messageCoreData, Integer num, cskl csklVar, fcxy fcxyVar) {
        csci csciVar;
        Throwable th;
        eieu eieuVar;
        if (fcxyVar instanceof csci) {
            csciVar = (csci) fcxyVar;
            int i = csciVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                csciVar.c = i - Integer.MIN_VALUE;
            } else {
                csciVar = new csci(this, fcxyVar);
            }
        }
        Object obj = csciVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = csciVar.c;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eieuVar = csciVar.d;
            try {
                fctl.b(obj);
                fczl.a(eieuVar, null);
                return obj;
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    fczl.a(eieuVar, th);
                    throw th3;
                }
            }
        }
        fctl.b(obj);
        eieu eieuVarH = eiiy.h("IncomingMessageSpamCheckParamsFactory.createParams");
        try {
            Object objB = this.h.b();
            objB.getClass();
            fcyh fcyhVarA = eicg.a((fcyh) objB);
            cscm cscmVar = new cscm(null, messageCoreData, this, num, csklVar);
            csciVar.d = eieuVarH;
            csciVar.c = 1;
            Object objA = fdin.a(fcyhVarA, cscmVar, csciVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
            obj = objA;
            eieuVar = eieuVarH;
            fczl.a(eieuVar, null);
            return obj;
        } catch (Throwable th4) {
            th = th4;
            eieuVar = eieuVarH;
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(MessageIdType messageIdType, fcxy fcxyVar) throws Throwable {
        cscl csclVar;
        Throwable th;
        eieu eieuVar;
        if (fcxyVar instanceof cscl) {
            csclVar = (cscl) fcxyVar;
            int i = csclVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                csclVar.c = i - Integer.MIN_VALUE;
            } else {
                csclVar = new cscl(this, fcxyVar);
            }
        }
        Object obj = csclVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = csclVar.c;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eieuVar = csclVar.d;
            try {
                fctl.b(obj);
                fczl.a(eieuVar, null);
                return obj;
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    fczl.a(eieuVar, th);
                    throw th3;
                }
            }
        }
        fctl.b(obj);
        eieu eieuVarH = eiiy.h("IncomingMessageSpamCheckParamsFactory.createParams-messageId");
        try {
            Object objB = this.h.b();
            objB.getClass();
            fcyh fcyhVarA = eicg.a((fcyh) objB);
            cscq cscqVar = new cscq(null, this, messageIdType);
            csclVar.d = eieuVarH;
            csclVar.c = 1;
            Object objA = fdin.a(fcyhVarA, cscqVar, csclVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
            obj = objA;
            eieuVar = eieuVarH;
            fczl.a(eieuVar, null);
            return obj;
        } catch (Throwable th4) {
            th = th4;
            eieuVar = eieuVarH;
            throw th;
        }
    }
}
