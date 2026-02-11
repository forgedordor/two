package com.google.android.apps.messaging.shared.datamodel.action;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.apps.messaging.shared.datamodel.action.ProcessFileTransferAction;
import com.google.android.apps.messaging.shared.datamodel.action.common.Action;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.ims.rcsservice.events.Event;
import com.google.android.ims.rcsservice.filetransfer.FileTransferEvent;
import defpackage.ajhd;
import defpackage.apwz;
import defpackage.axnw;
import defpackage.axtl;
import defpackage.axwx;
import defpackage.aymo;
import defpackage.aypt;
import defpackage.aypw;
import defpackage.ayqn;
import defpackage.basd;
import defpackage.bbfn;
import defpackage.cgbn;
import defpackage.cggg;
import defpackage.chtu;
import defpackage.cogw;
import defpackage.coyz;
import defpackage.cqaz;
import defpackage.cqnc;
import defpackage.dqsn;
import defpackage.eieu;
import defpackage.eiiy;
import defpackage.ejwk;
import defpackage.ejxr;
import defpackage.ekrd;
import defpackage.ekrg;
import defpackage.ekrw;
import defpackage.eksq;
import defpackage.elgm;
import defpackage.emws;
import defpackage.emwy;
import defpackage.evrr;
import defpackage.evwl;
import defpackage.fcsu;
import j$.time.Instant;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.ArrayList;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes6.dex */
public class ProcessFileTransferAction extends Action<Void> {
    public final ayqn b;
    public final fcsu c;
    public final fcsu d;
    public final cogw e;
    public final ajhd f;
    public final Optional g;
    public final fcsu h;
    private final cggg i;
    private final bbfn j;
    private final dqsn k;
    private final coyz l;
    private final fcsu m;
    private final fcsu n;
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/datamodel/action/ProcessFileTransferAction");
    public static final Parcelable.Creator<Action<Void>> CREATOR = new axwx();

    /* compiled from: PG */
    public interface a {
        aypt be();
    }

    /* compiled from: PG */
    public interface b {
        cgbn bY();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ProcessFileTransferAction(bbfn bbfnVar, ayqn ayqnVar, cggg cgggVar, fcsu fcsuVar, fcsu fcsuVar2, cogw cogwVar, ajhd ajhdVar, dqsn dqsnVar, Optional optional, coyz coyzVar, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, Event event) {
        super(elgm.PROCESS_FILE_TRANSFER_ACTION);
        this.j = bbfnVar;
        this.b = ayqnVar;
        this.i = cgggVar;
        this.c = fcsuVar;
        this.d = fcsuVar2;
        this.e = cogwVar;
        this.f = ajhdVar;
        this.k = dqsnVar;
        this.g = optional;
        this.l = coyzVar;
        this.h = fcsuVar3;
        this.n = fcsuVar4;
        this.m = fcsuVar5;
        if (event instanceof FileTransferEvent) {
            this.v.t("key_rcs_file_transfer_event", event);
        } else {
            cqaz.c("ProcessFileTransferAction: unexpected event ".concat(event.toString()));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean l(MessageCoreData messageCoreData, long j) {
        int i = (int) j;
        return (i == 11 || i == 201 || i == 202 || messageCoreData.a() >= ((Integer) axnw.a.e()).intValue()) ? false : true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.apps.messaging.shared.datamodel.action.common.Action
    public final eieu a() {
        return eiiy.k("ProcessFileTransferAction");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // com.google.android.apps.messaging.shared.datamodel.action.common.Action
    public final /* synthetic */ Object b() {
        final FileTransferEvent fileTransferEvent = (FileTransferEvent) this.v.h("key_rcs_file_transfer_event");
        eieu eieuVarK = eiiy.k("ProcessFileTransferAction.executeAction");
        try {
            final basd basdVarA = basd.a(fileTransferEvent.a);
            MessageCoreData messageCoreData = (MessageCoreData) ((Optional) this.k.c("ProcessFileTransferAction#processResult", new ejxr() { // from class: axww
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                /* JADX WARN: Code restructure failed: missing block: B:55:0x0152, code lost:
                
                    if (r1 != r2.k()) goto L56;
                 */
                @Override // defpackage.ejxr
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object get() {
                    ProcessFileTransferAction processFileTransferAction = this.a;
                    basd basdVar = basdVarA;
                    final MessageCoreData messageCoreDataX = basd.l(basdVar) ? ((baxe) processFileTransferAction.d.b()).x(basdVar) : null;
                    if (messageCoreDataX == null) {
                        ekrw ekrwVarJ = ProcessFileTransferAction.a.j();
                        ekrwVarJ.X(eksq.a, "BugleDataModel");
                        ekrd ekrdVar = (ekrd) ekrwVarJ;
                        ekrdVar.X(cqnc.f, basdVar);
                        ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/datamodel/action/ProcessFileTransferAction", "processAndUpdateMessageStatus", 318, "ProcessFileTransferAction.java")).q("RCS message Id missing from local database.");
                        return Optional.empty();
                    }
                    if (comb.a(messageCoreDataX.C()) == null) {
                        ekrw ekrwVarI = ProcessFileTransferAction.a.i();
                        ekrwVarI.X(eksq.a, "BugleDataModel");
                        ekrd ekrdVar2 = (ekrd) ekrwVarI;
                        ekrdVar2.X(cqnc.f, messageCoreDataX.F());
                        ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/datamodel/action/ProcessFileTransferAction", "processAndUpdateMessageStatus", 328, "ProcessFileTransferAction.java")).q("RCS message id does not have an associated file transfer.");
                        return Optional.empty();
                    }
                    int iK = messageCoreDataX.k();
                    if (iK == 100) {
                        ekrw ekrwVarH = ProcessFileTransferAction.a.h();
                        ekrwVarH.X(eksq.a, "BugleDataModel");
                        ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/datamodel/action/ProcessFileTransferAction", "updateMessageFromEvent", 369, "ProcessFileTransferAction.java")).q("Message status is already incoming complete. Not updating message status.");
                    } else {
                        long jO = messageCoreDataX.cK() ? messageCoreDataX.o() : processFileTransferAction.e.f().toEpochMilli();
                        FileTransferEvent fileTransferEvent2 = fileTransferEvent;
                        int i = fileTransferEvent2.h;
                        if (i == 20001 || i == 20002 || i == 20010) {
                            messageCoreDataX.be(jO);
                            long j = fileTransferEvent2.i;
                            if (messageCoreDataX.s() <= 0 && j > 0) {
                                messageCoreDataX.bT(j);
                            }
                            int iH = processFileTransferAction.h(messageCoreDataX);
                            int i2 = 0;
                            if (messageCoreDataX.cK()) {
                                if (messageCoreDataX.cD()) {
                                    ekrw ekrwVarF = ProcessFileTransferAction.a.f();
                                    ekrwVarF.X(eksq.a, "BugleDataModel");
                                    ((ekrd) ((ekrd) ekrwVarF).h("com/google/android/apps/messaging/shared/datamodel/action/ProcessFileTransferAction", "handleIncomingFileTransfer", 439, "ProcessFileTransferAction.java")).q("Failed incoming FT.");
                                    messageCoreDataX.bB(false);
                                    messageCoreDataX.bz(false);
                                    ajhd ajhdVar = processFileTransferAction.f;
                                    elof elofVar = (elof) elpg.b.createBuilder();
                                    enyw enywVar = enyw.RCS_LEGACY;
                                    elofVar.copyOnWrite();
                                    elpg elpgVar = (elpg) elofVar.instance;
                                    elpgVar.Y = enywVar.h;
                                    elpgVar.d |= 2097152;
                                    ajhdVar.B(messageCoreDataX, iH, (elpg) elofVar.build());
                                } else {
                                    processFileTransferAction.b.d(messageCoreDataX.C(), elny.PROCESS_FILE_TRANSFER_ACTION).B(processFileTransferAction);
                                }
                            } else if (messageCoreDataX.cD()) {
                                ekrw ekrwVarF2 = ProcessFileTransferAction.a.f();
                                ekrwVarF2.X(eksq.a, "BugleDataModel");
                                ((ekrd) ((ekrd) ekrwVarF2).h("com/google/android/apps/messaging/shared/datamodel/action/ProcessFileTransferAction", "handleOutgoingFileTransfer", 459, "ProcessFileTransferAction.java")).q("Failed outgoing FT.");
                                messageCoreDataX.bB(false);
                                messageCoreDataX.bz(false);
                                processFileTransferAction.f.N(messageCoreDataX, iH);
                                cczv cczvVar = alvx.a;
                                if (!((Boolean) new aluq().get()).booleanValue()) {
                                    ArrayList arrayListA = ((baqt) processFileTransferAction.c.b()).a(messageCoreDataX.A(), true);
                                    int size = arrayListA.size();
                                    while (true) {
                                        if (i2 >= size) {
                                            break;
                                        }
                                        alqm alqmVarU = ((alrj) processFileTransferAction.h.b()).u((String) arrayListA.get(i2), iH);
                                        i2++;
                                        if (alqmVarU.u()) {
                                            ((ProcessFileTransferAction.b) cqtf.a(ProcessFileTransferAction.b.class)).bY().w(messageCoreDataX.A(), alqmVarU.F().toString());
                                            messageCoreDataX.bd(processFileTransferAction.e.f().toEpochMilli());
                                            break;
                                        }
                                    }
                                } else {
                                    ekgb ekgbVarB = ((baqt) processFileTransferAction.c.b()).b(messageCoreDataX.A());
                                    int i3 = ((ekoe) ekgbVarB).c;
                                    while (true) {
                                        if (i2 >= i3) {
                                            break;
                                        }
                                        alqm alqmVar = (alqm) ekgbVarB.get(i2);
                                        i2++;
                                        if (alqmVar.u()) {
                                            ((ProcessFileTransferAction.b) cqtf.a(ProcessFileTransferAction.b.class)).bY().v(messageCoreDataX.A(), alqmVar);
                                            messageCoreDataX.bd(processFileTransferAction.e.f().toEpochMilli());
                                            break;
                                        }
                                    }
                                }
                            }
                            ((baxe) processFileTransferAction.d.b()).U(messageCoreDataX);
                            return Optional.of(messageCoreDataX);
                        }
                        if (i != 20011) {
                            if (i != 20013) {
                                ekrw ekrwVarI2 = ProcessFileTransferAction.a.i();
                                ekrwVarI2.X(eksq.a, "BugleDataModel");
                                ((ekrd) ((ekrd) ekrwVarI2).h("com/google/android/apps/messaging/shared/datamodel/action/ProcessFileTransferAction", "updateMessageFromEvent", 424, "ProcessFileTransferAction.java")).r("Received unexpected FileTransferEvent %d. Not processing.", fileTransferEvent2.h);
                            } else {
                                long j2 = fileTransferEvent2.i;
                                if (j2 == 5) {
                                    messageCoreDataX.aY(jO);
                                } else if (j2 == 10) {
                                    messageCoreDataX.bm(jO);
                                } else if (messageCoreDataX.cK()) {
                                    if (ProcessFileTransferAction.l(messageCoreDataX, j2)) {
                                        messageCoreDataX.aX(Instant.ofEpochMilli(jO));
                                    } else {
                                        messageCoreDataX.bb(jO);
                                    }
                                    processFileTransferAction.g.ifPresent(new Consumer() { // from class: axwv
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Consumer
                                        /* renamed from: accept */
                                        public final void z(Object obj) {
                                            MessageCoreData messageCoreData2 = messageCoreDataX;
                                            messageCoreData2.u();
                                            messageCoreData2.k();
                                            ((cdzq) obj).a();
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                            return Consumer$CC.$default$andThen(this, consumer);
                                        }
                                    });
                                } else if (ProcessFileTransferAction.l(messageCoreDataX, j2)) {
                                    messageCoreDataX.bf(jO);
                                    processFileTransferAction.j(messageCoreDataX);
                                } else {
                                    messageCoreDataX.aS();
                                    messageCoreDataX.bb(jO);
                                    processFileTransferAction.j(messageCoreDataX);
                                }
                            }
                        }
                    }
                    ekrw ekrwVarF3 = ProcessFileTransferAction.a.f();
                    ekrwVarF3.X(eksq.a, "BugleDataModel");
                    ekrd ekrdVar3 = (ekrd) ekrwVarF3;
                    ekrdVar3.X(cqnc.f, messageCoreDataX.F());
                    ekrdVar3.X(cqnc.L, Long.valueOf(messageCoreDataX.n()));
                    ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/datamodel/action/ProcessFileTransferAction", "processAndUpdateMessageStatus", 339, "ProcessFileTransferAction.java")).q("Message status is unchanged.");
                    return Optional.empty();
                }
            })).orElse(null);
            if (messageCoreData != null) {
                ConversationIdType conversationIdTypeA = messageCoreData.A();
                int iD = messageCoreData.d();
                if (messageCoreData.cD()) {
                    this.i.d();
                }
                if (messageCoreData.cD()) {
                    this.j.c(conversationIdTypeA, false, 0, iD, h(messageCoreData), !messageCoreData.cK());
                }
                String strAx = messageCoreData.ax();
                ekrw ekrwVarH = a.h();
                ekrwVarH.X(eksq.a, "BugleDataModel");
                ekrd ekrdVar = (ekrd) ekrwVarH;
                ekrdVar.X(cqnc.s, conversationIdTypeA);
                ekrdVar.X(cqnc.b, messageCoreData.C());
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/datamodel/action/ProcessFileTransferAction", "processResult", 284, "ProcessFileTransferAction.java")).M("process Result. %s %s. eventCode: %d, retryAfter: %s, status: %s, info: %d, autoRetryCounter: %d.", messageCoreData.ao(), ejwk.b(strAx), Integer.valueOf(fileTransferEvent.h), fileTransferEvent.b, messageCoreData.aD(), Long.valueOf(fileTransferEvent.i), Integer.valueOf(messageCoreData.a()));
                if (!messageCoreData.dd() && !messageCoreData.cz()) {
                    axtl.e(aypw.c(messageCoreData), fileTransferEvent.b, this);
                }
            }
            eieuVarK.close();
            return null;
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.apps.messaging.shared.datamodel.action.common.Action
    public final String c() {
        return "Bugle.DataModel.Action.ProcessFileTransfer.ExecuteAction.Latency";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int h(MessageCoreData messageCoreData) {
        if (!((apwz) this.n.b()).a()) {
            return -1;
        }
        return ((chtu) this.m.b()).a(messageCoreData.w());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void j(MessageCoreData messageCoreData) {
        aymo aymoVar = this.v;
        this.l.b(messageCoreData, !aymoVar.x("key_failed_file_transfer_diagnostics") ? emwy.a : (emwy) ((evwl) aymoVar.h("key_failed_file_transfer_diagnostics")).a(emwy.a, evrr.a()), !aymoVar.x("key_failed_file_transfer_details") ? emws.a : (emws) ((evwl) aymoVar.h("key_failed_file_transfer_details")).a(emws.a, evrr.a()), Optional.empty());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C(parcel, i);
    }

    public ProcessFileTransferAction(bbfn bbfnVar, ayqn ayqnVar, cggg cgggVar, fcsu fcsuVar, fcsu fcsuVar2, cogw cogwVar, ajhd ajhdVar, dqsn dqsnVar, Optional optional, fcsu fcsuVar3, coyz coyzVar, fcsu fcsuVar4, fcsu fcsuVar5, Parcel parcel) {
        super(parcel, elgm.PROCESS_FILE_TRANSFER_ACTION);
        this.j = bbfnVar;
        this.b = ayqnVar;
        this.i = cgggVar;
        this.c = fcsuVar;
        this.d = fcsuVar2;
        this.e = cogwVar;
        this.f = ajhdVar;
        this.k = dqsnVar;
        this.g = optional;
        this.h = fcsuVar3;
        this.l = coyzVar;
        this.n = fcsuVar4;
        this.m = fcsuVar5;
    }
}
