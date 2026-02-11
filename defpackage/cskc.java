package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import j$.util.Optional;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cskc {
    public final fcsu c;
    public final fcsu d;
    public final fcsu e;
    public final fcsu f;
    public final fcsu g;
    public final fdjx h;
    public static final cczi a = cdag.c(cdag.b, "penpal_spam_detection_threshold", 2.0d);
    private static final cczi i = cdag.c(cdag.b, "penpal_job_spam_detection_threshold", 2.0d);
    private static final cczi j = cdag.c(cdag.b, "penpal_delivery_spam_detection_threshold", 2.0d);
    private static final cczi k = cdag.c(cdag.b, "penpal_scam_detection_threshold", 2.0d);
    public static final ekrg b = ekrg.c("com/google/android/apps/messaging/shared/util/spam/penpal/PenpalSpamEnforcement");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cskc(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fdjx fdjxVar) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fdjxVar.getClass();
        this.c = fcsuVar;
        this.d = fcsuVar2;
        this.e = fcsuVar3;
        this.f = fcsuVar4;
        this.g = fcsuVar5;
        this.h = fdjxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean b(ezea ezeaVar) {
        int iB = ezdz.b(ezeaVar.b);
        return iB != 0 && iB == 5;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean c(ezea ezeaVar) {
        Double d;
        int iB = ezdz.b(ezeaVar.b);
        if (iB == 0) {
            iB = 1;
        }
        int i2 = iB - 2;
        if (i2 == 2) {
            d = (Double) a.e();
        } else if (i2 == 3) {
            d = (Double) k.e();
        } else if (i2 == 4) {
            d = (Double) i.e();
        } else {
            if (i2 != 5) {
                return false;
            }
            d = (Double) j.e();
        }
        return ((double) ezeaVar.c) >= d.doubleValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ConversationIdType conversationIdType, ezgd ezgdVar, fcxy fcxyVar) throws Throwable {
        cskb cskbVar;
        if (fcxyVar instanceof cskb) {
            cskbVar = (cskb) fcxyVar;
            int i2 = cskbVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cskbVar.c = i2 - Integer.MIN_VALUE;
            } else {
                cskbVar = new cskb(this, fcxyVar);
            }
        }
        Object objD = cskbVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = cskbVar.c;
        if (i3 == 0) {
            fctl.b(objD);
            ezea ezeaVar = ezgdVar.b == 5 ? (ezea) ezgdVar.c : ezea.a;
            ezeaVar.getClass();
            if (!b(ezeaVar)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            afkc afkcVar = (afkc) ((Optional) this.f.b()).get();
            List listB = fcva.b(ezgdVar);
            cskbVar.c = 1;
            objD = afkcVar.d(conversationIdType, listB, cskbVar);
            if (objD == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objD);
        }
        if (((Boolean) objD).booleanValue()) {
            ekrw ekrwVarF = b.f();
            ekrwVarF.X(eksq.a, "BugleSpam");
            ((ekrd) ekrwVarF.h("com/google/android/apps/messaging/shared/util/spam/penpal/PenpalSpamEnforcement", "saveScamClassification", 227, "PenpalSpamEnforcement.kt")).q("Penpal classification was saved");
        } else {
            ekrw ekrwVarJ = b.j();
            ekrwVarJ.X(eksq.a, "BugleSpam");
            ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/util/spam/penpal/PenpalSpamEnforcement", "saveScamClassification", 229, "PenpalSpamEnforcement.kt")).q("Penpal classification was not saved");
        }
        return fctx.a;
    }
}
