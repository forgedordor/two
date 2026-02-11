package defpackage;

import android.os.Build;
import com.google.android.apps.messaging.shared.api.messaging.MessageId;
import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversationId;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityId;
import com.google.android.apps.messaging.shared.datamodel.data.MessageData;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.common.statsdata.MessageUsageStatisticsDataImpl;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.data.message.part.MessagePartCoreData;
import j$.time.Instant;
import j$.util.Collection;
import j$.util.DesugarCollections;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Collector;
import j$.util.stream.Collectors;
import j$.util.stream.Stream;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class amzw implements amzy {
    public static final /* synthetic */ int e = 0;
    private static final eksp f = eksp.c("BugleSending");
    public final Optional a;
    public final fcsu b;
    public final fcsu c;
    public final fcsu d;
    private final eosc g;
    private final eosc h;
    private final eosc i;
    private final bveg j;
    private final amwq k;
    private final cjpb l;
    private final fcsu m;
    private final fcsu n;
    private final cogw o;
    private final fcsu p;
    private final fcsu q;
    private final fcsu r;
    private final fcsu s;
    private final fcsu t;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public amzw(eosc eoscVar, eosc eoscVar2, eosc eoscVar3, bveg bvegVar, amwq amwqVar, cjpb cjpbVar, Optional optional, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, cogw cogwVar, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8, fcsu fcsuVar9, fcsu fcsuVar10) {
        this.g = eoscVar;
        this.h = eoscVar2;
        this.i = eoscVar3;
        this.j = bvegVar;
        this.k = amwqVar;
        this.l = cjpbVar;
        this.m = fcsuVar;
        this.c = fcsuVar2;
        this.a = optional;
        this.b = fcsuVar3;
        this.n = fcsuVar4;
        this.o = cogwVar;
        this.d = fcsuVar5;
        this.p = fcsuVar6;
        this.q = fcsuVar7;
        this.r = fcsuVar8;
        this.s = fcsuVar9;
        this.t = fcsuVar10;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v2, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    private static String e(ekgb ekgbVar) {
        if (ekgbVar.size() != 1) {
            return null;
        }
        amsv amsvVar = ((amzv) ekgbVar.get(0)).a;
        if (amsvVar instanceof amwm) {
            return ((amwm) amsvVar).l();
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.amzy
    public final eiju a(final anhn anhnVar, final ajlh ajlhVar, final long j, final long j2) {
        eksl ekslVar = (eksl) f.h();
        ekslVar.X(cqnc.t, ajlhVar.f());
        ((eksl) ekslVar.h("com/google/android/apps/messaging/shared/api/messaging/message/envelope/BugleMessagePackager", "prepareReactionForSending", 288, "BugleMessagePackager.java")).I("Prepare REACTION for sending: %s reaction to message %s from %s.", anhnVar.c(), anhnVar.a().a(), anhnVar.d().name());
        return eijx.g(new Callable() { // from class: amzh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Removed duplicated region for block: B:14:0x006b  */
            @Override // java.util.concurrent.Callable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object call() throws ajlf {
                boolean z;
                Supplier supplier = new Supplier() { // from class: amzj
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Supplier
                    public final Object get() {
                        int i = amzw.e;
                        return new UnsupportedOperationException("Reactions module is absent");
                    }
                };
                amzw amzwVar = this.a;
                anhs anhsVar = (anhs) amzwVar.a.orElseThrow(supplier);
                baxe baxeVar = (baxe) amzwVar.b.b();
                anhn anhnVar2 = anhnVar;
                MessageCoreData messageCoreDataW = baxeVar.w(((amgc) anhnVar2.a()).c());
                messageCoreDataW.getClass();
                boolean zA = ((arxn) amzwVar.d.b()).a();
                ajlh ajlhVar2 = ajlhVar;
                if (zA) {
                    amlm amlmVar = (amlm) ajlhVar2;
                    if (amlmVar.q() == null) {
                        z = false;
                    } else {
                        anxd anxdVarQ = amlmVar.q();
                        anxdVarQ.getClass();
                        if (anxdVarQ.e() && (messageCoreDataW.E().k() || messageCoreDataW.F().k())) {
                            z = true;
                        }
                    }
                }
                amwf amwfVarA = anhsVar.a(messageCoreDataW, anhnVar2.b(), anhnVar2.c(), z);
                ekgb ekgbVarB = anhsVar.b(anhnVar2.b(), anhnVar2.c());
                if (!ajlg.b(ajlhVar2.n()) && !ekgbVarB.isEmpty()) {
                    throw new ajlf(5, "Media attachment is not supported.");
                }
                long j3 = j2;
                boolean z2 = z;
                amzg amzgVarC = amzwVar.c(ajna.BEST_AVAILABLE, (amlm) ajlhVar2, amwfVarA, ekgbVarB, null, null, null, new anaa(anhnVar2.a(), anhnVar2.b(), anhnVar2.c()), null, elny.MESSAGE_REACTION, j, j3, anhnVar2.e(), null, null);
                if (z2) {
                    ((amzf) amzgVarC).a.cd(((auau) amzwVar.c.b()).a());
                }
                anhsVar.c(messageCoreDataW, anhnVar2, ajlhVar2, ((amzf) amzgVarC).a, z2);
                return amzgVarC;
            }
        }, this.h);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.amzy
    public final eiju b(final ajlh ajlhVar, final MessageId messageId, final long j, final long j2, final String str, final fhaz fhazVar) {
        return eijx.g(new Callable() { // from class: amzl
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                final String str2 = str;
                amwf amwfVar = new amwf() { // from class: amzo
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.amwf
                    public final /* synthetic */ ekgb a() {
                        int i = ekgb.d;
                        return ekoe.a;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.amwf, defpackage.amvr
                    public final /* synthetic */ String b() {
                        return "text/plain";
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.amwf
                    public final String c() {
                        int i = amzw.e;
                        return str2;
                    }
                };
                ajna ajnaVar = ajna.RICH;
                int i = ekgb.d;
                ekgb ekgbVar = ekoe.a;
                elny elnyVar = elny.UNKNOWN_BUGLE_MESSAGE_SOURCE;
                long j3 = j;
                long j4 = j2;
                MessageId messageId2 = messageId;
                fhaz fhazVar2 = fhazVar;
                return this.a.c(ajnaVar, (amlm) ajlhVar, amwfVar, ekgbVar, null, null, messageId2, null, null, elnyVar, j3, j4, fhazVar2, null, null);
            }
        }, Build.VERSION.SDK_INT <= 26 ? this.i : this.g);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r14v35, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x04a1  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x04a4  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x04f7  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x05d8  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0700  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x07e7  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x07ee  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x07f3  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0805  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0817  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0831  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x083b  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x086a  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0877  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0883  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x088c  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x08a0  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x08ac  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x08af  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x08b9  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x08be  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x091b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0927  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0929  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0934 A[LOOP:2: B:287:0x092e->B:289:0x0934, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:291:0x094e  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x096f  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0205  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final amzg c(ajna ajnaVar, amlm amlmVar, amwf amwfVar, ekgb ekgbVar, ajlt ajltVar, MessageId messageId, MessageId messageId2, anaa anaaVar, amie amieVar, elny elnyVar, long j, long j2, fhaz fhazVar, List list, eyga eygaVar) throws ajlf {
        amwf amwfVar2;
        fcsu fcsuVar;
        String str;
        boolean zE;
        ConversationIdType conversationIdType;
        amwf amwfVar3;
        String strC;
        amwf amwfVar4;
        final MessageCoreData messageCoreDataE;
        ekgb ekgbVar2;
        ajlj ajljVarO;
        elwq elwqVar;
        enwr enwrVar;
        elke elkeVarB;
        int iOrdinal;
        int i;
        elnu elnuVar;
        int i2;
        int size;
        int i3;
        amwf amwfVar5;
        MessageId messageIdB;
        eksp ekspVar;
        ekgb<ezds> ekgbVar3;
        amwf amwfVar6;
        MessagePartCoreData messagePartCoreDataB;
        amwf amwfVar7;
        String str2;
        String strC2;
        int i4 = ekgb.d;
        final ekfw ekfwVar = new ekfw();
        Stream map = Collection.EL.stream(ekgbVar).map(new Function() { // from class: amzm
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                amsv amsvVar = (amsv) obj;
                int i5 = amzw.e;
                ekfwVar.h(amsvVar);
                boolean z = amsvVar instanceof amts;
                elha elhaVar = elha.UNKNOWN;
                if (z) {
                    amts amtsVar = (amts) amsvVar;
                    amsv amsvVar2 = amtsVar.b;
                    elhaVar = amtsVar.a;
                    amsvVar = amsvVar2;
                }
                return new amzv(amsvVar, elhaVar);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        Collector collector = ekcv.a;
        ekgb ekgbVar4 = (ekgb) map.collect(collector);
        try {
            ekgb ekgbVarG = ekfwVar.g();
            ajna ajnaVar2 = ajna.NONE;
            ejwl.b(ajnaVar != ajnaVar2, "Invalid minimumFeatureSetRequested.");
            if (amwfVar != null) {
                if (amwfVar instanceof amwi) {
                    amwi amwiVar = (amwi) amwfVar;
                    ejwl.b(!ejwk.c(amwiVar.d()) || amwiVar.e(), "Empty subject/urgent content to prepare for sending.");
                    ejwl.b((ejwk.c(amwfVar.c()) && ekgbVarG.isEmpty()) ? false : true, "Empty message content to prepare for sending.");
                } else {
                    ejwl.b(!ejwk.c(amwfVar.c()), "Empty text content to prepare for sending.");
                }
                amwfVar2 = amwfVar;
            } else {
                amwfVar2 = null;
            }
            if (amlmVar.e() == ajnaVar2) {
                throw new ajlf(1, String.format("Compose is disabled. Reason: %s.", amlmVar.d()));
            }
            if (amlmVar.g() != null) {
                aoer aoerVarG = amlmVar.g();
                aoerVarG.getClass();
                if (aoerVarG.w()) {
                    if (ajnaVar.ordinal() > amlmVar.e().ordinal()) {
                        throw new ajlf(3, String.format("Requested minimum %s transport feature set but best available is %s.", ajnaVar, amlmVar.e()));
                    }
                    if (amwfVar2 instanceof amwi) {
                        ajna ajnaVar3 = ajna.SIMPLE;
                        ejwl.a(ajnaVar == ajnaVar3 || ajnaVar == ajna.BEST_AVAILABLE);
                        if (amlmVar.e() != ajnaVar3 || amlmVar.n() != 1) {
                            throw new ajlf(5, "Cannot send MMS with subject as MMS is disabled by carrier/user config.");
                        }
                    }
                    ajna ajnaVarE = amlmVar.e();
                    ajna ajnaVar4 = ajna.SIMPLE;
                    if (ajnaVarE == ajnaVar4 && amwfVar2 != null && !ejwk.c(amwfVar2.c())) {
                        aokl aoklVarH = amlmVar.h();
                        aoklVarH.getClass();
                        aokk aokkVarB = aoklVarH.b(amwfVar2, !ekgbVarG.isEmpty());
                        aokj aokjVar = ((aojy) aokkVarB).a;
                        if (!((ekhx) ((aoka) aokkVarB).b.get()).contains(aokjVar)) {
                            throw new ajlf(5, aokjVar.toString().concat(" protocol is required to send this message but the carrier has disabled it."));
                        }
                    }
                    int i5 = ((ekoe) ekgbVarG).c;
                    if (i5 > amlmVar.a()) {
                        throw new ajlf(6, String.format("Requested to send %d attachments but attachment count limit is %s.", Integer.valueOf(i5), Integer.valueOf(amlmVar.a())));
                    }
                    if (Collection.EL.stream(ekgbVarG).anyMatch(new Predicate() { // from class: amlo
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Predicate and(Predicate predicate) {
                            return Predicate$CC.$default$and(this, predicate);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Predicate
                        /* renamed from: negate */
                        public final /* synthetic */ Predicate mo538negate() {
                            return Predicate$CC.$default$negate(this);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Predicate or(Predicate predicate) {
                            return Predicate$CC.$default$or(this, predicate);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj) {
                            return ((amsv) obj) instanceof amwa;
                        }
                    }) && !amlmVar.l()) {
                        throw new ajlf(5, "Requested to send an RCS Location but this is not supported.");
                    }
                    ConversationIdType conversationIdType2 = ((BugleConversationId) amlmVar.f()).a;
                    aoer aoerVarG2 = amlmVar.g();
                    aoerVarG2.getClass();
                    fcsu fcsuVar2 = this.t;
                    if (amlmVar.e().g) {
                        if (ekgbVar4.isEmpty() || amlmVar.n() != 3) {
                            if (amwfVar instanceof amvq) {
                                strC2 = ((amvq) amwfVar).d();
                            } else if (amwfVar != null) {
                                strC2 = amwfVar.c();
                            } else {
                                amwfVar7 = null;
                                str2 = null;
                                String strB = amwfVar7 == null ? amwfVar7.b() : "text/plain";
                                int iB = aoerVarG2.b();
                                ejwl.b(iB == -1, "Self identity in convo v2 has default subId");
                                ejwl.b(iB < 0, "Self identity in convo v2 has an invalid subId");
                                aubq aubqVarB = ((chtk) this.m.b()).b(iB);
                                messageCoreDataE = this.j.m(conversationIdType2, aoerVarG2.h(), aubqVarB, str2, strB);
                                if (amlmVar.e().h) {
                                    fcsuVar = fcsuVar2;
                                    eksl ekslVar = (eksl) f.h();
                                    ekslVar.X(cqnc.t, amlmVar.f());
                                    ((eksl) ekslVar.h("com/google/android/apps/messaging/shared/api/messaging/message/envelope/BugleMessagePackager", "createRcsDraftMessage", 870, "BugleMessagePackager.java")).q("Preparing RCS envelope.");
                                } else {
                                    eksl ekslVar2 = (eksl) f.h();
                                    fcsuVar = fcsuVar2;
                                    ekslVar2.X(cqnc.t, amlmVar.f());
                                    ((eksl) ekslVar2.h("com/google/android/apps/messaging/shared/api/messaging/message/envelope/BugleMessagePackager", "createRcsDraftMessage", 852, "BugleMessagePackager.java")).q("Preparing ENCRYPTED RCS envelope.");
                                    messageCoreDataE.by();
                                    if (((arnv) this.p.b()).a()) {
                                        amlmVar.v();
                                        messageCoreDataE.bu(cbqz.b);
                                    }
                                }
                            }
                            str2 = strC2;
                            amwfVar7 = amwfVar;
                            String strB2 = amwfVar7 == null ? amwfVar7.b() : "text/plain";
                            int iB2 = aoerVarG2.b();
                            ejwl.b(iB2 == -1, "Self identity in convo v2 has default subId");
                            ejwl.b(iB2 < 0, "Self identity in convo v2 has an invalid subId");
                            aubq aubqVarB2 = ((chtk) this.m.b()).b(iB2);
                            messageCoreDataE = this.j.m(conversationIdType2, aoerVarG2.h(), aubqVarB2, str2, strB2);
                            if (amlmVar.e().h) {
                            }
                        } else {
                            eksl ekslVar3 = (eksl) f.h();
                            ekslVar3.X(cqnc.t, amlmVar.f());
                            ((eksl) ekslVar3.h("com/google/android/apps/messaging/shared/api/messaging/message/envelope/BugleMessagePackager", "createRichDraftMessage", 795, "BugleMessagePackager.java")).q("Preparing MMS envelope for Pre-UP recipient. No RCS HTTP File Upload.");
                            messageCoreDataE = this.j.e(conversationIdType2, aoerVarG2.h(), amwfVar != null ? amwfVar.c() : null, null, false);
                            fcsuVar = fcsuVar2;
                        }
                        String strE = e(ekgbVar4);
                        if (strE != null) {
                            ejwl.b(amwfVar == null, "should not have textContent if attachment has caption");
                            ((MessageData) messageCoreDataE).r = new baxt(strE);
                        }
                    } else {
                        fcsuVar = fcsuVar2;
                        if (((aqbh) this.n.b()).a() && amlmVar.e() == ajna.SATELLITE) {
                            eksl ekslVar4 = (eksl) f.h();
                            ekslVar4.X(cqnc.t, amlmVar.f());
                            ((eksl) ekslVar4.h("com/google/android/apps/messaging/shared/api/messaging/message/envelope/BugleMessagePackager", "createSatelliteDraftMessage", 738, "BugleMessagePackager.java")).q("Preparing SATELLITE envelope.");
                            messageCoreDataE = this.j.u(conversationIdType2, aoerVarG2.h(), amwfVar != null ? amwfVar.c() : null);
                        } else {
                            ejwl.l(amlmVar.e() == ajnaVar4);
                            aokl aoklVarH2 = amlmVar.h();
                            aoklVarH2.getClass();
                            aokj aokjVar2 = ((aojy) aoklVarH2.b(amwfVar, !ekgbVar4.isEmpty())).a;
                            if (aokjVar2 == aokj.SMS) {
                                amwfVar.getClass();
                                String strC3 = amwfVar.c();
                                eksl ekslVar5 = (eksl) f.h();
                                ekslVar5.X(cqnc.t, amlmVar.f());
                                ((eksl) ekslVar5.h("com/google/android/apps/messaging/shared/api/messaging/message/envelope/BugleMessagePackager", "createDraftSmsMessage", 769, "BugleMessagePackager.java")).q("Preparing SMS envelope.");
                                ejwl.l(!ejwk.c(strC3));
                                messageCoreDataE = this.j.f(conversationIdType2, aoerVarG2.h(), strC3);
                                elwm elwmVar = (elwm) amlmVar.t().toBuilder();
                                boolean z = !ekgbVar4.isEmpty();
                                elwmVar.copyOnWrite();
                                elwq elwqVar2 = (elwq) elwmVar.instance;
                                elwqVar2.b |= 16384;
                                elwqVar2.l = z;
                                elwmVar.copyOnWrite();
                                elwq elwqVar3 = (elwq) elwmVar.instance;
                                elwqVar3.b |= 4096;
                                elwqVar3.j = false;
                                ((MessageData) messageCoreDataE).p = (elwq) elwmVar.build();
                                ekgbVar2 = ekgbVar4;
                                if (amieVar != null) {
                                    messageCoreDataE.bW(amieVar.a);
                                }
                                if (fhazVar != null) {
                                    messageCoreDataE.bV(fhazVar);
                                }
                                if (eygaVar != null) {
                                    messageCoreDataE.bs(eygaVar);
                                }
                                aoer aoerVarG3 = amlmVar.g();
                                aoerVarG3.getClass();
                                ajljVarO = amlmVar.o();
                                if ((ajljVarO == ajlj.ONE_ON_ONE || (((ardi) this.r.b()).a() && ajljVarO == ajlj.GROUP)) && messageCoreDataE.cX() && !messageCoreDataE.cY()) {
                                    if (((ardi) this.r.b()).a()) {
                                        this.l.b(aoerVarG3, amlmVar.r());
                                    } else {
                                        ekgb ekgbVarS = amlmVar.s();
                                        ejwl.a(ekgbVarS.size() == 1);
                                        this.l.a(aoerVarG3, ((ResolvedRecipient) ekgbVarS.get(0)).g());
                                    }
                                }
                                MessageData messageData = (MessageData) messageCoreDataE;
                                elwqVar = messageData.p;
                                elwqVar.getClass();
                                if ((elwqVar.b & 1024) == 0) {
                                    enwrVar = enwr.BUGLE_LOADING_AVAILABILITY_EXCEPTION;
                                } else {
                                    emfr emfrVar = elwqVar.i;
                                    if (emfrVar == null) {
                                        emfrVar = emfr.a;
                                    }
                                    if (emfrVar.c) {
                                        enwrVar = enwr.AVAILABLE;
                                    }
                                }
                                elkeVarB = elke.b(elwqVar.d);
                                if (elkeVarB == null) {
                                    elkeVarB = elke.UNKNOWN_BUGLE_CONVERSATION_TYPE;
                                }
                                iOrdinal = elkeVarB.ordinal();
                                if (iOrdinal == 1) {
                                    i = 0;
                                } else if (iOrdinal == 2) {
                                    i = 1;
                                } else {
                                    if (iOrdinal != 3) {
                                        throw new IllegalArgumentException("Invalid conversation type.");
                                    }
                                    i = 2;
                                }
                                elnw elnwVar = elnw.FIRST_ATTEMPT_TO_SEND;
                                elnm elnmVar = elnm.UNKNOWN_INSTANT_MESSAGING_ALWAYS_ON;
                                eloe eloeVar = amlmVar.u() ? eloe.WAS_RCS_CONVERSATION : eloe.HAS_ALWAYS_BEEN_XMS_CONVERSATION;
                                if (messageCoreDataE.cX()) {
                                    elnuVar = elnu.UNKNOWN_RCS_STATUS_REASON;
                                } else if (amlmVar.o() == ajlj.GROUP) {
                                    elnuVar = elnu.GROUP_CONVERSATION;
                                } else {
                                    int i6 = elwqVar.h;
                                    elwp elwpVarB = elwp.b(i6);
                                    if (elwpVarB == null) {
                                        elwpVarB = elwp.UNKNOWN_SEND_MODE;
                                    }
                                    if (elwpVarB == elwp.SEND_MODE_XMS) {
                                        elnuVar = elnu.CONVERSATION_SET_TO_XMS_ONLY;
                                    } else {
                                        elwp elwpVarB2 = elwp.b(i6);
                                        if (elwpVarB2 == null) {
                                            elwpVarB2 = elwp.UNKNOWN_SEND_MODE;
                                        }
                                        if (elwpVarB2 == elwp.SEND_MODE_XMS_LATCH) {
                                            elnuVar = elnu.CONVERSATION_LATCHED_TO_XMS;
                                        } else {
                                            emfr emfrVar2 = elwqVar.i;
                                            if (emfrVar2 == null) {
                                                emfrVar2 = emfr.a;
                                            }
                                            if (emfrVar2.c) {
                                                emfr emfrVar3 = elwqVar.i;
                                                if (emfrVar3 == null) {
                                                    emfrVar3 = emfr.a;
                                                }
                                                elnuVar = !emfrVar3.d ? elnu.RECEIVER_NOT_AVAILABLE : elnu.OTHER_REASON;
                                            } else {
                                                elnuVar = elnu.SENDER_NOT_AVAILABLE_RCS_AVAILABILITIES_ISSUES;
                                            }
                                        }
                                    }
                                }
                                MessageUsageStatisticsDataImpl messageUsageStatisticsDataImpl = new MessageUsageStatisticsDataImpl(elnyVar, null, i, elnwVar, elnmVar, eloeVar, elnuVar, elwqVar, enwrVar.N, j);
                                String strE2 = e(ekgbVar2);
                                if (list != null && strE2 == null) {
                                    ejwl.a(list.size() != messageCoreDataE.c());
                                    for (i2 = 0; i2 < messageCoreDataE.c(); i2++) {
                                        ((MessagePartCoreData) messageData.i.get(i2)).aC(((Long) list.get(i2)).longValue());
                                    }
                                }
                                if (amlmVar == null) {
                                    throw new NullPointerException("Null constraints");
                                }
                                if (ekgbVar != null) {
                                    return new amzf(amlmVar, messageCoreDataE, amwfVar, ekgbVar, ajltVar, anaaVar, messageUsageStatisticsDataImpl, j, j2);
                                }
                                throw new NullPointerException("Null attachments");
                            }
                            ejwl.l(aokjVar2 == aokj.MMS);
                            if (amwfVar instanceof amwi) {
                                eksl ekslVar6 = (eksl) f.h();
                                ekslVar6.X(cqnc.t, amlmVar.f());
                                ((eksl) ekslVar6.h("com/google/android/apps/messaging/shared/api/messaging/message/envelope/BugleMessagePackager", "createMessage", 606, "BugleMessagePackager.java")).q("Preparing MMS envelope for TextWithSubjectContent.");
                                amwi amwiVar2 = (amwi) amwfVar;
                                amwiVar2.getClass();
                                String strD = amwiVar2.d();
                                zE = amwiVar2.e();
                                str = strD;
                            } else {
                                eksl ekslVar7 = (eksl) f.h();
                                ekslVar7.X(cqnc.t, amlmVar.f());
                                ((eksl) ekslVar7.h("com/google/android/apps/messaging/shared/api/messaging/message/envelope/BugleMessagePackager", "createMessage", 616, "BugleMessagePackager.java")).q("Preparing MMS envelope.");
                                str = null;
                                zE = false;
                            }
                            bveg bvegVar = this.j;
                            SelfIdentityId selfIdentityIdH = aoerVarG2.h();
                            if (amwfVar != null) {
                                conversationIdType = conversationIdType2;
                                amwfVar3 = amwfVar;
                                strC = amwfVar.c();
                            } else {
                                conversationIdType = conversationIdType2;
                                amwfVar3 = null;
                                strC = null;
                            }
                            amwfVar4 = amwfVar3;
                            messageCoreDataE = bvegVar.e(conversationIdType, selfIdentityIdH, strC, str, zE);
                            ejwl.l(!messageCoreDataE.dg());
                            eksp ekspVar2 = f;
                            eksl ekslVar8 = (eksl) ekspVar2.h();
                            ekslVar8.X(cqnc.t, amlmVar.f());
                            ((eksl) ekslVar8.h("com/google/android/apps/messaging/shared/api/messaging/message/envelope/BugleMessagePackager", "createMessage", 632, "BugleMessagePackager.java")).w("Packaging %s Attachments: %s.", ekgbVar4.size(), Collection.EL.stream(ekgbVar4).map(new Function() { // from class: amzp
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo536andThen(Function function) {
                                    return Function$CC.$default$andThen(this, function);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                public final Object apply(Object obj) {
                                    int i7 = amzw.e;
                                    return ((amzv) obj).a.b();
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Function compose(Function function) {
                                    return Function$CC.$default$compose(this, function);
                                }
                            }).collect(Collectors.toCollection(new Supplier() { // from class: amzq
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Supplier
                                public final Object get() {
                                    return new ArrayList();
                                }
                            })));
                            size = ekgbVar4.size();
                            i3 = 0;
                            while (i3 < size) {
                                amzv amzvVar = (amzv) ekgbVar4.get(i3);
                                amsv amsvVar = amzvVar.a;
                                int i7 = size;
                                athh athhVarFn = amsvVar.fn();
                                if (athhVarFn == null) {
                                    messagePartCoreDataB = this.k.a(amsvVar, amzvVar.b);
                                    amwfVar6 = amwfVar4;
                                } else {
                                    amwfVar6 = amwfVar4;
                                    messagePartCoreDataB = this.k.b(amsvVar, amzvVar.b, athhVarFn);
                                }
                                messageCoreDataE.aM(messagePartCoreDataB);
                                i3++;
                                size = i7;
                                amwfVar4 = amwfVar6;
                            }
                            amwfVar5 = amwfVar4;
                            messageIdB = ajltVar == null ? ajltVar.b() : null;
                            if (messageIdB != null) {
                                ejwl.m(messageCoreDataE.cX(), "Only RCS messages support replies.");
                                if (((Boolean) this.q.b()).booleanValue()) {
                                    basd basdVarD = ((amhg) messageIdB).d();
                                    ejwl.b(basdVarD.k(), "Can't reply to a message without RCS id.");
                                    ((MessageData) messageCoreDataE).m = clfy.a(((amgc) messageIdB).c(), basdVarD);
                                } else {
                                    ((MessageData) messageCoreDataE).m = clfy.a(((amgc) messageIdB).c(), ((amhg) messageIdB).e());
                                }
                            }
                            if (messageId != null) {
                                ekgbVar2 = ekgbVar4;
                                ekspVar = ekspVar2;
                            } else {
                                amhg amhgVar = (amhg) messageId;
                                basd basdVarD2 = amhgVar.d();
                                if (basdVarD2.i()) {
                                    ekgbVar2 = ekgbVar4;
                                    ((eksl) ((eksl) ekspVar2.j()).h("com/google/android/apps/messaging/shared/api/messaging/message/envelope/BugleMessagePackager", "setMessageEditInfo", 912, "BugleMessagePackager.java")).q("originalRcsMessageId is missing when editing.");
                                    basdVarD2 = amhgVar.e();
                                } else {
                                    ekgbVar2 = ekgbVar4;
                                }
                                ejwl.b(basdVarD2.k(), "Can't edit a message without RCS id.");
                                messageCoreDataE.bx(true);
                                Instant instantF = this.o.f();
                                civc civcVarB = civc.b(messageCoreDataE.ac());
                                civa civaVar = civa.GSMA_RCS_NAMESPACE;
                                civcVarB.e(civaVar, "Reference-Type", "Edit");
                                String str3 = basdVarD2.b;
                                str3.getClass();
                                civcVarB.e(civaVar, "Reference-ID", str3);
                                civa civaVar2 = civa.RCS_EDIT_NAMESPACE;
                                str3.getClass();
                                ekspVar = ekspVar2;
                                civcVarB.e(civaVar2, "Edited-Message-Id", str3);
                                civcVarB.e(civaVar2, "Edited-At-Timestamp-Ms", Long.toString(instantF.toEpochMilli()));
                                messageCoreDataE.bs(civcVarB.c());
                                MessageIdType messageIdTypeC = ((amgc) messageId).c();
                                messageIdTypeC.getClass();
                                basdVarD2.getClass();
                                instantF.getClass();
                                ckfk ckfkVar = (ckfk) ckfl.a.createBuilder();
                                ckfkVar.getClass();
                                String strB3 = messageIdTypeC.b();
                                strB3.getClass();
                                ckfkVar.copyOnWrite();
                                ((ckfl) ckfkVar.instance).b = strB3;
                                String strF = basdVarD2.f();
                                ckfkVar.copyOnWrite();
                                ((ckfl) ckfkVar.instance).c = strF;
                                long epochMilli = instantF.toEpochMilli();
                                ckfkVar.copyOnWrite();
                                ((ckfl) ckfkVar.instance).d = epochMilli;
                                evsn evsnVarBuild = ckfkVar.build();
                                evsnVarBuild.getClass();
                                ((MessageData) messageCoreDataE).o = new ckfm((ckfl) evsnVarBuild);
                            }
                            if (messageId2 != null) {
                                amhg amhgVar2 = (amhg) messageId2;
                                basd basdVarD3 = amhgVar2.d();
                                if (basdVarD3.i()) {
                                    ((eksl) ((eksl) ekspVar.j()).h("com/google/android/apps/messaging/shared/api/messaging/message/envelope/BugleMessagePackager", "setMessageDeleteInfo", 988, "BugleMessagePackager.java")).q("originalRcsMessageId is missing when deleting.");
                                    basdVarD3 = amhgVar2.e();
                                }
                                ejwl.b(basdVarD3.k(), "Can't delete a message without RCS id.");
                                messageCoreDataE.bx(true);
                                civc civcVarB2 = civc.b(messageCoreDataE.ac());
                                civa civaVar3 = civa.GSMA_RCS_NAMESPACE;
                                civcVarB2.e(civaVar3, "Reference-Type", "Delete");
                                String str4 = basdVarD3.b;
                                str4.getClass();
                                civcVarB2.e(civaVar3, "Reference-ID", str4);
                                messageCoreDataE.bs(civcVarB2.c());
                                MessageIdType messageIdTypeC2 = ((amgc) messageId2).c();
                                messageIdTypeC2.getClass();
                                basdVarD3.getClass();
                                ckdj ckdjVar = (ckdj) ckdk.a.createBuilder();
                                ckdjVar.getClass();
                                String strB4 = messageIdTypeC2.b();
                                strB4.getClass();
                                ckdjVar.copyOnWrite();
                                ((ckdk) ckdjVar.instance).b = strB4;
                                String strF2 = basdVarD3.f();
                                ckdjVar.copyOnWrite();
                                ((ckdk) ckdjVar.instance).c = strF2;
                                evsn evsnVarBuild2 = ckdjVar.build();
                                evsnVarBuild2.getClass();
                                ((MessageData) messageCoreDataE).n = new ckdl((ckdk) evsnVarBuild2);
                            }
                            elwm elwmVar2 = (elwm) amlmVar.t().toBuilder();
                            boolean z2 = !ekgbVar2.isEmpty();
                            elwmVar2.copyOnWrite();
                            elwq elwqVar4 = (elwq) elwmVar2.instance;
                            elwqVar4.b |= 16384;
                            elwqVar4.l = z2;
                            boolean zAnyMatch = Collection.EL.stream(ekgbVar2).anyMatch(new Predicate() { // from class: amzk
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Predicate and(Predicate predicate) {
                                    return Predicate$CC.$default$and(this, predicate);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Predicate
                                /* renamed from: negate */
                                public final /* synthetic */ Predicate mo538negate() {
                                    return Predicate$CC.$default$negate(this);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Predicate or(Predicate predicate) {
                                    return Predicate$CC.$default$or(this, predicate);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Predicate
                                public final boolean test(Object obj) {
                                    int i8 = amzw.e;
                                    return ((amzv) obj).a instanceof amwa;
                                }
                            });
                            elwmVar2.copyOnWrite();
                            elwq elwqVar5 = (elwq) elwmVar2.instance;
                            elwqVar5.b |= 4096;
                            elwqVar5.j = zAnyMatch;
                            ((MessageData) messageCoreDataE).p = (elwq) elwmVar2.build();
                            if (((ardn) this.s.b()).a() && amwfVar5 != null && messageCoreDataE.cX()) {
                                ekgbVar3 = (ekgb) Collection.EL.stream(amwfVar5.a()).filter(new Predicate() { // from class: amzt
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Predicate and(Predicate predicate) {
                                        return Predicate$CC.$default$and(this, predicate);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Predicate
                                    /* renamed from: negate */
                                    public final /* synthetic */ Predicate mo538negate() {
                                        return Predicate$CC.$default$negate(this);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Predicate or(Predicate predicate) {
                                        return Predicate$CC.$default$or(this, predicate);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Predicate
                                    public final boolean test(Object obj) {
                                        int i8 = amzw.e;
                                        return ((amwe) obj).c() == amwd.MENTION;
                                    }
                                }).flatMap(new Function() { // from class: amzu
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj) {
                                        final amwe amweVar = (amwe) obj;
                                        int i8 = amzw.e;
                                        return Optional.ofNullable(amweVar.d()).flatMap(new Function() { // from class: amzr
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            /* renamed from: andThen */
                                            public final /* synthetic */ Function mo536andThen(Function function) {
                                                return Function$CC.$default$andThen(this, function);
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            public final Object apply(Object obj2) {
                                                int i9 = amzw.e;
                                                return ((ResolvedRecipient) obj2).g().e();
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            public final /* synthetic */ Function compose(Function function) {
                                                return Function$CC.$default$compose(this, function);
                                            }
                                        }).map(new Function() { // from class: amzs
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            /* renamed from: andThen */
                                            public final /* synthetic */ Function mo536andThen(Function function) {
                                                return Function$CC.$default$andThen(this, function);
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            public final Object apply(Object obj2) {
                                                int i9 = amzw.e;
                                                ezdr ezdrVar = (ezdr) ezds.a.createBuilder();
                                                amwe amweVar2 = amweVar;
                                                int iB3 = amweVar2.b();
                                                ezdrVar.copyOnWrite();
                                                ((ezds) ezdrVar.instance).h = iB3;
                                                int iA = amweVar2.a();
                                                ezdrVar.copyOnWrite();
                                                ((ezds) ezdrVar.instance).i = iA;
                                                eyzy eyzyVar = eyzy.UX_COMPONENT_ANNOTATION;
                                                ezdrVar.copyOnWrite();
                                                ((ezds) ezdrVar.instance).e = eyzyVar.a();
                                                ezdrVar.copyOnWrite();
                                                ezds ezdsVar = (ezds) ezdrVar.instance;
                                                ezdsVar.g = ezas.a(21);
                                                ezdsVar.b |= 1;
                                                ezdp ezdpVar = (ezdp) ezdq.a.createBuilder();
                                                String str5 = ((aubq) obj2).d;
                                                ezdpVar.copyOnWrite();
                                                ezdq ezdqVar = (ezdq) ezdpVar.instance;
                                                str5.getClass();
                                                ezdqVar.b = str5;
                                                ezdq ezdqVar2 = (ezdq) ezdpVar.build();
                                                ezdrVar.copyOnWrite();
                                                ezds ezdsVar2 = (ezds) ezdrVar.instance;
                                                ezdqVar2.getClass();
                                                ezdsVar2.d = ezdqVar2;
                                                ezdsVar2.c = 23;
                                                return (ezds) ezdrVar.build();
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            public final /* synthetic */ Function compose(Function function) {
                                                return Function$CC.$default$compose(this, function);
                                            }
                                        }).stream();
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Function compose(Function function) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                }).peek(new Consumer() { // from class: amzi
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Consumer
                                    /* renamed from: accept */
                                    public final void z(Object obj) {
                                        messageCoreDataE.aK((ezds) obj);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                        return Consumer$CC.$default$andThen(this, consumer);
                                    }
                                }).collect(collector);
                                if (!ekgbVar3.isEmpty()) {
                                    civc civcVarB3 = civc.b(messageCoreDataE.ac());
                                    String strAs = messageCoreDataE.as();
                                    strAs.getClass();
                                    ekgbVar3.getClass();
                                    if (ekgbVar3.isEmpty()) {
                                        throw new IllegalArgumentException("No mentions to add to the header.");
                                    }
                                    ArrayList arrayList = new ArrayList(fcva.p(ekgbVar3, 10));
                                    for (ezds ezdsVar : ekgbVar3) {
                                        cine cineVar = (cine) cinf.a.createBuilder();
                                        cineVar.getClass();
                                        long jCodePointCount = strAs.codePointCount(0, ezdsVar.h);
                                        cineVar.copyOnWrite();
                                        ((cinf) cineVar.instance).b = jCodePointCount;
                                        long jCodePointCount2 = strAs.codePointCount(ezdsVar.h, ezdsVar.i);
                                        cineVar.copyOnWrite();
                                        ((cinf) cineVar.instance).c = jCodePointCount2;
                                        String str5 = (ezdsVar.c == 23 ? (ezdq) ezdsVar.d : ezdq.a).b;
                                        str5.getClass();
                                        cineVar.copyOnWrite();
                                        ((cinf) cineVar.instance).d = str5;
                                        evsn evsnVarBuild3 = cineVar.build();
                                        evsnVarBuild3.getClass();
                                        arrayList.add((cinf) evsnVarBuild3);
                                    }
                                    cing cingVar = (cing) cinh.a.createBuilder();
                                    cingVar.getClass();
                                    DesugarCollections.unmodifiableList(((cinh) cingVar.instance).b).getClass();
                                    cingVar.copyOnWrite();
                                    cinh cinhVar = (cinh) cingVar.instance;
                                    evtg evtgVar = cinhVar.b;
                                    if (!evtgVar.c()) {
                                        cinhVar.b = evsn.mutableCopy(evtgVar);
                                    }
                                    evpz.addAll(arrayList, cinhVar.b);
                                    evsn evsnVarBuild4 = cingVar.build();
                                    evsnVarBuild4.getClass();
                                    civcVarB3.e(civa.MENTIONS_NAMESPACE, "Mentions", eldz.e.j(((cinh) evsnVarBuild4).toByteArray()));
                                    messageCoreDataE.bs(civcVarB3.c());
                                }
                            }
                            if (amieVar != null) {
                            }
                            if (fhazVar != null) {
                            }
                            if (eygaVar != null) {
                            }
                            aoer aoerVarG32 = amlmVar.g();
                            aoerVarG32.getClass();
                            ajljVarO = amlmVar.o();
                            if (ajljVarO == ajlj.ONE_ON_ONE) {
                                if (((ardi) this.r.b()).a()) {
                                }
                            } else if (((ardi) this.r.b()).a()) {
                            }
                            MessageData messageData2 = (MessageData) messageCoreDataE;
                            elwqVar = messageData2.p;
                            elwqVar.getClass();
                            if ((elwqVar.b & 1024) == 0) {
                            }
                            elkeVarB = elke.b(elwqVar.d);
                            if (elkeVarB == null) {
                            }
                            iOrdinal = elkeVarB.ordinal();
                            if (iOrdinal == 1) {
                            }
                            elnw elnwVar2 = elnw.FIRST_ATTEMPT_TO_SEND;
                            elnm elnmVar2 = elnm.UNKNOWN_INSTANT_MESSAGING_ALWAYS_ON;
                            eloe eloeVar2 = amlmVar.u() ? eloe.WAS_RCS_CONVERSATION : eloe.HAS_ALWAYS_BEEN_XMS_CONVERSATION;
                            if (messageCoreDataE.cX()) {
                            }
                            MessageUsageStatisticsDataImpl messageUsageStatisticsDataImpl2 = new MessageUsageStatisticsDataImpl(elnyVar, null, i, elnwVar2, elnmVar2, eloeVar2, elnuVar, elwqVar, enwrVar.N, j);
                            String strE22 = e(ekgbVar2);
                            if (list != null) {
                                ejwl.a(list.size() != messageCoreDataE.c());
                                while (i2 < messageCoreDataE.c()) {
                                }
                            }
                            if (amlmVar == null) {
                            }
                        }
                    }
                    amwfVar4 = amwfVar;
                    ejwl.l(!messageCoreDataE.dg());
                    eksp ekspVar22 = f;
                    eksl ekslVar82 = (eksl) ekspVar22.h();
                    ekslVar82.X(cqnc.t, amlmVar.f());
                    ((eksl) ekslVar82.h("com/google/android/apps/messaging/shared/api/messaging/message/envelope/BugleMessagePackager", "createMessage", 632, "BugleMessagePackager.java")).w("Packaging %s Attachments: %s.", ekgbVar4.size(), Collection.EL.stream(ekgbVar4).map(new Function() { // from class: amzp
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            int i72 = amzw.e;
                            return ((amzv) obj).a.b();
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    }).collect(Collectors.toCollection(new Supplier() { // from class: amzq
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Supplier
                        public final Object get() {
                            return new ArrayList();
                        }
                    })));
                    size = ekgbVar4.size();
                    i3 = 0;
                    while (i3 < size) {
                    }
                    amwfVar5 = amwfVar4;
                    if (ajltVar == null) {
                    }
                    if (messageIdB != null) {
                    }
                    if (messageId != null) {
                    }
                    if (messageId2 != null) {
                    }
                    elwm elwmVar22 = (elwm) amlmVar.t().toBuilder();
                    boolean z22 = !ekgbVar2.isEmpty();
                    elwmVar22.copyOnWrite();
                    elwq elwqVar42 = (elwq) elwmVar22.instance;
                    elwqVar42.b |= 16384;
                    elwqVar42.l = z22;
                    boolean zAnyMatch2 = Collection.EL.stream(ekgbVar2).anyMatch(new Predicate() { // from class: amzk
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Predicate and(Predicate predicate) {
                            return Predicate$CC.$default$and(this, predicate);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Predicate
                        /* renamed from: negate */
                        public final /* synthetic */ Predicate mo538negate() {
                            return Predicate$CC.$default$negate(this);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Predicate or(Predicate predicate) {
                            return Predicate$CC.$default$or(this, predicate);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj) {
                            int i8 = amzw.e;
                            return ((amzv) obj).a instanceof amwa;
                        }
                    });
                    elwmVar22.copyOnWrite();
                    elwq elwqVar52 = (elwq) elwmVar22.instance;
                    elwqVar52.b |= 4096;
                    elwqVar52.j = zAnyMatch2;
                    ((MessageData) messageCoreDataE).p = (elwq) elwmVar22.build();
                    if (((ardn) this.s.b()).a()) {
                        ekgbVar3 = (ekgb) Collection.EL.stream(amwfVar5.a()).filter(new Predicate() { // from class: amzt
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Predicate and(Predicate predicate) {
                                return Predicate$CC.$default$and(this, predicate);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Predicate
                            /* renamed from: negate */
                            public final /* synthetic */ Predicate mo538negate() {
                                return Predicate$CC.$default$negate(this);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Predicate or(Predicate predicate) {
                                return Predicate$CC.$default$or(this, predicate);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Predicate
                            public final boolean test(Object obj) {
                                int i8 = amzw.e;
                                return ((amwe) obj).c() == amwd.MENTION;
                            }
                        }).flatMap(new Function() { // from class: amzu
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj) {
                                final amwe amweVar = (amwe) obj;
                                int i8 = amzw.e;
                                return Optional.ofNullable(amweVar.d()).flatMap(new Function() { // from class: amzr
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj2) {
                                        int i9 = amzw.e;
                                        return ((ResolvedRecipient) obj2).g().e();
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Function compose(Function function) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                }).map(new Function() { // from class: amzs
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj2) {
                                        int i9 = amzw.e;
                                        ezdr ezdrVar = (ezdr) ezds.a.createBuilder();
                                        amwe amweVar2 = amweVar;
                                        int iB3 = amweVar2.b();
                                        ezdrVar.copyOnWrite();
                                        ((ezds) ezdrVar.instance).h = iB3;
                                        int iA = amweVar2.a();
                                        ezdrVar.copyOnWrite();
                                        ((ezds) ezdrVar.instance).i = iA;
                                        eyzy eyzyVar = eyzy.UX_COMPONENT_ANNOTATION;
                                        ezdrVar.copyOnWrite();
                                        ((ezds) ezdrVar.instance).e = eyzyVar.a();
                                        ezdrVar.copyOnWrite();
                                        ezds ezdsVar2 = (ezds) ezdrVar.instance;
                                        ezdsVar2.g = ezas.a(21);
                                        ezdsVar2.b |= 1;
                                        ezdp ezdpVar = (ezdp) ezdq.a.createBuilder();
                                        String str52 = ((aubq) obj2).d;
                                        ezdpVar.copyOnWrite();
                                        ezdq ezdqVar = (ezdq) ezdpVar.instance;
                                        str52.getClass();
                                        ezdqVar.b = str52;
                                        ezdq ezdqVar2 = (ezdq) ezdpVar.build();
                                        ezdrVar.copyOnWrite();
                                        ezds ezdsVar22 = (ezds) ezdrVar.instance;
                                        ezdqVar2.getClass();
                                        ezdsVar22.d = ezdqVar2;
                                        ezdsVar22.c = 23;
                                        return (ezds) ezdrVar.build();
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Function compose(Function function) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                }).stream();
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        }).peek(new Consumer() { // from class: amzi
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Consumer
                            /* renamed from: accept */
                            public final void z(Object obj) {
                                messageCoreDataE.aK((ezds) obj);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                return Consumer$CC.$default$andThen(this, consumer);
                            }
                        }).collect(collector);
                        if (!ekgbVar3.isEmpty()) {
                        }
                    }
                    if (amieVar != null) {
                    }
                    if (fhazVar != null) {
                    }
                    if (eygaVar != null) {
                    }
                    aoer aoerVarG322 = amlmVar.g();
                    aoerVarG322.getClass();
                    ajljVarO = amlmVar.o();
                    if (ajljVarO == ajlj.ONE_ON_ONE) {
                    }
                    MessageData messageData22 = (MessageData) messageCoreDataE;
                    elwqVar = messageData22.p;
                    elwqVar.getClass();
                    if ((elwqVar.b & 1024) == 0) {
                    }
                    elkeVarB = elke.b(elwqVar.d);
                    if (elkeVarB == null) {
                    }
                    iOrdinal = elkeVarB.ordinal();
                    if (iOrdinal == 1) {
                    }
                    elnw elnwVar22 = elnw.FIRST_ATTEMPT_TO_SEND;
                    elnm elnmVar22 = elnm.UNKNOWN_INSTANT_MESSAGING_ALWAYS_ON;
                    eloe eloeVar22 = amlmVar.u() ? eloe.WAS_RCS_CONVERSATION : eloe.HAS_ALWAYS_BEEN_XMS_CONVERSATION;
                    if (messageCoreDataE.cX()) {
                    }
                    MessageUsageStatisticsDataImpl messageUsageStatisticsDataImpl22 = new MessageUsageStatisticsDataImpl(elnyVar, null, i, elnwVar22, elnmVar22, eloeVar22, elnuVar, elwqVar, enwrVar.N, j);
                    String strE222 = e(ekgbVar2);
                    if (list != null) {
                    }
                    if (amlmVar == null) {
                    }
                }
            }
            throw new ajlf();
        } catch (ajlf e2) {
            eksl ekslVar9 = (eksl) f.j();
            ekslVar9.X(cqnc.t, amlmVar.f());
            ((eksl) ((eksl) ekslVar9.g(e2)).h("com/google/android/apps/messaging/shared/api/messaging/message/envelope/BugleMessagePackager", "prepareContentForSendingInternal", 390, "BugleMessagePackager.java")).t("Failed to prepare content for sending: %s", e2.getMessage());
            throw e2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.amzy
    public final eiju d(final ajna ajnaVar, final ajlh ajlhVar, final amwf amwfVar, final ekgb ekgbVar, final ajlt ajltVar, final MessageId messageId, final amie amieVar, final elny elnyVar, final long j, final long j2, final fhaz fhazVar, final List list, final eyga eygaVar) {
        eosc eoscVar;
        eksl ekslVar = (eksl) f.h();
        ekslVar.X(cqnc.t, ajlhVar.f());
        ((eksl) ekslVar.h("com/google/android/apps/messaging/shared/api/messaging/message/envelope/BugleMessagePackager", "prepareContentForSending", 242, "BugleMessagePackager.java")).D("Prepare CONTENT for sending from %s, FeatureSetRequested: %s.", elnyVar.name(), ajnaVar);
        if (ajltVar != null && messageId != null) {
            return eijx.d(new IllegalArgumentException("Message can't be sent as reply and edit."));
        }
        if (Build.VERSION.SDK_INT > 26) {
            eoscVar = this.g;
        } else {
            eoscVar = this.i;
        }
        return eijx.g(new Callable() { // from class: amzn
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                amie amieVar2 = amieVar;
                amzw amzwVar = this.a;
                elny elnyVar2 = elnyVar;
                ajna ajnaVar2 = ajnaVar;
                long j3 = j;
                amlm amlmVar = (amlm) ajlhVar;
                amwf amwfVar2 = amwfVar;
                long j4 = j2;
                ekgb ekgbVar2 = ekgbVar;
                fhaz fhazVar2 = fhazVar;
                return amzwVar.c(ajnaVar2, amlmVar, amwfVar2, ekgbVar2, ajltVar, messageId, null, null, amieVar2, elnyVar2, j3, j4, fhazVar2, list, eygaVar);
            }
        }, eoscVar);
    }
}
