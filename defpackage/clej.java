package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.apps.messaging.shared.datamodel.action.ChangeParticipantsAction;
import com.google.android.apps.messaging.shared.datamodel.action.ForwardIncomingTypingIndicatorToTachyonAction;
import com.google.android.apps.messaging.shared.datamodel.action.ProcessRcsDeliveryReportAction;
import com.google.android.apps.messaging.shared.datamodel.action.common.Action;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import com.google.android.ims.rcsservice.chatsession.ChatSessionEvent;
import com.google.android.ims.rcsservice.chatsession.ChatSessionMessageEvent;
import com.google.android.ims.rcsservice.chatsession.ChatSessionReportEvent;
import com.google.android.ims.rcsservice.chatsession.GroupChatSessionEvent;
import com.google.android.ims.rcsservice.contacts.CapabilitiesUpdateEvent;
import com.google.android.ims.rcsservice.events.Event;
import com.google.android.ims.rcsservice.filetransfer.FileTransferEvent;
import com.google.android.ims.rcsservice.group.GroupInfo;
import com.google.android.ims.rcsservice.group.UserInfo;
import com.google.android.ims.rcsservice.ims.ImsEvent;
import com.google.android.ims.util.common.RcsIntents;
import com.google.android.rcs.client.messaging.GroupInformation;
import com.google.android.rcs.client.messaging.GroupMember;
import j$.time.Instant;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class clej implements efav {
    public static final cqce a = cqce.g("BugleAction", "IncomingRcsEventProcessor");
    private static final cqbr d = new cqbr(TimeUnit.SECONDS.toMillis(3));
    private static final cqbr e = new cqbr(TimeUnit.SECONDS.toMillis(30));
    private static final ekhx f = ekhx.r(50050, 0);
    private static final eksp g = eksp.c("BugleAction");
    private final ciis A;
    private final coil B;
    private final ciie C;
    private final fcsu D;
    private final fcsu E;
    private final aspp F;
    private final awhr G;
    private final awhr H;
    private final asqx I;
    private final axnv J;
    private final axsf K;
    private final axmc L;
    private final axyf M;
    private final axoi N;
    private final axyh O;
    public final fcsu b;
    public final fcsu c;
    private final aypy h;
    private final ains i;
    private final eygg j;
    private final chwq k;
    private final crqv l;
    private final eygg m;
    private final cogw n;
    private final cldz o;
    private final clec p;
    private final aiwq q;
    private final aypt r;
    private final eosc s;
    private final aypx t;
    private final csuc u;
    private final ajfo v;
    private final cleb w;
    private final cilk x;
    private final cisf y;
    private final cjpo z;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public clej(axnv axnvVar, axsf axsfVar, aypy aypyVar, axmc axmcVar, ains ainsVar, eygg eyggVar, chwq chwqVar, crqv crqvVar, eygg eyggVar2, cogw cogwVar, cldz cldzVar, clec clecVar, aiwq aiwqVar, aypt ayptVar, eosc eoscVar, axyf axyfVar, axoi axoiVar, aypx aypxVar, axyh axyhVar, csuc csucVar, fcsu fcsuVar, ajfo ajfoVar, cilk cilkVar, cleb clebVar, cisf cisfVar, cjpo cjpoVar, ciis ciisVar, coil coilVar, ciie ciieVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, aspp asppVar, awhr awhrVar, awhr awhrVar2, asqx asqxVar) {
        this.J = axnvVar;
        this.K = axsfVar;
        this.h = aypyVar;
        this.L = axmcVar;
        this.i = ainsVar;
        this.j = eyggVar;
        this.k = chwqVar;
        this.l = crqvVar;
        this.m = eyggVar2;
        this.n = cogwVar;
        this.o = cldzVar;
        this.p = clecVar;
        this.q = aiwqVar;
        this.r = ayptVar;
        this.s = eoscVar;
        this.N = axoiVar;
        this.M = axyfVar;
        this.t = aypxVar;
        this.O = axyhVar;
        this.u = csucVar;
        this.b = fcsuVar;
        this.v = ajfoVar;
        this.w = clebVar;
        this.x = cilkVar;
        this.y = cisfVar;
        this.z = cjpoVar;
        this.A = ciisVar;
        this.B = coilVar;
        this.C = ciieVar;
        this.D = fcsuVar2;
        this.E = fcsuVar3;
        this.c = fcsuVar4;
        this.F = asppVar;
        this.G = awhrVar;
        this.H = awhrVar2;
        this.I = asqxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void e(Action action, cldb cldbVar) {
        this.z.p(cldbVar);
        action.q(cldbVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.efav
    public final String a() {
        return "IncomingRcsEventProcessor";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.efav
    public final void b(Event event) {
        c(event, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0704  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0704 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0785  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0952  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x09f9  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x09f9 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0ab1  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0ace  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0b98  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0970 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Event event, cldb cldbVar) {
        Optional optionalEmpty;
        asxh asxhVar;
        List list;
        Set set;
        cqce cqceVar = a;
        cqbd cqbdVarD = cqceVar.d();
        cqbdVarD.K(f.contains(Integer.valueOf(event.h)) ? e : d, Integer.valueOf(event.h));
        cqbdVarD.I("processing RCS engine event:");
        cqbdVarD.I(event);
        cqbdVarD.r();
        int i = event.g;
        if (i == 2) {
            String str = null;
            if (event.h == 20012) {
                coil coilVar = this.B;
                FileTransferEvent fileTransferEvent = (FileTransferEvent) event;
                final String str2 = fileTransferEvent.a;
                if (str2 != null) {
                    colw colwVarB = comb.b();
                    colwVarB.A("getVerifiedTransferId-file_transfer");
                    colwVarB.e(new Function() { // from class: coiu
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            coma comaVar = (coma) obj;
                            eksp ekspVar = coiy.a;
                            comaVar.c(str2);
                            return comaVar;
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    });
                    if (((cokk) colwVarB.b().l()) != null) {
                        eksl ekslVar = (eksl) coiy.a.h();
                        ekslVar.X(coie.a, str2);
                        ((eksl) ekslVar.h("com/google/android/apps/messaging/shared/transfer/RcsFileTransferProgressCallbackAdapter", "getVerifiedTransferId", 84, "RcsFileTransferProgressCallbackAdapter.java")).q("Unverified transfer ID is verified as the transfer ID");
                        str = str2;
                        if (ejwk.c(str)) {
                            ((eksl) ((eksl) coiy.a.j()).h("com/google/android/apps/messaging/shared/transfer/RcsFileTransferProgressCallbackAdapter", "onFileTransferProgress", 48, "RcsFileTransferProgressCallbackAdapter.java")).q("No valid file transfer ID in file transfer progress event.");
                        } else {
                            int iG = fileTransferEvent.g();
                            int i2 = fileTransferEvent.i();
                            cohi cohiVar = new cohi();
                            cohiVar.b(iG);
                            cohiVar.c(i2);
                            ((coiy) coilVar).b.b(str, cohiVar.d());
                        }
                    } else {
                        brdr brdrVarD = MessagesTable.d();
                        brdrVarD.A("getVerifiedTransferId-messages");
                        brdrVarD.h(new Function() { // from class: coiv
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj) {
                                brec brecVar = (brec) obj;
                                eksp ekspVar = coiy.a;
                                brecVar.N(basd.a(str2));
                                return brecVar;
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        });
                        final MessagesTable.BindData bindData = (MessagesTable.BindData) brdrVarD.b().l();
                        if (bindData == null) {
                            eksl ekslVar2 = (eksl) coiy.a.j();
                            ekslVar2.X(coie.a, str2);
                            ((eksl) ekslVar2.h("com/google/android/apps/messaging/shared/transfer/RcsFileTransferProgressCallbackAdapter", "getVerifiedTransferId", 99, "RcsFileTransferProgressCallbackAdapter.java")).q("Unverified transfer ID has no associating file transfer data or message data.");
                        } else {
                            str = (String) comb.e(bindData.E(), new Function() { // from class: coiw
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo536andThen(Function function) {
                                    return Function$CC.$default$andThen(this, function);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                public final Object apply(Object obj) {
                                    cokk cokkVar = (cokk) obj;
                                    eksl ekslVar3 = (eksl) coiy.a.h();
                                    MessagesTable.BindData bindData2 = bindData;
                                    ekslVar3.X(cqnc.a, bindData2.E().b());
                                    ekslVar3.X(cqnc.e, bindData2.I().b);
                                    ekslVar3.X(coie.a, cokkVar.r());
                                    ((eksl) ekslVar3.h("com/google/android/apps/messaging/shared/transfer/RcsFileTransferProgressCallbackAdapter", "getVerifiedTransferId", 113, "RcsFileTransferProgressCallbackAdapter.java")).q("Unverified transfer ID is verified as the RCS message ID.");
                                    return cokkVar.r();
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Function compose(Function function) {
                                    return Function$CC.$default$compose(this, function);
                                }
                            }, new Supplier() { // from class: coix
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Supplier
                                public final Object get() {
                                    eksl ekslVar3 = (eksl) coiy.a.h();
                                    MessagesTable.BindData bindData2 = bindData;
                                    ekslVar3.X(cqnc.a, bindData2.E().b());
                                    ekslVar3.X(cqnc.e, bindData2.I().b);
                                    ((eksl) ekslVar3.h("com/google/android/apps/messaging/shared/transfer/RcsFileTransferProgressCallbackAdapter", "getVerifiedTransferId", 123, "RcsFileTransferProgressCallbackAdapter.java")).q("Unverified transfer ID is verified as the RCS message ID but no file transfer data found using it.");
                                    return null;
                                }
                            });
                        }
                        if (ejwk.c(str)) {
                        }
                    }
                } else {
                    str = str2;
                    if (ejwk.c(str)) {
                    }
                }
            } else if (event instanceof FileTransferEvent) {
                FileTransferEvent fileTransferEvent2 = (FileTransferEvent) event;
                String str3 = fileTransferEvent2.a;
                if (TextUtils.isEmpty(str3)) {
                    optionalEmpty = Optional.empty();
                } else {
                    List listH = ((cokd) this.E.b()).h(str3, comc.DOWNLOAD);
                    if (listH.isEmpty()) {
                        optionalEmpty = Optional.empty();
                    } else {
                        if (listH.size() > 1) {
                            throw new IllegalStateException("Invalid database state. Found " + listH.size() + " entries in the FileTransferTable for the same download Id.");
                        }
                        MessageCoreData messageCoreDataW = ((baxe) this.c.b()).w(((cokk) listH.get(0)).o());
                        optionalEmpty = (messageCoreDataW == null || messageCoreDataW.F().f().isEmpty()) ? Optional.empty() : Optional.of(messageCoreDataW.F());
                    }
                }
                Event fileTransferEvent3 = optionalEmpty.isPresent() ? new FileTransferEvent(fileTransferEvent2.h, fileTransferEvent2.j, fileTransferEvent2.i, (String) optionalEmpty.map(new Function() { // from class: cleg
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        cqce cqceVar2 = clej.a;
                        return ((basd) obj).b;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                }).orElse(null), fileTransferEvent2.b) : event;
                e(((axwy) this.r).b(fileTransferEvent3), cldbVar);
            }
        } else if (i == 3) {
            cqca.d("BugleRcs", "Receiving Ims Event, eventCode = %s", Integer.valueOf(event.h));
            int i3 = event.h;
            if (i3 != 30001 && i3 != 30002) {
                switch (i3) {
                    case 30010:
                    case 30011:
                    case 30012:
                        break;
                    case 30013:
                        eksp ekspVar = g;
                        ((eksl) ekspVar.n().h("com/google/android/apps/messaging/shared/receiver/rcsprocessor/IncomingRcsEventProcessor", "onReceiveImsEvent", 715, "IncomingRcsEventProcessor.java")).t("IncomingRcsEventProcessor: start onCapabilitiesUpdated with event %s", event);
                        cldz cldzVar = this.o;
                        CapabilitiesUpdateEvent capabilitiesUpdateEvent = (CapabilitiesUpdateEvent) event;
                        ((eksl) asys.a.n().h("com/google/android/apps/messaging/shared/chatapi/capabilities/provider/RcsCapabilityEventHandlerProxy", "onCapabilitiesUpdated", 43, "RcsCapabilityEventHandlerProxy.java")).t("RcsCapabilityEventHandlerProxy: start onCapabilitiesUpdated with event %s", capabilitiesUpdateEvent);
                        asys asysVar = (asys) cldzVar;
                        if (((eoth) ((apjy) asysVar.d).a.b()).a("bugle.enable_bot_id_resolver")) {
                            Optional optional = capabilitiesUpdateEvent.b.j;
                            if (!optional.isPresent() || ((String) optional.get()).isEmpty()) {
                                asxhVar = asysVar.b;
                                ((eksl) asxh.b.n().h("com/google/android/apps/messaging/shared/chatapi/capabilities/provider/DualRegistrationNetworkCapabilitiesProvider", "onCapabilitiesUpdated", 326, "DualRegistrationNetworkCapabilitiesProvider.java")).t("DualRegistrationNetworkCapabilitiesProvider: start onCapabilitiesUpdated for event %s", capabilitiesUpdateEvent);
                                synchronized (asxhVar.g) {
                                    list = (List) asxhVar.f.remove(capabilitiesUpdateEvent.a);
                                }
                                eksp ekspVar2 = asxh.b;
                                ((eksl) ekspVar2.n().h("com/google/android/apps/messaging/shared/chatapi/capabilities/provider/DualRegistrationNetworkCapabilitiesProvider", "onCapabilitiesUpdated", 332, "DualRegistrationNetworkCapabilitiesProvider.java")).t("DualRegistrationNetworkCapabilitiesProvider: pendingEvents.remove returns completers %s", list);
                                if (list == null) {
                                    aubq aubqVarA = ((asqx) asxhVar.d.b()).a(capabilitiesUpdateEvent.a, false);
                                    auvh.a(asxhVar.e(aubqVarA, capabilitiesUpdateEvent.b));
                                    ((eksl) ekspVar2.n().h("com/google/android/apps/messaging/shared/chatapi/capabilities/provider/DualRegistrationNetworkCapabilitiesProvider", "onCapabilitiesUpdated", 344, "DualRegistrationNetworkCapabilitiesProvider.java")).D("DualRegistrationNetworkCapabilitiesProvider: notifyRcsCapabilitiesUpdate for endpoint %s and capabilities() %s", cqcv.b(aubqVarA.d), capabilitiesUpdateEvent.b);
                                } else {
                                    Iterator it = list.iterator();
                                    while (it.hasNext()) {
                                        ((kog) it.next()).b(capabilitiesUpdateEvent.b);
                                    }
                                }
                                ((eksl) ekspVar.n().h("com/google/android/apps/messaging/shared/receiver/rcsprocessor/IncomingRcsEventProcessor", "onReceiveImsEvent", 718, "IncomingRcsEventProcessor.java")).t("IncomingRcsEventProcessor: end onCapabilitiesUpdated with event %s", event);
                                break;
                            } else {
                                aqaq aqaqVar = asysVar.e;
                                if (aqaqVar.a()) {
                                    if (aqaqVar.a()) {
                                        String str4 = capabilitiesUpdateEvent.a;
                                        cqce cqceVar2 = cmvy.a;
                                        if (!alwh.i(str4)) {
                                        }
                                        ((eksl) ekspVar.n().h("com/google/android/apps/messaging/shared/receiver/rcsprocessor/IncomingRcsEventProcessor", "onReceiveImsEvent", 718, "IncomingRcsEventProcessor.java")).t("IncomingRcsEventProcessor: end onCapabilitiesUpdated with event %s", event);
                                    }
                                    asxhVar = asysVar.b;
                                    ((eksl) asxh.b.n().h("com/google/android/apps/messaging/shared/chatapi/capabilities/provider/DualRegistrationNetworkCapabilitiesProvider", "onCapabilitiesUpdated", 326, "DualRegistrationNetworkCapabilitiesProvider.java")).t("DualRegistrationNetworkCapabilitiesProvider: start onCapabilitiesUpdated for event %s", capabilitiesUpdateEvent);
                                    synchronized (asxhVar.g) {
                                    }
                                }
                                cmex cmexVar = asysVar.c;
                                synchronized (cmexVar.h) {
                                    set = (Set) cmexVar.i.remove(capabilitiesUpdateEvent.a);
                                }
                                if (set != null) {
                                    Iterator it2 = set.iterator();
                                    while (it2.hasNext()) {
                                        ((kog) it2.next()).b(capabilitiesUpdateEvent.b);
                                    }
                                }
                                ((eksl) ekspVar.n().h("com/google/android/apps/messaging/shared/receiver/rcsprocessor/IncomingRcsEventProcessor", "onReceiveImsEvent", 718, "IncomingRcsEventProcessor.java")).t("IncomingRcsEventProcessor: end onCapabilitiesUpdated with event %s", event);
                            }
                        }
                        break;
                    case 30014:
                        String str5 = ((ImsEvent) event).b;
                        if (str5 == null) {
                            cqbd cqbdVarE = cqceVar.e();
                            cqbdVarE.I("Request for a capabilities exchange failed because there was no remote user");
                            cqbdVarE.r();
                            break;
                        } else {
                            auvh.h(this.G.d(this.I.a(str5, false)));
                            break;
                        }
                    case 30015:
                        String str6 = ((ImsEvent) event).b;
                        if (str6 == null) {
                            cqbd cqbdVarE2 = cqceVar.e();
                            cqbdVarE2.I("Request for a capabilities exchange if not cached failed because there was no remote user");
                            cqbdVarE2.r();
                            break;
                        } else {
                            auvh.h(this.H.d(this.I.a(str6, false)));
                            break;
                        }
                    default:
                        switch (i3) {
                            case 30050:
                                if (event instanceof ImsEvent) {
                                    ImsEvent imsEvent = (ImsEvent) event;
                                    String str7 = imsEvent.e;
                                    String str8 = imsEvent.d;
                                    String str9 = imsEvent.b;
                                    String str10 = imsEvent.f;
                                    ((chza) ((cqbm) this.m.b()).a()).o(chyx.NO_HINT);
                                    cqbd cqbdVarA = cqceVar.a();
                                    cqbdVarA.I("Attempting to add vsmsToken");
                                    cqbdVarA.B("token available", !TextUtils.isEmpty(str7));
                                    cqbdVarA.B("imsi available", !TextUtils.isEmpty(str8));
                                    cqbdVarA.B("msisdn available", !TextUtils.isEmpty(str9));
                                    cqbdVarA.r();
                                    if (str7 != null && str8 != null && str9 != null) {
                                        cqceVar.m("Received VsmsToken and msisdn");
                                        eiju eijuVarE = this.u.a(str8, str9, str7).e(Throwable.class, new ejvr() { // from class: cleh
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.ejvr
                                            public final Object apply(Object obj) {
                                                clej.a.s("Could not save Verified SMS token", (Throwable) obj);
                                                return false;
                                            }
                                        }, eoqg.a);
                                        if (cldbVar != null) {
                                            cldbVar.q("UpdateVerifiedSmsToken", eijuVarE);
                                        }
                                    }
                                    cqbd cqbdVarA2 = cqceVar.a();
                                    cqbdVarA2.I("Attempting to add Chatbot Directory Url");
                                    cqbdVarA2.B("url available", !TextUtils.isEmpty(str10));
                                    cqbdVarA2.r();
                                    if (str10 != null) {
                                        cqceVar.m("Received ChatbotDirectoryUrl");
                                        if (((Boolean) aspu.b.e()).booleanValue()) {
                                            eiju eijuVarB = this.F.b(str10);
                                            if (cldbVar != null) {
                                                cldbVar.q("StoreOrUpdateChatbotDirectoryUrl", eijuVarB);
                                                break;
                                            }
                                        }
                                    }
                                } else {
                                    cqceVar.m("CONFIGURATION_UPDATED event was not an ImsEvent");
                                    break;
                                }
                                break;
                            default:
                                switch (i3) {
                                    case 30100:
                                    case 30102:
                                    case 30104:
                                    case 30105:
                                        cqbd cqbdVarD2 = cqceVar.d();
                                        cqbdVarD2.I("global handler ignoring ImsEvent");
                                        cqbdVarD2.I(event);
                                        cqbdVarD2.r();
                                        break;
                                    case 30101:
                                        this.i.g("Bugle.Rcs.Ims.Registration.Failed.Counts", event.i);
                                        break;
                                    case 30103:
                                        break;
                                    case 30106:
                                        ((chza) ((cqbm) this.m.b()).a()).o(chyx.NO_HINT);
                                        long j = event.i;
                                        if (j == 100) {
                                            ((ajkv) this.j.b()).f(j == 100);
                                            this.z.o();
                                            break;
                                        } else if (j == 101) {
                                            j = 101;
                                            ((ajkv) this.j.b()).f(j == 100);
                                            this.z.o();
                                        }
                                        break;
                                    default:
                                        this.i.e("Bugle.Rcs.Ims.Code.Unknown.Counts", i3);
                                        cqaz.c("unknown ImsEvent ".concat(String.valueOf(cqcv.b(event.toString()))));
                                        break;
                                }
                            case 30051:
                            case 30052:
                            case 30053:
                            case 30054:
                            case 30055:
                            case 30056:
                            case 30057:
                            case 30058:
                                break;
                        }
                }
            } else {
                cqbd cqbdVarE3 = cqceVar.e();
                cqbdVarE3.I("Ignoring deprecated event ");
                cqbdVarE3.I(event);
                cqbdVarE3.r();
            }
        } else if (i == 4 || i == 5) {
            cqaz.k(event instanceof ChatSessionEvent);
            int i4 = event.h;
            if (i4 == 50009) {
                cqbd cqbdVarE4 = cqceVar.e();
                cqbdVarE4.I("Ignoring deprecated event ");
                cqbdVarE4.I(event);
                cqbdVarE4.r();
            } else if (i4 != 50050) {
                switch (i4) {
                    case 50001:
                    case 50004:
                        break;
                    case 50002:
                        ciis ciisVar = this.A;
                        ChatSessionEvent chatSessionEvent = (ChatSessionEvent) event;
                        final ciio ciioVar = (ciio) ciip.a.createBuilder();
                        long j2 = chatSessionEvent.j;
                        ciioVar.copyOnWrite();
                        ((ciip) ciioVar.instance).c = j2;
                        if (chatSessionEvent instanceof GroupChatSessionEvent) {
                            GroupChatSessionEvent groupChatSessionEvent = (GroupChatSessionEvent) chatSessionEvent;
                            GroupInfo groupInfo = groupChatSessionEvent.c;
                            if (groupInfo != null) {
                                String str11 = groupInfo.c;
                                String str12 = groupInfo.d;
                                String str13 = groupInfo.a;
                                if (!TextUtils.isEmpty(str11)) {
                                    ciioVar.copyOnWrite();
                                    ciip ciipVar = (ciip) ciioVar.instance;
                                    str11.getClass();
                                    ciipVar.d = str11;
                                }
                                if (!TextUtils.isEmpty(str12)) {
                                    ciioVar.copyOnWrite();
                                    ciip ciipVar2 = (ciip) ciioVar.instance;
                                    str12.getClass();
                                    ciipVar2.e = str12;
                                }
                                if (!TextUtils.isEmpty(str13)) {
                                    ciioVar.copyOnWrite();
                                    ciip ciipVar3 = (ciip) ciioVar.instance;
                                    str13.getClass();
                                    ciipVar3.f = str13;
                                }
                            }
                            GroupInformation groupInformation = groupChatSessionEvent.d;
                            if (groupInformation != null) {
                                groupInformation.b().ifPresent(new Consumer() { // from class: ciir
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Consumer
                                    /* renamed from: accept */
                                    public final void z(Object obj) {
                                        cihy cihyVar = (cihy) cihz.a.createBuilder();
                                        boolean zA = ((efel) obj).a();
                                        cihyVar.copyOnWrite();
                                        ((cihz) cihyVar.instance).b = zA;
                                        cihz cihzVar = (cihz) cihyVar.build();
                                        ciio ciioVar2 = ciioVar;
                                        ciioVar2.copyOnWrite();
                                        ciip ciipVar4 = (ciip) ciioVar2.instance;
                                        ciip ciipVar5 = ciip.a;
                                        cihzVar.getClass();
                                        ciipVar4.g = cihzVar;
                                        ciipVar4.b |= 1;
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                        return Consumer$CC.$default$andThen(this, consumer);
                                    }
                                });
                            }
                        }
                        ((cazj) ciisVar.a.a.b()).a(cbcu.f("group_session_started", (ciip) ciioVar.build()));
                        break;
                    case 50003:
                        this.i.g("Bugle.Rcs.Chat.Start.Failed.Counts", event.i);
                        if (event instanceof GroupChatSessionEvent) {
                            if (((GroupChatSessionEvent) event).c != null) {
                                cqbd cqbdVarA3 = cqceVar.a();
                                cqbdVarA3.I("Session started failed for an already established group.");
                                cqbdVarA3.r();
                                break;
                            } else {
                                ciie ciieVar = this.C;
                                ciic ciicVar = (ciic) ciid.a.createBuilder();
                                long j3 = event.j;
                                ciicVar.copyOnWrite();
                                ((ciid) ciicVar.instance).b = j3;
                                ((cazj) ciieVar.a.b()).a(cbcu.f("group_session_start_failed", (ciid) ciicVar.build()));
                                break;
                            }
                        }
                        break;
                    case 50005:
                        cqbd cqbdVarD3 = cqceVar.d();
                        cqbdVarD3.H(event.j);
                        cqbdVarD3.I("session terminated");
                        cqbdVarD3.r();
                        break;
                    default:
                        switch (i4) {
                            case 50020:
                            case 50021:
                                ChatSessionEvent chatSessionEvent2 = (ChatSessionEvent) event;
                                Bundle bundle = new Bundle();
                                bundle.putString(RcsIntents.EXTRA_USER_ID, chatSessionEvent2.a);
                                bundle.putLong("rcs.intent.extra.sessionid", chatSessionEvent2.j);
                                bundle.putInt(RcsIntents.EXTRA_EVENT, chatSessionEvent2.h);
                                bundle.putLong(RcsIntents.EXTRA_TIMESTAMP, this.n.f().toEpochMilli());
                                if (chatSessionEvent2 instanceof GroupChatSessionEvent) {
                                    GroupChatSessionEvent groupChatSessionEvent2 = (GroupChatSessionEvent) chatSessionEvent2;
                                    bundle.putString(RcsIntents.EXTRA_REFERRER, groupChatSessionEvent2.b);
                                    bundle.putParcelable(RcsIntents.EXTRA_GROUP_INFO, groupChatSessionEvent2.c);
                                }
                                axmc axmcVar = this.L;
                                bxkp bxkpVar = (bxkp) axmcVar.c.b();
                                bxkpVar.getClass();
                                byeb byebVar = (byeb) axmcVar.d.b();
                                byebVar.getClass();
                                bbdl bbdlVar = (bbdl) axmcVar.e.b();
                                bbdlVar.getClass();
                                cogw cogwVar = (cogw) axmcVar.f.b();
                                cogwVar.getClass();
                                dqsn dqsnVar = (dqsn) axmcVar.g.b();
                                dqsnVar.getClass();
                                cicm cicmVar = (cicm) axmcVar.h.b();
                                cicmVar.getClass();
                                e(new ChangeParticipantsAction(axmcVar.a, axmcVar.b, bxkpVar, byebVar, bbdlVar, cogwVar, dqsnVar, cicmVar, axmcVar.i, axmcVar.j, bundle), cldbVar);
                                break;
                            default:
                                switch (i4) {
                                    case 50030:
                                    case 50031:
                                        this.v.e(ajfo.e);
                                        cqaz.k(event instanceof ChatSessionMessageEvent);
                                        ChatSessionMessageEvent chatSessionMessageEvent = (ChatSessionMessageEvent) event;
                                        basd basdVarA = basd.a(chatSessionMessageEvent.c);
                                        int i5 = event.h;
                                        long j4 = chatSessionMessageEvent.b;
                                        cqbd cqbdVarC = cqceVar.c();
                                        cqbdVarC.I("Queuing ProcessSentMessageAction for chat session event.");
                                        cqbdVarC.y("eventCode", i5);
                                        cqbdVarC.z("timestamp", j4);
                                        cqbdVarC.h(basdVarA);
                                        cqbdVarC.r();
                                        e(this.h.d(basdVarA, i5, event.i, j4, chatSessionMessageEvent.f), cldbVar);
                                        if (event.h == 50031) {
                                            this.i.g("Bugle.Rcs.Chat.Message.Send.Failed.Counts", event.i);
                                            break;
                                        }
                                        break;
                                    default:
                                        switch (i4) {
                                            case 50034:
                                                break;
                                            case 50035:
                                                break;
                                            default:
                                                switch (i4) {
                                                    case 50037:
                                                    case 50041:
                                                    case 50042:
                                                        break;
                                                    case 50038:
                                                        cqaz.k(event instanceof ChatSessionMessageEvent);
                                                        ChatSessionMessageEvent chatSessionMessageEvent2 = (ChatSessionMessageEvent) event;
                                                        boolean z = chatSessionMessageEvent2.i == 2;
                                                        basd basdVarA2 = basd.a(chatSessionMessageEvent2.c);
                                                        chwp chwpVarI = this.k.i(basdVarA2);
                                                        if (!basd.l(basdVarA2) || chwpVarI == chwp.NONE) {
                                                            cqceVar.q("client side fallback is disabled.");
                                                        } else {
                                                            e(this.K.a(basdVarA2, z), cldbVar);
                                                        }
                                                        if (((Boolean) cixl.a.e()).booleanValue() && !((Boolean) ((cczi) cixl.b.get()).e()).booleanValue() && !chatSessionMessageEvent2.d) {
                                                            ((Optional) this.D.b()).ifPresent(new Consumer() { // from class: clei
                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // java.util.function.Consumer
                                                                /* renamed from: accept */
                                                                public final void z(Object obj) {
                                                                    cqce cqceVar3 = clej.a;
                                                                    auvh.h(((cixm) obj).b());
                                                                }

                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                                                    return Consumer$CC.$default$andThen(this, consumer);
                                                                }
                                                            });
                                                            break;
                                                        }
                                                        break;
                                                    case 50039:
                                                        cqaz.k(event instanceof ChatSessionMessageEvent);
                                                        this.i.g("Bugle.Rcs.Chat.Message.Revoke.Send.Success.Counts", event.i);
                                                        aypx.c();
                                                        basd basdVarA3 = basd.a(((ChatSessionMessageEvent) event).c);
                                                        if (basd.l(basdVarA3)) {
                                                            e(this.O.b(basdVarA3), cldbVar);
                                                            break;
                                                        }
                                                        break;
                                                    case 50040:
                                                        cqaz.k(event instanceof ChatSessionMessageEvent);
                                                        this.i.g("Bugle.Rcs.Chat.Message.Revoke.Send.Failed.Counts", event.i);
                                                        this.t.b();
                                                        break;
                                                    default:
                                                        switch (i4) {
                                                            case 50044:
                                                                d((ChatSessionMessageEvent) event, 4, cldbVar);
                                                                this.i.g("Bugle.Rcs.Chat.Message.Interworked.Sms.Fallback.Counts", event.i);
                                                                break;
                                                            case 50045:
                                                                d((ChatSessionMessageEvent) event, 5, cldbVar);
                                                                this.i.g("Bugle.Rcs.Chat.Message.Interworked.Mms.Fallback.Counts", event.i);
                                                                break;
                                                            case 50046:
                                                                cqbd cqbdVarA4 = cqceVar.a();
                                                                cqbdVarA4.I("RCS group NOTIFY received.");
                                                                cqbdVarA4.r();
                                                                GroupChatSessionEvent groupChatSessionEvent3 = (GroupChatSessionEvent) event;
                                                                cisf cisfVar = this.y;
                                                                long j5 = event.j;
                                                                GroupInformation groupInformation2 = groupChatSessionEvent3.d;
                                                                if (groupInformation2 != null) {
                                                                    ((eksl) cisf.a.n().h("com/google/android/apps/messaging/shared/rcs/groups/notify/ProcessRcsGroupNotifyScheduler", "schedule", 59, "ProcessRcsGroupNotifyScheduler.java")).q("GroupInformation is present. Using GroupInformation to schedule ProccessRcsGroupNotifyHandler");
                                                                    final cirz cirzVar = (cirz) cisa.a.createBuilder();
                                                                    String strE = groupInformation2.e();
                                                                    cirzVar.copyOnWrite();
                                                                    ((cisa) cirzVar.instance).c = strE;
                                                                    String strD = groupInformation2.d();
                                                                    cirzVar.copyOnWrite();
                                                                    ((cisa) cirzVar.instance).d = strD;
                                                                    String strF = groupInformation2.f();
                                                                    cirzVar.copyOnWrite();
                                                                    ((cisa) cirzVar.instance).e = strF;
                                                                    ekgb<GroupMember> ekgbVarA = groupInformation2.a();
                                                                    ArrayList arrayList = new ArrayList();
                                                                    for (GroupMember groupMember : ekgbVarA) {
                                                                        cirl cirlVar = (cirl) cirm.a.createBuilder();
                                                                        String strA = cisf.a(groupMember.a());
                                                                        cirlVar.copyOnWrite();
                                                                        ((cirm) cirlVar.instance).b = strA;
                                                                        boolean zD = groupMember.d();
                                                                        cirlVar.copyOnWrite();
                                                                        ((cirm) cirlVar.instance).d = zD;
                                                                        if (groupMember.b().isPresent()) {
                                                                            String strA2 = cisf.a((effi) groupMember.b().get());
                                                                            cirlVar.copyOnWrite();
                                                                            ((cirm) cirlVar.instance).c = strA2;
                                                                        }
                                                                        arrayList.add((cirm) cirlVar.build());
                                                                    }
                                                                    cirzVar.a(arrayList);
                                                                    cirzVar.copyOnWrite();
                                                                    ((cisa) cirzVar.instance).h = j5;
                                                                    groupInformation2.c().ifPresent(new Consumer() { // from class: cisc
                                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                        @Override // java.util.function.Consumer
                                                                        /* renamed from: accept */
                                                                        public final void z(Object obj) {
                                                                            efgb efgbVar = (efgb) obj;
                                                                            eksp ekspVar3 = cisf.a;
                                                                            final cisg cisgVar = (cisg) cish.a.createBuilder();
                                                                            efgbVar.b().ifPresent(new Consumer() { // from class: cisd
                                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                @Override // java.util.function.Consumer
                                                                                /* renamed from: accept */
                                                                                public final void z(Object obj2) {
                                                                                    Instant instant = (Instant) obj2;
                                                                                    eksp ekspVar4 = cisf.a;
                                                                                    if (instant.toEpochMilli() >= 0) {
                                                                                        cisg cisgVar2 = cisgVar;
                                                                                        evvp evvpVarB = evwz.b(instant);
                                                                                        cisgVar2.copyOnWrite();
                                                                                        cish cishVar = (cish) cisgVar2.instance;
                                                                                        cish cishVar2 = cish.a;
                                                                                        evvpVarB.getClass();
                                                                                        cishVar.c = evvpVarB;
                                                                                        cishVar.b |= 1;
                                                                                    }
                                                                                }

                                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                                                                    return Consumer$CC.$default$andThen(this, consumer);
                                                                                }
                                                                            });
                                                                            efgbVar.a().ifPresent(new Consumer() { // from class: cise
                                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                @Override // java.util.function.Consumer
                                                                                /* renamed from: accept */
                                                                                public final void z(Object obj2) {
                                                                                    eksp ekspVar4 = cisf.a;
                                                                                    String strA3 = ((effi) obj2).a();
                                                                                    cisg cisgVar2 = cisgVar;
                                                                                    cisgVar2.copyOnWrite();
                                                                                    cish cishVar = (cish) cisgVar2.instance;
                                                                                    cish cishVar2 = cish.a;
                                                                                    cishVar.d = strA3;
                                                                                }

                                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                                                                    return Consumer$CC.$default$andThen(this, consumer);
                                                                                }
                                                                            });
                                                                            cish cishVar = (cish) cisgVar.build();
                                                                            cirz cirzVar2 = cirzVar;
                                                                            cirzVar2.copyOnWrite();
                                                                            cisa cisaVar = (cisa) cirzVar2.instance;
                                                                            cisa cisaVar2 = cisa.a;
                                                                            cishVar.getClass();
                                                                            cisaVar.g = cishVar;
                                                                            cisaVar.b |= 1;
                                                                        }

                                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                                                            return Consumer$CC.$default$andThen(this, consumer);
                                                                        }
                                                                    });
                                                                    cisfVar.b.a((cisa) cirzVar.build());
                                                                    break;
                                                                } else {
                                                                    GroupInfo groupInfo2 = groupChatSessionEvent3.c;
                                                                    if (groupInfo2 != null) {
                                                                        ((eksl) cisf.a.n().h("com/google/android/apps/messaging/shared/rcs/groups/notify/ProcessRcsGroupNotifyScheduler", "schedule", 80, "ProcessRcsGroupNotifyScheduler.java")).q("GroupInformation is not present. Using GroupInfo to schedule ProccessRcsGroupNotifyHandler");
                                                                        cirz cirzVar2 = (cirz) cisa.a.createBuilder();
                                                                        cirzVar2.copyOnWrite();
                                                                        ((cisa) cirzVar2.instance).h = j5;
                                                                        String str14 = groupInfo2.c;
                                                                        String str15 = groupInfo2.d;
                                                                        String str16 = groupInfo2.a;
                                                                        if (!TextUtils.isEmpty(str14)) {
                                                                            cirzVar2.copyOnWrite();
                                                                            cisa cisaVar = (cisa) cirzVar2.instance;
                                                                            str14.getClass();
                                                                            cisaVar.c = str14;
                                                                        }
                                                                        if (!TextUtils.isEmpty(str15)) {
                                                                            cirzVar2.copyOnWrite();
                                                                            cisa cisaVar2 = (cisa) cirzVar2.instance;
                                                                            str15.getClass();
                                                                            cisaVar2.d = str15;
                                                                        }
                                                                        if (!TextUtils.isEmpty(str16)) {
                                                                            cirzVar2.copyOnWrite();
                                                                            cisa cisaVar3 = (cisa) cirzVar2.instance;
                                                                            str16.getClass();
                                                                            cisaVar3.e = str16;
                                                                        }
                                                                        List<UserInfo> list2 = groupInfo2.b;
                                                                        ArrayList arrayList2 = new ArrayList();
                                                                        for (UserInfo userInfo : list2) {
                                                                            cirl cirlVar2 = (cirl) cirm.a.createBuilder();
                                                                            String str17 = userInfo.a;
                                                                            cirlVar2.copyOnWrite();
                                                                            cirm cirmVar = (cirm) cirlVar2.instance;
                                                                            str17.getClass();
                                                                            cirmVar.b = str17;
                                                                            boolean z2 = userInfo.d;
                                                                            cirlVar2.copyOnWrite();
                                                                            ((cirm) cirlVar2.instance).d = z2;
                                                                            arrayList2.add((cirm) cirlVar2.build());
                                                                        }
                                                                        cirzVar2.a(arrayList2);
                                                                        cisfVar.b.a((cisa) cirzVar2.build());
                                                                        break;
                                                                    } else {
                                                                        ((eksl) ((eksl) cisf.a.i()).h("com/google/android/apps/messaging/shared/rcs/groups/notify/ProcessRcsGroupNotifyScheduler", "schedule", 53, "ProcessRcsGroupNotifyScheduler.java")).q("Neither GroupInformation nor GroupInfo are present. Not scheduling ProccessRcsGroupNotifyHandler");
                                                                        break;
                                                                    }
                                                                }
                                                            case 50047:
                                                                if (!(event instanceof GroupChatSessionEvent)) {
                                                                    throw new IllegalArgumentException("Received CHATSESSION_CONFERENCE_SUBJECT_CHANGE_RECEIVED event that was not an instance of GroupChatSessionEvent");
                                                                }
                                                                GroupChatSessionEvent groupChatSessionEvent4 = (GroupChatSessionEvent) event;
                                                                GroupInfo groupInfo3 = groupChatSessionEvent4.c;
                                                                if (groupInfo3 != null) {
                                                                    String str18 = groupInfo3.c;
                                                                    String str19 = groupInfo3.a;
                                                                    long j6 = event.j;
                                                                    long j7 = groupChatSessionEvent4.i;
                                                                    if (!TextUtils.isEmpty(str18) && j6 != -1) {
                                                                        cqbd cqbdVarA5 = cqceVar.a();
                                                                        cqbdVarA5.I("CHATSESSION_CONFERENCE_SUBJECT_CHANGE_RECEIVED event with");
                                                                        cqbdVarA5.D("subject", str19);
                                                                        cqbdVarA5.i(event.j);
                                                                        cqbdVarA5.D("groupId", str18);
                                                                        cqbdVarA5.z("timestampMsEpoch", j7);
                                                                        cqbdVarA5.r();
                                                                        cili ciliVar = (cili) cilj.a.createBuilder();
                                                                        ciliVar.copyOnWrite();
                                                                        cilj ciljVar = (cilj) ciliVar.instance;
                                                                        str18.getClass();
                                                                        ciljVar.c = str18;
                                                                        String strB = ejwk.b(str19);
                                                                        ciliVar.copyOnWrite();
                                                                        ((cilj) ciliVar.instance).d = strB;
                                                                        ciliVar.copyOnWrite();
                                                                        ((cilj) ciliVar.instance).e = j6;
                                                                        if (j7 != -1) {
                                                                            evvp evvpVarC = evxc.c(j7);
                                                                            ciliVar.copyOnWrite();
                                                                            cilj ciljVar2 = (cilj) ciliVar.instance;
                                                                            evvpVarC.getClass();
                                                                            ciljVar2.f = evvpVarC;
                                                                            ciljVar2.b |= 1;
                                                                        }
                                                                        ((cazj) this.x.a.b()).a(cbcu.f("update_rcs_group_name", (cilj) ciliVar.build()));
                                                                        break;
                                                                    } else {
                                                                        cqbd cqbdVarE5 = cqceVar.e();
                                                                        cqbdVarE5.I("Received CHATSESSION_CONFERENCE_SUBJECT_CHANGE_RECEIVED with empty groupId or invalid sessionId");
                                                                        cqbdVarE5.i(event.j);
                                                                        cqbdVarE5.r();
                                                                        break;
                                                                    }
                                                                } else {
                                                                    cqbd cqbdVarE6 = cqceVar.e();
                                                                    cqbdVarE6.I("Received CHATSESSION_CONFERENCE_SUBJECT_CHANGE_RECEIVED with null groupInfo");
                                                                    cqbdVarE6.i(event.j);
                                                                    cqbdVarE6.r();
                                                                    break;
                                                                }
                                                            case 50048:
                                                                cqbd cqbdVarD4 = cqceVar.d();
                                                                cqbdVarD4.I("Ignoring CHATSESSION_CPM_GROUP_MANAGEMENT_RESPONSE_RECEIVED");
                                                                cqbdVarD4.I(event);
                                                                cqbdVarD4.r();
                                                                break;
                                                            default:
                                                                switch (i4) {
                                                                    case 50070:
                                                                        ChatSessionReportEvent chatSessionReportEvent = (ChatSessionReportEvent) event;
                                                                        final basd basdVarA4 = basd.a(chatSessionReportEvent.b);
                                                                        final int i6 = chatSessionReportEvent.c;
                                                                        cqnx.c(this.s.submit(eiid.k(new Runnable() { // from class: clee
                                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                            @Override // java.lang.Runnable
                                                                            public final void run() {
                                                                                clej clejVar = this.a;
                                                                                baxe baxeVar = (baxe) clejVar.c.b();
                                                                                basd basdVar = basdVarA4;
                                                                                ((ajhd) clejVar.b.b()).v(basdVar, baxeVar.y(basdVar), i6, enyw.RCS_LEGACY);
                                                                            }
                                                                        })), "BugleRcs", "Failed to log IMDN sent");
                                                                        break;
                                                                    case 50071:
                                                                        ChatSessionReportEvent chatSessionReportEvent2 = (ChatSessionReportEvent) event;
                                                                        final basd basdVarA5 = basd.a(chatSessionReportEvent2.b);
                                                                        final int i7 = chatSessionReportEvent2.c;
                                                                        clec clecVar = this.p;
                                                                        long j8 = event.i;
                                                                        clecVar.a(basdVarA5, i7, j8 == 59 || j8 == 60 || j8 == 62 || j8 == 63 || j8 == 9 || j8 == 1 || j8 == 4 || j8 == 11);
                                                                        this.i.g("Bugle.Rcs.Chat.Report.Failed.Counts", event.i);
                                                                        cqnx.c(this.s.submit(eiid.k(new Runnable() { // from class: cled
                                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                            @Override // java.lang.Runnable
                                                                            public final void run() {
                                                                                clej clejVar = this.a;
                                                                                baxe baxeVar = (baxe) clejVar.c.b();
                                                                                basd basdVar = basdVarA5;
                                                                                MessageCoreData messageCoreDataY = baxeVar.y(basdVar);
                                                                                fcsu fcsuVar = clejVar.b;
                                                                                ((ajhd) fcsuVar.b()).w(basdVar, messageCoreDataY, i7, chwn.a(), enyw.RCS_LEGACY);
                                                                            }
                                                                        })), "BugleRcs", "Failed to log IMDN failure");
                                                                        break;
                                                                    default:
                                                                        this.i.e(event.g == 4 ? "Bugle.Rcs.Groups.Code.Unknown.Counts" : "Bugle.Rcs.Chat.Code.Unknown.Counts", i4);
                                                                        break;
                                                                }
                                                        }
                                                }
                                        }
                                    case 50032:
                                        cqaz.k(event instanceof ChatSessionMessageEvent);
                                        ChatSessionMessageEvent chatSessionMessageEvent3 = (ChatSessionMessageEvent) event;
                                        basd basdVarA6 = basd.a(chatSessionMessageEvent3.c);
                                        int i8 = event.h;
                                        long j9 = chatSessionMessageEvent3.b;
                                        cqbd cqbdVarC2 = cqceVar.c();
                                        cqbdVarC2.I("Queuing ProcessRcsDeliveryReportAction for chat session event.");
                                        cqbdVarC2.y("eventCode", i8);
                                        cqbdVarC2.z("timestamp", j9);
                                        cqbdVarC2.h(basdVarA6);
                                        cqbdVarC2.r();
                                        axyf axyfVar = this.M;
                                        String strF2 = basdVarA6.f();
                                        axye axyeVar = (axye) axyfVar.a.b();
                                        axyeVar.getClass();
                                        chatSessionMessageEvent3.getClass();
                                        e(new ProcessRcsDeliveryReportAction(axyeVar, chatSessionMessageEvent3, strF2), cldbVar);
                                        break;
                                }
                            case 50022:
                            case 50023:
                            case 50024:
                                break;
                        }
                }
            } else if (this.l.p("ditto_active_desktop_id")) {
                axoi axoiVar = this.N;
                long j10 = event.j;
                String str20 = ((ChatSessionEvent) event).a;
                boolean z3 = event.i == 1;
                atxs atxsVar = (atxs) axoiVar.b.b();
                atxsVar.getClass();
                new ForwardIncomingTypingIndicatorToTachyonAction(axoiVar.a, j10, str20, z3, atxsVar).z();
            }
        } else if (i != 6) {
            this.i.e("Bugle.Rcs.Event.Category.Unknown.Counts", event.h);
            cqbd cqbdVarB = cqceVar.b();
            cqbdVarB.I("Unexpected category for");
            cqbdVarB.D("event", event.toString());
            cqbdVarB.r();
        } else {
            cqbd cqbdVarD5 = cqceVar.d();
            cqbdVarD5.I("global handler ignoring locationEvent");
            cqbdVarD5.I(event);
            cqbdVarD5.r();
        }
        this.q.g(event);
        this.w.a(event);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final void d(ChatSessionMessageEvent chatSessionMessageEvent, int i, cldb cldbVar) {
        final basd basdVarA = basd.a(chatSessionMessageEvent.c);
        if (basd.l(basdVarA) && aypb.a(i)) {
            e(this.J.a(basdVarA, i, enyw.RCS_LEGACY), cldbVar);
            auvh.h(this.s.submit(eiid.k(new Runnable() { // from class: clef
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    clej clejVar = this.a;
                    baxe baxeVar = (baxe) clejVar.c.b();
                    basd basdVar = basdVarA;
                    ((ajhd) clejVar.b.b()).t(basdVar, baxeVar.y(basdVar), 25, enyw.RCS_LEGACY);
                }
            })));
        }
    }
}
