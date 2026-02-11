package defpackage;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.datamodel.data.MessageData;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.data.message.part.MessagePartCoreData;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import io.grpc.Status;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bbhd extends cayv {
    public static final cqce a = cqce.g("Bugle", "RequestLinkPreviewAction");
    public static final dzfh b = new dzfh("LinkPreviewFetchLatency");
    public final fcsu c;
    public final bbgw d;
    public final cogw e;
    public final bxlc f;
    public final bbfn g;
    private final eosc h;
    private final fcsu i;
    private final byeb j;
    private final bbdl k;
    private final afhk l;
    private final dzuc m;
    private final arhq n;
    private final fcsu o;
    private final Context p;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bbhd(eosc eoscVar, fcsu fcsuVar, fcsu fcsuVar2, bbgw bbgwVar, byeb byebVar, bbdl bbdlVar, cogw cogwVar, bxlc bxlcVar, bbfn bbfnVar, afhk afhkVar, dzuc dzucVar, arhq arhqVar, fcsu fcsuVar3, Context context) {
        this.h = eoscVar;
        this.c = fcsuVar;
        this.i = fcsuVar2;
        this.d = bbgwVar;
        this.j = byebVar;
        this.k = bbdlVar;
        this.e = cogwVar;
        this.f = bxlcVar;
        this.g = bbfnVar;
        this.l = afhkVar;
        this.m = dzucVar;
        this.n = arhqVar;
        this.o = fcsuVar3;
        this.p = context;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void o(MessageCoreData messageCoreData, String str) {
        bbdl bbdlVar = this.k;
        long jO = messageCoreData.o();
        axcy axcyVarD = bbdlVar.d();
        List listSingletonList = Collections.singletonList(axcyVarD.a());
        this.j.k(Optional.empty(), messageCoreData.A(), axcyVarD, axcyVarD.a(), listSingletonList, 210, 1 + jO, -1L);
        p(messageCoreData, str);
        afhk afhkVar = this.l;
        if (afhkVar.a() == -1) {
            afhkVar.a.d(jO);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void p(MessageCoreData messageCoreData, String str) {
        String[] strArr = bpxj.a;
        bpvi bpviVar = new bpvi();
        bpviVar.n(messageCoreData.C());
        bpviVar.o(str);
        bpviVar.f(messageCoreData.o());
        ((bbfz) this.c.b()).b(bpviVar.a(), messageCoreData.A());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void q(ConversationIdType conversationIdType, MessageIdType messageIdType, String str) {
        String[] strArr = bpxj.a;
        bpvi bpviVar = new bpvi();
        bpviVar.n(messageIdType);
        bpviVar.o(str);
        bpviVar.f(Long.MAX_VALUE);
        bpviVar.l(true);
        ((bbfz) this.c.b()).b(bpviVar.a(), conversationIdType);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv, defpackage.cazg
    public final caya a() {
        caxz caxzVarL = caya.l();
        caxzVarL.c(4);
        pzh pzhVar = new pzh();
        pzhVar.c = true;
        pzhVar.c(2);
        caxk caxkVar = (caxk) caxzVarL;
        caxkVar.a = pzhVar.a();
        caxzVarL.b(caze.WORKMANAGER_ONLY);
        caxkVar.c = elgm.REQUEST_LINK_PREVIEW_ACTION;
        return caxzVarL.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final eieu b() {
        return eiiy.k("RequestLinkPreviewHandler");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final evuo d() {
        return cawc.a.getParserForType();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02a4  */
    @Override // defpackage.cayv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final /* synthetic */ eiju j(cayy cayyVar, evuh evuhVar) {
        Object obj;
        ParticipantsTable.BindData bindDataB;
        Object objB;
        MessageCoreData messageCoreDataW;
        cawc cawcVar = (cawc) evuhVar;
        MessageIdType messageIdTypeB = bary.b(cawcVar.c);
        int iA = elmp.a(cawcVar.d);
        int i = iA == 0 ? 1 : iA;
        if (messageIdTypeB.c()) {
            cqbd cqbdVarE = a.e();
            cqbdVarE.I("Message Id is empty or null.");
            cqbdVarE.d(messageIdTypeB);
            cqbdVarE.r();
            return eijx.e(cbcw.i());
        }
        final MessageCoreData messageCoreDataW2 = ((baxe) this.i.b()).w(messageIdTypeB);
        if (messageCoreDataW2 == null) {
            cqbd cqbdVarE2 = a.e();
            cqbdVarE2.I("Retrieved MessageData is null.");
            cqbdVarE2.d(messageIdTypeB);
            cqbdVarE2.r();
            return eijx.e(cbcw.i());
        }
        List listB = cdsc.b(messageCoreDataW2.as());
        if (listB.size() == 1) {
            obj = (String) listB.get(0);
        } else {
            if (listB.size() > 1) {
                cqbd cqbdVarC = a.c();
                cqbdVarC.I("Multiple links:");
                cqbdVarC.d(messageCoreDataW2.C());
                cqbdVarC.r();
                n(messageCoreDataW2.C(), 7, i);
            } else {
                ArrayList arrayList = ((MessageData) messageCoreDataW2).i;
                if (!arrayList.isEmpty()) {
                    MessagePartCoreData messagePartCoreData = (MessagePartCoreData) arrayList.get(0);
                    if (messagePartCoreData.bo()) {
                        Optional optionalA = cdsc.a(messagePartCoreData.S());
                        if (optionalA.isPresent() && csss.b((String) optionalA.get())) {
                            obj = optionalA.get();
                        }
                    }
                }
            }
            obj = null;
        }
        if (obj == null) {
            cqbd cqbdVarC2 = a.c();
            cqbdVarC2.I("No link extracted from message with:");
            cqbdVarC2.d(messageIdTypeB);
            cqbdVarC2.r();
            return eijx.e(cbcw.i());
        }
        if (this.n.a()) {
            fcsu fcsuVar = this.c;
            Optional optionalC = bbfz.c(messageIdTypeB);
            if (optionalC.isEmpty()) {
                messageCoreDataW2.A();
                eieu eieuVarK = eiiy.k("LinkPreviewDatabaseOperations#insertDeferredPreviewIfNew");
                try {
                    ecem.b();
                    String[] strArr = bpxj.a;
                    bpvi bpviVar = new bpvi();
                    bpviVar.n(messageIdTypeB);
                    bpviVar.o((String) obj);
                    bpviVar.e(true);
                    final bpvd bpvdVarA = bpviVar.a();
                    final dqsy dqsyVarC = bpxj.c();
                    dqru.b(bpxj.c(), "link_preview", bpvdVarA, new Function() { // from class: bpuz
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj2) {
                            return Long.valueOf(dqsyVarC.Q("link_preview", (dqst) obj2, 4));
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    }, new Consumer() { // from class: bpva
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Consumer
                        /* renamed from: accept */
                        public final void z(Object obj2) {
                            bpvdVarA.v((Long) obj2);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    });
                    eieuVarK.close();
                    return eijx.e(cbcw.i());
                } finally {
                }
            } else {
                boolean zF = this.d.f((bpvd) optionalC.get());
                boolean z = ((bpvd) optionalC.get()).w() && cawcVar.e;
                if (!zF && !z) {
                    cqbd cqbdVarE3 = a.e();
                    cqbdVarE3.I("Preview entry exists but...");
                    cqbdVarE3.B("isExpired", false);
                    cqbdVarE3.B("linkPreviewDeferred", ((bpvd) optionalC.get()).w());
                    cqbdVarE3.B("processDeferredPreviews", cawcVar.e);
                    cqbdVarE3.d(messageIdTypeB);
                    cqbdVarE3.r();
                    return eijx.e(cbcw.i());
                }
            }
        }
        afhk afhkVar = this.l;
        if (!afhkVar.d()) {
            a.r("Action was called but link preview is not enabled.");
            q(messageCoreDataW2.A(), messageIdTypeB, (String) obj);
            if (afhkVar.e() && !afhkVar.g() && (messageCoreDataW = ((baxe) this.i.b()).w(messageIdTypeB)) != null) {
                this.d.g(messageCoreDataW, 6, i);
            }
            return eijx.e(cbcw.i());
        }
        String strAB = messageCoreDataW2.aB();
        if (strAB != null) {
            int i2 = bbbd.a;
            bindDataB = ParticipantsTable.b(strAB);
        } else {
            bindDataB = null;
        }
        if (bindDataB == null) {
            return eijx.e(cbcw.k());
        }
        cczi ccziVar = ccze.s;
        if (((Boolean) ccziVar.e()).booleanValue()) {
            if (bindDataB.aa()) {
                p(messageCoreDataW2, (String) obj);
                cqbd cqbdVarC3 = a.c();
                cqbdVarC3.I("Aborted spam preview:");
                cqbdVarC3.d(messageIdTypeB);
                cqbdVarC3.r();
                n(messageIdTypeB, 10, i);
                return eijx.e(cbcw.k());
            }
            if (!afhkVar.b()) {
                o(messageCoreDataW2, (String) obj);
                cqbd cqbdVarC4 = a.c();
                cqbdVarC4.I("Created onboarding tombstone:");
                cqbdVarC4.d(messageIdTypeB);
                cqbdVarC4.r();
                n(messageIdTypeB, 9, i);
                return eijx.e(cbcw.k());
            }
            if (!bbbd.o(bindDataB)) {
                if (((Boolean) ccziVar.e()).booleanValue()) {
                    if (bbfz.d(messageCoreDataW2.aB()) < ((Integer) ccze.t.e()).intValue()) {
                        if (!m(messageIdTypeB)) {
                            p(messageCoreDataW2, (String) obj);
                            cqbd cqbdVarC5 = a.c();
                            cqbdVarC5.I("Set manual preview:");
                            cqbdVarC5.d(messageIdTypeB);
                            cqbdVarC5.r();
                            n(messageIdTypeB, 11, i);
                            return eijx.e(cbcw.i());
                        }
                    }
                }
            }
        } else {
            if (!bbbd.o(bindDataB)) {
                if (m(messageIdTypeB)) {
                    l(messageCoreDataW2.A(), messageIdTypeB, (String) obj);
                    cqbd cqbdVarC6 = a.c();
                    cqbdVarC6.I("Failed preview:");
                    cqbdVarC6.d(messageIdTypeB);
                    cqbdVarC6.r();
                } else {
                    q(messageCoreDataW2.A(), messageIdTypeB, (String) obj);
                    cqbd cqbdVarC7 = a.c();
                    cqbdVarC7.I("Prevented preview:");
                    cqbdVarC7.d(messageIdTypeB);
                    cqbdVarC7.r();
                }
                n(messageIdTypeB, 8, i);
                return eijx.e(cbcw.i());
            }
            if (!afhkVar.b()) {
                o(messageCoreDataW2, (String) obj);
                cqbd cqbdVarC8 = a.c();
                cqbdVarC8.I("Onboarding preview:");
                cqbdVarC8.d(messageIdTypeB);
                cqbdVarC8.r();
                n(messageIdTypeB, 9, i);
                return eijx.e(cbcw.i());
            }
        }
        if (this.n.a()) {
            cdsn cdsnVar = (cdsn) this.o.b();
            return auvw.c(cdsnVar.b, fcyi.a, fdjz.a, new cdsm(cdsnVar, (String) obj, messageIdTypeB, i, craf.c(this.p).toLanguageTag(), null));
        }
        final MessageIdType messageIdTypeC = messageCoreDataW2.C();
        final ConversationIdType conversationIdTypeA = messageCoreDataW2.A();
        if (messageIdTypeC.c()) {
            return eijx.e(cbcw.k());
        }
        if (conversationIdTypeA.b()) {
            return eijx.e(cbcw.k());
        }
        final boolean zCK = messageCoreDataW2.cK();
        int iA2 = elmp.a(cawcVar.d);
        final int i3 = iA2 == 0 ? 1 : iA2;
        bbgw bbgwVar = this.d;
        synchronized (bbgwVar.s) {
            objB = bbgwVar.t.b(((String) obj) + String.valueOf(messageIdTypeC));
        }
        final dzub dzubVarD = objB == null ? this.m.d() : null;
        final String str = (String) obj;
        eiju eijuVarA = this.d.a(str, messageIdTypeC);
        ejvr ejvrVar = new ejvr() { // from class: bbhb
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj2) {
                eyks eyksVar = (eyks) obj2;
                dzua dzuaVar = eyksVar == null ? dzua.ERROR : bbgw.e(eyksVar) ? dzua.SUCCESS : dzua.UNKNOWN;
                dzub dzubVar = dzubVarD;
                bbhd bbhdVar = this.a;
                bbhdVar.k(dzubVar, dzuaVar);
                if (eyksVar == null) {
                    return Optional.empty();
                }
                MessageIdType messageIdType = messageIdTypeC;
                String str2 = str;
                if (!bbgw.e(eyksVar)) {
                    int i4 = i3;
                    cqbd cqbdVarC9 = bbhd.a.c();
                    cqbdVarC9.I("Empty preview found:");
                    cqbdVarC9.d(messageIdType);
                    cqbdVarC9.r();
                    if (i4 == 3) {
                        bbhdVar.l(conversationIdTypeA, messageIdType, str2);
                        i4 = 3;
                    }
                    bbhdVar.n(messageIdType, 12, i4);
                    return Optional.empty();
                }
                String[] strArr2 = bpxj.a;
                bpvi bpviVar2 = new bpvi();
                bpviVar2.n(messageIdType);
                bpviVar2.o(str2);
                bpviVar2.f(bbhdVar.e.f().toEpochMilli() + bbgw.c);
                bpviVar2.m(eyksVar.c);
                bpviVar2.h(eyksVar.d);
                bpviVar2.j(eyksVar.e);
                bpviVar2.i(eyksVar.f);
                bpviVar2.g(eyksVar.g);
                return Optional.of(bpviVar2.a());
            }
        };
        eosc eoscVar = this.h;
        final int i4 = i3;
        return eijuVarA.h(ejvrVar, eoscVar).e(fbtf.class, new ejvr() { // from class: bbhc
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj2) {
                bbhd bbhdVar = this.a;
                bbhdVar.k(dzubVarD, dzua.ERROR);
                Status.Code code = Status.Code.OK;
                int iOrdinal = ((fbtf) obj2).a.getCode().ordinal();
                MessageIdType messageIdType = messageIdTypeC;
                int i5 = i3;
                if (iOrdinal == 4) {
                    cqbd cqbdVarC9 = bbhd.a.c();
                    cqbdVarC9.I("RPC timeout:");
                    cqbdVarC9.d(messageIdType);
                    cqbdVarC9.r();
                    bbhdVar.n(messageIdType, 3, i5);
                } else if (iOrdinal == 5) {
                    cqbd cqbdVarC10 = bbhd.a.c();
                    cqbdVarC10.I("Preview not found:");
                    cqbdVarC10.d(messageIdType);
                    cqbdVarC10.r();
                    bbhdVar.n(messageIdType, 4, i5);
                } else if (iOrdinal != 14) {
                    cqbd cqbdVarC11 = bbhd.a.c();
                    cqbdVarC11.I("Unknown failure:");
                    cqbdVarC11.d(messageIdType);
                    cqbdVarC11.r();
                    bbhdVar.n(messageIdType, 1, i5);
                } else {
                    cqbd cqbdVarC12 = bbhd.a.c();
                    cqbdVarC12.I("Server unavailable:");
                    cqbdVarC12.d(messageIdType);
                    cqbdVarC12.r();
                    bbhdVar.n(messageIdType, 5, i5);
                }
                ConversationIdType conversationIdType = conversationIdTypeA;
                if (bbhdVar.m(messageIdType)) {
                    bbhdVar.l(conversationIdType, messageIdType, str);
                }
                bxlc bxlcVar = bbhdVar.f;
                String[] strArr2 = bpxj.a;
                bxlcVar.l(conversationIdType, messageIdType, "link_preview");
                return Optional.empty();
            }
        }, eoscVar).h(new ejvr() { // from class: bbha
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj2) {
                Optional optional = (Optional) obj2;
                if (!optional.isPresent()) {
                    return cbcw.m();
                }
                boolean z2 = zCK;
                int i5 = i4;
                MessageCoreData messageCoreData = messageCoreDataW2;
                MessageIdType messageIdType = messageIdTypeC;
                ConversationIdType conversationIdType = conversationIdTypeA;
                bbhd bbhdVar = this.a;
                ((bbfz) bbhdVar.c.b()).b((bpvd) optional.get(), conversationIdType);
                cqbd cqbdVarC9 = bbhd.a.c();
                cqbdVarC9.I("Success:");
                cqbdVarC9.d(messageIdType);
                cqbdVarC9.r();
                bbhdVar.d.h(messageCoreData, (bpvd) optional.get(), i5);
                if (z2) {
                    bbfn bbfnVar = bbhdVar.g;
                    bpvd bpvdVar = (bpvd) optional.get();
                    Context context = bbfnVar.a;
                    if (cpga.g(context) && ((bwwe) bbfnVar.b.b()).f(conversationIdType)) {
                        String strR = bpvdVar.r();
                        if (!TextUtils.isEmpty(strR)) {
                            bbfnVar.e(context.getString(R.string.incoming_link_preview_announcement, strR));
                        }
                    }
                }
                return cbcw.i();
            }
        }, eoscVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void k(dzub dzubVar, dzua dzuaVar) {
        if (dzubVar != null) {
            this.m.f(dzubVar, b, null, dzuaVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void l(ConversationIdType conversationIdType, MessageIdType messageIdType, String str) {
        String[] strArr = bpxj.a;
        bpvi bpviVar = new bpvi();
        bpviVar.n(messageIdType);
        bpviVar.o(str);
        bpviVar.f(Long.MAX_VALUE);
        bpviVar.k(true);
        ((bbfz) this.c.b()).b(bpviVar.a(), conversationIdType);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean m(MessageIdType messageIdType) {
        Optional optionalC = bbfz.c(messageIdType);
        return optionalC.isPresent() && this.d.f((bpvd) optionalC.get());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void n(MessageIdType messageIdType, int i, int i2) {
        MessageCoreData messageCoreDataW = ((baxe) this.i.b()).w(messageIdType);
        if (messageCoreDataW == null) {
            return;
        }
        this.d.g(messageCoreDataW, i, i2);
    }
}
