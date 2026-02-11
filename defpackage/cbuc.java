package defpackage;

import com.google.android.rcs.client.messaging.data.MessageReceipt;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cbuc implements cbtz {
    private static final ekrg b = ekrg.c("com/google/android/apps/messaging/shared/e2ee/incoming/imdn/IncomingImdnXmlProcessor");
    public final dflp a;
    private final atak c;
    private final Map d;
    private final cbqh e;
    private final fctc f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cbuc(atak atakVar, Map map, cbqh cbqhVar, apwn apwnVar, dflp dflpVar) {
        atakVar.getClass();
        cbqhVar.getClass();
        apwnVar.getClass();
        dflpVar.getClass();
        this.c = atakVar;
        this.d = map;
        this.e = cbqhVar;
        this.a = dflpVar;
        this.f = fctd.a(new fdae() { // from class: cbua
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return new efnk(this.a.a);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cbtz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(atys atysVar, fcxy fcxyVar) throws Throwable {
        cbub cbubVar;
        if (fcxyVar instanceof cbub) {
            cbubVar = (cbub) fcxyVar;
            int i = cbubVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cbubVar.c = i - Integer.MIN_VALUE;
            } else {
                cbubVar = new cbub(this, fcxyVar);
            }
        }
        Object objA = cbubVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cbubVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            efnd efndVar = (efnd) this.c.fH().fM(atysVar.e());
            if (efndVar == null) {
                ekrw ekrwVarJ = b.j();
                ekrwVarJ.X(eksq.a, "BugleE2ee");
                ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/e2ee/incoming/imdn/IncomingImdnXmlProcessor", "process", 48, "IncomingImdnXmlProcessor.kt")).q("Failed to convert chat message content for IMDN");
                return atav.FAIL_NO_RETRY;
            }
            if (!efndVar.a().g(efne.d)) {
                ekrw ekrwVarH = b.h();
                ekrwVarH.X(eksq.a, "BugleE2ee");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/e2ee/incoming/imdn/IncomingImdnXmlProcessor", "process", 53, "IncomingImdnXmlProcessor.kt")).q("Incoming message is not a message receipt.");
                return atav.FAIL_NO_RETRY;
            }
            aufh aufhVar = ((atuy) atysVar).a;
            try {
                MessageReceipt messageReceiptA = ((efnk) this.f.a()).a(efndVar);
                cbud cbudVar = (cbud) this.d.get(new Long(1L));
                if (cbudVar != null) {
                    cbubVar.c = 1;
                    objA = cbudVar.a(atysVar, messageReceiptA, cbubVar);
                    if (objA == fcylVar) {
                        return fcylVar;
                    }
                }
                atav atavVar = atav.FAIL_NO_RETRY;
                ekrw ekrwVarI = b.i();
                ekrwVarI.X(eksq.a, "BugleE2ee");
                ((ekrd) ekrwVarI.h("com/google/android/apps/messaging/shared/e2ee/incoming/imdn/IncomingImdnXmlProcessor", "process", 84, "IncomingImdnXmlProcessor.kt")).q("No IMDN processor is found. Processing failed.");
                return atavVar;
            } catch (efoc e) {
                basd basdVarA = basd.a(aufhVar.j);
                ekrw ekrwVarJ2 = b.j();
                ekrwVarJ2.X(eksq.a, "BugleE2ee");
                ekrd ekrdVar = (ekrd) ekrwVarJ2;
                ekrdVar.X(cqnc.f, basdVarA);
                ((ekrd) ekrdVar.g(e).h("com/google/android/apps/messaging/shared/e2ee/incoming/imdn/IncomingImdnXmlProcessor", "process", 67, "IncomingImdnXmlProcessor.kt")).q("Failed to deserialize contents of a message receipt.");
                this.e.c(basdVarA, basd.a, 4, 24, 27);
                return atav.FAIL_NO_RETRY;
            }
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fctl.b(objA);
        atav atavVar2 = (atav) objA;
        if (atavVar2 != null) {
            return atavVar2;
        }
        atav atavVar3 = atav.FAIL_NO_RETRY;
        ekrw ekrwVarI2 = b.i();
        ekrwVarI2.X(eksq.a, "BugleE2ee");
        ((ekrd) ekrwVarI2.h("com/google/android/apps/messaging/shared/e2ee/incoming/imdn/IncomingImdnXmlProcessor", "process", 84, "IncomingImdnXmlProcessor.kt")).q("No IMDN processor is found. Processing failed.");
        return atavVar3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cbtz
    public final boolean b() {
        return true;
    }
}
