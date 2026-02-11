package defpackage;

import j$.util.Optional;
import java.nio.charset.StandardCharsets;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cjpa implements cdbr {
    public static final /* synthetic */ int b = 0;
    private final ains d;
    private final Optional e;
    private final cdei f;
    private final cddi g;
    private final fcsu h;
    private final fcsu i;
    private final fcsu j;
    private static final ekrg c = ekrg.c("com/google/android/apps/messaging/shared/rcs/performance/PrewarmTickleHandler");
    static final cczv a = cdag.h(cdag.b, "open_bind_after_prewarm", true);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cjpa(ains ainsVar, Optional optional, cdei cdeiVar, cddi cddiVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3) {
        this.d = ainsVar;
        this.e = optional;
        this.f = cdeiVar;
        this.g = cddiVar;
        this.h = fcsuVar;
        this.i = fcsuVar2;
        this.j = fcsuVar3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cdbr
    public final int a(esju esjuVar) {
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:26:0x013c A[Catch: all -> 0x0273, TryCatch #0 {all -> 0x0273, blocks: (B:6:0x0030, B:8:0x003f, B:12:0x0048, B:14:0x0069, B:15:0x007e, B:16:0x00c1, B:18:0x00c7, B:22:0x00e8, B:23:0x00fd, B:24:0x012e, B:26:0x013c, B:27:0x0151, B:30:0x0163, B:31:0x0178, B:33:0x0186, B:34:0x019b, B:36:0x01fc, B:37:0x0202, B:39:0x0225, B:40:0x0228), top: B:50:0x0030 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0151 A[Catch: all -> 0x0273, TRY_LEAVE, TryCatch #0 {all -> 0x0273, blocks: (B:6:0x0030, B:8:0x003f, B:12:0x0048, B:14:0x0069, B:15:0x007e, B:16:0x00c1, B:18:0x00c7, B:22:0x00e8, B:23:0x00fd, B:24:0x012e, B:26:0x013c, B:27:0x0151, B:30:0x0163, B:31:0x0178, B:33:0x0186, B:34:0x019b, B:36:0x01fc, B:37:0x0202, B:39:0x0225, B:40:0x0228), top: B:50:0x0030 }] */
    @Override // defpackage.cdbr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(esju esjuVar) {
        String str;
        if (!((Boolean) a.e()).booleanValue()) {
            return;
        }
        ekrg ekrgVar = c;
        ((ekrd) ((ekrd) ekrgVar.h()).h("com/google/android/apps/messaging/shared/rcs/performance/PrewarmTickleHandler", "onMessageReceived", 105, "PrewarmTickleHandler.java")).q("Received prewarm tickle");
        eieu eieuVarK = eiiy.k("PrewarmTickleHandler::onTickleReceived");
        try {
            String str2 = (String) esjuVar.c().get("receiverId");
            String str3 = null;
            ezol ezolVarA = str2 != null ? cddy.a(str2) : null;
            if (ezolVarA == null) {
                ((ekrd) ((ekrd) ekrgVar.h()).h("com/google/android/apps/messaging/shared/rcs/performance/PrewarmTickleHandler", "onMessageReceived", 113, "PrewarmTickleHandler.java")).q("Received null receiver id in prewarm tickle.");
                String str4 = (String) esjuVar.c().get("id_hash");
                if (str4 == null) {
                    ((ekrd) ((ekrd) ekrgVar.j()).h("com/google/android/apps/messaging/shared/rcs/performance/PrewarmTickleHandler", "onMessageReceived", 118, "PrewarmTickleHandler.java")).q("Tickle was missing id_hash");
                } else {
                    bwln bwlnVar = (bwln) this.h.b();
                    int i = elcz.a;
                    elcu elcuVar = elcw.a;
                    eldz eldzVar = eldz.h;
                    cmgk cmgkVar = (cmgk) bwlnVar.a.b();
                    cmgg cmggVarC = cmgh.c();
                    cmggVarC.d(cmfn.TACHYON_PHONE);
                    cmggVarC.f(cevr.a);
                    cmggVarC.c(new Supplier() { // from class: bwlm
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Supplier
                        public final Object get() {
                            return new cevs();
                        }
                    });
                    cmggVarC.b(true);
                    ekqg ekqgVarListIterator = cmgkVar.a(cmggVarC.a()).k().keySet().listIterator();
                    while (true) {
                        if (!ekqgVarListIterator.hasNext()) {
                            break;
                        }
                        String str5 = (String) ekqgVarListIterator.next();
                        if (eldzVar.f().j(elcuVar.c(str5, StandardCharsets.US_ASCII).e()).equals(str4)) {
                            str3 = str5;
                            break;
                        }
                    }
                    if (str3 == null) {
                        ((ekrd) ((ekrd) ekrgVar.j()).h("com/google/android/apps/messaging/shared/rcs/performance/PrewarmTickleHandler", "onMessageReceived", 124, "PrewarmTickleHandler.java")).q("Unable to find PN for id_hash.");
                    } else {
                        ezok ezokVar = (ezok) ezol.a.createBuilder();
                        ezokVar.copyOnWrite();
                        ((ezol) ezokVar.instance).d = "RCS";
                        ezokVar.copyOnWrite();
                        ((ezol) ezokVar.instance).c = str3;
                        felm felmVar = felm.PHONE_NUMBER;
                        ezokVar.copyOnWrite();
                        ((ezol) ezokVar.instance).b = felmVar.a();
                        ezolVarA = (ezol) ezokVar.build();
                        str = (String) esjuVar.c().get("tickle");
                        if (str != null) {
                            ((ekrd) ((ekrd) ekrgVar.j()).h("com/google/android/apps/messaging/shared/rcs/performance/PrewarmTickleHandler", "onMessageReceived", 137, "PrewarmTickleHandler.java")).q("Received null tickle id in prewarm tickle.");
                        } else {
                            int iB = esjuVar.b();
                            int iA = esjuVar.a();
                            if (this.e.isEmpty()) {
                                ((ekrd) ((ekrd) ekrgVar.h()).h("com/google/android/apps/messaging/shared/rcs/performance/PrewarmTickleHandler", "onTickleReceivedInSpan", 74, "PrewarmTickleHandler.java")).q("Ignore received Firebase message because TachyonReceiverManager is not present.");
                            } else {
                                if (cezu.a()) {
                                    cgam cgamVar = (cgam) this.i.b();
                                    fhaz fhazVarA = cqdr.a();
                                    febx febxVar = (febx) fecc.a.createBuilder();
                                    febxVar.copyOnWrite();
                                    fecc feccVar = (fecc) febxVar.instance;
                                    fhazVarA.getClass();
                                    feccVar.c = fhazVarA;
                                    feccVar.b = 1 | feccVar.b;
                                    febxVar.copyOnWrite();
                                    ((fecc) febxVar.instance).e = fecb.a(5);
                                    febxVar.copyOnWrite();
                                    ((fecc) febxVar.instance).g = feca.a(48);
                                    febv febvVar = (febv) febw.a.createBuilder();
                                    febvVar.copyOnWrite();
                                    febw febwVar = (febw) febvVar.instance;
                                    evtg evtgVar = febwVar.b;
                                    if (!evtgVar.c()) {
                                        febwVar.b = evsn.mutableCopy(evtgVar);
                                    }
                                    febwVar.b.add(str);
                                    febw febwVar2 = (febw) febvVar.build();
                                    febxVar.copyOnWrite();
                                    fecc feccVar2 = (fecc) febxVar.instance;
                                    febwVar2.getClass();
                                    feccVar2.d = febwVar2;
                                    feccVar2.b |= 2;
                                    if (cqdz.a(fhazVarA)) {
                                        cgamVar.a(febxVar);
                                    }
                                    this.d.c("Bugle.PhoneIdentity.Prewarm.FcmPush");
                                    ezol ezolVar = ezolVarA;
                                    cdei cdeiVar = this.f;
                                    final cddi cddiVar = this.g;
                                    cdeiVar.c(str, ezolVar, new ejvr() { // from class: cjoy
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.ejvr
                                        public final Object apply(Object obj) {
                                            return cddiVar.c((ezol) obj);
                                        }
                                    }, new ejvr() { // from class: cjoz
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.ejvr
                                        public final Object apply(Object obj) {
                                            int i2 = cjpa.b;
                                            return eijx.e(null);
                                        }
                                    }, "Prewarm", cdei.b(iB, iA), true, ((Boolean) cmxp.a.e()).booleanValue(), ((Boolean) cmxp.b.e()).booleanValue(), ((Boolean) cmxp.c.e()).booleanValue(), 1);
                                } else {
                                    ((ekrd) ((ekrd) ekrgVar.h()).h("com/google/android/apps/messaging/shared/rcs/performance/PrewarmTickleHandler", "onTickleReceivedInSpan", 80, "PrewarmTickleHandler.java")).q("Ignore phone tickle when phone registration is not enabled.");
                                }
                            }
                        }
                    }
                }
            } else {
                str = (String) esjuVar.c().get("tickle");
                if (str != null) {
                }
            }
            eieuVarK.close();
        } finally {
        }
    }

    @Override // defpackage.cdbr
    public final void c() {
    }
}
