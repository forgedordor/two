package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import j$.time.Duration;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class csks {
    public final fcsu c;
    public final fcsu d;
    public final fcsu e;
    public final fcsu f;
    public final fcsu g;
    public final fcsu h;
    public final fcsu i;
    public final fcsu j;
    public final fcsu k;
    private final fcsu m;
    private final fcsu n;
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/util/spam/reclassification/SpamReclassification");
    private static final cczi l = cdag.e(cdag.b, "spam_max_reclassification_index", 100);
    public static final cczi b = cdag.e(cdag.b, "spam_max_reclassification_latency_hours", 24);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public csks(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8, fcsu fcsuVar9, fcsu fcsuVar10, fcsu fcsuVar11) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        fcsuVar7.getClass();
        fcsuVar8.getClass();
        fcsuVar9.getClass();
        fcsuVar11.getClass();
        this.c = fcsuVar;
        this.d = fcsuVar2;
        this.e = fcsuVar3;
        this.f = fcsuVar4;
        this.m = fcsuVar5;
        this.g = fcsuVar6;
        this.h = fcsuVar7;
        this.i = fcsuVar8;
        this.j = fcsuVar9;
        this.k = fcsuVar10;
        this.n = fcsuVar11;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(cskx cskxVar, fcxy fcxyVar) throws Throwable {
        cskq cskqVar;
        Throwable th;
        eieu eieuVar;
        if (fcxyVar instanceof cskq) {
            cskqVar = (cskq) fcxyVar;
            int i = cskqVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cskqVar.c = i - Integer.MIN_VALUE;
            } else {
                cskqVar = new cskq(this, fcxyVar);
            }
        }
        Object obj = cskqVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cskqVar.c;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eieuVar = cskqVar.d;
            try {
                fctl.b(obj);
                fczl.a(eieuVar, null);
                return fctx.a;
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
        eieu eieuVarA = eiiy.a("SpamReclassification.reclassifySpam");
        try {
            MessageIdType messageIdTypeB = bary.b(cskxVar.d);
            csdl csdlVar = csdl.a;
            csdl csdlVarA = csdk.a(cskxVar.c);
            int i3 = cskxVar.e;
            cczi ccziVar = l;
            if (i3 >= ((Number) ccziVar.e()).intValue()) {
                ekrw ekrwVarJ = a.j();
                ekrwVarJ.X(eksq.a, "BugleSpam");
                ekrd ekrdVar = (ekrd) ekrwVarJ;
                ekrdVar.X(cqnc.b, messageIdTypeB);
                ekrd ekrdVar2 = (ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/util/spam/reclassification/SpamReclassification", "reclassifySpam$third_party_java_src_android_app_bugle_shared_java_com_google_android_apps_messaging_shared_util_spam_reclassification_spam_reclassification_AUTO_DEPS_ORIGINAL", 115, "SpamReclassification.kt");
                Object objE = ccziVar.e();
                objE.getClass();
                ekrdVar2.u("reclassification skipped: current index %d exceeds maximum %d", i3, ((Number) objE).intValue());
                fctx fctxVar = fctx.a;
                fczl.a(eieuVarA, null);
                return fctxVar;
            }
            Object objB = this.n.b();
            objB.getClass();
            fcyh fcyhVarA = eicg.a((fcyh) objB);
            cskr cskrVar = new cskr(null, this, messageIdTypeB, csdlVarA, i3);
            cskqVar.d = eieuVarA;
            cskqVar.c = 1;
            if (fdin.a(fcyhVarA, cskrVar, cskqVar) == fcylVar) {
                return fcylVar;
            }
            eieuVar = eieuVarA;
            fczl.a(eieuVar, null);
            return fctx.a;
        } catch (Throwable th4) {
            th = th4;
            eieuVar = eieuVarA;
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(csdl csdlVar, MessageIdType messageIdType, csdd csddVar, int i) {
        Integer num = csddVar.d;
        if (num == null) {
            return;
        }
        cskv cskvVar = (cskv) this.m.b();
        cskw cskwVar = (cskw) cskx.a.createBuilder();
        cskwVar.getClass();
        int i2 = csdlVar.n;
        cskwVar.copyOnWrite();
        cskx cskxVar = (cskx) cskwVar.instance;
        cskxVar.b |= 1;
        cskxVar.c = i2;
        String strB = messageIdType.b();
        strB.getClass();
        cskwVar.copyOnWrite();
        cskx cskxVar2 = (cskx) cskwVar.instance;
        cskxVar2.b |= 2;
        cskxVar2.d = strB;
        cskwVar.copyOnWrite();
        cskx cskxVar3 = (cskx) cskwVar.instance;
        cskxVar3.b |= 4;
        cskxVar3.e = i;
        int iIntValue = num.intValue();
        cskwVar.copyOnWrite();
        cskx cskxVar4 = (cskx) cskwVar.instance;
        cskxVar4.b |= 8;
        cskxVar4.f = iIntValue;
        evsn evsnVarBuild = cskwVar.build();
        evsnVarBuild.getClass();
        int iIntValue2 = num.intValue();
        caxr caxrVar = new caxr();
        caxrVar.c = Duration.ofSeconds(iIntValue2);
        ((cazj) cskvVar.a.b()).g(cbcu.g("spam_reclassification_handler", (cskx) evsnVarBuild, caxrVar.a()));
    }
}
