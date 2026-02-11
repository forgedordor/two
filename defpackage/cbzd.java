package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import j$.time.Instant;
import j$.util.function.Consumer$CC;
import java.util.Iterator;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cbzd implements cbyz {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/e2ee/mls/conversation/ConversationMlsDowngraderImpl");
    private final cogw b;
    private final cbun c;
    private final awlc d;
    private final ccaq e;
    private final arno f;
    private final cbqj g;
    private final fcsu h;
    private final ains i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cbzd(cogw cogwVar, cbun cbunVar, ccpm ccpmVar, awlc awlcVar, ccaq ccaqVar, arno arnoVar, cbqj cbqjVar, fcsu fcsuVar, ains ainsVar, fdjx fdjxVar) {
        cogwVar.getClass();
        cbunVar.getClass();
        ccpmVar.getClass();
        awlcVar.getClass();
        cbqjVar.getClass();
        fcsuVar.getClass();
        ainsVar.getClass();
        fdjxVar.getClass();
        this.b = cogwVar;
        this.c = cbunVar;
        this.d = awlcVar;
        this.e = ccaqVar;
        this.f = arnoVar;
        this.g = cbqjVar;
        this.h = fcsuVar;
        this.i = ainsVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v12, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r4v19, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x01f8, code lost:
    
        if (b(r1, r2, r3, r4, r5, r6) == r7) goto L53;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001f  */
    @Override // defpackage.cbyz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ccep ccepVar, ccpl ccplVar, String str, akim akimVar, cbwd cbwdVar, fcxy fcxyVar) throws Throwable {
        cbzb cbzbVar;
        String str2;
        ccep ccepVar2;
        cbwd cbwdVar2;
        akim akimVar2;
        cbwd cbwdVar3;
        Object obj;
        ccep ccepVar3;
        akim akimVar3;
        ccpl ccplVar2;
        final ccep ccepVar4;
        final akim akimVar4;
        enba enbaVar;
        ccpl ccplVar3;
        final ccpl ccplVar4;
        ccpl ccplVar5 = ccplVar;
        String str3 = str;
        if (fcxyVar instanceof cbzb) {
            cbzbVar = (cbzb) fcxyVar;
            int i = cbzbVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                cbzbVar.e = i - Integer.MIN_VALUE;
            } else {
                cbzbVar = new cbzb(this, fcxyVar);
            }
        }
        Object obj2 = cbzbVar.c;
        Object obj3 = fcyl.a;
        int i2 = cbzbVar.e;
        if (i2 == 0) {
            fctl.b(obj2);
            if (!((eoth) ((armn) this.f).a.b()).a("bugle.enable_downgrading_mls_groups")) {
                ekrw ekrwVarH = a.h();
                ekrwVarH.X(eksq.a, "BugleE2eeMls");
                ekrd ekrdVar = (ekrd) ekrwVarH;
                ekrdVar.X(cqnc.r, str3);
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/e2ee/mls/conversation/ConversationMlsDowngraderImpl", "downgradeGroup", 79, "ConversationMlsDowngraderImpl.kt")).D("Downgrading MLS groups is disabled, not downgrading group %s for reason %s", ccepVar.a, akimVar.name());
                return fctx.a;
            }
            ekrg ekrgVar = a;
            ekrw ekrwVarH2 = ekrgVar.h();
            ekrz ekrzVar = eksq.a;
            ekrwVarH2.X(ekrzVar, "BugleE2eeMls");
            ekrd ekrdVar2 = (ekrd) ekrwVarH2;
            ekrz ekrzVar2 = cqnc.r;
            ekrdVar2.X(ekrzVar2, str3);
            str2 = "downgradeGroup";
            ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/e2ee/mls/conversation/ConversationMlsDowngraderImpl", "downgradeGroup", 90, "ConversationMlsDowngraderImpl.kt")).D("Downgrading conversation with group ID %s to Scytale because %s", ccepVar.a, akimVar.name());
            this.i.e("Bugle.Mls.ConversationDowngrade.Reason", akimVar.i);
            switch (akimVar.ordinal()) {
                case 0:
                case 1:
                case 2:
                    ccepVar2 = ccepVar;
                    cbwdVar2 = cbwdVar;
                    akimVar2 = akimVar;
                    ccplVar2 = ccplVar5;
                    if (akimVar2 != akim.g) {
                        switch (akimVar2.ordinal()) {
                            case 0:
                                enbaVar = enba.OPEN_CONVERSATION;
                                break;
                            case 1:
                                enbaVar = enba.OPEN_CONVERSATION;
                                break;
                            case 2:
                                enbaVar = enba.ADD_USER_TO_GROUP;
                                break;
                            case 3:
                            case 7:
                                enbaVar = enba.UNKNOWN_OPERATION;
                                break;
                            case 4:
                                enbaVar = enba.SENDING_MESSAGE;
                                break;
                            case 5:
                            case 6:
                                enbaVar = enba.RECEIVING_MESSAGE;
                                break;
                            default:
                                throw new fctg();
                        }
                        cbzbVar.f = ccepVar2;
                        cbzbVar.a = ccplVar2;
                        cbzbVar.b = akimVar2;
                        cbzbVar.g = null;
                        cbzbVar.h = null;
                        cbzbVar.e = 2;
                        break;
                    }
                    ccepVar4 = ccepVar2;
                    akimVar4 = akimVar2;
                    ccplVar4 = ccplVar2;
                    this.d.d(new Consumer() { // from class: cbza
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Consumer
                        /* renamed from: accept */
                        public final void z(Object obj4) {
                            cbzl cbzlVar = (cbzl) obj4;
                            cbzlVar.getClass();
                            cbzlVar.d(ccepVar4, ccplVar4, akimVar4);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    });
                    return fctx.a;
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                    cbzbVar.f = ccepVar;
                    cbzbVar.a = ccplVar5;
                    cbzbVar.b = str3;
                    cbzbVar.g = akimVar;
                    cbwdVar3 = cbwdVar;
                    cbzbVar.h = cbwdVar3;
                    cbzbVar.e = 1;
                    cbqj cbqjVar = this.g;
                    Instant instantD = cbqjVar.d(barn.b(str3), ccplVar5);
                    if (instantD == null) {
                        obj = fctx.a;
                    } else {
                        fcsu fcsuVar = this.h;
                        Object objB = fcsuVar.b();
                        objB.getClass();
                        Instant instantPlus = instantD.plus(eoob.h(((Number) objB).longValue()));
                        cogw cogwVar = this.b;
                        if (cogwVar.f().isBefore(instantPlus)) {
                            ekrw ekrwVarH3 = ekrgVar.h();
                            ekrwVarH3.X(ekrzVar, "BugleE2eeMls");
                            ekrd ekrdVar3 = (ekrd) ekrwVarH3;
                            ekrdVar3.X(ekrzVar2, str3);
                            ekrdVar3.X(cqnc.A, ccplVar5);
                            ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/e2ee/mls/conversation/ConversationMlsDowngraderImpl", "maybeResetReupgradeAttemptCount", 177, "ConversationMlsDowngraderImpl.kt")).J("Not resetting reupgrade attempt count because the last unexpected downgrade happened less than %s seconds ago (now: %s, downgrade time: %s, stability window end time: %s)", fcsuVar.b(), cogwVar.f(), instantD, instantPlus);
                            obj = fctx.a;
                        } else {
                            ekrw ekrwVarH4 = ekrgVar.h();
                            ekrwVarH4.X(ekrzVar, "BugleE2eeMls");
                            ekrd ekrdVar4 = (ekrd) ekrwVarH4;
                            ekrdVar4.X(ekrzVar2, str3);
                            ekrdVar4.X(cqnc.A, ccplVar5);
                            ((ekrd) ekrdVar4.h("com/google/android/apps/messaging/shared/e2ee/mls/conversation/ConversationMlsDowngraderImpl", "maybeResetReupgradeAttemptCount", 194, "ConversationMlsDowngraderImpl.kt")).J("Resetting reupgrade attempt count because the last unexpected downgrade happened more than %s seconds ago (now: %s, downgrade time: %s, stability window end time: %s)", fcsuVar.b(), cogwVar.f(), instantD, instantPlus);
                            cbqjVar.j(barn.b(str3), ccplVar5);
                            obj = fctx.a;
                        }
                    }
                    if (obj != obj3) {
                        ccepVar3 = ccepVar;
                        akimVar3 = akimVar;
                        ccplVar3 = ccplVar5;
                        break;
                    }
                    return obj3;
                default:
                    throw new fctg();
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            akimVar4 = (akim) cbzbVar.b;
            Object obj4 = cbzbVar.a;
            ccepVar4 = cbzbVar.f;
            fctl.b(obj2);
            ccplVar4 = obj4;
            this.d.d(new Consumer() { // from class: cbza
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj42) {
                    cbzl cbzlVar = (cbzl) obj42;
                    cbzlVar.getClass();
                    cbzlVar.d(ccepVar4, ccplVar4, akimVar4);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
            return fctx.a;
        }
        cbwd cbwdVar4 = cbzbVar.h;
        akim akimVar5 = cbzbVar.g;
        str3 = (String) cbzbVar.b;
        Object obj5 = cbzbVar.a;
        ccepVar3 = cbzbVar.f;
        fctl.b(obj2);
        cbwdVar3 = cbwdVar4;
        akimVar3 = akimVar5;
        ccplVar3 = obj5;
        str2 = "downgradeGroup";
        if (!this.g.g(barn.b(str3), ccplVar3)) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleE2eeMls");
            ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/e2ee/mls/conversation/ConversationMlsDowngraderImpl", str2, 117, "ConversationMlsDowngraderImpl.kt")).t("Failed to mark unexpected downgrade for conversation %s", str3);
        }
        cbwdVar2 = cbwdVar3;
        akimVar2 = akimVar3;
        ccepVar2 = ccepVar3;
        ccplVar2 = ccplVar3;
        if (akimVar2 != akim.g) {
        }
        ccepVar4 = ccepVar2;
        akimVar4 = akimVar2;
        ccplVar4 = ccplVar2;
        this.d.d(new Consumer() { // from class: cbza
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj42) {
                cbzl cbzlVar = (cbzl) obj42;
                cbzlVar.getClass();
                cbzlVar.d(ccepVar4, ccplVar4, akimVar4);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v18, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r7v7, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r9v5, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x017f, code lost:
    
        if (r4 == r6) goto L37;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x017f -> B:38:0x0182). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(ccep ccepVar, ccpl ccplVar, enba enbaVar, cbwd cbwdVar, akim akimVar, fcxy fcxyVar) throws Throwable {
        cbzc cbzcVar;
        cbwd cbwdVar2;
        ccep ccepVar2;
        akim akimVar2;
        enba enbaVar2;
        cbwd cbwdVar3;
        ccpl ccplVar2;
        akim akimVar3;
        Iterator it;
        cbwd cbwdVarA;
        String str;
        String str2;
        cbzd cbzdVar = this;
        ccpl ccplVar3 = ccplVar;
        enba enbaVar3 = enbaVar;
        if (fcxyVar instanceof cbzc) {
            cbzcVar = (cbzc) fcxyVar;
            int i = cbzcVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                cbzcVar.e = i - Integer.MIN_VALUE;
            } else {
                cbzcVar = new cbzc(cbzdVar, fcxyVar);
            }
        }
        Object objH = cbzcVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = cbzcVar.e;
        int i3 = 2;
        String str3 = "sendEndMlsCommit";
        String str4 = "com/google/android/apps/messaging/shared/e2ee/mls/conversation/ConversationMlsDowngraderImpl";
        String str5 = "ConversationMlsDowngraderImpl.kt";
        try {
            if (i2 == 0) {
                fctl.b(objH);
                cbum cbumVarA = cbun.a(cbzdVar.c, ccplVar3, false, 6);
                cbzcVar.f = ccepVar;
                cbzcVar.a = ccplVar3;
                cbzcVar.g = enbaVar3;
                cbwdVar2 = cbwdVar;
                cbzcVar.h = cbwdVar2;
                cbzcVar.i = akimVar;
                cbzcVar.e = 1;
                objH = cbumVarA.h(ccepVar, enbaVar3, cbzcVar);
                if (objH == fcylVar) {
                    return fcylVar;
                }
                ccepVar2 = ccepVar;
                akimVar2 = akimVar;
            } else if (i2 == 1) {
                akimVar2 = cbzcVar.i;
                cbwd cbwdVar4 = cbzcVar.h;
                enbaVar3 = cbzcVar.g;
                Object obj = cbzcVar.a;
                ccepVar2 = cbzcVar.f;
                fctl.b(objH);
                cbwdVar2 = cbwdVar4;
                ccplVar3 = obj;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj2 = cbzcVar.b;
                akimVar3 = cbzcVar.i;
                cbwdVar3 = cbzcVar.h;
                enbaVar2 = cbzcVar.g;
                Object obj3 = cbzcVar.a;
                ccepVar2 = cbzcVar.f;
                fctl.b(objH);
                String str6 = "sendEndMlsCommit";
                String str7 = "com/google/android/apps/messaging/shared/e2ee/mls/conversation/ConversationMlsDowngraderImpl";
                String str8 = "ConversationMlsDowngraderImpl.kt";
                Iterator it2 = obj2;
                ccpl ccplVar4 = obj3;
                ccan ccanVar = (ccan) objH;
                if (ccanVar instanceof ccak) {
                    ccam ccamVar = ((ccak) ccanVar).a;
                    if (ccamVar == ccam.c) {
                        ekrw ekrwVarH = a.h();
                        ekrwVarH.X(eksq.a, "BugleE2eeMls");
                        str3 = str6;
                        str = str8;
                        str2 = str7;
                        ((ekrd) ekrwVarH.h(str2, str3, 261, str)).t("Sent end_mls to group %s", ccepVar2.a);
                    } else {
                        str3 = str6;
                        str = str8;
                        str2 = str7;
                        ekrw ekrwVarJ = a.j();
                        ekrwVarJ.X(eksq.a, "BugleE2eeMls");
                        ((ekrd) ekrwVarJ.h(str2, str3, 265, str)).D("Failed to send end_mls to group %s, status: %s", ccepVar2.a, ccamVar);
                    }
                } else {
                    str3 = str6;
                    str = str8;
                    str2 = str7;
                    ekrw ekrwVarJ2 = a.j();
                    ekrwVarJ2.X(eksq.a, "BugleE2eeMls");
                    ((ekrd) ekrwVarJ2.h(str2, str3, 273, str)).t("Failed to send end_mls to group %s. Invalid result", ccepVar2.a);
                }
                cbzdVar = this;
                str4 = str2;
                str5 = str;
                i3 = 2;
                it = it2;
                ccplVar2 = ccplVar4;
                if (it.hasNext()) {
                    return fctx.a;
                }
                epun epunVar = (epun) it.next();
                ccaq ccaqVar = cbzdVar.e;
                str6 = str3;
                if (cbwdVar3.c == i3) {
                    cbwc cbwcVar = (cbwc) cbwdVar3.toBuilder();
                    cbwcVar.getClass();
                    enae enaeVar = (enae) enao.a.createBuilder();
                    enaeVar.getClass();
                    str7 = str4;
                    enah enahVar = (enah) enaj.a.createBuilder();
                    enahVar.getClass();
                    str8 = str5;
                    emzw.b(akin.a(akimVar3), enahVar);
                    emzv.b(emzw.a(enahVar), enaeVar);
                    cbwf.b(emzv.a(enaeVar), cbwcVar);
                    cbwf.f(enbaVar2, cbwcVar);
                    cbwdVarA = cbwf.a(cbwcVar);
                } else {
                    str7 = str4;
                    str8 = str5;
                    cbwc cbwcVar2 = (cbwc) cbwdVar3.toBuilder();
                    cbwcVar2.getClass();
                    cbuf cbufVar = (cbuf) cbug.a.createBuilder();
                    cbufVar.getClass();
                    cbuh.c(ccplVar2.a(), cbufVar);
                    String str9 = ccepVar2.a;
                    ConversationIdType conversationIdTypeA = cbzdVar.g.a(new cbqx(str9));
                    if (conversationIdTypeA == null) {
                        throw new IllegalStateException(a.a(str9, "Could not downgrade for MLS Group ", ": No conversation found"));
                    }
                    ezol ezolVarA = cbzi.a(conversationIdTypeA, str9);
                    if (ezolVarA == null) {
                        throw new IllegalStateException("Could not load conversation destination for mls_group=".concat(str9));
                    }
                    cbuh.b(ezolVarA, cbufVar);
                    cbwf.d(cbuh.a(cbufVar), cbwcVar2);
                    enae enaeVar2 = (enae) enao.a.createBuilder();
                    enaeVar2.getClass();
                    enah enahVar2 = (enah) enaj.a.createBuilder();
                    enahVar2.getClass();
                    emzw.b(akin.a(akimVar3), enahVar2);
                    emzv.b(emzw.a(enahVar2), enaeVar2);
                    cbwf.b(emzv.a(enaeVar2), cbwcVar2);
                    cbwf.f(enbaVar2, cbwcVar2);
                    cbwdVarA = cbwf.a(cbwcVar2);
                }
                epunVar.getClass();
                cbzcVar.f = ccepVar2;
                cbzcVar.a = ccplVar2;
                cbzcVar.g = enbaVar2;
                cbzcVar.h = cbwdVar3;
                cbzcVar.i = akimVar3;
                cbzcVar.b = it;
                cbzcVar.e = 2;
                objH = ccaqVar.a(ccplVar2, cbwdVarA, epunVar, cbzcVar);
                it2 = it;
                ccplVar4 = ccplVar2;
            }
            cbwd cbwdVar5 = cbwdVar2;
            enbaVar2 = enbaVar3;
            cbwdVar3 = cbwdVar5;
            ccplVar2 = ccplVar3;
            akimVar3 = akimVar2;
            it = ((epuq) objH).b.iterator();
            if (it.hasNext()) {
            }
        } catch (eqbs e) {
            Object objA = e.a();
            if (true == (objA instanceof fctj)) {
                objA = null;
            }
            if (objA != eqbq.au) {
                throw e;
            }
            ekrw ekrwVarI = a.i();
            ekrwVarI.X(eksq.a, "BugleE2eeMls");
            ((ekrd) ekrwVarI.h("com/google/android/apps/messaging/shared/e2ee/mls/conversation/ConversationMlsDowngraderImpl", "sendEndMlsCommit", 224, "ConversationMlsDowngraderImpl.kt")).q("Failed to send end_mls commit because there is already a pending commit");
            return fctx.a;
        }
    }
}
