package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import java.util.concurrent.TimeUnit;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class csie implements cscu, cscy {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/util/spam/hades/MoiraiOnDeviceSpamProtection");
    public final fcsu b;
    public final fcsu c;
    private final fcsu d;
    private final fcsu e;
    private final fcyh f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public csie(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcyh fcyhVar) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcyhVar.getClass();
        this.b = fcsuVar;
        this.c = fcsuVar2;
        this.d = fcsuVar3;
        this.e = fcsuVar4;
        this.f = fcyhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Object j(csch cschVar, sck sckVar, fcxy fcxyVar) {
        return fdin.a(eicg.a(this.f), new csid(null, this, cschVar, sckVar), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cscu
    public final csdl a() {
        return csdl.h;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cscu
    public final eieu b() {
        return eiiy.a("MoiraiOnDeviceSpamProtection.classify");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cscu
    public final /* synthetic */ eieu c() {
        return csct.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cscu
    public final Object d(csch cschVar, fcxy fcxyVar) {
        return j(cschVar, null, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cscu
    public final /* synthetic */ Object e(csch cschVar, int i, fcxy fcxyVar) {
        return csct.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cscu
    public final /* synthetic */ boolean f() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cscy
    public final eieu g() {
        return eiiy.a("MoiraiOnDeviceSpamProtection.reinforceClassification");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cscy
    public final Object h(csch cschVar, csdb csdbVar, fcxy fcxyVar) {
        sck sckVar = csdbVar.a;
        return sckVar == null ? csdc.a() : j(cschVar, sckVar, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(csch cschVar, fcxy fcxyVar) {
        csic csicVar;
        int i;
        if (fcxyVar instanceof csic) {
            csicVar = (csic) fcxyVar;
            int i2 = csicVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                csicVar.c = i2 - Integer.MIN_VALUE;
            } else {
                csicVar = new csic(this, fcxyVar);
            }
        }
        Object objC = csicVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = csicVar.c;
        if (i3 == 0) {
            fctl.b(objC);
            fdkf fdkfVar = cschVar.b;
            csicVar.d = cschVar;
            csicVar.c = 1;
            objC = fdkfVar.c(csicVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cschVar = csicVar.d;
            fctl.b(objC);
        }
        csef csefVar = (csef) objC;
        scb scbVar = (scb) scg.a.createBuilder();
        scbVar.getClass();
        if (csefVar != null) {
            scbVar.copyOnWrite();
            scg scgVar = (scg) scbVar.instance;
            scgVar.b |= 16;
            scgVar.g = csefVar.g;
        }
        int iB = baxe.b(cschVar.j, cschVar.o);
        scbVar.copyOnWrite();
        scg scgVar2 = (scg) scbVar.instance;
        scgVar2.b |= 8;
        scgVar2.f = iB;
        bakt baktVar = (bakt) this.d.b();
        cspj cspjVar = cschVar.r;
        ConversationIdType conversationIdType = cspjVar.e;
        bojh bojhVarR = baktVar.r(conversationIdType);
        MessageCoreData messageCoreDataF = ((baxe) this.e.b()).f(conversationIdType);
        int i4 = cspjVar.g;
        if (i4 == 0 || i4 == 1) {
            i = 2;
        } else {
            i = 3;
            if (i4 != 3) {
                throw new IllegalArgumentException(a.g(i4, "Unexpected protocol has no mapping: "));
            }
        }
        scbVar.copyOnWrite();
        scg scgVar3 = (scg) scbVar.instance;
        scgVar3.c = i - 1;
        scgVar3.b |= 1;
        if (bojhVarR != null) {
            if (bvdi.b(bojhVarR.k())) {
                scbVar.copyOnWrite();
                scg scgVar4 = (scg) scbVar.instance;
                scgVar4.d = 2;
                scgVar4.b |= 2;
                if (bojhVarR.Y() != null) {
                    String strY = bojhVarR.Y();
                    strY.getClass();
                    scbVar.copyOnWrite();
                    scg scgVar5 = (scg) scbVar.instance;
                    scgVar5.b |= 4;
                    scgVar5.e = strY;
                }
            } else {
                scbVar.copyOnWrite();
                scg scgVar6 = (scg) scbVar.instance;
                scgVar6.d = 1;
                scgVar6.b |= 2;
            }
        }
        if (messageCoreDataF != null) {
            sbv sbvVar = (sbv) sbw.a.createBuilder();
            int nanos = (int) TimeUnit.MILLISECONDS.toNanos(messageCoreDataF.o());
            sbvVar.copyOnWrite();
            sbw sbwVar = (sbw) sbvVar.instance;
            sbwVar.b = 2 | sbwVar.b;
            sbwVar.d = nanos;
            evsn evsnVarBuild = sbvVar.build();
            evsnVarBuild.getClass();
            scbVar.copyOnWrite();
            scg scgVar7 = (scg) scbVar.instance;
            scgVar7.h = (sbw) evsnVarBuild;
            scgVar7.b |= 32;
        }
        evsn evsnVarBuild2 = scbVar.build();
        evsnVarBuild2.getClass();
        return evsnVarBuild2;
    }
}
