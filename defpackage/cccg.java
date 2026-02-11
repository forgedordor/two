package defpackage;

import android.content.ContentValues;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.rcs.client.messaging.data.ContentType;
import com.google.android.rcs.client.messaging.data.FileInformation;
import io.grpc.StatusException;
import j$.time.Instant;
import j$.util.DesugarCollections;
import j$.util.function.Function$CC;
import java.io.Closeable;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cccg implements ccbo {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/e2ee/mls/core/processors/OutgoingMessageProcessor");
    private final atak b;
    private final ccrj c;
    private final ccsz d;
    private final cccx e;
    private final cbun f;
    private final ccpm g;
    private final cbqj h;
    private final atjz i;
    private final coha j;
    private final fcsu k;
    private final ccth l;
    private final cbzs m;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cccg(ccth ccthVar, atak atakVar, ccrj ccrjVar, ccsz ccszVar, cccx cccxVar, cbzs cbzsVar, cbun cbunVar, ccpm ccpmVar, cbqj cbqjVar, atjz atjzVar, coha cohaVar, fcsu fcsuVar) {
        atakVar.getClass();
        ccrjVar.getClass();
        cbunVar.getClass();
        ccpmVar.getClass();
        cbqjVar.getClass();
        atjzVar.getClass();
        cohaVar.getClass();
        fcsuVar.getClass();
        this.l = ccthVar;
        this.b = atakVar;
        this.c = ccrjVar;
        this.d = ccszVar;
        this.e = cccxVar;
        this.m = cbzsVar;
        this.f = cbunVar;
        this.g = ccpmVar;
        this.h = cbqjVar;
        this.i = atjzVar;
        this.j = cohaVar;
        this.k = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final boolean g(epuc epucVar) {
        return (epucVar.f.H() || fdbq.f(epucVar.f, epucVar.e)) ? false : true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:69:0x013a */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e1 A[Catch: all -> 0x013a, TryCatch #2 {all -> 0x013a, blocks: (B:49:0x00da, B:51:0x00e1, B:53:0x00fe, B:55:0x0105, B:57:0x010d, B:59:0x0114, B:58:0x0112, B:54:0x0103, B:65:0x0130, B:116:0x0239, B:123:0x0248, B:127:0x0269, B:128:0x0274), top: B:139:0x0034 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0130 A[Catch: all -> 0x013a, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x013a, blocks: (B:49:0x00da, B:51:0x00e1, B:53:0x00fe, B:55:0x0105, B:57:0x010d, B:59:0x0114, B:58:0x0112, B:54:0x0103, B:65:0x0130, B:116:0x0239, B:123:0x0248, B:127:0x0269, B:128:0x0274), top: B:139:0x0034 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Type inference failed for: r17v0, types: [cccg] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2 */
    @Override // defpackage.ccbo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(cbwd cbwdVar, epun epunVar, fcxy fcxyVar) throws Throwable {
        cccb cccbVar;
        Throwable th;
        ?? r2;
        Closeable closeable;
        Closeable closeable2;
        Closeable closeable3;
        eieu eieuVar;
        cbwd cbwdVar2;
        Object ccaeVar;
        eieu eieuVar2;
        cbwd cbwdVar3 = cbwdVar;
        epun epunVar2 = epunVar;
        if (fcxyVar instanceof cccb) {
            cccbVar = (cccb) fcxyVar;
            int i = cccbVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cccbVar.d = i - Integer.MIN_VALUE;
            } else {
                cccbVar = new cccb(this, fcxyVar);
            }
        }
        cccb cccbVar2 = cccbVar;
        Object objF = cccbVar2.b;
        fcyl fcylVar = fcyl.a;
        int i2 = cccbVar2.d;
        ?? r9 = 1;
        try {
            try {
                if (i2 == 0) {
                    fctl.b(objF);
                    if (epunVar2.c != 4) {
                        throw new IllegalArgumentException("Result must contain a message to send.");
                    }
                    if (!eicg.b(cccbVar2.u())) {
                        throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
                    }
                    eieu eieuVarH = eiiy.h("OutgoingMessageProcessor.process");
                    try {
                        epuc epucVar = epunVar2.c == 4 ? (epuc) epunVar2.d : epuc.a;
                        epucVar.getClass();
                        ekrg ekrgVar = a;
                        ekrw ekrwVarH = ekrgVar.h();
                        ekrz ekrzVar = eksq.a;
                        ekrwVarH.X(ekrzVar, "BugleE2eeMls");
                        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/e2ee/mls/core/processors/OutgoingMessageProcessor", "process", 84, "OutgoingMessageProcessor.kt")).t("Result is a message to send: %s", cbwdVar3.e);
                        int i3 = epucVar.c;
                        if (i3 == 1) {
                            cccbVar2.a = cbwdVar3;
                            cccbVar2.e = epunVar2;
                            cccbVar2.f = eieuVarH;
                            cccbVar2.d = 1;
                            Object objD = d(cbwdVar3, epunVar2, cccbVar2);
                            if (objD != fcylVar) {
                                eieuVar = eieuVarH;
                                objF = objD;
                                cbwdVar2 = cbwdVar3;
                                epun epunVar3 = epunVar2;
                                ccir ccirVar = (ccir) objF;
                                if (cbwdVar2.c != 2) {
                                }
                            }
                        } else if (i3 == 2) {
                            ekrw ekrwVarH2 = ekrgVar.h();
                            ekrwVarH2.X(ekrzVar, "BugleE2eeMls");
                            ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/e2ee/mls/core/processors/OutgoingMessageProcessor", "process", 106, "OutgoingMessageProcessor.kt")).t("A commit needs to be sent: %s", cbwdVar3.e);
                            eprl eprlVar = epucVar.c == 2 ? (eprl) epucVar.d : eprl.a;
                            eprlVar.getClass();
                            cccbVar2.a = eieuVarH;
                            cccbVar2.d = 3;
                            Object objE = e(epunVar2, eprlVar, cbwdVar3, cccbVar2);
                            if (objE != fcylVar) {
                                closeable3 = eieuVarH;
                                objF = objE;
                                fczl.a(closeable3, null);
                                return objF;
                            }
                        } else {
                            if (i3 == 3) {
                                if (cbwdVar3.c != 2) {
                                    throw new IllegalArgumentException("Context must contain an incoming request.");
                                }
                                ekrw ekrwVarH3 = ekrgVar.h();
                                ekrwVarH3.X(ekrzVar, "BugleE2eeMls");
                                ((ekrd) ekrwVarH3.h("com/google/android/apps/messaging/shared/e2ee/mls/core/processors/OutgoingMessageProcessor", "process", 111, "OutgoingMessageProcessor.kt")).t("A proposal needs to be sent: %s", cbwdVar3.e);
                                ccak ccakVar = new ccak(cbwdVar3, ccam.c);
                                fczl.a(eieuVarH, null);
                                return ccakVar;
                            }
                            if (i3 == 4) {
                                if (cbwdVar3.c != 2) {
                                    throw new IllegalArgumentException("Context must contain an incoming request.");
                                }
                                ekrw ekrwVarH4 = ekrgVar.h();
                                ekrwVarH4.X(ekrzVar, "BugleE2eeMls");
                                ((ekrd) ekrwVarH4.h("com/google/android/apps/messaging/shared/e2ee/mls/core/processors/OutgoingMessageProcessor", "process", 115, "OutgoingMessageProcessor.kt")).t("An FTD needs to be sent: %s", cbwdVar3.e);
                                ccsz ccszVar = this.d;
                                epua epuaVar = epucVar.c == 4 ? (epua) epucVar.d : epua.a;
                                epuaVar.getClass();
                                int i4 = epunVar2.h;
                                cccbVar2.a = eieuVarH;
                                cccbVar2.d = 4;
                                Object objB = ccszVar.b(cbwdVar3, epuaVar, i4, cccbVar2);
                                if (objB != fcylVar) {
                                    closeable2 = eieuVarH;
                                    objF = objB;
                                    fczl.a(closeable2, null);
                                    return objF;
                                }
                            } else {
                                if (i3 != 10) {
                                    throw new IllegalStateException(a.l(epucVar, "Unsupported message type: "));
                                }
                                if (cbwdVar3.c != 2) {
                                    ekrw ekrwVarH5 = ekrgVar.h();
                                    ekrwVarH5.X(ekrzVar, "BugleE2eeMls");
                                    ((ekrd) ekrwVarH5.h("com/google/android/apps/messaging/shared/e2ee/mls/core/processors/OutgoingMessageProcessor", "process", 136, "OutgoingMessageProcessor.kt")).t("An addMembers commit needs to be sent without an incoming request: %s", cbwdVar3.e);
                                    ccaf ccafVar = new ccaf(cbwdVar3, epunVar2);
                                    fczl.a(eieuVarH, null);
                                    return ccafVar;
                                }
                                ekrw ekrwVarH6 = ekrgVar.h();
                                ekrwVarH6.X(ekrzVar, "BugleE2eeMls");
                                ((ekrd) ekrwVarH6.h("com/google/android/apps/messaging/shared/e2ee/mls/core/processors/OutgoingMessageProcessor", "process", 122, "OutgoingMessageProcessor.kt")).t("An addMembers commit needs to be sent with an incoming request: %s", cbwdVar3.e);
                                eprb eprbVar = epucVar.c == 10 ? (eprb) epucVar.d : eprb.a;
                                eprbVar.getClass();
                                eprb eprbVar2 = eprbVar;
                                ccep ccepVar = new ccep(epunVar2.f.E());
                                int i5 = epunVar2.h;
                                cccbVar2.a = eieuVarH;
                                cccbVar2.d = 5;
                                objF = f(cbwdVar3, eprbVar2, ccepVar, i5, cccbVar2);
                                if (objF != fcylVar) {
                                    closeable = eieuVarH;
                                    fczl.a(closeable, null);
                                    return objF;
                                }
                            }
                        }
                        return fcylVar;
                    } catch (Throwable th2) {
                        th = th2;
                        r9 = eieuVarH;
                        th = th;
                        r2 = r9;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            fczl.a(r2, th);
                            throw th3;
                        }
                    }
                }
                if (i2 == 1) {
                    eieu eieuVar3 = cccbVar2.f;
                    epunVar2 = cccbVar2.e;
                    cbwd cbwdVar4 = (cbwd) cccbVar2.a;
                    fctl.b(objF);
                    eieuVar = eieuVar3;
                    cbwdVar2 = cbwdVar4;
                    epun epunVar32 = epunVar2;
                    ccir ccirVar2 = (ccir) objF;
                    if (cbwdVar2.c != 2) {
                        ekrw ekrwVarE = a.e();
                        ekrwVarE.X(eksq.a, "BugleE2eeMls");
                        ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/shared/e2ee/mls/core/processors/OutgoingMessageProcessor", "process", 90, "OutgoingMessageProcessor.kt")).q("Handling message resend.");
                        epuc epucVar2 = epunVar32.c == 4 ? (epuc) epunVar32.d : epuc.a;
                        epucVar2.getClass();
                        aufh aufhVar = cbwdVar2.c == 2 ? (aufh) cbwdVar2.d : aufh.b;
                        aufhVar.getClass();
                        cccbVar2.a = eieuVar;
                        cccbVar2.e = null;
                        cccbVar2.f = null;
                        cccbVar2.d = 2;
                        objF = c(cbwdVar2, epucVar2, aufhVar, epunVar32, ccirVar2, cccbVar2);
                        if (objF != fcylVar) {
                            eieuVar2 = eieuVar;
                            ccaeVar = (ccan) objF;
                            eieuVar = eieuVar2;
                        }
                        return fcylVar;
                    }
                    ccaeVar = new ccae(cbwdVar2, epunVar32);
                } else {
                    if (i2 != 2) {
                        if (i2 == 3) {
                            closeable3 = (Closeable) cccbVar2.a;
                            fctl.b(objF);
                            fczl.a(closeable3, null);
                            return objF;
                        }
                        if (i2 == 4) {
                            closeable2 = (Closeable) cccbVar2.a;
                            fctl.b(objF);
                            fczl.a(closeable2, null);
                            return objF;
                        }
                        if (i2 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        closeable = (Closeable) cccbVar2.a;
                        fctl.b(objF);
                        fczl.a(closeable, null);
                        return objF;
                    }
                    ?? r22 = (Closeable) cccbVar2.a;
                    fctl.b(objF);
                    eieuVar2 = r22;
                    ccaeVar = (ccan) objF;
                    eieuVar = eieuVar2;
                }
                fczl.a(eieuVar, null);
                return ccaeVar;
            } catch (Throwable th4) {
                th = th4;
                r2 = cbwdVar3;
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ccbo
    public final /* synthetic */ boolean b() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(cbwd cbwdVar, epuc epucVar, aufh aufhVar, epun epunVar, ccir ccirVar, fcxy fcxyVar) throws Throwable {
        cccc ccccVar;
        basd basdVarA;
        aubt aubtVarA;
        basd basdVar;
        cbwd cbwdVar2 = cbwdVar;
        if (fcxyVar instanceof cccc) {
            ccccVar = (cccc) fcxyVar;
            int i = ccccVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccccVar.c = i - Integer.MIN_VALUE;
            } else {
                ccccVar = new cccc(this, fcxyVar);
            }
        }
        Object objA = ccccVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ccccVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            ekrg ekrgVar = a;
            ekrw ekrwVarH = ekrgVar.h();
            ekrz ekrzVar = eksq.a;
            ekrwVarH.X(ekrzVar, "BugleE2eeMls");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/e2ee/mls/core/processors/OutgoingMessageProcessor", "resendMessage", 238, "OutgoingMessageProcessor.kt")).t("Sending an application message: %s", cbwdVar2.e);
            basd basdVarA2 = basd.a(epucVar.e.E());
            if (!g(epucVar)) {
                ekrw ekrwVarJ = ekrgVar.j();
                ekrwVarJ.X(ekrzVar, "BugleE2eeMls");
                ekrd ekrdVar = (ekrd) ekrwVarJ;
                ekrdVar.X(cqnc.f, basdVarA2);
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/e2ee/mls/core/processors/OutgoingMessageProcessor", "resendMessage", 249, "OutgoingMessageProcessor.kt")).q("Will not send mesage in the processor - this is not a resend or FTD.");
                return ccca.a(cbwdVar2);
            }
            basdVarA = basd.a(epucVar.f.E());
            athh athhVarM = ccirVar.m();
            aucl auclVarB = athhVarM != null ? this.i.b(athhVarM) : null;
            if (auclVarB == null) {
                aubs aubsVar = (aubs) aubt.a.createBuilder();
                aubsVar.getClass();
                evqs evqsVar = epucVar.c == 1 ? (evqs) epucVar.d : evqs.b;
                evqsVar.getClass();
                aubu.b(evqsVar, aubsVar);
                aubu.c(cche.a, aubsVar);
                aubtVarA = aubu.a(aubsVar);
            } else {
                ekrw ekrwVarH2 = ekrgVar.h();
                ekrwVarH2.X(ekrzVar, "BugleE2eeMls");
                ekrd ekrdVar2 = (ekrd) ekrwVarH2;
                ekrz ekrzVar2 = cqnc.f;
                ekrdVar2.X(ekrzVar2, basdVarA2);
                ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/e2ee/mls/core/processors/OutgoingMessageProcessor", "resendMessage", 270, "OutgoingMessageProcessor.kt")).t("Resending file. original_rcs_message_id=%s", basdVarA);
                if ((auclVarB.b & 1) == 0) {
                    ekrw ekrwVarJ2 = ekrgVar.j();
                    ekrwVarJ2.X(ekrzVar, "BugleE2eeMls");
                    ekrd ekrdVar3 = (ekrd) ekrwVarJ2;
                    ekrdVar3.X(ekrzVar2, basdVarA2);
                    ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/e2ee/mls/core/processors/OutgoingMessageProcessor", "resendMessage", 276, "OutgoingMessageProcessor.kt")).t("Resending message failed. Missing Attachment Upload Response in File Transfer Table. original_rcs_message_id=%s", basdVarA);
                    return ccca.a(cbwdVar2);
                }
                efho efhoVar = new efho();
                efhoVar.d(epucVar.c == 1 ? (evqs) epucVar.d : evqs.b);
                atam atamVar = new atam();
                aucj aucjVar = auclVarB.c;
                if (aucjVar == null) {
                    aucjVar = aucj.a;
                }
                efhoVar.c((FileInformation) atamVar.fM(aucjVar));
                if ((auclVarB.b & 2) != 0) {
                    atam atamVar2 = new atam();
                    aucj aucjVar2 = auclVarB.d;
                    if (aucjVar2 == null) {
                        aucjVar2 = aucj.a;
                    }
                    efhoVar.e((FileInformation) atamVar2.fM(aucjVar2));
                }
                atak atakVar = this.b;
                ContentType contentType = efnf.a;
                Object objFM = atakVar.fM(efnf.d(efhoVar.a()));
                objFM.getClass();
                aubtVarA = (aubt) objFM;
            }
            cjnl cjnlVar = (cjnl) cjnm.a.createBuilder();
            cjnlVar.getClass();
            cjnlVar.copyOnWrite();
            cjnm cjnmVar = (cjnm) cjnlVar.instance;
            cjnmVar.c = aubtVarA;
            cjnmVar.b |= 1;
            eyga eygaVarA = cccy.a(epunVar, basdVarA);
            cjnlVar.copyOnWrite();
            cjnm cjnmVar2 = (cjnm) cjnlVar.instance;
            cjnmVar2.d = eygaVarA;
            cjnmVar2.b |= 2;
            evsn evsnVarBuild = cjnlVar.build();
            evsnVarBuild.getClass();
            ccth ccthVar = this.l;
            cjnm cjnmVar3 = (cjnm) evsnVarBuild;
            axfx axfxVar = aufhVar.i;
            if (axfxVar == null) {
                axfxVar = axfx.a;
            }
            axfxVar.getClass();
            awky awkyVar = aufhVar.e;
            if (awkyVar == null) {
                awkyVar = awky.a;
            }
            awkyVar.getClass();
            ccccVar.d = cbwdVar2;
            ccccVar.e = basdVarA2;
            ccccVar.f = basdVarA;
            ccccVar.c = 1;
            objA = fdin.a(ccthVar.e, new cctg(cjnmVar3, basdVarA2, ccthVar, null), ccccVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
            basdVar = basdVarA2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            basd basdVar2 = ccccVar.f;
            basdVar = ccccVar.e;
            cbwd cbwdVar3 = ccccVar.d;
            fctl.b(objA);
            basdVarA = basdVar2;
            cbwdVar2 = cbwdVar3;
        }
        if (((Boolean) objA).booleanValue()) {
            return new ccag(cbwdVar2, ccam.c);
        }
        ekrw ekrwVarJ3 = a.j();
        ekrwVarJ3.X(eksq.a, "BugleE2eeMls");
        ekrd ekrdVar4 = (ekrd) ekrwVarJ3;
        ekrdVar4.X(cqnc.f, basdVar);
        ((ekrd) ekrdVar4.h("com/google/android/apps/messaging/shared/e2ee/mls/core/processors/OutgoingMessageProcessor", "resendMessage", 315, "OutgoingMessageProcessor.kt")).t("Resending message failed. original_rcs_message_id=%s", basdVarA);
        return new ccag(cbwdVar2, ccam.e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r8v53, types: [ccit] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(cbwd cbwdVar, final epun epunVar, fcxy fcxyVar) throws Throwable {
        cccd cccdVar;
        ccko cckoVar;
        Instant instantA;
        ccko cckoVar2;
        cciu cciuVar;
        Instant instantA2;
        ccit ccitVar;
        String str;
        cciu cciuVar2;
        if (fcxyVar instanceof cccd) {
            cccdVar = (cccd) fcxyVar;
            int i = cccdVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                cccdVar.e = i - Integer.MIN_VALUE;
            } else {
                cccdVar = new cccd(this, fcxyVar);
            }
        }
        Object objB = cccdVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = cccdVar.e;
        if (i2 != 0) {
            if (i2 == 1) {
                ?? r8 = (ccit) cccdVar.b;
                ccitVar = (ccit) cccdVar.a;
                fctl.b(objB);
                cciuVar2 = r8;
                instantA2 = (Instant) objB;
                cciuVar = cciuVar2;
                cciuVar.c(instantA2);
                ccir ccirVarA = ccitVar.a();
                ccirVarA.s();
                str = ccirVarA.n().b;
                if (str != null || str.length() == 0) {
                    throw new IllegalStateException("no rcs id set for message");
                }
                return ccirVarA;
            }
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cckoVar = (ccko) cccdVar.b;
            cckoVar2 = (ccko) cccdVar.a;
            fctl.b(objB);
            instantA = (Instant) objB;
            if (instantA != null) {
                cckoVar.a.putNull("encryption_timestamp");
            } else {
                cckoVar.a.put("encryption_timestamp", Long.valueOf(bart.a(instantA)));
            }
            final cckn ccknVarA = cckoVar2.b();
            final Integer num = new Integer(5);
            ekgb ekgbVar = (ekgb) cckr.b().p("mls_messages.updateAndReturnUpdatedRows-txn", new ejxr() { // from class: cckm
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: E */
                /* JADX WARN: Multi-variable type inference failed */
                @Override // defpackage.ejxr
                public final Object get() {
                    cckl ccklVarA = cckr.a();
                    ccklVarA.A("mls_messages.updateAndReturnUpdatedRows-query");
                    cckn ccknVar = ccknVarA;
                    ekgb ekgbVar2 = ccknVar.e;
                    int i3 = ((ekoe) ekgbVar2).c;
                    for (int i4 = 0; i4 < i3; i4++) {
                        ccklVarA.k((cckp) ((dqyj) ekgbVar2.get(i4)));
                    }
                    dqpb dqpbVar = (dqpb) ccknVar.d;
                    if (dqpbVar.b) {
                        cckq cckqVar = new cckq();
                        cckqVar.ar(ccknVar.h());
                        ccklVarA.k(new cckp(cckqVar));
                    }
                    if (dqpbVar.c) {
                        ccklVarA.s();
                    }
                    Integer num2 = num;
                    ekgb ekgbVarZ = ccklVarA.b().z();
                    num2.intValue();
                    ccknVar.t(5);
                    return ekgbVarZ;
                }
            });
            ekgbVar.getClass();
            Object objN = fcva.N(ekgbVar);
            objN.getClass();
            return objN;
        }
        fctl.b(objB);
        final basd basdVarA = basd.a((epunVar.c == 4 ? (epuc) epunVar.d : epuc.a).e.E());
        if (cbwdVar.c == 2) {
            epuc epucVar = epunVar.c == 4 ? (epuc) epunVar.d : epuc.a;
            epucVar.getClass();
            if (g(epucVar)) {
                cckl ccklVarA = cckr.a();
                ccklVarA.A("save-message-encryption-info-find-original-message");
                ccklVarA.c(new Function() { // from class: ccby
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        epun epunVar2 = epunVar;
                        cckq cckqVar = (cckq) obj;
                        cckqVar.b(basd.a((epunVar2.c == 4 ? (epuc) epunVar2.d : epuc.a).f.E()));
                        return cckqVar;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                ccir ccirVar = (ccir) ccklVarA.b().m();
                cciuVar = new cciu();
                cciuVar.k(basdVarA);
                cciuVar.i(ccirVar.n());
                cciuVar.j(ccirVar.r());
                cciuVar.l(ccirVar.p());
                cciuVar.h(ccirVar.o());
                cciuVar.e(ccirVar.m());
                epuc epucVar2 = epunVar.c == 4 ? (epuc) epunVar.d : epuc.a;
                cciuVar.b((epucVar2.c == 1 ? (evqs) epucVar2.d : evqs.b).I());
                cciuVar.g(epunVar.h);
                cciuVar.f(epunVar.g);
                cciuVar.d((epunVar.c == 4 ? (epuc) epunVar.d : epuc.a).g.I());
                if (!((Boolean) this.k.b()).booleanValue()) {
                    instantA2 = this.j.a();
                    ccitVar = cciuVar;
                    cciuVar.c(instantA2);
                    ccir ccirVarA2 = ccitVar.a();
                    ccirVarA2.s();
                    str = ccirVarA2.n().b;
                    if (str != null) {
                    }
                    throw new IllegalStateException("no rcs id set for message");
                }
                coha cohaVar = this.j;
                cccdVar.a = cciuVar;
                cccdVar.b = cciuVar;
                cccdVar.e = 1;
                objB = cohaVar.b(cccdVar);
                if (objB != fcylVar) {
                    cciu cciuVar3 = cciuVar;
                    ccitVar = cciuVar3;
                    cciuVar2 = cciuVar3;
                    instantA2 = (Instant) objB;
                    cciuVar = cciuVar2;
                    cciuVar.c(instantA2);
                    ccir ccirVarA22 = ccitVar.a();
                    ccirVarA22.s();
                    str = ccirVarA22.n().b;
                    if (str != null) {
                    }
                    throw new IllegalStateException("no rcs id set for message");
                }
            }
            return fcylVar;
        }
        String[] strArr = cckr.a;
        cckoVar = new ccko();
        cckoVar.ap("save-message-encryption-info");
        cckoVar.af(new cckp((cckq) new Function() { // from class: ccbz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                cckq cckqVar = (cckq) obj;
                cckqVar.b(basdVarA);
                return cckqVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }.apply(new cckq())));
        epuc epucVar3 = epunVar.c == 4 ? (epuc) epunVar.d : epuc.a;
        evqs evqsVar = epucVar3.c == 1 ? (evqs) epucVar3.d : evqs.b;
        ContentValues contentValues = cckoVar.a;
        contentValues.put("encrypted_cpim_content", evqsVar.I());
        contentValues.put("mls_era_id", Long.valueOf(epunVar.h));
        contentValues.put("mls_epoch_id", Long.valueOf(epunVar.g));
        contentValues.put("epoch_authenticator", (epunVar.c == 4 ? (epuc) epunVar.d : epuc.a).g.I());
        if (((Boolean) this.k.b()).booleanValue()) {
            coha cohaVar2 = this.j;
            cccdVar.a = cckoVar;
            cccdVar.b = cckoVar;
            cccdVar.e = 2;
            objB = cohaVar2.b(cccdVar);
            if (objB != fcylVar) {
                cckoVar2 = cckoVar;
                instantA = (Instant) objB;
            }
            return fcylVar;
        }
        instantA = this.j.a();
        cckoVar2 = cckoVar;
        if (instantA != null) {
        }
        final cckn ccknVarA2 = cckoVar2.b();
        final Integer num2 = new Integer(5);
        ekgb ekgbVar2 = (ekgb) cckr.b().p("mls_messages.updateAndReturnUpdatedRows-txn", new ejxr() { // from class: cckm
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: E */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // defpackage.ejxr
            public final Object get() {
                cckl ccklVarA2 = cckr.a();
                ccklVarA2.A("mls_messages.updateAndReturnUpdatedRows-query");
                cckn ccknVar = ccknVarA2;
                ekgb ekgbVar22 = ccknVar.e;
                int i3 = ((ekoe) ekgbVar22).c;
                for (int i4 = 0; i4 < i3; i4++) {
                    ccklVarA2.k((cckp) ((dqyj) ekgbVar22.get(i4)));
                }
                dqpb dqpbVar = (dqpb) ccknVar.d;
                if (dqpbVar.b) {
                    cckq cckqVar = new cckq();
                    cckqVar.ar(ccknVar.h());
                    ccklVarA2.k(new cckp(cckqVar));
                }
                if (dqpbVar.c) {
                    ccklVarA2.s();
                }
                Integer num22 = num2;
                ekgb ekgbVarZ = ccklVarA2.b().z();
                num22.intValue();
                ccknVar.t(5);
                return ekgbVarZ;
            }
        });
        ekgbVar2.getClass();
        Object objN2 = fcva.N(ekgbVar2);
        objN2.getClass();
        return objN2;
    }

    /* JADX DEBUG: Class process forced to load method for inline: epvw.c(epvu):void */
    /* JADX DEBUG: Class process forced to load method for inline: epwt.a(epwr):epws */
    /* JADX DEBUG: Class process forced to load method for inline: eylg.a(eyxh):eyxi */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:59:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0295  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(epun epunVar, eprl eprlVar, cbwd cbwdVar, fcxy fcxyVar) throws Throwable {
        cccf cccfVar;
        epun epunVar2;
        eprl eprlVar2;
        cbwd cbwdVar2;
        Object obj;
        ccpl ccplVar;
        String str;
        cccw cccwVar;
        ezol ezolVarB;
        String str2;
        cbwd cbwdVar3;
        cbwd cbwdVar4;
        epun epunVar3;
        cbzs cbzsVar;
        cccw cccwVar2;
        epun epunVar4;
        int iOrdinal;
        if (fcxyVar instanceof cccf) {
            cccfVar = (cccf) fcxyVar;
            int i = cccfVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                cccfVar.e = i - Integer.MIN_VALUE;
            } else {
                cccfVar = new cccf(this, fcxyVar);
            }
        }
        Object objA = cccfVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = cccfVar.e;
        try {
            if (i2 == 0) {
                fctl.b(objA);
                ccpm ccpmVar = this.g;
                epunVar2 = epunVar;
                cccfVar.f = epunVar2;
                eprlVar2 = eprlVar;
                cccfVar.a = eprlVar2;
                cccfVar.b = cbwdVar;
                cccfVar.e = 1;
                Object objF = ccpmVar.f(cbwdVar);
                if (objF != fcylVar) {
                    cbwdVar2 = cbwdVar;
                    obj = objF;
                }
                return fcylVar;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    cccwVar2 = (cccw) cccfVar.b;
                    cbwdVar3 = (cbwd) cccfVar.a;
                    epunVar4 = cccfVar.f;
                    try {
                        fctl.b(objA);
                        str = "sendCommit";
                        try {
                            if ((cbwdVar3.b & 2) == 0) {
                                ccrj ccrjVar = this.c;
                                enao enaoVar = cbwdVar3.f;
                                if (enaoVar == null) {
                                    enaoVar = enao.a;
                                }
                                enao enaoVar2 = enaoVar;
                                enaoVar2.getClass();
                                String strA = cccwVar2.a();
                                String strE = epunVar4.f.E();
                                int i3 = epunVar4.h;
                                int i4 = (int) epunVar4.g;
                                enba enbaVarB = enba.b(cbwdVar3.g);
                                if (enbaVarB == null) {
                                    enbaVarB = enba.UNKNOWN_OPERATION;
                                }
                                enba enbaVar = enbaVarB;
                                enbaVar.getClass();
                                ccrjVar.a(enaoVar2, strA, strE, i3, i4, enbaVar);
                            } else {
                                ekrw ekrwVarJ = a.j();
                                ekrwVarJ.X(eksq.a, "BugleE2eeMls");
                                ekrd ekrdVar = (ekrd) ekrwVarJ;
                                ekrdVar.Z(eksk.MEDIUM);
                                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/e2ee/mls/core/processors/OutgoingMessageProcessor", str, 384, "OutgoingMessageProcessor.kt")).q("Commit not logged to clearcut because it lacks logging context.");
                            }
                            return new ccak(cbwdVar3, ccam.c, cccwVar2.a());
                        } catch (StatusException e) {
                            e = e;
                            str2 = str;
                            iOrdinal = e.a.getCode().ordinal();
                            if (iOrdinal == 3) {
                            }
                            ekrw ekrwVarJ2 = a.j();
                            ekrwVarJ2.X(eksq.a, "BugleE2eeMls");
                            ((ekrd) ((ekrd) ekrwVarJ2).g(e).h("com/google/android/apps/messaging/shared/e2ee/mls/core/processors/OutgoingMessageProcessor", str2, 361, "OutgoingMessageProcessor.kt")).q("Failed to apply MLS control message. A negative IMDN should arrive soon with more info.");
                            return ccca.a(cbwdVar3);
                        }
                    } catch (StatusException e2) {
                        e = e2;
                        str2 = "sendCommit";
                        iOrdinal = e.a.getCode().ordinal();
                        if (iOrdinal == 3) {
                        }
                        ekrw ekrwVarJ22 = a.j();
                        ekrwVarJ22.X(eksq.a, "BugleE2eeMls");
                        ((ekrd) ((ekrd) ekrwVarJ22).g(e).h("com/google/android/apps/messaging/shared/e2ee/mls/core/processors/OutgoingMessageProcessor", str2, 361, "OutgoingMessageProcessor.kt")).q("Failed to apply MLS control message. A negative IMDN should arrive soon with more info.");
                        return ccca.a(cbwdVar3);
                    }
                }
                cccw cccwVar3 = cccfVar.i;
                cbzsVar = cccfVar.h;
                ezolVarB = cccfVar.g;
                cccw cccwVar4 = (cccw) cccfVar.b;
                cbwdVar4 = (cbwd) cccfVar.a;
                epunVar3 = cccfVar.f;
                try {
                    fctl.b(objA);
                    str = "sendCommit";
                    cccwVar = cccwVar3;
                    cccwVar2 = cccwVar4;
                    try {
                        cfre cfreVar = new cfre((String) objA);
                        cccfVar.f = epunVar3;
                        cccfVar.a = cbwdVar4;
                        cccfVar.b = cccwVar2;
                        cccfVar.g = null;
                        cccfVar.h = null;
                        cccfVar.i = null;
                        cccfVar.e = 3;
                        objA = cezq.a(cbzsVar.a, cbzsVar.b.a(cccwVar, cfreVar, ezolVarB), cccfVar);
                        if (objA != fcylVar) {
                            cbwdVar3 = cbwdVar4;
                            epunVar4 = epunVar3;
                            if ((cbwdVar3.b & 2) == 0) {
                            }
                            return new ccak(cbwdVar3, ccam.c, cccwVar2.a());
                        }
                        return fcylVar;
                    } catch (StatusException e3) {
                        e = e3;
                        str2 = str;
                        cbwdVar3 = cbwdVar4;
                        iOrdinal = e.a.getCode().ordinal();
                        if (iOrdinal == 3 && iOrdinal != 7 && iOrdinal != 9 && iOrdinal != 13) {
                            throw e;
                        }
                        ekrw ekrwVarJ222 = a.j();
                        ekrwVarJ222.X(eksq.a, "BugleE2eeMls");
                        ((ekrd) ((ekrd) ekrwVarJ222).g(e).h("com/google/android/apps/messaging/shared/e2ee/mls/core/processors/OutgoingMessageProcessor", str2, 361, "OutgoingMessageProcessor.kt")).q("Failed to apply MLS control message. A negative IMDN should arrive soon with more info.");
                        return ccca.a(cbwdVar3);
                    }
                } catch (StatusException e4) {
                    e = e4;
                    str2 = "sendCommit";
                    cbwdVar3 = cbwdVar4;
                    iOrdinal = e.a.getCode().ordinal();
                    if (iOrdinal == 3) {
                    }
                    ekrw ekrwVarJ2222 = a.j();
                    ekrwVarJ2222.X(eksq.a, "BugleE2eeMls");
                    ((ekrd) ((ekrd) ekrwVarJ2222).g(e).h("com/google/android/apps/messaging/shared/e2ee/mls/core/processors/OutgoingMessageProcessor", str2, 361, "OutgoingMessageProcessor.kt")).q("Failed to apply MLS control message. A negative IMDN should arrive soon with more info.");
                    return ccca.a(cbwdVar3);
                }
            }
            cbwd cbwdVar5 = (cbwd) cccfVar.b;
            eprl eprlVar3 = (eprl) cccfVar.a;
            epun epunVar5 = cccfVar.f;
            fctl.b(objA);
            cbwdVar2 = cbwdVar5;
            obj = objA;
            eprlVar2 = eprlVar3;
            epunVar2 = epunVar5;
            cbzs cbzsVar2 = this.m;
            cccfVar.f = epunVar2;
            cccfVar.a = cbwdVar2;
            cccfVar.b = cccwVar;
            cccfVar.g = ezolVarB;
            cccfVar.h = cbzsVar2;
            cccfVar.i = cccwVar;
            cccfVar.e = 2;
            Object objC = ccplVar.c();
            if (objC != fcylVar) {
                cbwdVar4 = cbwdVar2;
                epunVar3 = epunVar2;
                objA = objC;
                cbzsVar = cbzsVar2;
                cccwVar2 = cccwVar;
                cfre cfreVar2 = new cfre((String) objA);
                cccfVar.f = epunVar3;
                cccfVar.a = cbwdVar4;
                cccfVar.b = cccwVar2;
                cccfVar.g = null;
                cccfVar.h = null;
                cccfVar.i = null;
                cccfVar.e = 3;
                objA = cezq.a(cbzsVar.a, cbzsVar.b.a(cccwVar, cfreVar2, ezolVarB), cccfVar);
                if (objA != fcylVar) {
                }
            }
            return fcylVar;
        } catch (StatusException e5) {
            e = e5;
            str2 = str;
            cbwdVar3 = cbwdVar2;
            iOrdinal = e.a.getCode().ordinal();
            if (iOrdinal == 3) {
            }
            ekrw ekrwVarJ22222 = a.j();
            ekrwVarJ22222.X(eksq.a, "BugleE2eeMls");
            ((ekrd) ((ekrd) ekrwVarJ22222).g(e).h("com/google/android/apps/messaging/shared/e2ee/mls/core/processors/OutgoingMessageProcessor", str2, 361, "OutgoingMessageProcessor.kt")).q("Failed to apply MLS control message. A negative IMDN should arrive soon with more info.");
            return ccca.a(cbwdVar3);
        }
        ccplVar = (ccpl) obj;
        cbum cbumVarA = cbun.a(this.f, ccplVar, false, 6);
        cccx cccxVar = this.e;
        eprlVar2.getClass();
        eyxh eyxhVar = (eyxh) eyxi.a.createBuilder();
        eyxhVar.getClass();
        eylg.b(cccxVar.a.a().f(), eyxhVar);
        eprj eprjVar = eprlVar2.c;
        if (eprjVar == null) {
            eprjVar = eprj.a;
        }
        evqs evqsVar = eprjVar.d;
        evqsVar.getClass();
        eyxhVar.copyOnWrite();
        ((eyxi) eyxhVar.instance).d = evqsVar;
        eyxj eyxjVar = (eyxj) eyxk.a.createBuilder();
        eyxjVar.getClass();
        eyxl eyxlVar = (eyxl) eyxm.a.createBuilder();
        eyxlVar.getClass();
        evqs evqsVar2 = eprlVar2.b;
        evqsVar2.getClass();
        epwr epwrVar = (epwr) epws.a.createBuilder();
        epwrVar.getClass();
        str = "sendCommit";
        epvu epvuVar = (epvu) epvv.a.createBuilder();
        epvuVar.getClass();
        DesugarCollections.unmodifiableList(((epvv) epvuVar.instance).b).getClass();
        epvw.b(evqsVar2, epvuVar);
        epwt.b(epvw.a(epvuVar), epwrVar);
        evqs evqsVarA = evwm.a(cbumVarA.u(epwt.a(epwrVar)));
        eyxlVar.copyOnWrite();
        ((eyxm) eyxlVar.instance).b = evqsVarA;
        eprj eprjVar2 = eprlVar2.c;
        if (eprjVar2 == null) {
            eprjVar2 = eprj.a;
        }
        evqs evqsVar3 = eprjVar2.c;
        evqsVar3.getClass();
        eyxlVar.copyOnWrite();
        ((eyxm) eyxlVar.instance).d = evqsVar3;
        eprj eprjVar3 = eprlVar2.c;
        if (eprjVar3 == null) {
            eprjVar3 = eprj.a;
        }
        evqs evqsVar4 = eprjVar3.b;
        evqsVar4.getClass();
        eyxlVar.copyOnWrite();
        ((eyxm) eyxlVar.instance).c = evqsVar4;
        evsn evsnVarBuild = eyxlVar.build();
        evsnVarBuild.getClass();
        eyxjVar.copyOnWrite();
        eyxk eyxkVar = (eyxk) eyxjVar.instance;
        eyxkVar.c = (eyxm) evsnVarBuild;
        eyxkVar.b = 3;
        eylg.c(eylh.a(eyxjVar), eyxhVar);
        cccwVar = new cccw(eylg.a(eyxhVar));
        epunVar2.getClass();
        cbwdVar2.getClass();
        int i5 = cbwdVar2.c;
        if (i5 == 2 || i5 == 6) {
            ezolVarB = cbwe.b(cbwdVar2);
        } else {
            String strE2 = epunVar2.f.E();
            ConversationIdType conversationIdTypeA = this.h.a(new cbqx(strE2));
            if (conversationIdTypeA == null) {
                throw new IllegalStateException(a.a(strE2, "Could not send message for MLS Group ", ": No conversation found"));
            }
            ezolVarB = cbzi.a(conversationIdTypeA, strE2);
            if (ezolVarB == null) {
                throw new IllegalStateException("Could not load conversation destination for MLS Group ".concat(strE2));
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v10, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00d0, code lost:
    
        if (r1 != r3) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(cbwd cbwdVar, eprb eprbVar, ccep ccepVar, int i, fcxy fcxyVar) throws Throwable {
        ccce ccceVar;
        ccep ccepVar2;
        int i2;
        eprb eprbVar2;
        ccep ccepVar3;
        int i3;
        cbum cbumVar;
        eprb eprbVar3;
        cbzs cbzsVar;
        if (fcxyVar instanceof ccce) {
            ccceVar = (ccce) fcxyVar;
            int i4 = ccceVar.g;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                ccceVar.g = i4 - Integer.MIN_VALUE;
            } else {
                ccceVar = new ccce(this, fcxyVar);
            }
        }
        Object objF = ccceVar.e;
        fcyl fcylVar = fcyl.a;
        int i5 = ccceVar.g;
        if (i5 == 0) {
            fctl.b(objF);
            if (!eprbVar.e) {
                throw new IllegalArgumentException("The commit is not for advancing era.");
            }
            ccpm ccpmVar = this.g;
            ccceVar.h = cbwdVar;
            ccceVar.a = eprbVar;
            ccepVar2 = ccepVar;
            ccceVar.b = ccepVar2;
            i2 = i;
            ccceVar.d = i2;
            ccceVar.g = 1;
            objF = ccpmVar.f(cbwdVar);
            if (objF != fcylVar) {
                eprbVar2 = eprbVar;
            }
            return fcylVar;
        }
        if (i5 == 1) {
            int i6 = ccceVar.d;
            ccep ccepVar4 = (ccep) ccceVar.b;
            eprb eprbVar4 = (eprb) ccceVar.a;
            cbwd cbwdVar2 = ccceVar.h;
            fctl.b(objF);
            ccepVar2 = ccepVar4;
            eprbVar2 = eprbVar4;
            i2 = i6;
            cbwdVar = cbwdVar2;
        } else {
            if (i5 != 2) {
                if (i5 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cbwdVar = ccceVar.h;
                fctl.b(objF);
                return new ccak(cbwdVar, ccam.c);
            }
            int i7 = ccceVar.d;
            Object obj = ccceVar.c;
            eprb eprbVar5 = ccceVar.i;
            cbzs cbzsVar2 = (cbzs) ccceVar.b;
            ccep ccepVar5 = (ccep) ccceVar.a;
            cbwd cbwdVar3 = ccceVar.h;
            fctl.b(objF);
            i3 = i7;
            ccepVar3 = ccepVar5;
            cbwdVar = cbwdVar3;
            cbumVar = obj;
            eprbVar3 = eprbVar5;
            cbzsVar = cbzsVar2;
            cfre cfreVar = new cfre((String) objF);
            ezol ezolVarB = cbwe.b(cbwdVar);
            ccceVar.h = cbwdVar;
            ccceVar.a = null;
            ccceVar.b = null;
            ccceVar.i = null;
            ccceVar.c = null;
            ccceVar.g = 3;
            objF = cezq.a(cbzsVar.a, cbzsVar.c.a(eprbVar3, cbumVar, cfreVar, ezolVarB, ccepVar3, i3), ccceVar);
        }
        ccpl ccplVar = (ccpl) objF;
        cbum cbumVarA = cbun.a(this.f, ccplVar, false, 6);
        cbzs cbzsVar3 = this.m;
        ccceVar.h = cbwdVar;
        ccceVar.a = ccepVar2;
        ccceVar.b = cbzsVar3;
        ccceVar.i = eprbVar2;
        ccceVar.c = cbumVarA;
        ccceVar.d = i2;
        ccceVar.g = 2;
        objF = ccplVar.c();
        if (objF != fcylVar) {
            ccepVar3 = ccepVar2;
            i3 = i2;
            cbumVar = cbumVarA;
            eprbVar3 = eprbVar2;
            cbzsVar = cbzsVar3;
            cfre cfreVar2 = new cfre((String) objF);
            ezol ezolVarB2 = cbwe.b(cbwdVar);
            ccceVar.h = cbwdVar;
            ccceVar.a = null;
            ccceVar.b = null;
            ccceVar.i = null;
            ccceVar.c = null;
            ccceVar.g = 3;
            objF = cezq.a(cbzsVar.a, cbzsVar.c.a(eprbVar3, cbumVar, cfreVar2, ezolVarB2, ccepVar3, i3), ccceVar);
        }
        return fcylVar;
    }
}
