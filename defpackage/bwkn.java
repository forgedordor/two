package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bwkn {
    private static final ekrg b = ekrg.c("com/google/android/apps/messaging/shared/datamodel/etouffee/impl/ScytaleCryptoWrapper");
    public final fdjx a;
    private final bwkc c;
    private final fcsu d;
    private final fcsu e;
    private final fcsu f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bwkn(bwkc bwkcVar, fcsu fcsuVar, fcsu fcsuVar2, fcyh fcyhVar, fdjx fdjxVar, fcsu fcsuVar3) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcyhVar.getClass();
        fdjxVar.getClass();
        fcsuVar3.getClass();
        this.c = bwkcVar;
        this.d = fcsuVar;
        this.e = fcsuVar2;
        this.a = fdjxVar;
        this.f = fcsuVar3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(bwkk bwkkVar, aubq aubqVar, fcxy fcxyVar) throws Throwable {
        bwkm bwkmVar;
        bvva bvvaVarA;
        bwkk bwkkVar2;
        cmph cmphVar;
        bwkk bwkkVar3;
        if (fcxyVar instanceof bwkm) {
            bwkmVar = (bwkm) fcxyVar;
            int i = bwkmVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bwkmVar.c = i - Integer.MIN_VALUE;
            } else {
                bwkmVar = new bwkm(this, fcxyVar);
            }
        }
        Object obj = bwkmVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bwkmVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            try {
                eyfr eyfrVarC = this.c.c(((bwav) bwkkVar).a, ((bwav) bwkkVar).b, ((bwav) bwkkVar).c, ((bwav) bwkkVar).d, ((bwav) bwkkVar).e, ((bwav) bwkkVar).f, ((bwav) bwkkVar).g, ((bwav) bwkkVar).h);
                eyfrVarC.getClass();
                return eyfrVarC;
            } catch (cmph e) {
                e = e;
                if (!(e.getCause() instanceof bwit)) {
                    throw e;
                }
                bwav bwavVar = (bwav) bwkkVar;
                MessageCoreData messageCoreDataX = ((baxe) this.d.b()).x(bwavVar.b);
                if (messageCoreDataX == null) {
                    throw e;
                }
                ((ains) this.f.b()).c("Bugle.Etouffee.Missing.Scytale.Retry.Count");
                fcsu fcsuVar = this.e;
                ConversationIdType conversationIdTypeA = messageCoreDataX.A();
                bvvb bvvbVar = (bvvb) fcsuVar.b();
                conversationIdTypeA.getClass();
                bvvaVarA = bvvbVar.a(aubqVar, conversationIdTypeA);
                eiju eijuVarA = bvvaVarA.a();
                bwkmVar.e = bwavVar;
                bwkmVar.d = e;
                bwkmVar.f = (bvvn) bvvaVarA;
                bwkmVar.c = 1;
                if (fdxs.c(eijuVarA, bwkmVar) != fcylVar) {
                    bwkkVar2 = bwkkVar;
                }
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cmphVar = bwkmVar.d;
                bwkkVar3 = bwkmVar.e;
                fctl.b(obj);
                if (!((Boolean) obj).booleanValue()) {
                    bwav bwavVar2 = (bwav) bwkkVar3;
                    eyfr eyfrVarC2 = this.c.c(bwavVar2.a, bwavVar2.b, bwavVar2.c, bwavVar2.d, bwavVar2.e, bwavVar2.f, bwavVar2.g, bwavVar2.h);
                    eyfrVarC2.getClass();
                    return eyfrVarC2;
                }
                ekrw ekrwVarJ = b.j();
                ekrwVarJ.X(eksq.a, "BugleE2eeEtouffee");
                ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/datamodel/etouffee/impl/ScytaleCryptoWrapper", "encryptInternal", 90, "ScytaleCryptoWrapper.kt")).q("Message encryption failed due to no available sessions.");
                ((ains) this.f.b()).c("Bugle.Etouffee.Missing.Scytale.No.Session.Count");
                throw cmphVar;
            }
            bvvaVarA = bwkmVar.f;
            cmph cmphVar2 = bwkmVar.d;
            bwkkVar2 = bwkmVar.e;
            fctl.b(obj);
            e = cmphVar2;
        }
        bvvn bvvnVar = (bvvn) bvvaVarA;
        eiju eijuVarC = auvw.c(bvvnVar.b, fcyi.a, fdjz.a, new bvve(bvvnVar, null));
        bwkmVar.e = (bwav) bwkkVar2;
        bwkmVar.d = e;
        bwkmVar.f = null;
        bwkmVar.c = 2;
        Object objC = fdxs.c(eijuVarC, bwkmVar);
        if (objC != fcylVar) {
            cmphVar = e;
            obj = objC;
            bwkkVar3 = bwkkVar2;
            if (!((Boolean) obj).booleanValue()) {
            }
        }
        return fcylVar;
    }
}
