package defpackage;

import android.text.TextUtils;
import android.util.Xml;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import com.google.android.rcs.client.messaging.data.ContentType;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import java.io.IOException;
import java.io.StringWriter;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cruf {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/util/spam/SpamReporter");
    public static final ejxr b = cdag.x("spam_reporter_kt_fix_undo_archive_status");
    public final fcsu c;
    public final fcsu d;
    public final fcsu e;
    public final cpgf f;
    public final fcsu g;
    public final fcsu h;
    public final fcsu i;
    public final fcsu j;
    public final dqsn k;
    public final fcsu l;
    public final fcsu m;
    public final fcsu n;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cruf(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, cpgf cpgfVar, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8, dqsn dqsnVar, fcsu fcsuVar9, fcsu fcsuVar10, fcsu fcsuVar11) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        cpgfVar.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        fcsuVar8.getClass();
        dqsnVar.getClass();
        fcsuVar9.getClass();
        fcsuVar10.getClass();
        this.c = fcsuVar;
        this.d = fcsuVar2;
        this.e = fcsuVar3;
        this.f = cpgfVar;
        this.g = fcsuVar4;
        this.h = fcsuVar5;
        this.i = fcsuVar6;
        this.j = fcsuVar7;
        this.k = dqsnVar;
        this.l = fcsuVar9;
        this.m = fcsuVar10;
        this.n = fcsuVar11;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final bvdk a(boolean z, ConversationIdType conversationIdType, ParticipantsTable.BindData bindData) {
        bojh bojhVarR;
        if (z) {
            return bvdk.SPAM_FOLDER;
        }
        bvdk bvdkVar = bvdk.UNARCHIVED;
        return (bindData == null || (bojhVarR = ((bakt) this.h.b()).r(conversationIdType)) == null || bojhVarR.q() != 1 || !bindData.X()) ? bvdkVar : bvdk.BLOCKED_FOLDER;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final crvl b(final crui cruiVar) {
        ecem.b();
        final crvk crvkVar = (crvk) crvl.a.createBuilder();
        crvkVar.copyOnWrite();
        crvl crvlVar = (crvl) crvkVar.instance;
        crvlVar.b |= 32;
        crvlVar.h = cruiVar.e;
        crvkVar.copyOnWrite();
        crvl crvlVar2 = (crvl) crvkVar.instance;
        crvlVar2.b |= 64;
        crvlVar2.i = cruiVar.f;
        int iA = eofq.a(cruiVar.m);
        crvkVar.copyOnWrite();
        crvl crvlVar3 = (crvl) crvkVar.instance;
        crvlVar3.b |= 128;
        crvlVar3.j = iA;
        return (crvl) this.k.c("SpamReporter#updateAndReportSpamStatus", new ejxr() { // from class: crtx
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Removed duplicated region for block: B:32:0x00e6  */
            /* JADX WARN: Removed duplicated region for block: B:38:0x0111  */
            @Override // defpackage.ejxr
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object get() {
                final ParticipantsTable.BindData bindDataB;
                final bvdk bvdkVarS;
                bvdk bvdkVarA;
                final cruf crufVar = this;
                final crui cruiVar2 = cruiVar;
                String str = cruiVar2.c;
                crvk crvkVar2 = crvkVar;
                boolean zJ = true;
                if (str != null) {
                    bindDataB = ((bbca) crufVar.g.b()).b(str);
                    crvkVar2.copyOnWrite();
                    crvl crvlVar4 = (crvl) crvkVar2.instance;
                    crvl crvlVar5 = crvl.a;
                    crvlVar4.b |= 1;
                    crvlVar4.c = str;
                } else {
                    bindDataB = null;
                }
                ConversationIdType conversationIdType = cruiVar2.b;
                if (conversationIdType != null) {
                    bvdkVarS = ((bakt) crufVar.h.b()).s(conversationIdType);
                    crvkVar2.copyOnWrite();
                    crvl crvlVar6 = (crvl) crvkVar2.instance;
                    crvl crvlVar7 = crvl.a;
                    crvlVar6.b |= 8;
                    crvlVar6.f = conversationIdType.a;
                } else {
                    bvdkVarS = null;
                }
                if (bindDataB != null) {
                    if (cruiVar2.j) {
                        boolean zAa = bindDataB.aa();
                        boolean z = cruiVar2.a;
                        if (zAa != z || !fdbq.f(csdm.a(bindDataB.o()), cruiVar2.l)) {
                            final String strR = bindDataB.R();
                            strR.getClass();
                            csdn csdnVar = cruiVar2.l;
                            csdnVar.getClass();
                            bsbs bsbsVarF = ParticipantsTable.f();
                            bsbsVarF.ap("setLocalParticipantStatus");
                            bsbsVarF.z(z);
                            bsbsVarF.A(csdnVar.a());
                            bsbsVarF.U(new Function() { // from class: crty
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo536andThen(Function function) {
                                    return Function$CC.$default$andThen(this, function);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                public final Object apply(Object obj) {
                                    bsbx bsbxVar = (bsbx) obj;
                                    ekrg ekrgVar = cruf.a;
                                    bsbxVar.k(strR);
                                    return bsbxVar;
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Function compose(Function function) {
                                    return Function$CC.$default$compose(this, function);
                                }
                            });
                            int iE = bsbsVarF.b().e();
                            ((bbca) crufVar.g.b()).p(iE, iE != 1 ? "Failed to update participants' spam source." : "Successfully updated participants' spam source.");
                            if (iE > 0) {
                                ((bakt) crufVar.h.b()).R(strR);
                            }
                            if (iE != 1) {
                                zJ = false;
                            }
                            if (zJ) {
                                boolean zAa2 = bindDataB.aa();
                                crvkVar2.copyOnWrite();
                                crvl crvlVar8 = (crvl) crvkVar2.instance;
                                crvl crvlVar9 = crvl.a;
                                crvlVar8.b |= 2;
                                crvlVar8.d = zAa2;
                                int iO = bindDataB.o();
                                crvkVar2.copyOnWrite();
                                crvl crvlVar10 = (crvl) crvkVar2.instance;
                                crvlVar10.b |= 4;
                                crvlVar10.e = iO;
                            }
                        }
                    } else {
                        boolean zAa3 = bindDataB.aa();
                        boolean z2 = cruiVar2.a;
                        if (zAa3 == z2) {
                            csdn csdnVarA = csdm.a(bindDataB.o());
                            csdl csdlVar = cruiVar2.d;
                            csdlVar.getClass();
                            if (!fdbq.f(csdnVarA, new csdn(fcwm.b(csdlVar)))) {
                                String strR2 = bindDataB.R();
                                if (strR2 != null && !fdgn.H(strR2)) {
                                    csea cseaVar = (csea) crufVar.i.b();
                                    String strR3 = bindDataB.R();
                                    strR3.getClass();
                                    cspo cspoVar = new cspo(strR3);
                                    csdl csdlVar2 = cruiVar2.d;
                                    csdlVar2.getClass();
                                    zJ = cseaVar.j(cspoVar, csdlVar2, z2);
                                    if (zJ) {
                                    }
                                }
                            }
                        }
                    }
                }
                if (cruiVar2.f && conversationIdType != null && cruiVar2.m == 3) {
                    if (((Boolean) ((cczi) cruf.b.get()).e()).booleanValue()) {
                        if (cruiVar2.j) {
                            bvdkVarA = cruiVar2.k;
                            if (bvdkVarA != null) {
                            }
                        } else {
                            bvdkVarA = crufVar.a(cruiVar2.a, conversationIdType, bindDataB);
                        }
                    } else if (!cruiVar2.j || (bvdkVarA = cruiVar2.k) == null) {
                        bvdkVarA = crufVar.a(cruiVar2.a, conversationIdType, bindDataB);
                    }
                    if (bvdkVarA != bvdkVarS && crufVar.f.a(conversationIdType, bvdkVarA, cruiVar2.g) && bvdkVarS != null) {
                        crvkVar2.copyOnWrite();
                        crvl crvlVar11 = (crvl) crvkVar2.instance;
                        crvl crvlVar12 = crvl.a;
                        crvlVar11.b |= 16;
                        crvlVar11.g = bvdkVarS.h;
                    }
                }
                int i = ((crvl) crvkVar2.instance).b;
                if ((i & 2) == 0 && (i & 16) == 0) {
                    return null;
                }
                if (bindDataB != null && cruiVar2.a && cruiVar2.d == csdl.b) {
                    Optional optional = (Optional) crufVar.m.b();
                    final fdap fdapVar = new fdap() { // from class: crud
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj) {
                            chrj chrjVar = (chrj) obj;
                            ekrg ekrgVar = cruf.a;
                            chrjVar.getClass();
                            chrjVar.c(bindDataB);
                            return fctx.a;
                        }
                    };
                    optional.ifPresent(new Consumer() { // from class: crue
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            ekrg ekrgVar = cruf.a;
                            fdapVar.invoke(obj);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    });
                }
                crufVar.k.g(new dqsm() { // from class: crub
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.dqsm
                    public final eieu a() {
                        ekrg ekrgVar = cruf.a;
                        return eiiy.a("SpamReporter#updateAndReportSpamStatus#runAfterCommit");
                    }
                }, null, new Runnable() { // from class: cruc
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        final ConversationIdType conversationIdType2;
                        ParticipantsTable.BindData bindData = bindDataB;
                        crui cruiVar3 = cruiVar2;
                        boolean z3 = cruiVar3.e;
                        cruf crufVar2 = crufVar;
                        if (z3 && (conversationIdType2 = cruiVar3.b) != null) {
                            final boolean z4 = cruiVar3.a;
                            if (bindData != null) {
                                boolean zD = bbbe.d(bindData);
                                String strT = bindData.T();
                                if (strT == null || strT.length() == 0) {
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                                if (!zD) {
                                    csrt csrtVar = (csrt) crufVar2.c.b();
                                    int i2 = cruiVar3.n;
                                    int i3 = cruiVar3.o;
                                    String strT2 = bindData.T();
                                    if (strT2 == null || strT2.length() == 0) {
                                        throw new IllegalArgumentException("Failed requirement.");
                                    }
                                    if (conversationIdType2.b()) {
                                        throw new IllegalArgumentException("Failed requirement.");
                                    }
                                    auvw.k(csrtVar.e, null, null, new csrs(csrtVar, bindData, conversationIdType2, z4, i2, i3, null), 3);
                                }
                                if (((Boolean) ((cczi) crtr.b.get()).e()).booleanValue()) {
                                    Optional optional2 = (Optional) crufVar2.j.b();
                                    final fdap fdapVar2 = new fdap() { // from class: crtz
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdap
                                        public final Object invoke(Object obj) {
                                            csiw csiwVar = (csiw) obj;
                                            ekrg ekrgVar = cruf.a;
                                            csiwVar.getClass();
                                            csiwVar.a(conversationIdType2, z4, csir.b);
                                            return fctx.a;
                                        }
                                    };
                                    optional2.ifPresent(new Consumer() { // from class: crua
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Consumer
                                        public final void accept(Object obj) {
                                            ekrg ekrgVar = cruf.a;
                                            fdapVar2.invoke(obj);
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                            return Consumer$CC.$default$andThen(this, consumer);
                                        }
                                    });
                                }
                            }
                            if (!cruiVar3.j && bindData != null) {
                                boolean zD2 = bbbe.d(bindData);
                                final String strT3 = bindData.T();
                                if (strT3 == null || strT3.length() == 0) {
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                                if (z4) {
                                    ekrw ekrwVarG = cruf.a.g();
                                    ekrwVarG.X(eksq.a, "BugleSpam");
                                    ((ekrd) ekrwVarG.h("com/google/android/apps/messaging/shared/util/spam/SpamReporter", "reportToCarrier", 413, "SpamReporter.kt")).q("reporting spam to spam reporting number");
                                    if (zD2) {
                                        final cskk cskkVar = (cskk) crufVar2.e.b();
                                        ejwl.a(!conversationIdType2.b());
                                        ejwl.a(!TextUtils.isEmpty(strT3));
                                        eieu eieuVarK = eiiy.k("RbmSpamReporter#reportRbmSpam");
                                        try {
                                            eiju eijuVarH = eijx.h(new eooy() { // from class: cski
                                                /* JADX DEBUG: Class process forced to load method for inline: elhf.a(elof):elpg */
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.eooy
                                                public final ListenableFuture a() {
                                                    final basd basdVar;
                                                    eksp ekspVar = cskk.a;
                                                    eksl ekslVar = (eksl) ((eksl) ekspVar.h()).h("com/google/android/apps/messaging/shared/util/spam/rbm/RbmSpamReporter", "reportRbmSpamTraced", 106, "RbmSpamReporter.java");
                                                    String str2 = strT3;
                                                    ekslVar.t("RbmSpamReporter: Reporting RBM bot spam: rbmBotId: %s", cqcv.b(str2));
                                                    final cskk cskkVar2 = cskkVar;
                                                    baxe baxeVar = (baxe) cskkVar2.b.b();
                                                    final ConversationIdType conversationIdType3 = conversationIdType2;
                                                    ekgb ekgbVarY = baxeVar.Y(conversationIdType3, 3);
                                                    Optional optionalEmpty = Optional.empty();
                                                    if (ekgbVarY.isEmpty()) {
                                                        basdVar = basd.a;
                                                        ((eksl) ((eksl) ekspVar.j()).h("com/google/android/apps/messaging/shared/util/spam/rbm/RbmSpamReporter", "reportRbmSpamTraced", 118, "RbmSpamReporter.java")).q("RbmSpamReporter: Last RBM message not found, reporting only bot as spam.");
                                                    } else {
                                                        basd basdVarF = ((MessageCoreData) ekis.l(ekgbVarY)).F();
                                                        optionalEmpty = Optional.of((MessageCoreData) ekis.j(ekgbVarY));
                                                        basdVar = basdVarF;
                                                    }
                                                    final aubq aubqVarB = ((asqx) cskkVar2.e.b()).b(str2);
                                                    cskd cskdVar = (cskd) cskkVar2.g.b();
                                                    basdVar.getClass();
                                                    elof elofVar = (elof) elpg.b.createBuilder();
                                                    elofVar.getClass();
                                                    elhf.f(basdVar.f(), elofVar);
                                                    enyw enywVarA = cskdVar.a.a();
                                                    enywVarA.getClass();
                                                    elhf.g(enywVarA, elofVar);
                                                    elhf.i(14, elofVar);
                                                    elhf.h(8, elofVar);
                                                    cskdVar.a(elhf.a(elofVar));
                                                    return ((eiju) optionalEmpty.flatMap(new Function() { // from class: cske
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // java.util.function.Function
                                                        /* renamed from: andThen */
                                                        public final /* synthetic */ Function mo536andThen(Function function) {
                                                            return Function$CC.$default$andThen(this, function);
                                                        }

                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // java.util.function.Function
                                                        public final Object apply(Object obj) {
                                                            return ((MessageCoreData) obj).ag();
                                                        }

                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        public final /* synthetic */ Function compose(Function function) {
                                                            return Function$CC.$default$compose(this, function);
                                                        }
                                                    }).map(new Function() { // from class: cskf
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // java.util.function.Function
                                                        /* renamed from: andThen */
                                                        public final /* synthetic */ Function mo536andThen(Function function) {
                                                            return Function$CC.$default$andThen(this, function);
                                                        }

                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // java.util.function.Function
                                                        public final Object apply(Object obj) {
                                                            eksp ekspVar2 = cskk.a;
                                                            return eijx.e(Optional.of((aubq) obj));
                                                        }

                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        public final /* synthetic */ Function compose(Function function) {
                                                            return Function$CC.$default$compose(this, function);
                                                        }
                                                    }).orElseGet(new Supplier() { // from class: cskg
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // java.util.function.Supplier
                                                        public final Object get() {
                                                            ((eksl) ((eksl) cskk.a.j()).h("com/google/android/apps/messaging/shared/util/spam/rbm/RbmSpamReporter", "getSelfChatEndpoint", 163, "RbmSpamReporter.java")).q("RbmSpamReporter: selfId not present in message, falling back to conversation self identity.");
                                                            return ((chtk) cskkVar2.h.b()).e(conversationIdType3);
                                                        }
                                                    })).i(new eooz() { // from class: cskj
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
                                                        /* JADX DEBUG: Multi-variable search result rejected for r6v8, resolved type: E */
                                                        /* JADX WARN: Multi-variable type inference failed */
                                                        @Override // defpackage.eooz
                                                        public final ListenableFuture a(Object obj) {
                                                            eiju eijuVarE;
                                                            Optional optional3 = (Optional) obj;
                                                            boolean zIsPresent = optional3.isPresent();
                                                            final cskk cskkVar3 = cskkVar2;
                                                            aubq aubqVar = aubqVarB;
                                                            final basd basdVar2 = basdVar;
                                                            if (!zIsPresent) {
                                                                ((eksl) ((eksl) cskk.a.j()).h("com/google/android/apps/messaging/shared/util/spam/rbm/RbmSpamReporter", "reportRbmSpamTraced", 144, "RbmSpamReporter.java")).q("RbmSpamReporter: Failed to send RBM Spam Report due to missing self identity.");
                                                                ((cskd) cskkVar3.g.b()).b(basdVar2, null);
                                                                return eijx.e(null);
                                                            }
                                                            cmnp cmnpVar = (cmnp) cskkVar3.f.b();
                                                            aubq aubqVar2 = (aubq) optional3.get();
                                                            eieu eieuVarK2 = eiiy.k("ChatApiSender::sendRbmSpamReport");
                                                            try {
                                                                String str3 = aubqVar.d;
                                                                if (str3 == null) {
                                                                    throw new NullPointerException("Null rcsBotId");
                                                                }
                                                                ekgb ekgbVarR = ekgb.r(basdVar2.f());
                                                                if (ekgbVarR == null) {
                                                                    throw new NullPointerException("Null rcsMessageIds");
                                                                }
                                                                efic eficVar = new efic(str3, ekgbVarR);
                                                                ekgb ekgbVar = eficVar.b;
                                                                ejwl.m(((ekoe) ekgbVar).c <= 10, "Maximum of 10 messages can be reported in a single RBM spam report");
                                                                try {
                                                                    ContentType contentType = efnp.a;
                                                                } catch (efoc e) {
                                                                    eijuVarE = eijx.e(cmnp.k(e, basdVar2, 7));
                                                                }
                                                                try {
                                                                    StringWriter stringWriter = new StringWriter();
                                                                    try {
                                                                        dhih dhihVar = new dhih();
                                                                        dhihVar.a = stringWriter;
                                                                        dhihVar.startDocument(Xml.Encoding.UTF_8.toString(), true);
                                                                        dhihVar.startTag("", "SR");
                                                                        dhihVar.startTag("", "ChatBot");
                                                                        dhihVar.text(eficVar.a);
                                                                        dhihVar.endTag("", "ChatBot");
                                                                        ekqh it = ekgbVar.iterator();
                                                                        while (it.hasNext()) {
                                                                            String str4 = (String) it.next();
                                                                            if (!TextUtils.isEmpty(str4)) {
                                                                                dhihVar.startTag("", "Message-ID");
                                                                                dhihVar.text(str4);
                                                                                dhihVar.endTag("", "Message-ID");
                                                                            }
                                                                        }
                                                                        dhihVar.endTag("", "SR");
                                                                        dhihVar.flush();
                                                                        String string = stringWriter.toString();
                                                                        stringWriter.close();
                                                                        efmx efmxVar = new efmx();
                                                                        efmxVar.c(efnp.a);
                                                                        efmxVar.b(evqs.A(string));
                                                                        efnd efndVarA = efmxVar.a();
                                                                        basd basdVarA = cmnpVar.e.a();
                                                                        auhe auheVar = (auhe) auhf.a.createBuilder();
                                                                        String strF = basdVarA.f();
                                                                        auheVar.copyOnWrite();
                                                                        auhf auhfVar = (auhf) auheVar.instance;
                                                                        auhfVar.b |= 1;
                                                                        auhfVar.e = strF;
                                                                        auhv auhvVar = auhv.a;
                                                                        auheVar.copyOnWrite();
                                                                        auhf auhfVar2 = (auhf) auheVar.instance;
                                                                        auhvVar.getClass();
                                                                        auhfVar2.d = auhvVar;
                                                                        auhfVar2.c = 10;
                                                                        atau atauVar = cmnpVar.h;
                                                                        cqdr cqdrVar = cmnpVar.l;
                                                                        auib auibVar = (auib) atauVar.fM(cqdr.a());
                                                                        auheVar.copyOnWrite();
                                                                        auhf auhfVar3 = (auhf) auheVar.instance;
                                                                        auibVar.getClass();
                                                                        auhfVar3.g = auibVar;
                                                                        auhfVar3.b |= 4;
                                                                        auhf auhfVar4 = (auhf) auheVar.build();
                                                                        aubt aubtVar = (aubt) cmnpVar.j.fM(efndVarA);
                                                                        eyga eygaVar = eyga.a;
                                                                        asrg asrgVar = new asrg(aubqVar);
                                                                        aufs aufsVar = (aufs) aufx.a.createBuilder();
                                                                        aufw aufwVar = aufw.CONTROL;
                                                                        aufsVar.copyOnWrite();
                                                                        aufx aufxVar = (aufx) aufsVar.instance;
                                                                        aufxVar.c = aufwVar.d;
                                                                        aufxVar.b |= 1;
                                                                        aufu aufuVar = aufu.NORMAL;
                                                                        aufsVar.copyOnWrite();
                                                                        aufx aufxVar2 = (aufx) aufsVar.instance;
                                                                        aufxVar2.d = aufuVar.e;
                                                                        aufxVar2.b |= 2;
                                                                        aufsVar.copyOnWrite();
                                                                        aufx aufxVar3 = (aufx) aufsVar.instance;
                                                                        aufxVar3.b |= 8;
                                                                        aufxVar3.f = false;
                                                                        eiju eijuVarE2 = cmnpVar.e(basdVarA, aubtVar, eygaVar, asrgVar, auhfVar4, (aufx) aufsVar.build(), aubqVar2);
                                                                        cmnk cmnkVar = new cmnk(cmnpVar);
                                                                        eosc eoscVar = cmnpVar.c;
                                                                        eijuVarE = eijuVarE2.h(cmnkVar, eoscVar).e(IllegalArgumentException.class, new ejvr() { // from class: cmnm
                                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                            @Override // defpackage.ejvr
                                                                            public final Object apply(Object obj2) {
                                                                                return cmnp.k((IllegalArgumentException) obj2, basdVar2, 7);
                                                                            }
                                                                        }, eoscVar);
                                                                        eieuVarK2.b(eijuVarE);
                                                                        eieuVarK2.close();
                                                                        return eijuVarE.h(new ejvr() { // from class: cskh
                                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                            @Override // defpackage.ejvr
                                                                            public final Object apply(Object obj2) {
                                                                                chvf chvfVar = (chvf) obj2;
                                                                                int iC = chvfVar.c();
                                                                                cskk cskkVar4 = cskkVar3;
                                                                                basd basdVar3 = basdVar2;
                                                                                if (iC == -1) {
                                                                                    ((eksl) cskk.a.o().h("com/google/android/apps/messaging/shared/util/spam/rbm/RbmSpamReporter", "handleSendRbmSpamReport", 86, "RbmSpamReporter.java")).q("RbmSpamReporter: Transport accepted the RBM Spam report for sending");
                                                                                    return null;
                                                                                }
                                                                                if (iC != 0) {
                                                                                    ((eksl) ((eksl) cskk.a.j()).h("com/google/android/apps/messaging/shared/util/spam/rbm/RbmSpamReporter", "handleSendRbmSpamReport", 97, "RbmSpamReporter.java")).q("RbmSpamReporter: Failed to send RBM Spam Report.");
                                                                                    ((cskd) cskkVar4.g.b()).b(basdVar3, chvfVar.g());
                                                                                    return null;
                                                                                }
                                                                                ((eksl) cskk.a.o().h("com/google/android/apps/messaging/shared/util/spam/rbm/RbmSpamReporter", "handleSendRbmSpamReport", 92, "RbmSpamReporter.java")).q("RbmSpamReporter: The RBM Spam report immediately sent successfully");
                                                                                ((cskd) cskkVar4.g.b()).c(basdVar3);
                                                                                return null;
                                                                            }
                                                                        }, cskkVar3.c);
                                                                    } finally {
                                                                    }
                                                                } catch (IOException | IllegalArgumentException | IllegalStateException e2) {
                                                                    throw new efoc("Error serializing RbmSpamReport.", e2);
                                                                }
                                                            } finally {
                                                            }
                                                        }
                                                    }, cskkVar2.d);
                                                }
                                            }, cskkVar.c);
                                            eieuVarK.b(eijuVarH);
                                            auvh.h(eijuVarH);
                                            eieuVarK.close();
                                        } finally {
                                        }
                                    } else if (((Boolean) ((cczi) csby.b.get()).e()).booleanValue()) {
                                        csby csbyVar = (csby) crufVar2.d.b();
                                        String strR4 = bindData.R();
                                        strR4.getClass();
                                        if (craf.c) {
                                            if (conversationIdType2.b()) {
                                                throw new IllegalArgumentException("Failed requirement.");
                                            }
                                            if (strR4.length() <= 0) {
                                                throw new IllegalArgumentException("Failed requirement.");
                                            }
                                            auvw.k(csbyVar.m, null, null, new csbv(csbyVar, conversationIdType2, strR4, null), 3);
                                        }
                                    } else {
                                        csby csbyVar2 = (csby) crufVar2.d.b();
                                        if (!((Boolean) csby.c.e()).booleanValue() && craf.c) {
                                            if (conversationIdType2.b()) {
                                                throw new IllegalArgumentException("Failed requirement.");
                                            }
                                            auvw.k(csbyVar2.m, null, null, new csbu(csbyVar2, conversationIdType2, null), 3);
                                        }
                                    }
                                }
                            }
                        }
                        eofr eofrVar = cruiVar3.i;
                        if (eofrVar == null) {
                            eofrVar = cruiVar3.a ? eofr.REPORTED_SPAM : eofr.REPORTED_NOT_SPAM;
                        }
                        eofr eofrVar2 = eofrVar;
                        ConversationIdType conversationIdType3 = cruiVar3.b;
                        if (conversationIdType3 != null) {
                            cryl crylVar = cruiVar3.h;
                            if (crylVar != null) {
                                ((cryo) crufVar2.l.b()).c(conversationIdType3, csof.b(conversationIdType3), crylVar, eofrVar2, cruiVar3.m, cruiVar3.n, cruiVar3.o);
                            } else {
                                ((cryo) crufVar2.l.b()).b(conversationIdType3, bindData, bvdkVarS, eofrVar2, cruiVar3.m, cruiVar3.n, cruiVar3.o);
                            }
                        }
                    }
                });
                return (crvl) crvkVar2.build();
            }
        });
    }
}
