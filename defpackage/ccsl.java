package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class ccsl extends fcyz implements fdat {
    int a;
    final /* synthetic */ MessageCoreData b;
    final /* synthetic */ ccsm c;
    final /* synthetic */ auhk d;
    final /* synthetic */ asrg e;
    final /* synthetic */ aufx f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ccsl(MessageCoreData messageCoreData, ccsm ccsmVar, auhk auhkVar, asrg asrgVar, aufx aufxVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = messageCoreData;
        this.c = ccsmVar;
        this.d = auhkVar;
        this.e = asrgVar;
        this.f = aufxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ccsl) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't wrap try/catch for region: R(7:0|2|(1:(6:46|5|6|27|32|33)(3:40|9|10))(2:13|(2:15|16)(8:17|48|18|19|42|20|(1:22)|26))|23|44|24|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0083, code lost:
    
        if (r11 == r0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0089, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x008a, code lost:
    
        r11 = r0;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ccsl ccslVar;
        chwo chwoVarE;
        ccsn ccsnVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            MessageCoreData messageCoreData = this.b;
            basd basdVarF = messageCoreData.F();
            Optional optionalAg = messageCoreData.ag();
            optionalAg.getClass();
            aubq aubqVar = (aubq) fdct.b(optionalAg);
            if (aubqVar == null) {
                basdVarF.getClass();
                return ccsm.d(basdVarF, this.d, false, "Failed to send message receipt due to missing self identity");
            }
            ConversationIdType conversationIdTypeA = messageCoreData.A();
            try {
                ccso ccsoVar = this.c.c;
                basdVarF.getClass();
                conversationIdTypeA.getClass();
                asrg asrgVar = this.e;
                auhk auhkVar = this.d;
                this.a = 1;
                ccslVar = this;
                try {
                    obj = ccsoVar.b(basdVarF, aubqVar, conversationIdTypeA, asrgVar, auhkVar, ccslVar);
                    if (obj == fcylVar) {
                    }
                    return fcylVar;
                } catch (ccsn e) {
                    e = e;
                    ccsnVar = e;
                    basd basdVarF2 = ccslVar.b.F();
                    basdVarF2.getClass();
                    return ccsm.e(basdVarF2, ccslVar.d, false, "Failed to send message receipt due to missing signature", ccsnVar);
                }
            } catch (ccsn e2) {
                e = e2;
                ccslVar = this;
                ccsnVar = e;
                basd basdVarF22 = ccslVar.b.F();
                basdVarF22.getClass();
                return ccsm.e(basdVarF22, ccslVar.d, false, "Failed to send message receipt due to missing signature", ccsnVar);
            }
        }
        if (i != 1) {
            try {
                fctl.b(obj);
                ccslVar = this;
                chwoVarE = (chwo) obj;
            } catch (fbtf e3) {
                fbtf fbtfVar = e3;
                ccslVar = this;
                basd basdVarF3 = ccslVar.b.F();
                basdVarF3.getClass();
                chwoVarE = ccsm.e(basdVarF3, ccslVar.d, false, "Failed to send message receipt due to a StatusRuntimeException", fbtfVar);
                chwoVarE.getClass();
                return chwoVarE;
            }
            chwoVarE.getClass();
            return chwoVarE;
        }
        try {
            fctl.b(obj);
            ccslVar = this;
        } catch (ccsn e4) {
            ccsnVar = e4;
            ccslVar = this;
            basd basdVarF222 = ccslVar.b.F();
            basdVarF222.getClass();
            return ccsm.e(basdVarF222, ccslVar.d, false, "Failed to send message receipt due to missing signature", ccsnVar);
        }
        final eyga eygaVar = (eyga) obj;
        ccsm ccsmVar = ccslVar.c;
        eiju eijuVarH = ccsmVar.a.h(ccslVar.b, ccslVar.e, ccslVar.d, ccsmVar.b, new ejvr() { // from class: ccsk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj2) {
                return eygaVar;
            }
        }, ccslVar.f);
        eijuVarH.getClass();
        ccslVar.a = 2;
        obj = fdxs.c(eijuVarH, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new ccsl(this.b, this.c, this.d, this.e, this.f, fcxyVar);
    }
}
