package defpackage;

import android.os.Build;
import androidx.car.app.model.Alert;
import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversationId;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Collection;
import j$.util.Objects;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Stream;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class amml implements amln {
    public static final eksp a = eksp.c("BugleConversation");
    public final cqtq d;
    public final eosc e;
    public final eosc f;
    public final eygg g;
    public final amng h;
    public final BugleConversationId i;
    public final anpj j;
    public final anpj k;
    public final fcsu l;
    public final fcsu m;
    public final fcsu n;
    public final fcsu o;
    public cquc p;
    public anpj r;
    public cquc s;
    public cquc t;
    public aoer u;
    private final cqpz v;
    private final fcsu w;
    public final Object b = new Object();
    public final Object c = new Object();
    public boolean q = false;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public amml(cqtp cqtpVar, eosc eoscVar, eosc eoscVar2, fcsu fcsuVar, cqpz cqpzVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, eygg eyggVar, fcsu fcsuVar5, BugleConversationId bugleConversationId, anpj anpjVar, anpj anpjVar2, amng amngVar) {
        this.d = cqtpVar.a(new ammj(this));
        this.e = eoscVar;
        this.f = eoscVar2;
        this.l = fcsuVar;
        this.v = cqpzVar;
        this.n = fcsuVar3;
        this.w = fcsuVar4;
        this.g = eyggVar;
        this.h = amngVar;
        this.i = bugleConversationId;
        this.j = anpjVar;
        this.k = anpjVar2;
        this.m = fcsuVar2;
        this.o = fcsuVar5;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean j(ajts ajtsVar, ekgb ekgbVar) {
        return ((Boolean) ((cczi) crbf.ak.get()).e()).booleanValue() && ajtsVar.c() == ajlj.ONE_ON_ONE && ((ResolvedRecipient) ekgbVar.get(0)).g().z();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.anpj
    public final cquc a(final anpi anpiVar) {
        return this.d.a(new cqtk() { // from class: amlt
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.cqtk
            public final eiju a(Object obj) {
                eksp ekspVar = amml.a;
                return anpiVar.a();
            }
        }, "ComposeConstraints::register", "ComposeConstraints::callback", "ComposeConstraints::unregister");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.anpj
    public final eiju b() {
        return f(false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.anpj
    public final /* bridge */ /* synthetic */ Object c() {
        throw new UnsupportedOperationException();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.amln
    public final eiju d() {
        return f(true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final anpj e(ekgb ekgbVar) {
        anpj anpjVarD;
        synchronized (this.b) {
            if (this.q && this.r == null) {
                anty antyVar = (anty) this.w.b();
                Stream stream = Collection.EL.stream(ekgbVar);
                int i = ekgb.d;
                this.r = antyVar.D((ekgb) stream.collect(ekcv.a), 2);
                eksl ekslVar = (eksl) a.h();
                ekslVar.X(cqnc.t, this.i);
                ((eksl) ekslVar.h("com/google/android/apps/messaging/shared/api/messaging/message/compose/constraints/DefaultBugleComposeConstraintsSupplier", "maybeUpdateRcsCapabilitiesSubscription", 858, "DefaultBugleComposeConstraintsSupplier.java")).q("Compose Constraints: Listening to RCS Capabilities For All Recipients.");
                ejwl.l(this.s == null);
                anpj anpjVar = this.r;
                anpjVar.getClass();
                this.s = anpjVar.a(new anpi() { // from class: amlx
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.anpi
                    public final eiju a() {
                        return this.a.g("Recipient Rcs Capabilities");
                    }
                });
            }
            if (this.q) {
                anpjVarD = this.r;
                anpjVarD.getClass();
            } else {
                anty antyVar2 = (anty) this.w.b();
                Stream stream2 = Collection.EL.stream(ekgbVar);
                int i2 = ekgb.d;
                anpjVarD = antyVar2.D((ekgb) stream2.collect(ekcv.a), 2);
            }
        }
        return anpjVarD;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju f(final boolean z) {
        anpj anpjVar = this.k;
        final eiju eijuVarB = this.j.b();
        final eiju eijuVarB2 = anpjVar.b();
        final eosc eoscVar = Build.VERSION.SDK_INT <= 26 ? this.f : this.e;
        return eijx.k(eijuVarB, eijuVarB2).b(new eooy() { // from class: amls
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooy
            public final ListenableFuture a() {
                final ajts ajtsVar = (ajts) eork.q(eijuVarB);
                final ekgb ekgbVar = (ekgb) eork.q(eijuVarB2);
                final amml ammlVar = this.a;
                eiju eijuVarA = ammlVar.h.a(ajtsVar, ekgbVar);
                final boolean z2 = z;
                return eijuVarA.i(new eooz() { // from class: ammc
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.eooz
                    public final ListenableFuture a(Object obj) {
                        final amml ammlVar2 = ammlVar;
                        final ajts ajtsVar2 = ajtsVar;
                        ajli ajliVar = (ajli) obj;
                        final aoer aoerVarH = ajtsVar2.h();
                        ammlVar2.h(aoerVarH);
                        final amlj amljVar = new amlj();
                        amljVar.g(ajlj.ONE_ON_ONE);
                        amljVar.n(false);
                        int i = ekgb.d;
                        amljVar.l(ekoe.a);
                        amljVar.c = null;
                        amljVar.e = 2;
                        amljVar.j(false);
                        amljVar.k(Long.MAX_VALUE);
                        amljVar.d(0);
                        amljVar.m(Alert.DURATION_SHOW_INDEFINITELY);
                        amljVar.d = new akgk(akgl.HIDDEN, null);
                        amljVar.f = 1;
                        amljVar.h((elwq) ((elwm) elwq.a.createBuilder()).build());
                        amljVar.i(awjl.a);
                        amljVar.b = aoerVarH;
                        BugleConversationId bugleConversationId = ammlVar2.i;
                        if (bugleConversationId == null) {
                            throw new NullPointerException("Null conversationId");
                        }
                        final ekgb ekgbVar2 = ekgbVar;
                        amljVar.a = bugleConversationId;
                        amljVar.g(ajtsVar2.c());
                        amljVar.n(ajtsVar2.R());
                        amljVar.e(ajna.NONE);
                        amljVar.l(ekgbVar2);
                        amljVar.f(ajliVar);
                        amljVar.d = ajtsVar2.E();
                        amljVar.i(ajtsVar2.G());
                        if (ajtsVar2.z()) {
                            eksl ekslVar = (eksl) amml.a.e();
                            ekslVar.X(cqnc.t, bugleConversationId);
                            ((eksl) ekslVar.h("com/google/android/apps/messaging/shared/api/messaging/message/compose/constraints/DefaultBugleComposeConstraintsSupplier", "getComposeConstraints", 287, "DefaultBugleComposeConstraintsSupplier.java")).q("Compose Constraints: Race condition detected deleted conversation.");
                            ajliVar = ajli.CONVERSATION_UNKNOWN;
                            amljVar.f(ajliVar);
                        }
                        if (aoerVarH == null && ajliVar == ajli.NONE) {
                            eksl ekslVar2 = (eksl) amml.a.e();
                            ekslVar2.X(cqnc.t, bugleConversationId);
                            ((eksl) ekslVar2.h("com/google/android/apps/messaging/shared/api/messaging/message/compose/constraints/DefaultBugleComposeConstraintsSupplier", "getComposeConstraints", 300, "DefaultBugleComposeConstraintsSupplier.java")).q("Compose Constraints: Race condition detected with null Self Identity.");
                            ajliVar = ajli.SELFIDENTITY_UNAVAILABLE;
                            amljVar.f(ajliVar);
                        }
                        if (ajliVar != ajli.NONE) {
                            eksl ekslVar3 = (eksl) amml.a.j();
                            ekslVar3.X(cqnc.t, bugleConversationId);
                            ((eksl) ekslVar3.h("com/google/android/apps/messaging/shared/api/messaging/message/compose/constraints/DefaultBugleComposeConstraintsSupplier", "getComposeConstraints", 310, "DefaultBugleComposeConstraintsSupplier.java")).t("Compose Constraints: Compose Disabled: %s.", ajliVar);
                            return eijx.e(amljVar.o());
                        }
                        amljVar.e = 1;
                        amljVar.j(true);
                        eiju eijuVarB3 = aoerVarH != null ? aoerVarH.f().b() : eijx.e(aoio.b);
                        eiju eijuVarB4 = aoerVarH != null ? aoerVarH.g().b() : eijx.e(false);
                        final eiju eijuVarB5 = ammlVar2.e(ekgbVar2).b();
                        eiju eijuVarL = aoerVarH != null ? aoerVarH.l() : eijx.e(null);
                        final boolean z3 = z2;
                        ListenableFuture[] listenableFutureArr = {eijuVarB3, eijuVarB4, eijuVarB5, eijuVarL};
                        final eiju eijuVar = eijuVarB4;
                        final eiju eijuVar2 = eijuVarL;
                        final eiju eijuVar3 = eijuVarB3;
                        return eijx.k(listenableFutureArr).b(new eooy() { // from class: amlu
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            /* JADX WARN: Removed duplicated region for block: B:109:0x043b  */
                            /* JADX WARN: Removed duplicated region for block: B:115:0x0466  */
                            /* JADX WARN: Removed duplicated region for block: B:95:0x03d1  */
                            /* JADX WARN: Removed duplicated region for block: B:96:0x03df  */
                            /* JADX WARN: Removed duplicated region for block: B:99:0x03f5  */
                            @Override // defpackage.eooy
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public final ListenableFuture a() {
                                Map map;
                                aoip aoipVar;
                                boolean z4;
                                ekgb ekgbVar3;
                                ajna ajnaVar;
                                int i2;
                                ajna ajnaVar2;
                                ajts ajtsVar3;
                                Iterable ekphVar;
                                boolean z5;
                                ekgb ekgbVar4;
                                aoer aoerVar;
                                boolean z6;
                                elwm elwmVar = (elwm) elwq.a.createBuilder();
                                aoio aoioVar = (aoio) eork.q(eijuVar3);
                                boolean zBooleanValue = ((Boolean) eork.q(eijuVar)).booleanValue();
                                Map map2 = (Map) eork.q(eijuVarB5);
                                aoip aoipVar2 = (aoip) eork.q(eijuVar2);
                                final amml ammlVar3 = ammlVar2;
                                synchronized (ammlVar3.c) {
                                    aoer aoerVar2 = ammlVar3.u;
                                    final alqm alqmVar = aoerVar2 == null ? null : (alqm) aoerVar2.o().orElse(null);
                                    map = (Map) Collection.EL.stream(map2.entrySet()).filter(new Predicate() { // from class: ammf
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
                                        public final boolean test(Object obj2) {
                                            eksp ekspVar = amml.a;
                                            return !((alqm) ((Map.Entry) obj2).getKey()).equals(alqmVar);
                                        }
                                    }).collect(ekcv.a(new Function() { // from class: ammg
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Function
                                        /* renamed from: andThen */
                                        public final /* synthetic */ Function mo536andThen(Function function) {
                                            return Function$CC.$default$andThen(this, function);
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Function
                                        public final Object apply(Object obj2) {
                                            return (alqm) ((Map.Entry) obj2).getKey();
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        public final /* synthetic */ Function compose(Function function) {
                                            return Function$CC.$default$compose(this, function);
                                        }
                                    }, new Function() { // from class: amlr
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Function
                                        /* renamed from: andThen */
                                        public final /* synthetic */ Function mo536andThen(Function function) {
                                            return Function$CC.$default$andThen(this, function);
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Function
                                        public final Object apply(Object obj2) {
                                            return (anyy) ((Map.Entry) obj2).getValue();
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        public final /* synthetic */ Function compose(Function function) {
                                            return Function$CC.$default$compose(this, function);
                                        }
                                    }));
                                }
                                ajts ajtsVar4 = ajtsVar2;
                                final amll amllVar = amljVar;
                                anxd anxdVar = new anxd(map);
                                amlj amljVar2 = (amlj) amllVar;
                                amljVar2.c = anxdVar;
                                elwp elwpVarI = ajtsVar4.I();
                                int iA = ajtsVar4.A();
                                elke elkeVar = iA != 0 ? iA != 1 ? iA != 2 ? elke.UNKNOWN_BUGLE_CONVERSATION_TYPE : elke.CONVERSATION_TYPE_GROUP_RCS : elke.CONVERSATION_TYPE_GROUP_MMS : elke.CONVERSATION_TYPE_ONE_ON_ONE;
                                ekgb ekgbVar5 = ekgbVar2;
                                elwmVar.copyOnWrite();
                                elwq elwqVar = (elwq) elwmVar.instance;
                                elwqVar.d = elkeVar.f;
                                elwqVar.b |= 8;
                                boolean zO = ajtsVar4.O();
                                elwmVar.copyOnWrite();
                                elwq elwqVar2 = (elwq) elwmVar.instance;
                                elwqVar2.b |= 256;
                                elwqVar2.g = zO;
                                elwp elwpVar = elwp.SEND_MODE_XMS_LATCH;
                                int i3 = elwpVarI == elwpVar ? 3 : 2;
                                elwmVar.copyOnWrite();
                                elwq elwqVar3 = (elwq) elwmVar.instance;
                                elwqVar3.f = i3 - 1;
                                elwqVar3.b |= 32;
                                elwp elwpVar2 = elwp.SEND_MODE_XMS;
                                int i4 = elwpVarI == elwpVar2 ? 3 : 2;
                                elwmVar.copyOnWrite();
                                elwq elwqVar4 = (elwq) elwmVar.instance;
                                elwqVar4.e = i4 - 1;
                                elwqVar4.b |= 16;
                                elwmVar.copyOnWrite();
                                elwq elwqVar5 = (elwq) elwmVar.instance;
                                elwqVar5.h = elwpVarI.e;
                                elwqVar5.b |= 512;
                                if (iA == 1) {
                                    eksl ekslVar4 = (eksl) amml.a.h();
                                    ekslVar4.X(cqnc.t, ammlVar3.i);
                                    ((eksl) ekslVar4.h("com/google/android/apps/messaging/shared/api/messaging/message/compose/constraints/DefaultBugleComposeConstraintsSupplier", "computeXmsGroupTransportFeatureSet", 647, "DefaultBugleComposeConstraintsSupplier.java")).q("Compose Constraints: SIMPLE due to CONVERSATION_TYPE_GROUP_XMS.");
                                    ajnaVar2 = ajna.SIMPLE;
                                    ekphVar = new ekph(ajnaVar2);
                                } else if (iA == 2) {
                                    eksl ekslVar5 = (eksl) amml.a.h();
                                    ekslVar5.X(cqnc.t, ammlVar3.i);
                                    ((eksl) ekslVar5.h("com/google/android/apps/messaging/shared/api/messaging/message/compose/constraints/DefaultBugleComposeConstraintsSupplier", "computeRcsGroupTransportFeatureSet", 655, "DefaultBugleComposeConstraintsSupplier.java")).q("Compose Constraints: RICH due to CONVERSATION_TYPE_GROUP_RCS.");
                                    ajnaVar2 = ajna.RICH;
                                    ekphVar = new ekph(ajnaVar2);
                                } else {
                                    ajlj ajljVarC = ajtsVar4.c();
                                    ajlj ajljVar = ajlj.ONE_ON_ONE;
                                    ejwl.l(ajljVarC == ajljVar || ajljVarC == ajlj.RBM);
                                    aoipVar = aoipVar2;
                                    ejwl.a(ekgbVar5.size() == 1);
                                    ResolvedRecipient resolvedRecipient = (ResolvedRecipient) ekgbVar5.get(0);
                                    if (!((aqbh) ammlVar3.m.b()).a() || !resolvedRecipient.g().B()) {
                                        boolean zA = aoioVar.a();
                                        emfr emfrVar = emfr.a;
                                        z4 = zBooleanValue;
                                        emfq emfqVar = (emfq) emfrVar.createBuilder();
                                        emfqVar.copyOnWrite();
                                        ekgbVar3 = ekgbVar5;
                                        emfr emfrVar2 = (emfr) emfqVar.instance;
                                        emfrVar2.b |= 4;
                                        emfrVar2.e = true;
                                        emfqVar.copyOnWrite();
                                        emfr emfrVar3 = (emfr) emfqVar.instance;
                                        emfrVar3.b |= 128;
                                        emfrVar3.i = zA;
                                        emfqVar.copyOnWrite();
                                        emfr emfrVar4 = (emfr) emfqVar.instance;
                                        emfrVar4.b |= 1;
                                        emfrVar4.c = zA;
                                        emfr emfrVar5 = (emfr) emfqVar.build();
                                        elwmVar.copyOnWrite();
                                        elwq elwqVar6 = (elwq) elwmVar.instance;
                                        emfrVar5.getClass();
                                        elwqVar6.i = emfrVar5;
                                        elwqVar6.b |= 1024;
                                        if (elwpVarI == elwpVar2) {
                                            eksl ekslVar6 = (eksl) amml.a.h();
                                            ekslVar6.X(cqnc.t, ammlVar3.i);
                                            ((eksl) ekslVar6.h("com/google/android/apps/messaging/shared/api/messaging/message/compose/constraints/DefaultBugleComposeConstraintsSupplier", "computeOneOnOneTransportFeatureSet", 697, "DefaultBugleComposeConstraintsSupplier.java")).q("Compose Constraints: SIMPLE due to SEND_MODE_XMS.");
                                            ajnaVar = ajna.SIMPLE;
                                        } else if (elwpVarI == elwpVar) {
                                            eksl ekslVar7 = (eksl) amml.a.h();
                                            BugleConversationId bugleConversationId2 = ammlVar3.i;
                                            ekslVar7.X(cqnc.t, bugleConversationId2);
                                            ((eksl) ekslVar7.h("com/google/android/apps/messaging/shared/api/messaging/message/compose/constraints/DefaultBugleComposeConstraintsSupplier", "computeOneOnOneTransportFeatureSet", 704, "DefaultBugleComposeConstraintsSupplier.java")).q("Compose Constraints: SIMPLE due to XMS Latch.");
                                            ((ajwh) ammlVar3.g.b()).a(bugleConversationId2).k(auvh.b(), ammlVar3.e);
                                            ajnaVar = ajna.SIMPLE;
                                        } else if (zA || ajljVarC != ajljVar) {
                                            ajnaVar = null;
                                        } else {
                                            eksl ekslVar8 = (eksl) amml.a.h();
                                            ekslVar8.X(cqnc.t, ammlVar3.i);
                                            ((eksl) ekslVar8.h("com/google/android/apps/messaging/shared/api/messaging/message/compose/constraints/DefaultBugleComposeConstraintsSupplier", "computeOneOnOneTransportFeatureSet", 716, "DefaultBugleComposeConstraintsSupplier.java")).q("Compose Constraints: SIMPLE due to Kind.ONE_ON_ONE and Rcs not enabled for SelfIdentity.");
                                            ajnaVar = ajna.SIMPLE;
                                        }
                                        anyy anyyVar = (anyy) map2.get(resolvedRecipient.g());
                                        anyyVar.getClass();
                                        boolean zT = anyyVar.t();
                                        boolean zQ = anyyVar.q();
                                        boolean zU = anyyVar.u();
                                        if (ajnaVar == null) {
                                            elwmVar.copyOnWrite();
                                            elwq elwqVar7 = (elwq) elwmVar.instance;
                                            elwqVar7.b |= 8192;
                                            elwqVar7.k = zU;
                                            emfr emfrVar6 = elwqVar7.i;
                                            if (emfrVar6 != null) {
                                                emfrVar = emfrVar6;
                                            }
                                            emfq emfqVar2 = (emfq) emfrVar.toBuilder();
                                            emfqVar2.copyOnWrite();
                                            emfr emfrVar7 = (emfr) emfqVar2.instance;
                                            i2 = 2;
                                            emfrVar7.b |= 2;
                                            emfrVar7.d = zQ;
                                            emfqVar2.copyOnWrite();
                                            emfr emfrVar8 = (emfr) emfqVar2.instance;
                                            emfrVar8.b |= 32;
                                            emfrVar8.g = zT;
                                            boolean zV = anyyVar.v();
                                            emfqVar2.copyOnWrite();
                                            emfr emfrVar9 = (emfr) emfqVar2.instance;
                                            emfrVar9.b |= 64;
                                            emfrVar9.h = zV;
                                            emfr emfrVar10 = (emfr) emfqVar2.build();
                                            elwmVar.copyOnWrite();
                                            elwq elwqVar8 = (elwq) elwmVar.instance;
                                            emfrVar10.getClass();
                                            elwqVar8.i = emfrVar10;
                                            elwqVar8.b |= 1024;
                                        } else {
                                            i2 = 2;
                                        }
                                        ajlj ajljVar2 = ajlj.RBM;
                                        if (ajljVarC == ajljVar2 || (zQ && !z3)) {
                                            amllVar.j(zU);
                                            amljVar2.e = zT ? 1 : i2;
                                            if (!zT && ajtsVar4.c() != ajljVar2) {
                                                amljVar2.e = 3;
                                            }
                                            if (ajnaVar == null) {
                                                ajnaVar = ajna.RICH;
                                                eksl ekslVar9 = (eksl) amml.a.h();
                                                ekslVar9.X(cqnc.t, ammlVar3.i);
                                                ((eksl) ekslVar9.h("com/google/android/apps/messaging/shared/api/messaging/message/compose/constraints/DefaultBugleComposeConstraintsSupplier", "computeSingleRecipientTransportFeatureSet", 776, "DefaultBugleComposeConstraintsSupplier.java")).q("Compose Constraints: RICH due to Recipient Rcs-enabled.");
                                            }
                                            ajnaVar2 = ajnaVar;
                                            if (ajljVarC != ajljVar2) {
                                                ajtsVar3 = ajtsVar4;
                                                if (!amml.j(ajtsVar3, ekgb.r(resolvedRecipient))) {
                                                    ekphVar = ekhx.r(ajna.SIMPLE, ajna.RICH);
                                                }
                                            } else {
                                                ajtsVar3 = ajtsVar4;
                                            }
                                            ekphVar = new ekph(ajna.RICH);
                                        } else {
                                            eksl ekslVar10 = (eksl) amml.a.h();
                                            ekslVar10.X(cqnc.t, ammlVar3.i);
                                            ((eksl) ekslVar10.h("com/google/android/apps/messaging/shared/api/messaging/message/compose/constraints/DefaultBugleComposeConstraintsSupplier", "computeSingleRecipientTransportFeatureSet", 793, "DefaultBugleComposeConstraintsSupplier.java")).q("Compose Constraints: SIMPLE due to Recipient NOT Rcs-enabled.");
                                            ajnaVar2 = ajna.SIMPLE;
                                            ekphVar = new ekph(ajnaVar2);
                                            ajtsVar3 = ajtsVar4;
                                        }
                                        z5 = ajnaVar2.g;
                                        if (z5) {
                                            ekgbVar4 = ekgbVar3;
                                            ((akbd) ammlVar3.o.b()).b(ajtsVar3, ekgbVar4);
                                        } else {
                                            ekgbVar4 = ekgbVar3;
                                        }
                                        aoerVar = aoerVarH;
                                        amllVar.h((elwq) elwmVar.build());
                                        amllVar.b().j(ekphVar);
                                        if (aoerVar == null && amml.j(ajtsVar3, ekgbVar4)) {
                                            int iIntValue = ((Long) crbf.ay.e()).intValue();
                                            amllVar.m(aoerVar.j().d());
                                            amllVar.k(r2.c());
                                            amllVar.e(ajna.RICH);
                                            amljVar2.e = iIntValue > 0 ? 1 : i2;
                                            amllVar.d(iIntValue);
                                            amllVar.j(true);
                                            return eijx.e(amllVar.o());
                                        }
                                        if (ajnaVar2 == ajna.SIMPLE) {
                                            aoerVar.getClass();
                                            ajlj ajljVarC2 = ajtsVar3.c();
                                            ajlj ajljVar3 = ajlj.GROUP;
                                            boolean zAnyMatch = Collection.EL.stream(ekgbVar4).anyMatch(new Predicate() { // from class: amlv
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
                                                public final boolean test(Object obj2) {
                                                    eksp ekspVar = amml.a;
                                                    return ((ResolvedRecipient) obj2).g().t();
                                                }
                                            });
                                            final boolean z7 = ajljVarC2 == ajljVar3;
                                            return aoerVar.m(z7, zAnyMatch).h(new ejvr() { // from class: amlw
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.ejvr
                                                public final Object apply(Object obj2) {
                                                    aokl aoklVar = (aokl) obj2;
                                                    aokm aokmVarC = aoklVar.c();
                                                    boolean zH = z7 ? aokmVarC.h() : aokmVarC.i();
                                                    amll amllVar2 = amllVar;
                                                    amllVar2.j(false);
                                                    int i5 = zH ? 1 : 2;
                                                    amml ammlVar4 = ammlVar3;
                                                    ((amlj) amllVar2).e = i5;
                                                    amllVar2.k(aokmVarC.b());
                                                    amllVar2.g = aoklVar;
                                                    amllVar2.m(aokmVarC.d());
                                                    ajna ajnaVar3 = ajna.SIMPLE;
                                                    amllVar2.e(ajnaVar3);
                                                    ammlVar4.i(ajnaVar3, amllVar2);
                                                    eksl ekslVar11 = (eksl) amml.a.h();
                                                    ekslVar11.X(cqnc.t, ammlVar4.i);
                                                    ((eksl) ekslVar11.h("com/google/android/apps/messaging/shared/api/messaging/message/compose/constraints/DefaultBugleComposeConstraintsSupplier", "computeSimpleConstraints", 447, "DefaultBugleComposeConstraintsSupplier.java")).t("Compose Constraints: MmsEnabled=%s.", Boolean.valueOf(zH));
                                                    return amllVar2.o();
                                                }
                                            }, ammlVar3.e);
                                        }
                                        if (((aqbh) ammlVar3.m.b()).a() && ajnaVar2 == ajna.SATELLITE) {
                                            ammy ammyVar = (ammy) ammlVar3.n.b();
                                            return auvw.c(ammyVar.a, fcyi.a, fdjz.a, new ammx(ammyVar, null)).h(new ejvr() { // from class: amma
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.ejvr
                                                public final Object apply(Object obj2) {
                                                    amll amllVar2 = amllVar;
                                                    amllVar2.e(ajna.SATELLITE);
                                                    ((amlj) amllVar2).e = 2;
                                                    amllVar2.d(0);
                                                    amllVar2.j(false);
                                                    int i5 = ((ammv) obj2).a;
                                                    amllVar2.k(i5);
                                                    amllVar2.m(Alert.DURATION_SHOW_INDEFINITELY);
                                                    amllVar2.g = ((amnc) ammlVar3.l.b()).a(i5);
                                                    return amllVar2.o();
                                                }
                                            }, ammlVar3.e);
                                        }
                                        ejwl.l(z5);
                                        ajna ajnaVar3 = ajna.RICH;
                                        if (z4 && ajtsVar3.t()) {
                                            ajnaVar3 = ajna.RICH_ENCRYPTED;
                                            amllVar.b().c(ajnaVar3);
                                            z6 = true;
                                            amljVar2.f = true != ajtsVar3.j().f() ? 1 : i2;
                                            eksl ekslVar11 = (eksl) amml.a.h();
                                            ekslVar11.X(cqnc.t, ammlVar3.i);
                                            ((eksl) ekslVar11.h("com/google/android/apps/messaging/shared/api/messaging/message/compose/constraints/DefaultBugleComposeConstraintsSupplier", "computeRichConstraints", 499, "DefaultBugleComposeConstraintsSupplier.java")).q("Compose Constraints: RICH_ENCRYPTED.");
                                        } else {
                                            z6 = true;
                                            eksl ekslVar12 = (eksl) amml.a.h();
                                            ekslVar12.X(cqnc.t, ammlVar3.i);
                                            ((eksl) ekslVar12.h("com/google/android/apps/messaging/shared/api/messaging/message/compose/constraints/DefaultBugleComposeConstraintsSupplier", "computeRichConstraints", 504, "DefaultBugleComposeConstraintsSupplier.java")).H("Compose Constraints: Not encrypted. isSelfIdentityEncryptionEnabled=%s, conversation.isEncrypted=%s.", z4, ajtsVar3.t());
                                        }
                                        aoerVar.getClass();
                                        aoipVar.getClass();
                                        boolean z8 = ajtsVar3.c() == ajlj.GROUP ? z6 : false;
                                        int iB = z8 ? aoipVar.b() : aoipVar.d();
                                        if (ajnaVar3.h) {
                                            if (z8) {
                                                aoft aoftVarI = aoerVar.i();
                                                ekgbVar4.size();
                                                iB = aoftVarI.b(iB);
                                            } else {
                                                iB = aoerVar.i().a(iB);
                                            }
                                        }
                                        amllVar.m(iB);
                                        amllVar.e(ajnaVar3);
                                        ammlVar3.i(ajnaVar3, amllVar);
                                        amllVar.k(aoipVar.c());
                                        if (amllVar.c() != 3) {
                                            return eijx.e(amllVar.o());
                                        }
                                        eksl ekslVar13 = (eksl) amml.a.h();
                                        ekslVar13.X(cqnc.t, ammlVar3.i);
                                        ((eksl) ekslVar13.h("com/google/android/apps/messaging/shared/api/messaging/message/compose/constraints/DefaultBugleComposeConstraintsSupplier", "computeRichConstraints", 534, "DefaultBugleComposeConstraintsSupplier.java")).q("Compose Constraints: Pre-UP Recipient. Attachments will require MMS downgrade.");
                                        return aoerVar.m(z8, false).h(new ejvr() { // from class: amlq
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.ejvr
                                            public final Object apply(Object obj2) {
                                                amll amllVar2 = amllVar;
                                                amllVar2.j(false);
                                                amllVar2.k(((aokl) obj2).c().b());
                                                ammlVar3.i(ajna.SIMPLE, amllVar2);
                                                return amllVar2.o();
                                            }
                                        }, ammlVar3.e);
                                    }
                                    eksl ekslVar14 = (eksl) amml.a.h();
                                    ekslVar14.X(cqnc.t, ammlVar3.i);
                                    ((eksl) ekslVar14.h("com/google/android/apps/messaging/shared/api/messaging/message/compose/constraints/DefaultBugleComposeConstraintsSupplier", "computeOneOnOneTransportFeatureSet", 679, "DefaultBugleComposeConstraintsSupplier.java")).q("Compose Constraints: SATELLITE.");
                                    ajnaVar2 = ajna.SATELLITE;
                                    ekphVar = new ekph(ajnaVar2);
                                    z4 = zBooleanValue;
                                    ajtsVar3 = ajtsVar4;
                                    ekgbVar3 = ekgbVar5;
                                    i2 = 2;
                                    z5 = ajnaVar2.g;
                                    if (z5) {
                                    }
                                    aoerVar = aoerVarH;
                                    amllVar.h((elwq) elwmVar.build());
                                    amllVar.b().j(ekphVar);
                                    if (aoerVar == null) {
                                    }
                                    if (ajnaVar2 == ajna.SIMPLE) {
                                    }
                                }
                                z4 = zBooleanValue;
                                aoipVar = aoipVar2;
                                ajtsVar3 = ajtsVar4;
                                ekgbVar3 = ekgbVar5;
                                i2 = 2;
                                z5 = ajnaVar2.g;
                                if (z5) {
                                }
                                aoerVar = aoerVarH;
                                amllVar.h((elwq) elwmVar.build());
                                amllVar.b().j(ekphVar);
                                if (aoerVar == null) {
                                }
                                if (ajnaVar2 == ajna.SIMPLE) {
                                }
                            }
                        }, ammlVar2.e);
                    }
                }, eoscVar);
            }
        }, eoscVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju g(String str) {
        eksl ekslVar = (eksl) a.e();
        ekslVar.X(cqnc.t, this.i);
        ((eksl) ekslVar.h("com/google/android/apps/messaging/shared/api/messaging/message/compose/constraints/DefaultBugleComposeConstraintsSupplier", "notifyUpdate", 919, "DefaultBugleComposeConstraintsSupplier.java")).t("Compose Constraints: Update notification from %s.", str);
        return eijx.f(new Runnable() { // from class: amlz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                this.a.d.c(new Supplier() { // from class: ammb
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Supplier
                    public final Object get() {
                        eksp ekspVar = amml.a;
                        return null;
                    }
                }, "ComposeConstraints::Notify");
            }
        }, this.e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h(aoer aoerVar) {
        synchronized (this.c) {
            if (Objects.equals(this.u, aoerVar)) {
                return;
            }
            cquc cqucVar = this.t;
            if (cqucVar != null) {
                cqucVar.a();
                this.t = null;
            }
            this.u = aoerVar;
            if (aoerVar != null) {
                eksl ekslVar = (eksl) a.h();
                ekslVar.X(cqnc.t, this.i);
                eksl ekslVar2 = (eksl) ekslVar.h("com/google/android/apps/messaging/shared/api/messaging/message/compose/constraints/DefaultBugleComposeConstraintsSupplier", "maybeUpdateRcsAvailabilitySubscription", 893, "DefaultBugleComposeConstraintsSupplier.java");
                aoer aoerVar2 = this.u;
                aoerVar2.getClass();
                ekslVar2.t("Compose Constraints: Switching RCS Availability listener to SelfIdentity %s.", aoerVar2);
                aoer aoerVar3 = this.u;
                aoerVar3.getClass();
                aoer aoerVar4 = this.u;
                aoerVar4.getClass();
                this.t = cqty.b(aoerVar3.f().a(new anpi() { // from class: ammd
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.anpi
                    public final eiju a() {
                        return this.a.g("SelfIdentity Rcs");
                    }
                }), aoerVar4.g().a(new anpi() { // from class: amme
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.anpi
                    public final eiju a() {
                        return this.a.g("SelfIdentity Encryption");
                    }
                }));
            } else {
                eksl ekslVar3 = (eksl) a.j();
                ekslVar3.X(cqnc.t, this.i);
                ((eksl) ekslVar3.h("com/google/android/apps/messaging/shared/api/messaging/message/compose/constraints/DefaultBugleComposeConstraintsSupplier", "maybeUpdateRcsAvailabilitySubscription", 908, "DefaultBugleComposeConstraintsSupplier.java")).q("Compose Constraints: Cleared RCS Availability listener. No activeSelfIdentity.");
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i(ajna ajnaVar, amll amllVar) {
        if (amllVar.c() != 2) {
            amllVar.d(ajnaVar != ajna.NONE ? ajnaVar.g ? this.v.b("bugle_rcs_attachment_limit", 10) : this.v.b("bugle_mms_attachment_limit", 10) : 0);
        } else {
            amllVar.d(0);
        }
    }
}
