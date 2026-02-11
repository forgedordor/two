package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import androidx.core.app.RemoteActionCompat;
import androidx.core.content.FileProvider;
import androidx.core.graphics.drawable.IconCompat;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityId;
import com.google.android.apps.messaging.shared.datamodel.data.common.ParticipantColor;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.data.message.part.MessagePartCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.suggestions.SuggestionData;
import com.google.android.apps.messaging.shared.datamodel.data.suggestions.impl.SmartSuggestionItemSuggestionData;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ProfilesTable;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.knowledge.cerebra.sense.textclassifier.tclib.TextClassifierLib;
import j$.util.Collection;
import j$.util.DesugarCollections;
import j$.util.List;
import j$.util.Map;
import j$.util.Objects;
import j$.util.Optional;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Collectors;
import java.io.File;
import java.io.IOException;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cgob extends cgiw {
    public static final eksp a = eksp.c("BugleNotifications");
    public final Context b;
    public final eosc c;
    public final eosd d;
    public final cgqh e;
    public final avmp f;
    public final Optional g;
    public final fcsu h;
    public final cogw i;
    public final cgql j;
    public final Optional k;
    public final Optional l;
    public final cgoz m;
    public final Optional n;
    public final fcsu o;
    public final fcsu p;
    public final fcsu q;
    public final cgkj r;
    private final eosc s;
    private final cgml t;
    private final cgoq u;
    private final cgnc v;
    private final cgoh w;
    private final cgqk x;
    private final cgmz y;
    private final fcsu z;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cgob(Context context, eosc eoscVar, eosc eoscVar2, eosd eosdVar, cgoz cgozVar, cgml cgmlVar, cgqh cgqhVar, cgoq cgoqVar, cgnc cgncVar, avmp avmpVar, Optional optional, fcsu fcsuVar, cogw cogwVar, cgoh cgohVar, cgql cgqlVar, cgqk cgqkVar, cgmz cgmzVar, Optional optional2, fcsu fcsuVar2, Optional optional3, cgkj cgkjVar, Optional optional4, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5) {
        this.b = context;
        this.s = eoscVar;
        this.c = eoscVar2;
        this.d = eosdVar;
        this.t = cgmlVar;
        this.e = cgqhVar;
        this.u = cgoqVar;
        this.v = cgncVar;
        this.f = avmpVar;
        this.g = optional;
        this.h = fcsuVar;
        this.i = cogwVar;
        this.w = cgohVar;
        this.j = cgqlVar;
        this.x = cgqkVar;
        this.y = cgmzVar;
        this.k = optional2;
        this.z = fcsuVar2;
        this.l = optional3;
        this.r = cgkjVar;
        this.n = optional4;
        this.o = fcsuVar3;
        this.m = cgozVar;
        this.p = fcsuVar4;
        this.q = fcsuVar5;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgiw
    public final /* bridge */ /* synthetic */ eiju a(List list, Object obj) {
        eiju eijuVarH;
        final cgpd cgpdVar = (cgpd) obj;
        if (list.isEmpty() && DesugarCollections.unmodifiableMap(cgpdVar.c).isEmpty() && !cgpdVar.e) {
            ((eksl) ((eksl) a.h()).h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/IncomingMessageBlueprint", "createNotificationCreationPackage", 199, "IncomingMessageBlueprint.java")).q("No inputs, not creating incoming message notification");
            return eijx.e(null);
        }
        final cgog cgogVarA = this.w.a(list);
        cgml cgmlVar = this.t;
        boolean z = cgpdVar.e;
        Context context = (Context) cgmlVar.a.b();
        context.getClass();
        eosc eoscVar = (eosc) cgmlVar.b.b();
        eoscVar.getClass();
        eosc eoscVar2 = (eosc) cgmlVar.c.b();
        eoscVar2.getClass();
        cgpw cgpwVar = (cgpw) cgmlVar.d.b();
        cgpwVar.getClass();
        cgph cgphVar = (cgph) cgmlVar.e.b();
        cgphVar.getClass();
        cgoh cgohVar = (cgoh) cgmlVar.f.b();
        cgohVar.getClass();
        cgqd cgqdVar = (cgqd) cgmlVar.g.b();
        cgqdVar.getClass();
        arpr arprVar = (arpr) cgmlVar.h.b();
        arprVar.getClass();
        cgmj cgmjVar = (cgmj) cgmlVar.i.b();
        cgmjVar.getClass();
        cgpdVar.getClass();
        final cgmf cgmfVar = new cgmf(context, eoscVar, eoscVar2, cgpwVar, cgphVar, cgohVar, cgqdVar, arprVar, cgmjVar, cgpdVar, z);
        if (cgmfVar.g.a()) {
            cgmj cgmjVar2 = cgmfVar.h;
            eiju eijuVarA = cgmfVar.a(list);
            eijuVarA.getClass();
            eijuVarH = auvw.c(cgmjVar2.b, fcyi.a, fdjz.a, new cgmh(eijuVarA, cgmjVar2, null));
        } else {
            eijuVarH = cgmfVar.a(list).h(new ejvr() { // from class: cgmd
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj2) {
                    int i = ekgb.d;
                    ekfw ekfwVar = new ekfw();
                    Iterator it = ((Map) obj2).entrySet().iterator();
                    while (it.hasNext()) {
                        cgmf cgmfVar2 = cgmfVar;
                        Map.Entry entry = (Map.Entry) it.next();
                        ConversationIdType conversationIdTypeB = barn.b((String) entry.getKey());
                        final long j = ((cgov) entry.getValue()).c;
                        final cgpw cgpwVar2 = cgmfVar2.d;
                        badt badtVarB = cgpwVar2.b(conversationIdTypeB);
                        if (badtVarB == null) {
                            eksl ekslVar = (eksl) cgmf.a.h();
                            ekslVar.X(cqnc.r, conversationIdTypeB.toString());
                            ekslVar.X(cgey.r, Long.valueOf(j));
                            ((eksl) ekslVar.h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/ConversationAndMessagesDataCreator", "createConversationAndMessagesDataList", 115, "ConversationAndMessagesDataCreator.java")).q("conversationData is null, skipping");
                        } else {
                            ekgb ekgbVarA = ((ekgb) (cgpwVar2.f.a() ? Collection.EL.stream(((baua) cgpwVar2.b.b()).d(conversationIdTypeB)).map(new Function() { // from class: cgpo
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo536andThen(Function function) {
                                    return Function$CC.$default$andThen(this, function);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                public final Object apply(Object obj3) {
                                    return ((baeb) cgpwVar2.e.b()).b((bdxm) obj3);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Function compose(Function function) {
                                    return Function$CC.$default$compose(this, function);
                                }
                            }) : Collection.EL.stream(((baua) cgpwVar2.b.b()).c(conversationIdTypeB)).map(new Function() { // from class: cgpp
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo536andThen(Function function) {
                                    return Function$CC.$default$andThen(this, function);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                public final Object apply(Object obj3) {
                                    return ((baeb) cgpwVar2.e.b()).d((bfsb) obj3);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Function compose(Function function) {
                                    return Function$CC.$default$compose(this, function);
                                }
                            })).filter(new Predicate() { // from class: cgpq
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
                                public final boolean test(Object obj3) {
                                    baea baeaVar = (baea) obj3;
                                    eksp ekspVar = cgpw.a;
                                    boolean zAf = baeaVar.af();
                                    long j2 = j;
                                    return zAf ? baeaVar.i() >= j2 : baeaVar.h() >= j2;
                                }
                            }).collect(ekcv.a)).a();
                            if (ekgbVarA.isEmpty()) {
                                eksl ekslVar2 = (eksl) cgmf.a.h();
                                ekslVar2.X(cqnc.r, conversationIdTypeB.toString());
                                ekslVar2.X(cgey.r, Long.valueOf(j));
                                ((eksl) ekslVar2.h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/ConversationAndMessagesDataCreator", "createConversationAndMessagesDataList", 128, "ConversationAndMessagesDataCreator.java")).q("messagesData is null or empty, skipping");
                            } else {
                                String strJoin = TextUtils.join(",", (Iterable) Collection.EL.stream(ekgbVarA).map(new Function() { // from class: cgmc
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj3) {
                                        return ((baea) obj3).r();
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Function compose(Function function) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                }).collect(Collectors.toCollection(new cgmb())));
                                eksl ekslVar3 = (eksl) cgmf.a.h();
                                Iterator it2 = it;
                                ekslVar3.X(cqnc.r, conversationIdTypeB.a());
                                ekslVar3.X(cgpl.e, strJoin);
                                ((eksl) ekslVar3.h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/ConversationAndMessagesDataCreator", "createConversationAndMessagesDataList", 142, "ConversationAndMessagesDataCreator.java")).q("Queried message ids");
                                ekfwVar.h(cglz.h(conversationIdTypeB, cgrc.b, j, badtVarB, ekgbVarA, cgmfVar2.e.a(cgmfVar2.b, (baea) ekis.j(ekgbVarA), badtVarB.Q(), badtVarB.Q() ? badtVarB.o() : null), cgpwVar2.a(conversationIdTypeB, j)));
                                it = it2;
                            }
                        }
                    }
                    return ekfwVar.g();
                }
            }, cgmfVar.c);
        }
        final eiju eijuVarI = eijuVarH.i(new eooz() { // from class: cgnf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX DEBUG: Failed to insert an additional move for type inference into block B:82:0x0319 */
            /* JADX DEBUG: Type inference failed for r0v31. Raw type applied. Possible types: E */
            /* JADX DEBUG: Type inference failed for r21v0. Raw type applied. Possible types: E */
            /* JADX DEBUG: Type inference failed for r9v4. Raw type applied. Possible types: E */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:64:0x02ca  */
            /* JADX WARN: Removed duplicated region for block: B:68:0x0310  */
            /* JADX WARN: Type inference failed for: r1v11 */
            /* JADX WARN: Type inference failed for: r1v12 */
            /* JADX WARN: Type inference failed for: r1v14, types: [boolean] */
            /* JADX WARN: Type inference failed for: r1v20 */
            /* JADX WARN: Type inference failed for: r1v21 */
            @Override // defpackage.eooz
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final ListenableFuture a(Object obj2) {
                ekgb ekgbVar;
                ekgp ekgpVar;
                int i;
                int i2;
                final eiju eijuVarE;
                eiju eijuVarE2;
                ?? r1;
                eiju eijuVarE3;
                cgnf cgnfVar = this;
                ekgb ekgbVar2 = (ekgb) obj2;
                final ArrayList arrayList = new ArrayList();
                ekgi ekgiVar = new ekgi();
                for (Bundle bundle : cgogVarA.b) {
                    if (bundle.containsKey("extra_im_notification_conversation_id") && bundle.containsKey("extra_im_notification_message_ids")) {
                        ConversationIdType conversationIdTypeB = barn.b(bundle.getString("extra_im_notification_conversation_id"));
                        ArrayList<String> stringArrayList = bundle.getStringArrayList("extra_im_notification_message_ids");
                        stringArrayList.getClass();
                        ekgiVar.i(conversationIdTypeB, (Set) Collection.EL.stream(stringArrayList).map(new cgoc()).collect(Collectors.toCollection(new Supplier() { // from class: cgod
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Supplier
                            public final Object get() {
                                return new HashSet();
                            }
                        })));
                    }
                }
                final cgob cgobVar = cgnfVar.a;
                ekgp ekgpVarB = ekgiVar.b();
                if (ekgbVar2.isEmpty()) {
                    ((eksl) ((eksl) cgob.a.h()).h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/IncomingMessageBlueprint", "cancelNotificationsWithNoMessages", 292, "IncomingMessageBlueprint.java")).q("New set of conversations empty, canceling notifications");
                    ekqg ekqgVarListIterator = ekgpVarB.keySet().listIterator();
                    while (ekqgVarListIterator.hasNext()) {
                        cgobVar.r.b(cglf.NT_INCOMING_MESSAGE, cgobVar.j.a((ConversationIdType) ekqgVarListIterator.next()));
                    }
                } else {
                    Set set = (Set) Collection.EL.stream(ekgbVar2).map(new Function() { // from class: cgnh
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj3) {
                            eksp ekspVar = cgob.a;
                            return ((cglz) obj3).c().J();
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    }).collect(Collectors.toCollection(new Supplier() { // from class: cgns
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Supplier
                        public final Object get() {
                            return new HashSet();
                        }
                    }));
                    ekqg ekqgVarListIterator2 = ekgpVarB.keySet().listIterator();
                    while (ekqgVarListIterator2.hasNext()) {
                        ConversationIdType conversationIdType = (ConversationIdType) ekqgVarListIterator2.next();
                        if (!set.contains(conversationIdType)) {
                            eksl ekslVar = (eksl) cgob.a.h();
                            ekslVar.X(cqnc.r, conversationIdType.a());
                            ((eksl) ekslVar.h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/IncomingMessageBlueprint", "cancelNotificationsWithNoMessages", 312, "IncomingMessageBlueprint.java")).q("Missing conversation in new set, canceling notification");
                            cgobVar.r.b(cglf.NT_INCOMING_MESSAGE, cgobVar.j.a(conversationIdType));
                        }
                    }
                }
                int size = ekgbVar2.size();
                int i3 = 0;
                while (i3 < size) {
                    final cgpd cgpdVar2 = cgpdVar;
                    final cglz cglzVar = (cglz) ekgbVar2.get(i3);
                    final Set set2 = (Set) Collection.EL.stream(DesugarCollections.unmodifiableMap(cgpdVar2.c).keySet()).map(new Function() { // from class: cgnr
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj3) {
                            return barn.b((String) obj3);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    }).collect(Collectors.toCollection(new Supplier() { // from class: cgns
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Supplier
                        public final Object get() {
                            return new HashSet();
                        }
                    }));
                    boolean z2 = cgpdVar2.d;
                    boolean z3 = cgpdVar2.e;
                    ConversationIdType conversationIdTypeD = cglzVar.d();
                    ekgb ekgbVarG = cglzVar.g();
                    baea baeaVar = (baea) ekis.j(ekgbVarG);
                    Optional optional = cgobVar.k;
                    if (optional.isPresent() && ((cqzo) optional.get()).f() && baeaVar != null && baeaVar.af()) {
                        eksl ekslVar2 = (eksl) cgob.a.h();
                        ekslVar2.X(cqnc.r, conversationIdTypeD.toString());
                        ((eksl) ekslVar2.h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/IncomingMessageBlueprint", "shouldCreateBuilderInfo", 692, "IncomingMessageBlueprint.java")).q("Recent outgoing message and paired with ditto, skipping notification creation and canceling notification");
                        cgobVar.r.b(cglf.NT_INCOMING_MESSAGE, cgobVar.j.a(baeaVar.q()));
                        eijuVarE2 = eijx.e(false);
                    } else if (cglzVar.c().K().e()) {
                        eksl ekslVar3 = (eksl) cgob.a.h();
                        ekslVar3.X(cqnc.s, conversationIdTypeD);
                        ((eksl) ekslVar3.h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/IncomingMessageBlueprint", "shouldCreateBuilderInfo", 706, "IncomingMessageBlueprint.java")).q("Conversation is in the blocked/spam/cross-country folder, skipping notification creation");
                        eijuVarE2 = eijx.e(false);
                    } else {
                        ekgbVar = ekgbVar2;
                        Set set3 = (Set) Map.EL.getOrDefault(ekgpVarB, conversationIdTypeD, new HashSet());
                        ekgpVar = ekgpVarB;
                        i = size;
                        i2 = i3;
                        int i4 = 0;
                        boolean z4 = false;
                        for (int size2 = ekgbVarG.size(); i4 < size2; size2 = size2) {
                            baea baeaVar2 = (baea) ekgbVarG.get(i4);
                            set3.getClass();
                            z4 |= !set3.contains(baeaVar2.r());
                            i4++;
                        }
                        boolean z5 = z2 || z3;
                        boolean z6 = z4 || z5;
                        if (!z6) {
                            eksl ekslVar4 = (eksl) cgob.a.h();
                            ekslVar4.X(cqnc.r, conversationIdTypeD.toString());
                            ekslVar4.X(cgpl.e, TextUtils.join(",", set3));
                            ((eksl) ekslVar4.h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/IncomingMessageBlueprint", "shouldCreateBuilderInfo", 736, "IncomingMessageBlueprint.java")).H("Skipping notification creation: hasNewMessageIds=%b, hasAnyUpdate=%b", z4, z5);
                        }
                        eijuVarE = eijx.e(Boolean.valueOf(z6));
                        final ConversationIdType conversationIdTypeD2 = cglzVar.d();
                        Optional optional2 = cgobVar.l;
                        final eiju eijuVarE4 = !optional2.isEmpty() ? eijx.e(true) : eijx.e(true);
                        if (set2.contains(cglzVar.d())) {
                            r1 = 0;
                        } else if (cglzVar.g().isEmpty()) {
                            r1 = 0;
                        } else {
                            baea baeaVar3 = (baea) cglzVar.g().get(0);
                            csjz csjzVar = (csjz) cgobVar.p.b();
                            MessageIdType messageIdTypeR = baeaVar3.r();
                            ConversationIdType conversationIdTypeQ = baeaVar3.q();
                            String strX = baeaVar3.x();
                            messageIdTypeR.getClass();
                            conversationIdTypeQ.getClass();
                            eijuVarE3 = auvw.c(csjzVar.a, fcyi.a, fdjz.a, new csjy(csjzVar, messageIdTypeR, conversationIdTypeQ, strX, null));
                            r1 = 0;
                            final eiju eijuVar = eijuVarE3;
                            ListenableFuture[] listenableFutureArr = new ListenableFuture[3];
                            listenableFutureArr[r1] = eijuVar;
                            listenableFutureArr[1] = eijuVarE;
                            listenableFutureArr[2] = eijuVarE4;
                            arrayList.add(eijx.m(listenableFutureArr).b(new eooy() { // from class: cgnt
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.eooy
                                public final ListenableFuture a() {
                                    if (!((Boolean) eork.q(eijuVarE)).booleanValue() || !((Boolean) eork.q(eijuVarE4)).booleanValue()) {
                                        return eijx.e(null);
                                    }
                                    final Set set4 = set2;
                                    final cgpd cgpdVar3 = cgpdVar2;
                                    final cglz cglzVar2 = cglzVar;
                                    eiju eijuVar2 = eijuVar;
                                    final cgob cgobVar2 = cgobVar;
                                    if (!((Boolean) eork.q(eijuVar2)).booleanValue()) {
                                        ((ains) cgobVar2.o.b()).e("Bugle.Spam.Notification.Eligibility.Count", 0);
                                        return cgobVar2.b(cgpdVar3, cglzVar2, set4);
                                    }
                                    eksl ekslVar5 = (eksl) cgob.a.h();
                                    ekslVar5.X(cqnc.s, cglzVar2.d());
                                    ((eksl) ekslVar5.h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/IncomingMessageBlueprint", "createBuilderInfo", 356, "IncomingMessageBlueprint.java")).q("Notification is eligible for delay. Enacting the delay.");
                                    final ConversationIdType conversationIdTypeD3 = cglzVar2.d();
                                    eosd eosdVar = cgobVar2.d;
                                    Callable callableL = eiid.l(new Callable() { // from class: cgnd
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.concurrent.Callable
                                        public final Object call() {
                                            cgob cgobVar3 = cgobVar2;
                                            bakt baktVar = (bakt) cgobVar3.q.b();
                                            ConversationIdType conversationIdType2 = conversationIdTypeD3;
                                            bvdk bvdkVarS = baktVar.s(conversationIdType2);
                                            boolean z7 = false;
                                            if (bvdkVarS != null && bvdkVarS.e()) {
                                                int iOrdinal = bvdkVarS.ordinal();
                                                if (iOrdinal == 3) {
                                                    ((ains) cgobVar3.o.b()).e("Bugle.Spam.Notification.Eligibility.Count", 5);
                                                } else if (iOrdinal == 4) {
                                                    ((ains) cgobVar3.o.b()).e("Bugle.Spam.Notification.Eligibility.Count", 6);
                                                } else if (iOrdinal == 5) {
                                                    ((ains) cgobVar3.o.b()).e("Bugle.Spam.Notification.Eligibility.Count", 9);
                                                }
                                                eksl ekslVar6 = (eksl) cgob.a.h();
                                                ekslVar6.X(cqnc.s, conversationIdType2);
                                                ((eksl) ekslVar6.h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/IncomingMessageBlueprint", "isConversationBlockedOrSpam", 784, "IncomingMessageBlueprint.java")).q("Conversation is in the blocked/spam/cross-country folder, skipping notification creation");
                                            } else if (Collection.EL.stream(bbca.e(conversationIdType2)).anyMatch(new Predicate() { // from class: cgng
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
                                                public final boolean test(Object obj3) {
                                                    return ((ParticipantsTable.BindData) obj3).aa();
                                                }
                                            })) {
                                                ((ains) cgobVar3.o.b()).e("Bugle.Spam.Notification.Eligibility.Count", 7);
                                                eksl ekslVar7 = (eksl) cgob.a.h();
                                                ekslVar7.X(cqnc.s, conversationIdType2);
                                                ((eksl) ekslVar7.h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/IncomingMessageBlueprint", "isAnyConversationParticipantSpam", 813, "IncomingMessageBlueprint.java")).q("Conversation contains at least one spam participant, skipping notification creation");
                                            } else {
                                                z7 = true;
                                            }
                                            return Boolean.valueOf(z7);
                                        }
                                    });
                                    Object objE = crtr.o.e();
                                    objE.getClass();
                                    return eiju.g(eosdVar.schedule(callableL, ((Number) objE).longValue(), TimeUnit.MILLISECONDS)).i(new eooz() { // from class: cgni
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.eooz
                                        public final ListenableFuture a(Object obj3) {
                                            eksl ekslVar6 = (eksl) cgob.a.h();
                                            cglz cglzVar3 = cglzVar2;
                                            ekslVar6.X(cqnc.s, cglzVar3.d());
                                            ((eksl) ekslVar6.h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/IncomingMessageBlueprint", "createBuilderInfo", 366, "IncomingMessageBlueprint.java")).q("Finished the notification delay.");
                                            if (!((Boolean) obj3).booleanValue()) {
                                                return eijx.e(null);
                                            }
                                            Set set5 = set4;
                                            cgpd cgpdVar4 = cgpdVar3;
                                            cgob cgobVar3 = cgobVar2;
                                            ((ains) cgobVar3.o.b()).e("Bugle.Spam.Notification.Eligibility.Count", 10);
                                            return cgobVar3.b(cgpdVar4, cglzVar3, set5);
                                        }
                                    }, cgobVar2.c);
                                }
                            }, cgobVar.c));
                            i3 = i2 + 1;
                            cgnfVar = this;
                            ekgbVar2 = ekgbVar;
                            ekgpVarB = ekgpVar;
                            size = i;
                        }
                        eijuVarE3 = eijx.e(Boolean.valueOf((boolean) r1));
                        final eiju eijuVar2 = eijuVarE3;
                        ListenableFuture[] listenableFutureArr2 = new ListenableFuture[3];
                        listenableFutureArr2[r1] = eijuVar2;
                        listenableFutureArr2[1] = eijuVarE;
                        listenableFutureArr2[2] = eijuVarE4;
                        arrayList.add(eijx.m(listenableFutureArr2).b(new eooy() { // from class: cgnt
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.eooy
                            public final ListenableFuture a() {
                                if (!((Boolean) eork.q(eijuVarE)).booleanValue() || !((Boolean) eork.q(eijuVarE4)).booleanValue()) {
                                    return eijx.e(null);
                                }
                                final Set set4 = set2;
                                final cgpd cgpdVar3 = cgpdVar2;
                                final cglz cglzVar2 = cglzVar;
                                eiju eijuVar22 = eijuVar2;
                                final cgob cgobVar2 = cgobVar;
                                if (!((Boolean) eork.q(eijuVar22)).booleanValue()) {
                                    ((ains) cgobVar2.o.b()).e("Bugle.Spam.Notification.Eligibility.Count", 0);
                                    return cgobVar2.b(cgpdVar3, cglzVar2, set4);
                                }
                                eksl ekslVar5 = (eksl) cgob.a.h();
                                ekslVar5.X(cqnc.s, cglzVar2.d());
                                ((eksl) ekslVar5.h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/IncomingMessageBlueprint", "createBuilderInfo", 356, "IncomingMessageBlueprint.java")).q("Notification is eligible for delay. Enacting the delay.");
                                final ConversationIdType conversationIdTypeD3 = cglzVar2.d();
                                eosd eosdVar = cgobVar2.d;
                                Callable callableL = eiid.l(new Callable() { // from class: cgnd
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.concurrent.Callable
                                    public final Object call() {
                                        cgob cgobVar3 = cgobVar2;
                                        bakt baktVar = (bakt) cgobVar3.q.b();
                                        ConversationIdType conversationIdType2 = conversationIdTypeD3;
                                        bvdk bvdkVarS = baktVar.s(conversationIdType2);
                                        boolean z7 = false;
                                        if (bvdkVarS != null && bvdkVarS.e()) {
                                            int iOrdinal = bvdkVarS.ordinal();
                                            if (iOrdinal == 3) {
                                                ((ains) cgobVar3.o.b()).e("Bugle.Spam.Notification.Eligibility.Count", 5);
                                            } else if (iOrdinal == 4) {
                                                ((ains) cgobVar3.o.b()).e("Bugle.Spam.Notification.Eligibility.Count", 6);
                                            } else if (iOrdinal == 5) {
                                                ((ains) cgobVar3.o.b()).e("Bugle.Spam.Notification.Eligibility.Count", 9);
                                            }
                                            eksl ekslVar6 = (eksl) cgob.a.h();
                                            ekslVar6.X(cqnc.s, conversationIdType2);
                                            ((eksl) ekslVar6.h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/IncomingMessageBlueprint", "isConversationBlockedOrSpam", 784, "IncomingMessageBlueprint.java")).q("Conversation is in the blocked/spam/cross-country folder, skipping notification creation");
                                        } else if (Collection.EL.stream(bbca.e(conversationIdType2)).anyMatch(new Predicate() { // from class: cgng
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
                                            public final boolean test(Object obj3) {
                                                return ((ParticipantsTable.BindData) obj3).aa();
                                            }
                                        })) {
                                            ((ains) cgobVar3.o.b()).e("Bugle.Spam.Notification.Eligibility.Count", 7);
                                            eksl ekslVar7 = (eksl) cgob.a.h();
                                            ekslVar7.X(cqnc.s, conversationIdType2);
                                            ((eksl) ekslVar7.h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/IncomingMessageBlueprint", "isAnyConversationParticipantSpam", 813, "IncomingMessageBlueprint.java")).q("Conversation contains at least one spam participant, skipping notification creation");
                                        } else {
                                            z7 = true;
                                        }
                                        return Boolean.valueOf(z7);
                                    }
                                });
                                Object objE = crtr.o.e();
                                objE.getClass();
                                return eiju.g(eosdVar.schedule(callableL, ((Number) objE).longValue(), TimeUnit.MILLISECONDS)).i(new eooz() { // from class: cgni
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.eooz
                                    public final ListenableFuture a(Object obj3) {
                                        eksl ekslVar6 = (eksl) cgob.a.h();
                                        cglz cglzVar3 = cglzVar2;
                                        ekslVar6.X(cqnc.s, cglzVar3.d());
                                        ((eksl) ekslVar6.h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/IncomingMessageBlueprint", "createBuilderInfo", 366, "IncomingMessageBlueprint.java")).q("Finished the notification delay.");
                                        if (!((Boolean) obj3).booleanValue()) {
                                            return eijx.e(null);
                                        }
                                        Set set5 = set4;
                                        cgpd cgpdVar4 = cgpdVar3;
                                        cgob cgobVar3 = cgobVar2;
                                        ((ains) cgobVar3.o.b()).e("Bugle.Spam.Notification.Eligibility.Count", 10);
                                        return cgobVar3.b(cgpdVar4, cglzVar3, set5);
                                    }
                                }, cgobVar2.c);
                            }
                        }, cgobVar.c));
                        i3 = i2 + 1;
                        cgnfVar = this;
                        ekgbVar2 = ekgbVar;
                        ekgpVarB = ekgpVar;
                        size = i;
                    }
                    eijuVarE = eijuVarE2;
                    ekgbVar = ekgbVar2;
                    ekgpVar = ekgpVarB;
                    i = size;
                    i2 = i3;
                    final ConversationIdType conversationIdTypeD22 = cglzVar.d();
                    Optional optional22 = cgobVar.l;
                    final eiju eijuVarE42 = !optional22.isEmpty() ? eijx.e(true) : eijx.e(true);
                    if (set2.contains(cglzVar.d())) {
                    }
                    eijuVarE3 = eijx.e(Boolean.valueOf((boolean) r1));
                    final eiju eijuVar22 = eijuVarE3;
                    ListenableFuture[] listenableFutureArr22 = new ListenableFuture[3];
                    listenableFutureArr22[r1] = eijuVar22;
                    listenableFutureArr22[1] = eijuVarE;
                    listenableFutureArr22[2] = eijuVarE42;
                    arrayList.add(eijx.m(listenableFutureArr22).b(new eooy() { // from class: cgnt
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.eooy
                        public final ListenableFuture a() {
                            if (!((Boolean) eork.q(eijuVarE)).booleanValue() || !((Boolean) eork.q(eijuVarE42)).booleanValue()) {
                                return eijx.e(null);
                            }
                            final Set set4 = set2;
                            final cgpd cgpdVar3 = cgpdVar2;
                            final cglz cglzVar2 = cglzVar;
                            eiju eijuVar222 = eijuVar22;
                            final cgob cgobVar2 = cgobVar;
                            if (!((Boolean) eork.q(eijuVar222)).booleanValue()) {
                                ((ains) cgobVar2.o.b()).e("Bugle.Spam.Notification.Eligibility.Count", 0);
                                return cgobVar2.b(cgpdVar3, cglzVar2, set4);
                            }
                            eksl ekslVar5 = (eksl) cgob.a.h();
                            ekslVar5.X(cqnc.s, cglzVar2.d());
                            ((eksl) ekslVar5.h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/IncomingMessageBlueprint", "createBuilderInfo", 356, "IncomingMessageBlueprint.java")).q("Notification is eligible for delay. Enacting the delay.");
                            final ConversationIdType conversationIdTypeD3 = cglzVar2.d();
                            eosd eosdVar = cgobVar2.d;
                            Callable callableL = eiid.l(new Callable() { // from class: cgnd
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.concurrent.Callable
                                public final Object call() {
                                    cgob cgobVar3 = cgobVar2;
                                    bakt baktVar = (bakt) cgobVar3.q.b();
                                    ConversationIdType conversationIdType2 = conversationIdTypeD3;
                                    bvdk bvdkVarS = baktVar.s(conversationIdType2);
                                    boolean z7 = false;
                                    if (bvdkVarS != null && bvdkVarS.e()) {
                                        int iOrdinal = bvdkVarS.ordinal();
                                        if (iOrdinal == 3) {
                                            ((ains) cgobVar3.o.b()).e("Bugle.Spam.Notification.Eligibility.Count", 5);
                                        } else if (iOrdinal == 4) {
                                            ((ains) cgobVar3.o.b()).e("Bugle.Spam.Notification.Eligibility.Count", 6);
                                        } else if (iOrdinal == 5) {
                                            ((ains) cgobVar3.o.b()).e("Bugle.Spam.Notification.Eligibility.Count", 9);
                                        }
                                        eksl ekslVar6 = (eksl) cgob.a.h();
                                        ekslVar6.X(cqnc.s, conversationIdType2);
                                        ((eksl) ekslVar6.h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/IncomingMessageBlueprint", "isConversationBlockedOrSpam", 784, "IncomingMessageBlueprint.java")).q("Conversation is in the blocked/spam/cross-country folder, skipping notification creation");
                                    } else if (Collection.EL.stream(bbca.e(conversationIdType2)).anyMatch(new Predicate() { // from class: cgng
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
                                        public final boolean test(Object obj3) {
                                            return ((ParticipantsTable.BindData) obj3).aa();
                                        }
                                    })) {
                                        ((ains) cgobVar3.o.b()).e("Bugle.Spam.Notification.Eligibility.Count", 7);
                                        eksl ekslVar7 = (eksl) cgob.a.h();
                                        ekslVar7.X(cqnc.s, conversationIdType2);
                                        ((eksl) ekslVar7.h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/IncomingMessageBlueprint", "isAnyConversationParticipantSpam", 813, "IncomingMessageBlueprint.java")).q("Conversation contains at least one spam participant, skipping notification creation");
                                    } else {
                                        z7 = true;
                                    }
                                    return Boolean.valueOf(z7);
                                }
                            });
                            Object objE = crtr.o.e();
                            objE.getClass();
                            return eiju.g(eosdVar.schedule(callableL, ((Number) objE).longValue(), TimeUnit.MILLISECONDS)).i(new eooz() { // from class: cgni
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.eooz
                                public final ListenableFuture a(Object obj3) {
                                    eksl ekslVar6 = (eksl) cgob.a.h();
                                    cglz cglzVar3 = cglzVar2;
                                    ekslVar6.X(cqnc.s, cglzVar3.d());
                                    ((eksl) ekslVar6.h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/IncomingMessageBlueprint", "createBuilderInfo", 366, "IncomingMessageBlueprint.java")).q("Finished the notification delay.");
                                    if (!((Boolean) obj3).booleanValue()) {
                                        return eijx.e(null);
                                    }
                                    Set set5 = set4;
                                    cgpd cgpdVar4 = cgpdVar3;
                                    cgob cgobVar3 = cgobVar2;
                                    ((ains) cgobVar3.o.b()).e("Bugle.Spam.Notification.Eligibility.Count", 10);
                                    return cgobVar3.b(cgpdVar4, cglzVar3, set5);
                                }
                            }, cgobVar2.c);
                        }
                    }, cgobVar.c));
                    i3 = i2 + 1;
                    cgnfVar = this;
                    ekgbVar2 = ekgbVar;
                    ekgpVarB = ekgpVar;
                    size = i;
                }
                return eijx.l(arrayList).a(new Callable() { // from class: cgnj
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        eksp ekspVar = cgob.a;
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            cgjh cgjhVar = (cgjh) eork.q((eiju) it.next());
                            if (cgjhVar != null) {
                                arrayList2.add(cgjhVar);
                            }
                        }
                        return arrayList2;
                    }
                }, eoqg.a);
            }
        }, eoqg.a);
        ejvr ejvrVar = new ejvr() { // from class: cgnk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj2) {
                eksp ekspVar = cgob.a;
                if (!((ekgb) obj2).isEmpty()) {
                    return new cggz();
                }
                ((eksl) ((eksl) cgob.a.h()).h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/IncomingMessageBlueprint", "createNotificationSummaryBuilderInfo", 914, "IncomingMessageBlueprint.java")).q("Conversation and messages data list is empty, not creating summary builder info");
                return null;
            }
        };
        eosc eoscVar3 = this.s;
        final eiju eijuVarH2 = eijuVarH.h(ejvrVar, eoscVar3);
        return eijx.m(eijuVarI, eijuVarH2).a(new Callable() { // from class: cgno
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                eksp ekspVar = cgob.a;
                List list2 = (List) eork.q(eijuVarI);
                list2.getClass();
                ekgb ekgbVarN = ekgb.n(list2);
                if (ekgbVarN.isEmpty()) {
                    ((eksl) ((eksl) cgob.a.h()).h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/IncomingMessageBlueprint", "createNotificationCreationPackage", 225, "IncomingMessageBlueprint.java")).q("No builder infos, not creating notification creation package");
                    return null;
                }
                cglc cglcVar = (cglc) eork.q(eijuVarH2);
                if (cglcVar != null) {
                    return new cggr(ekgbVarN, Optional.of(cglcVar));
                }
                ((eksl) ((eksl) cgob.a.h()).h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/IncomingMessageBlueprint", "createNotificationCreationPackage", 233, "IncomingMessageBlueprint.java")).q("summaryBuilderInfo is null, not creating notification creation package");
                return null;
            }
        }, eoscVar3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju b(final cgpd cgpdVar, final cglz cglzVar, final Set set) {
        eiju eijuVarE;
        final eiju eijuVarE2;
        final eiju eijuVarE3;
        eiju eijuVar;
        eiju eijuVarE4;
        eiju eijuVarH;
        eiju eijuVarE5;
        final cgob cgobVar = this;
        if (((bwwe) cgobVar.z.b()).f(cglzVar.d())) {
            Optional optional = cgobVar.k;
            if (optional.isEmpty() || !((cqzo) optional.get()).f()) {
                ((eksl) ((eksl) a.h()).h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/IncomingMessageBlueprint", "createNotificationBuilderInfoFuture", 410, "IncomingMessageBlueprint.java")).q("Skipping notification creation because in focused conversation");
                cgnc cgncVar = cgobVar.v;
                if (cgncVar.f.getRingerMode() != 2) {
                    ((eksl) ((eksl) cgnc.a.h()).h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/IncomingMessageAudioPlayer", "playInConversationNotificationSoundSync", 63, "IncomingMessageAudioPlayer.java")).q("Ringer mode silenced: notification sound not played");
                } else {
                    Context context = cgncVar.b;
                    if (cgncVar.d.q(context.getString(R.string.send_sound_pref_key), context.getResources().getBoolean(R.bool.send_sound_pref_default))) {
                        cqvd cqvdVar = cgncVar.e;
                        cquu cquuVar = new cquu();
                        cquuVar.a = cqum.b(R.raw.message_incoming);
                        cquuVar.d(0.25f);
                        cquuVar.b(new AudioAttributes.Builder().setUsage(5).build());
                        cquuVar.c(new cquw());
                        eiju eijuVarA = cqvdVar.a(cquuVar.a());
                        eosd eosdVar = cgncVar.c;
                        auvh.h(eijuVarA.j(5L, TimeUnit.SECONDS, eosdVar).e(TimeoutException.class, new ejvr() { // from class: cgna
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.ejvr
                            public final Object apply(Object obj) {
                                ((eksl) ((eksl) ((eksl) cgnc.a.j()).g((TimeoutException) obj)).h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/IncomingMessageAudioPlayer", "playInConversationNotificationSoundSync", 94, "IncomingMessageAudioPlayer.java")).q("In-conversation notification sound timed out");
                                return cqup.c(2);
                            }
                        }, eoqg.a).e(cqve.class, new ejvr() { // from class: cgnb
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.ejvr
                            public final Object apply(Object obj) {
                                ((eksl) ((eksl) ((eksl) cgnc.a.j()).g((cqve) obj)).h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/IncomingMessageAudioPlayer", "playInConversationNotificationSoundSync", 102, "IncomingMessageAudioPlayer.java")).q("Failed to play notification sound");
                                return cqup.c(2);
                            }
                        }, eosdVar));
                    } else {
                        ((eksl) ((eksl) cgnc.a.h()).h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/IncomingMessageAudioPlayer", "playInConversationNotificationSoundSync", 71, "IncomingMessageAudioPlayer.java")).q("Sound setting disabled for in-conversation notifications");
                    }
                }
                return eijx.e(null);
            }
        }
        final badt badtVarC = cglzVar.c();
        final ekgb ekgbVarG = cglzVar.g();
        final baea baeaVar = (baea) ekis.j(ekgbVarG);
        final cgpe cgpeVarE = cglzVar.e();
        final cgqk cgqkVar = cgobVar.x;
        if (cgqk.a()) {
            ((eksl) ((eksl) cgqk.a.h()).h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/IncomingMessageSuggestionCreator", "getSuggestions", 65, "IncomingMessageSuggestionCreator.java")).q("Using system text classifier suggestions, not creating custom suggestions");
            eijuVarE = eijx.e(Optional.empty());
        } else if (!((crlk) cgqkVar.e.b()).c()) {
            ((eksl) ((eksl) cgqk.a.h()).h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/IncomingMessageSuggestionCreator", "getSuggestions", 71, "IncomingMessageSuggestionCreator.java")).q("Smart suggestions in notifications are disabled, not creating suggestions");
            eijuVarE = eijx.e(Optional.empty());
        } else if (TextUtils.isEmpty(badtVarC.J().toString()) || badtVarC.P() || baeaVar == null) {
            ((eksl) ((eksl) cgqk.a.h()).h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/IncomingMessageSuggestionCreator", "getSuggestions", 82, "IncomingMessageSuggestionCreator.java")).q("Rbm bot or invalid input data, not creating suggestions");
            eijuVarE = eijx.e(Optional.empty());
        } else if (cgqk.b()) {
            Optional optional2 = cgqkVar.c;
            if (optional2.isEmpty()) {
                ((eksl) ((eksl) cgqk.a.h()).h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/IncomingMessageSuggestionCreator", "getSuggestions", 88, "IncomingMessageSuggestionCreator.java")).q("Notification suggestions loader not present, not creating suggestions");
                eijuVarE = eijx.e(Optional.empty());
            } else {
                ConversationIdType conversationIdTypeJ = badtVarC.J();
                if (conversationIdTypeJ == null) {
                    throw new NullPointerException("Null conversationId");
                }
                boolean zV = badtVarC.v();
                boolean zP = badtVarC.P();
                MessageIdType messageIdTypeR = baeaVar.r();
                if (messageIdTypeR == null) {
                    throw new NullPointerException("Null latestMessageId");
                }
                boolean zAf = baeaVar.af();
                bbew bbewVar = (bbew) Objects.requireNonNullElseGet(cqyx.a(badtVarC.i()), new Supplier() { // from class: cgqi
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Supplier
                    public final Object get() {
                        return new bbew();
                    }
                });
                if (bbewVar == null) {
                    throw new NullPointerException("Null latestMessageAnnotationData");
                }
                ((eksl) ((eksl) cgqk.a.h()).h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/IncomingMessageSuggestionCreator", "getSuggestions", 109, "IncomingMessageSuggestionCreator.java")).q("Creating suggestions using notificationSuggestionsLoader");
                Object obj = optional2.get();
                final cget cgetVar = new cget(conversationIdTypeJ, zP, zV, messageIdTypeR, zAf, bbewVar);
                final ConversationIdType conversationIdType = cgetVar.a;
                if (conversationIdType.b() || cgetVar.b || cgetVar.e) {
                    eijuVarE = eijx.e(Optional.empty());
                } else {
                    final MessageIdType messageIdType = cgetVar.d;
                    final cufj cufjVar = (cufj) obj;
                    Callable callable = new Callable() { // from class: cufg
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            return ((crif) cufjVar.a.b()).b(messageIdType);
                        }
                    };
                    eosc eoscVar = cufjVar.b;
                    final eiju eijuVarG = eijx.g(callable, eoscVar);
                    final eiju eijuVarG2 = eijx.g(new Callable() { // from class: cufi
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            return Optional.ofNullable(cufjVar.d.a(baga.c(conversationIdType).z()).a());
                        }
                    }, eoscVar);
                    eijuVarE = eijx.m(eijuVarG, eijuVarG2).a(new Callable() { // from class: cufh
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            final List list = (List) eork.q(eijuVarG);
                            Optional optional3 = (Optional) eork.q(eijuVarG2);
                            final cufj cufjVar2 = cufjVar;
                            final cgeu cgeuVar = cgetVar;
                            return optional3.map(new Function() { // from class: cuff
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo536andThen(Function function) {
                                    return Function$CC.$default$andThen(this, function);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                public final Object apply(Object obj2) {
                                    cufj cufjVar3 = cufjVar2;
                                    cufjVar3.f.getClass();
                                    csyk csykVar = cufjVar3.g;
                                    csykVar.getClass();
                                    cufe cufeVar = new cufe(cgeuVar, (ParticipantsTable.BindData) obj2, csykVar);
                                    List list2 = list;
                                    list2.getClass();
                                    return (ekgb) fdim.a(fcyi.a, new cmyj(cufjVar3.e, list2, cufeVar, null));
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Function compose(Function function) {
                                    return Function$CC.$default$compose(this, function);
                                }
                            });
                        }
                    }, cufjVar.c);
                }
            }
        } else {
            eksl ekslVar = (eksl) cgqk.a.h();
            ekslVar.X(cqnc.a, baeaVar.r().b());
            ((eksl) ekslVar.h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/IncomingMessageSuggestionCreator", "getSuggestions", 116, "IncomingMessageSuggestionCreator.java")).q("Loading suggestions from DB by message ID");
            eijuVarE = eijx.g(new Callable() { // from class: cgqj
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return Optional.of(((crif) cgqkVar.d.b()).b(baeaVar.r()));
                }
            }, cgqkVar.b);
        }
        baeaVar.getClass();
        final Optional optionalOfNullable = Optional.ofNullable(baeaVar.p());
        final cgmz cgmzVar = cgobVar.y;
        boolean z = cgpdVar.d;
        final ConversationIdType conversationIdTypeJ2 = badtVarC.J();
        final baea baeaVar2 = (baea) ekis.j(ekgbVarG);
        Optional optional3 = cgmzVar.h;
        optional3.isPresent();
        if (((Boolean) cgpa.b.e()).booleanValue() && cgmz.c(badtVarC.w(), ekgbVarG) && cgqk.b() && z) {
            CharSequence charSequence = ((cglx) cgpeVarE).b;
            if (charSequence == null) {
                ((eksl) ((eksl) cgmz.a.h()).h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/IncomingMessageActionCreator", "createTextClassifierSmartActions", 742, "IncomingMessageActionCreator.java")).q("Text is empty, not creating text classifier actions");
                eijuVarE2 = eijx.e(new ArrayList());
            } else {
                cuft cuftVar = (cuft) optional3.get();
                cugg cuggVar = cuftVar.a;
                final String string = charSequence.toString();
                eijuVarE2 = cuggVar.a().h(new ejvr() { // from class: cufs
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    /* JADX DEBUG: Multi-variable search result rejected for r3v5, resolved type: E */
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj2) {
                        RemoteActionCompat remoteActionCompat;
                        Optional optional4 = (Optional) obj2;
                        if (optional4.isEmpty()) {
                            int i = ekgb.d;
                            return ekoe.a;
                        }
                        String str = string;
                        List listSingletonList = Collections.singletonList(new euie(euie.b, str == null ? null : new SpannedString(str), Bundle.EMPTY));
                        ekgb ekgbVarR = ekgb.r("notification");
                        euke eukeVar = new euke();
                        eukeVar.a = ekgb.r("text_reply");
                        listSingletonList.getClass();
                        euih euihVarF = ((TextClassifierLib) optional4.get()).f(new euig(DesugarCollections.unmodifiableList(listSingletonList), eukeVar.a(), ekgbVarR == null ? ekoe.a : DesugarCollections.unmodifiableList(ekgbVarR), Bundle.EMPTY));
                        ArrayList arrayList = new ArrayList();
                        ekgb ekgbVar = ((eugu) euihVarF).a;
                        int size = ekgbVar.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            euib euibVar = (euib) ekgbVar.get(i2);
                            if (TextUtils.isEmpty(euibVar.a) && (remoteActionCompat = euibVar.b) != null && remoteActionCompat.f) {
                                kve kveVar = new kve(remoteActionCompat.a, remoteActionCompat.b, remoteActionCompat.d);
                                kveVar.e = true;
                                arrayList.add(kveVar.a());
                            }
                        }
                        return arrayList;
                    }
                }, cuftVar.b).h(new ejvr() { // from class: cgmn
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj2) {
                        eksp ekspVar = cgmz.a;
                        ArrayList arrayList = new ArrayList();
                        Iterator it = ((List) obj2).iterator();
                        while (it.hasNext()) {
                            arrayList.add(cgis.p(cgit.NAT_TEXT_CLASSIFIER_ACTION, (kvf) it.next(), Optional.empty()));
                        }
                        return arrayList;
                    }
                }, cgmzVar.e);
            }
        } else {
            eksp ekspVar = cgmz.a;
            ((eksl) ((eksl) ekspVar.h()).h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/IncomingMessageActionCreator", "createTextClassifierSmartActions", 730, "IncomingMessageActionCreator.java")).q("Conversation/message doesn't allow smart text actions, not creating text classifier actions");
            eksl ekslVar2 = (eksl) ekspVar.h();
            ekslVar2.X(cqnc.r, badtVarC.J().a());
            ((eksl) ekslVar2.h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/IncomingMessageActionCreator", "createTextClassifierSmartActions", 736, "IncomingMessageActionCreator.java")).q("Skipping text classifier smart actions");
            eijuVarE2 = eijx.e(new ArrayList());
        }
        final ConversationId conversationIdH = badtVarC.H();
        if (cgmz.c(badtVarC.w(), ekgbVarG) && cgqk.b()) {
            eijuVarE3 = eijuVarE.h(new ejvr() { // from class: cgmr
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj2) {
                    cgmz cgmzVar2;
                    Optional optional4 = (Optional) obj2;
                    if (optional4.isEmpty()) {
                        return new ArrayList();
                    }
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ekgb ekgbVar = (ekgb) optional4.get();
                    int size = ekgbVar.size();
                    int i = 0;
                    while (true) {
                        cgmzVar2 = cgmzVar;
                        if (i >= size) {
                            break;
                        }
                        SuggestionData suggestionData = (SuggestionData) ekgbVar.get(i);
                        if (!bbfa.c(suggestionData)) {
                            ejwl.a(!bbfa.c(suggestionData));
                            cgis cgisVarP = null;
                            cgev cgevVar = suggestionData instanceof SmartSuggestionItemSuggestionData ? (cgev) cgmzVar2.j.get(((SmartSuggestionItemSuggestionData) suggestionData).l()) : null;
                            if (cgevVar != null) {
                                cgisVarP = cgis.p(cgit.NAT_NON_TEXT_SMART_ACTION, cgevVar.a(suggestionData, conversationIdH), Optional.empty());
                            } else {
                                eksl ekslVar3 = (eksl) cgmz.a.j();
                                ekslVar3.X(cgey.e, suggestionData.b());
                                ((eksl) ekslVar3.h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/IncomingMessageActionCreator", "getNotificationSmartAction", 797, "IncomingMessageActionCreator.java")).q("Missing smart action provider for type");
                            }
                            String strB = suggestionData.b();
                            if (cgisVarP != null && !TextUtils.isEmpty(strB)) {
                                arrayList2.add(strB);
                                arrayList.add(cgisVarP);
                            }
                        }
                        i++;
                    }
                    cgqk cgqkVar2 = cgmzVar2.g;
                    if (arrayList2.isEmpty()) {
                        return arrayList;
                    }
                    ((crif) cgqkVar2.d.b()).p(arrayList2, ezai.SHOWN);
                    return arrayList;
                }
            }, cgmzVar.f);
        } else {
            eksl ekslVar3 = (eksl) cgmz.a.h();
            ekslVar3.X(cqnc.r, conversationIdH.b());
            ((eksl) ekslVar3.h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/IncomingMessageActionCreator", "createNonTextSmartActions", 601, "IncomingMessageActionCreator.java")).q("Skipping non-text smart actions");
            eijuVarE3 = eijx.e(new ArrayList());
        }
        final eiju eijuVar2 = eijuVarE;
        final eiju eijuVarH2 = eijx.h(new eooy() { // from class: cgmw
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooy
            public final ListenableFuture a() {
                eiju eijuVarH3;
                eiju eijuVarH4;
                eiju eijuVarE6;
                final ArrayList arrayList = new ArrayList();
                final baea baeaVar3 = baeaVar2;
                bbew bbewVarA = cqyx.a(baeaVar3.r());
                boolean zBooleanValue = ((Boolean) czwc.e.e()).booleanValue();
                final cgmz cgmzVar2 = cgmzVar;
                if (zBooleanValue) {
                    Optional optional4 = cgmzVar2.q;
                    if (optional4.isEmpty()) {
                        ((eksl) ((eksl) cgmz.a.h()).h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/IncomingMessageActionCreator", "createReminderAction", 643, "IncomingMessageActionCreator.java")).q("Reminder settings service not present, skipping reminder action");
                        eijuVarH3 = eijx.e(null);
                    } else {
                        eijuVarH3 = ((clfl) optional4.get()).b().h(new ejvr() { // from class: cgms
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.ejvr
                            public final Object apply(Object obj2) {
                                baea baeaVar4 = baeaVar3;
                                final MessageIdType messageIdTypeR2 = baeaVar4.r();
                                if (!((Boolean) obj2).booleanValue() || messageIdTypeR2.c() || baeaVar4.W()) {
                                    ((eksl) ((eksl) cgmz.a.h()).h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/IncomingMessageActionCreator", "createReminderAction", 657, "IncomingMessageActionCreator.java")).q("Unable to create reminder action from message data");
                                    return null;
                                }
                                cgmz cgmzVar3 = cgmzVar2;
                                final ConversationIdType conversationIdTypeQ = baeaVar4.q();
                                Optional map = cgmzVar3.p.map(new Function() { // from class: cgmy
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj3) {
                                        eksp ekspVar2 = cgmz.a;
                                        return ((clfb) obj3).a(conversationIdTypeQ, messageIdTypeR2);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Function compose(Function function) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                });
                                if (map.isPresent()) {
                                    return cgis.p(cgit.NAT_REMINDER, (kvf) map.get(), Optional.empty());
                                }
                                ((eksl) ((eksl) cgmz.a.j()).h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/IncomingMessageActionCreator", "createReminderAction", 669, "IncomingMessageActionCreator.java")).q("Reminder action is not present, not creating reminder action");
                                return null;
                            }
                        }, cgmzVar2.e);
                    }
                } else {
                    eijuVarH3 = eijx.e(null);
                }
                ConversationIdType conversationIdType2 = conversationIdTypeJ2;
                arrayList.add(eijuVarH3);
                Context context2 = cgmzVar2.d;
                cldu clduVar = cgmzVar2.i;
                cgir cgirVarN = cgis.n(cgit.NAT_MARK_AS_READ, IconCompat.h(context2, R.drawable.ic_check_circle_gray), context2.getString(R.string.im_notification_mark_as_read), clduVar.f(conversationIdType2), Optional.empty());
                ((cggl) cgirVarN).e = Optional.of(2);
                arrayList.add(eijx.e(cgirVarN.a()));
                if (cgqk.a() || !bbewVarA.b().isPresent() || ((cmdd) cgmzVar2.r.b()).b()) {
                    ekgb ekgbVar = ekgbVarG;
                    Optional optional5 = optionalOfNullable;
                    if (optional5.isPresent()) {
                        final badt badtVar = badtVarC;
                        final SelfIdentityId selfIdentityId = (SelfIdentityId) optional5.get();
                        if (!cgmz.c(badtVar.w(), ekgbVar)) {
                            eksl ekslVar4 = (eksl) cgmz.a.h();
                            ekslVar4.X(cqnc.r, badtVar.J().a());
                            ((eksl) ekslVar4.h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/IncomingMessageActionCreator", "createQuickReplyAction", 522, "IncomingMessageActionCreator.java")).q("Conversation/message doesn't allow quick reply, not adding quick reply action");
                            eijuVarH4 = eijx.e(null);
                        } else if (badtVar.m().booleanValue()) {
                            eksl ekslVar5 = (eksl) cgmz.a.h();
                            ekslVar5.X(cqnc.s, badtVar.J());
                            ((eksl) ekslVar5.h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/IncomingMessageActionCreator", "createQuickReplyAction", 532, "IncomingMessageActionCreator.java")).q("eSOS Conversation doesn't allow quick reply, not adding quick reply action");
                            eijuVarH4 = eijx.e(null);
                        } else {
                            eijuVarH4 = eijuVar2.h(new ejvr() { // from class: cgmo
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejvr
                                public final Object apply(Object obj2) {
                                    Bundle bundle = new Bundle();
                                    badt badtVar2 = badtVar;
                                    bundle.putString("conversation_id", badtVar2.J().a());
                                    bundle.putString("self_id", selfIdentityId.b());
                                    bundle.putBoolean("requires_mms", badtVar2.Q());
                                    bundle.putBoolean("has_rbm_bot_recipient", badtVar2.P());
                                    bundle.putBoolean("via_notification", true);
                                    bundle.putBoolean("via_quickreply", true);
                                    Context context3 = cgmzVar2.d;
                                    cgir cgirVarM = cgis.m(cgit.NAT_QUICK_REPLY, IconCompat.h(context3, R.drawable.ic_wear_reply), context3.getString(R.string.im_notification_reply), Optional.of(bundle));
                                    cggl cgglVar = (cggl) cgirVarM;
                                    cgglVar.f = Optional.of(new kxb[]{new kxb("android.intent.extra.TEXT", context3.getString(R.string.im_notification_reply_prompt), null, true, 0, new Bundle(), new HashSet())});
                                    cgglVar.d = Optional.of(true);
                                    cgglVar.e = Optional.of(1);
                                    return cgirVarM.a();
                                }
                            }, cgmzVar2.f);
                        }
                        arrayList.add(eijuVarH4);
                    } else {
                        ((eksl) ((eksl) cgmz.a.j()).h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/IncomingMessageActionCreator", "createActions", 227, "IncomingMessageActionCreator.java")).q("Not creating quick reply, no self id to reply on");
                    }
                    arrayList.add(cgmzVar2.b(conversationIdType2, cgpeVarE, ekgbVar.size()));
                } else {
                    MessageIdType messageIdType2 = bbewVarA.c;
                    if (bbewVarA.b().isEmpty()) {
                        eksl ekslVar6 = (eksl) cgmz.a.h();
                        ekslVar6.X(cqnc.r, conversationIdType2.a());
                        ekslVar6.X(cqnc.a, messageIdType2.b());
                        ((eksl) ekslVar6.h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/IncomingMessageActionCreator", "createOtpAction", 481, "IncomingMessageActionCreator.java")).q("OTP annotation missing, not creating OTP Action");
                        eijuVarE6 = eijx.e(null);
                    } else {
                        ezds ezdsVar = (ezds) bbewVarA.b().get();
                        eijuVarE6 = eijx.e(cgis.n(cgit.NAT_COPY_OTP, IconCompat.h(context2, R.drawable.quantum_ic_content_copy_grey600_24), context2.getString(R.string.action_copy_otp, cpga.d((ezdsVar.c == 2 ? (ezei) ezdsVar.d : ezei.a).b)), clduVar.e((ezdsVar.c == 2 ? (ezei) ezdsVar.d : ezei.a).b, conversationIdType2, messageIdType2), Optional.empty()).a());
                    }
                    arrayList.add(eijuVarE6);
                }
                return eijx.l(arrayList).a(new Callable() { // from class: cgmq
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        eksp ekspVar2 = cgmz.a;
                        int i = ekgb.d;
                        ekfw ekfwVar = new ekfw();
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            cgis cgisVar = (cgis) eork.q((eiju) it.next());
                            if (cgisVar != null) {
                                ekfwVar.h(cgisVar);
                            }
                        }
                        return ekfwVar.g();
                    }
                }, cgmzVar2.e);
            }
        }, cgmzVar.f);
        eijw eijwVarM = eijx.m(eijuVarH2, eijuVarE2, eijuVarE3);
        Callable callable2 = new Callable() { // from class: cgmx
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                eksl ekslVar4 = (eksl) cgmz.a.h();
                ekslVar4.X(cqnc.r, conversationIdTypeJ2.a());
                ((eksl) ekslVar4.h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/IncomingMessageActionCreator", "createActions", 261, "IncomingMessageActionCreator.java")).q("Notification actions created");
                ArrayList arrayList = new ArrayList();
                arrayList.addAll((java.util.Collection) Objects.requireNonNullElse((AbstractCollection) eork.q(eijuVarH2), new ArrayList()));
                arrayList.addAll((java.util.Collection) Objects.requireNonNullElse((List) eork.q(eijuVarE2), new ArrayList()));
                arrayList.addAll((java.util.Collection) Objects.requireNonNullElse((List) eork.q(eijuVarE3), new ArrayList()));
                List.EL.sort(arrayList, cgmz.c);
                return ekgb.n(arrayList);
            }
        };
        eosc eoscVar2 = cgmzVar.e;
        eiju eijuVarA2 = eijwVarM.a(callable2, eoscVar2);
        final ArrayList arrayList = new ArrayList();
        arrayList.add(cgmzVar.b(badtVarC.J(), cgpeVarE, ekgbVarG.size()));
        if (optionalOfNullable.isPresent()) {
            SelfIdentityId selfIdentityId = (SelfIdentityId) optionalOfNullable.get();
            if (badtVarC.w()) {
                boolean z2 = cgmzVar.n.a(badtVarC.O(), badtVarC.F(), 1) || (badtVarC.Q() && cgmzVar.o.d(badtVarC.F()));
                Bundle bundle = new Bundle();
                bundle.putString("conversation_id", badtVarC.J().a());
                bundle.putString("self_id", selfIdentityId.b());
                bundle.putBoolean("requires_mms", z2);
                bundle.putBoolean("has_rbm_bot_recipient", badtVarC.P());
                bundle.putBoolean("via_notification", true);
                bundle.putBoolean("via_quickreply", true);
                Context context2 = cgmzVar.d;
                cgir cgirVarM = cgis.m(cgit.NAT_WEARABLE_QUICK_REPLY, IconCompat.h(context2, R.drawable.ic_wear_reply), context2.getString(R.string.im_notification_reply_prompt), Optional.of(bundle));
                cggl cgglVar = (cggl) cgirVarM;
                cgglVar.f = Optional.of(new kxb[]{new kxb("android.intent.extra.TEXT", context2.getString(R.string.im_notification_reply_prompt), context2.getResources().getStringArray(R.array.notification_reply_choices), true, 0, new Bundle(), new HashSet())});
                cgglVar.d = Optional.of(true);
                cgglVar.e = Optional.of(1);
                eijuVarE5 = eijx.e(cgirVarM.a());
            } else {
                eijuVarE5 = eijx.e(null);
            }
            arrayList.add(eijuVarE5);
        } else {
            ((eksl) ((eksl) cgmz.a.j()).h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/IncomingMessageActionCreator", "createWearableActions", 297, "IncomingMessageActionCreator.java")).q("Not creating wearable quick reply, no self id to reply on");
        }
        if (((cdni) cgmzVar.s.b()).b()) {
            eijuVar = eijuVarA2;
        } else {
            badtVarC.P();
            avmp avmpVar = cgmzVar.l;
            Context context3 = cgmzVar.d;
            Intent intentO = avmpVar.o(context3, badtVarC.H(), cgmzVar.k.a(badtVarC), true);
            intentO.setAction("com.google.android.apps.messaging.view_conversation");
            intentO.putExtra("conversation_id", badtVarC.J().a());
            intentO.putExtra("account", cgmzVar.a());
            intentO.putExtra("account_version", 2);
            intentO.putExtra("phone_number", (String) badtVarC.k().map(new Function() { // from class: cgmt
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    eksp ekspVar2 = cgmz.a;
                    cczv cczvVar = alvx.a;
                    return ((alqm) obj2).p(((Boolean) new alvp().get()).booleanValue());
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            }).orElse(null));
            eijuVar = eijuVarA2;
            arrayList.add(eijx.e(cgis.q(cgit.NAT_WEARABLE_OPEN_CONVERSATION, IconCompat.h(context3, R.drawable.ic_full_sms_white), context3.getString(R.string.notification_view_conversation), intentO, true).a()));
        }
        if (badtVarC.Q() || badtVarC.O() || !badtVarC.w()) {
            eijuVarE4 = eijx.e(null);
        } else {
            cgdc cgdcVar = cgmzVar.m;
            Context context4 = cgmzVar.d;
            badtVarC.J();
            Optional optionalK = badtVarC.k();
            badtVarC.d.f();
            Intent intentB = cgdcVar.b(optionalK);
            intentB.setAction("com.google.android.apps.messaging.action_dial");
            Bundle bundle2 = new Bundle();
            bundle2.putString("conversation_id", badtVarC.J().a());
            bundle2.putInt("account", cgmzVar.a());
            bundle2.putInt("account_version", 2);
            bundle2.putString("phone_number", (String) badtVarC.k().map(new Function() { // from class: cgmm
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    eksp ekspVar2 = cgmz.a;
                    cczv cczvVar = alvx.a;
                    return ((alqm) obj2).p(((Boolean) new alvp().get()).booleanValue());
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            }).orElse(null));
            intentB.putExtras(bundle2);
            eijuVarE4 = eijx.e(cgis.q(cgit.NAT_WEARABLE_CALL, IconCompat.h(context4, R.drawable.ic_full_call_white), context4.getString(R.string.im_notification_call), intentB, false).a());
        }
        arrayList.add(eijuVarE4);
        final eiju eijuVarA3 = eijx.l(arrayList).a(new Callable() { // from class: cgmp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                eksl ekslVar4 = (eksl) cgmz.a.h();
                ekslVar4.X(cqnc.r, badtVarC.J().a());
                ((eksl) ekslVar4.h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/IncomingMessageActionCreator", "createWearableActions", 311, "IncomingMessageActionCreator.java")).q("Wearable notification actions created");
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    cgis cgisVar = (cgis) eork.q((eiju) it.next());
                    if (cgisVar != null) {
                        arrayList2.add(cgisVar);
                    }
                }
                List.EL.sort(arrayList2, cgmz.c);
                return ekgb.n(arrayList2);
            }
        }, eoscVar2);
        final boolean z3 = cgpdVar.d;
        final ConversationIdType conversationIdTypeD = cglzVar.d();
        final ConversationId conversationIdH2 = cglzVar.c().H();
        final long jB = cglzVar.b();
        final badt badtVarC2 = cglzVar.c();
        final ekgb ekgbVarG2 = cglzVar.g();
        final baea baeaVar3 = (baea) ekis.j(ekgbVarG2);
        final cgpe cgpeVarE2 = cglzVar.e();
        final bajg bajgVarA = cgobVar.m.a(badtVarC2);
        Optional optional4 = cgobVar.g;
        if (optional4.isEmpty()) {
            eijuVarH = eijx.e(Optional.empty());
        } else {
            eiju eijuVarC = ((cqdn) optional4.get()).c(badtVarC2.n(), cgobVar.b, true, badtVarC2.c());
            cgobVar = this;
            conversationIdTypeD = conversationIdTypeD;
            eijuVarH = eijuVarC.h(new ejvr() { // from class: cgne
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                /* JADX DEBUG: Multi-variable search result rejected for r10v1, resolved type: E */
                /* JADX WARN: Multi-variable type inference failed */
                @Override // defpackage.ejvr
                public final Object apply(Object obj2) {
                    ekgb ekgbVarG3;
                    String strO;
                    cgob cgobVar2 = this.a;
                    IconCompat iconCompat = (IconCompat) obj2;
                    cqdn cqdnVar = (cqdn) cgobVar2.g.get();
                    ConversationIdType conversationIdType2 = conversationIdTypeD;
                    String strE = cqdnVar.e(conversationIdType2);
                    cqdm cqdmVar = (cqdm) cgobVar2.h.b();
                    badt badtVar = badtVarC2;
                    int i = true != cqdmVar.a(badtVar) ? 2147483646 : 0;
                    ekgb ekgbVar = ekgbVarG2;
                    cgoz cgozVar = cgobVar2.m;
                    String strD = cgozVar.d(badtVar, ekgbVar);
                    cghm cghmVarL = cghn.l();
                    cggj cggjVar = (cggj) cghmVarL;
                    cggjVar.b = conversationIdType2;
                    ConversationId conversationId = conversationIdH2;
                    cghmVarL.f(conversationId);
                    cggjVar.a = strE;
                    cghmVarL.d(strD);
                    cghmVarL.e(badtVar.Q());
                    cghmVarL.g(badtVar.k());
                    cghmVarL.h(i);
                    if (ekgbVar.isEmpty()) {
                        ekgbVarG3 = ekoe.a;
                    } else {
                        HashSet hashSet = new HashSet();
                        ekfw ekfwVar = new ekfw();
                        int size = ekgbVar.size();
                        int i2 = 0;
                        while (i2 < size) {
                            baea baeaVar4 = (baea) ekgbVar.get(i2);
                            ParticipantsTable.BindData bindData = baeaVar4.d;
                            ekgb ekgbVar2 = ekgbVar;
                            long jU = bindData.u();
                            String strS = bindData.S();
                            Uri lookupUri = null;
                            if (jU > -1 && !TextUtils.isEmpty(strS)) {
                                lookupUri = ContactsContract.Contacts.getLookupUri(jU, strS);
                            }
                            Uri uri = lookupUri;
                            if (baeaVar4.Z() && uri != null && !hashSet.contains(uri)) {
                                hashSet.add(uri);
                                ParticipantsTable.BindData bindData2 = baeaVar4.d;
                                String strQ = bindData2.Q();
                                if (TextUtils.isEmpty(strQ)) {
                                    cczv cczvVar = alvx.a;
                                    if (((Boolean) new alvb().get()).booleanValue()) {
                                        strO = cgozVar.c.o(bindData2).F().a;
                                        strO.getClass();
                                    } else {
                                        strO = bindData2.O();
                                    }
                                    strQ = strO;
                                    if (TextUtils.isEmpty(strQ)) {
                                        strQ = cgozVar.a.getString(R.string.unknown_sender);
                                    }
                                }
                                ekfwVar.h(cglt.e(strQ, baeaVar4.m(), uri));
                            }
                            i2++;
                            ekgbVar = ekgbVar2;
                        }
                        ekgbVarG3 = ekfwVar.g();
                    }
                    bajg bajgVar = bajgVarA;
                    cggjVar.f = Optional.of(ekgbVarG3);
                    cggjVar.c = iconCompat;
                    cggjVar.d = Optional.of(cgkm.e(cgobVar2.f.n(cgobVar2.b, conversationId, null, bajgVar, null), false, Optional.empty(), Optional.empty()));
                    return Optional.of(cghmVarL.a());
                }
            }, cgobVar.s);
        }
        final eiju eijuVarH3 = eijuVarH.h(new ejvr() { // from class: cgnl
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX DEBUG: Multi-variable search result rejected for r15v12, resolved type: E */
            /* JADX DEBUG: Multi-variable search result rejected for r2v32, resolved type: E */
            /* JADX DEBUG: Multi-variable search result rejected for r7v27, resolved type: E */
            /* JADX DEBUG: Multi-variable search result rejected for r9v8, resolved type: E */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:135:0x0468  */
            /* JADX WARN: Removed duplicated region for block: B:136:0x046d  */
            /* JADX WARN: Removed duplicated region for block: B:138:0x0470  */
            /* JADX WARN: Removed duplicated region for block: B:143:0x04a3  */
            /* JADX WARN: Removed duplicated region for block: B:202:0x0714  */
            /* JADX WARN: Removed duplicated region for block: B:203:0x072c  */
            /* JADX WARN: Removed duplicated region for block: B:206:0x074d  */
            /* JADX WARN: Removed duplicated region for block: B:216:0x07d9  */
            /* JADX WARN: Removed duplicated region for block: B:217:0x07de  */
            /* JADX WARN: Removed duplicated region for block: B:35:0x0131  */
            /* JADX WARN: Removed duplicated region for block: B:64:0x0262  */
            /* JADX WARN: Type inference failed for: r6v29, types: [fcsu, java.lang.Object] */
            @Override // defpackage.ejvr
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object apply(Object obj2) throws Resources.NotFoundException, IOException {
                boolean z4;
                cgpe cgpeVar;
                ekgb ekgbVar;
                cgqh cgqhVar;
                Optional optional5;
                baea baeaVar4;
                ConversationIdType conversationIdType2;
                cggn cggnVar;
                ConversationId conversationId;
                cgjg cgjgVar;
                cgob cgobVar2;
                Uri uriQ;
                CharSequence charSequenceA;
                int i;
                final SelfIdentityId selfIdentityIdP;
                int iA;
                int i2;
                int i3;
                ekgb ekgbVarG3;
                int i4;
                boolean z5;
                Boolean boolValueOf;
                Uri uriT;
                Uri uri;
                Iterator it;
                Uri uriA;
                cgkr cgkrVar;
                cgoz cgozVar;
                boolean zB;
                CharSequence charSequence2;
                CharSequence charSequenceB;
                cgqm cgqmVar;
                CharSequence charSequenceB2;
                baea baeaVar5;
                CharSequence charSequenceC;
                String str;
                Optional optional6 = (Optional) obj2;
                cgjg cgjgVarN = cgjh.n();
                cgob cgobVar3 = this.a;
                Optional optional7 = cgobVar3.k;
                boolean z6 = optional7.isPresent() && ((cqzo) optional7.get()).f();
                boolean z7 = z3;
                Set set2 = set;
                ConversationIdType conversationIdType3 = conversationIdTypeD;
                boolean zContains = set2.contains(conversationIdType3);
                eksp ekspVar2 = cgob.a;
                eksl ekslVar4 = (eksl) ekspVar2.h();
                ekslVar4.X(cqnc.r, conversationIdType3.toString());
                int i5 = 1;
                ((eksl) ekslVar4.h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/IncomingMessageBlueprint", "shouldAlert", 900, "IncomingMessageBlueprint.java")).I("Should alert: isNewMessage=%b, isSuppressedByDitto=%b, isUpdate=%b", Boolean.valueOf(zContains), Boolean.valueOf(z6), Boolean.valueOf(z7));
                boolean z8 = (!zContains || z6 || z7) ? false : true;
                baea baeaVar6 = baeaVar3;
                cgjgVarN.i(z8);
                cgjgVarN.b(cgqk.a());
                long jI = baeaVar6.af() ? baeaVar6.i() : baeaVar6.h();
                ConversationId conversationId2 = conversationIdH2;
                badt badtVar = badtVarC2;
                cglz cglzVar2 = cglzVar;
                cggn cggnVar2 = (cggn) cgjgVarN;
                cggnVar2.e = Optional.of(Long.valueOf(Math.min(jI, cgobVar3.i.f().toEpochMilli())));
                cggnVar2.c = Optional.of(Integer.valueOf(cglzVar2.a()));
                if (!badtVar.P() && !badtVar.l().booleanValue() && !badtVar.m().booleanValue()) {
                    if (!cgpdVar.f) {
                        Optional optional8 = cgobVar3.n;
                        optional8.isPresent();
                        if (((ctbx) optional8.get().b()).a()) {
                            eksl ekslVar5 = (eksl) ekspVar2.h();
                            ekslVar5.X(cqnc.t, conversationId2);
                            ((eksl) ekslVar5.h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/IncomingMessageBlueprint", "shouldBridgeNotificationToOtherDevices", 577, "IncomingMessageBlueprint.java")).q("Preventing notification update from being bridged, explicitly set to not bridge.");
                        }
                    }
                    z4 = true;
                    cgpeVar = cgpeVarE2;
                    ekgbVar = ekgbVarG2;
                    cgjgVarN.j(z4);
                    cgqhVar = cgobVar3.e;
                    if (cgqhVar.b(badtVar, ekgbVar, cgpeVar)) {
                        optional5 = optional6;
                        baeaVar4 = baeaVar6;
                        fcsu fcsuVar = cgqhVar.d;
                        axcy axcyVarE = ((bbdl) fcsuVar.b()).e(badtVar.f());
                        if (axcyVarE == null) {
                            axcyVarE = ((bbdl) fcsuVar.b()).d();
                        }
                        Context context5 = cgqhVar.a;
                        cgoz cgozVar2 = cgqhVar.c;
                        String string2 = context5.getString(R.string.im_notification_self);
                        ParticipantsTable.BindData bindDataA = axcyVarE.a();
                        ParticipantColor participantColor = new ParticipantColor();
                        conversationIdType2 = conversationIdType3;
                        cggnVar = cggnVar2;
                        conversationId = conversationId2;
                        participantColor.e(bindDataA.m(), bindDataA.k(), bindDataA.n());
                        bindDataA.G();
                        Uri uriX = bindDataA.x();
                        String strQ = bindDataA.Q();
                        bsun bsunVarA = ProfilesTable.a();
                        bsunVarA.A("createSelfAvatarUri");
                        bsur bsurVar = new bsur();
                        cgjgVar = cgjgVarN;
                        cgobVar2 = cgobVar3;
                        bsurVar.b(Long.parseLong(bindDataA.R()));
                        bsunVarA.k(new bsuq(bsurVar));
                        Optional optionalFindFirst = Collection.EL.stream(bsunVarA.b().z()).findFirst();
                        if (optionalFindFirst.isPresent()) {
                            uriQ = ((ProfilesTable.BindData) optionalFindFirst.get()).q() != null ? ((ProfilesTable.BindData) optionalFindFirst.get()).q() : uriX;
                            if (((ProfilesTable.BindData) optionalFindFirst.get()).v() != null) {
                                strQ = ((ProfilesTable.BindData) optionalFindFirst.get()).v();
                            }
                        } else {
                            uriQ = uriX;
                        }
                        cpbn cpbnVar = cgozVar2.d;
                        alrj alrjVar = cgozVar2.c;
                        cglt cgltVarD = cglt.d(string2, cpbnVar.e(uriQ, strQ, (alqm) alrjVar.A(bindDataA).orElse(alrjVar.f()), participantColor));
                        ArrayList arrayList2 = new ArrayList();
                        int size = ekgbVar.size();
                        int i6 = 0;
                        while (i6 < size) {
                            baea baeaVar7 = (baea) ekgbVar.get(i6);
                            String string3 = (((cmdd) cgozVar2.h.b()).b() && cqyx.a(badtVar.i()).b().isPresent()) ? cgozVar2.a.getString(R.string.screen_detection_notification_body) : null;
                            if (TextUtils.isEmpty(string3)) {
                                CharSequence charSequenceC2 = cgozVar2.c(badtVar, baeaVar7);
                                boolean zIsEmpty = TextUtils.isEmpty(charSequenceC2);
                                java.util.List listK = baeaVar7.K(new Predicate() { // from class: cgoy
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
                                    public final boolean test(Object obj3) {
                                        return ((MessagePartCoreData) obj3).aX();
                                    }
                                });
                                boolean z9 = zIsEmpty && baeaVar7.aj();
                                boolean z10 = !zIsEmpty && baeaVar7.W();
                                if (z9) {
                                    ekgbVarG3 = ekgb.r(cgozVar2.b(bbhj.a(cgozVar2.a, listK), badtVar, baeaVar7).a());
                                } else {
                                    i2 = size;
                                    fcsu fcsuVar2 = cgozVar2.k;
                                    if (z10) {
                                        ekgbVarG3 = ekgb.r(cgozVar2.b(charSequenceC2, badtVar, baeaVar7).a());
                                        i3 = i6;
                                        arrayList2.addAll(ekgbVarG3);
                                        i6 = i3 + 1;
                                        size = i2;
                                    } else {
                                        ekfw ekfwVar = new ekfw();
                                        Iterator it2 = listK.iterator();
                                        while (it2.hasNext()) {
                                            MessagePartCoreData messagePartCoreData = (MessagePartCoreData) it2.next();
                                            if (!messagePartCoreData.bq() && !messagePartCoreData.br() && !messagePartCoreData.bs()) {
                                                if (!crbf.c() || !baeaVar7.Y() || !messagePartCoreData.bc()) {
                                                    if (crtr.e()) {
                                                        i4 = i6;
                                                        if (((csme) cgozVar2.i.b()).b()) {
                                                            z5 = zIsEmpty;
                                                            boolValueOf = Boolean.valueOf(messagePartCoreData.F() == bvdq.NEGATIVE_VERDICT_DISPLAY_IMAGE);
                                                        }
                                                        uriT = !boolValueOf.booleanValue() ? messagePartCoreData.t() : null;
                                                        if (uriT == null) {
                                                            uri = uriT;
                                                            if (Objects.equals(uriT.getScheme(), "file") && uri.getPath() != null) {
                                                                String path = uri.getPath();
                                                                path.getClass();
                                                                it = it2;
                                                                uriA = FileProvider.a(cgozVar2.a, ((bxle) cgozVar2.j.b()).a, new File(path));
                                                            }
                                                            String strR = messagePartCoreData.R();
                                                            cgko cgkoVarB = cgozVar2.b(cgozVar2.b.c(null, strR), badtVar, baeaVar7);
                                                            cggv cggvVar = (cggv) cgkoVarB;
                                                            cggvVar.c = Optional.ofNullable(uriA);
                                                            cggvVar.b = Optional.ofNullable(strR);
                                                            ekfwVar.h(cgkoVarB.a());
                                                            i6 = i4;
                                                            zIsEmpty = z5;
                                                            it2 = it;
                                                        } else {
                                                            uri = uriT;
                                                        }
                                                        it = it2;
                                                        uriA = uri;
                                                        String strR2 = messagePartCoreData.R();
                                                        cgko cgkoVarB2 = cgozVar2.b(cgozVar2.b.c(null, strR2), badtVar, baeaVar7);
                                                        cggv cggvVar2 = (cggv) cgkoVarB2;
                                                        cggvVar2.c = Optional.ofNullable(uriA);
                                                        cggvVar2.b = Optional.ofNullable(strR2);
                                                        ekfwVar.h(cgkoVarB2.a());
                                                        i6 = i4;
                                                        zIsEmpty = z5;
                                                        it2 = it;
                                                    } else {
                                                        i4 = i6;
                                                    }
                                                    z5 = zIsEmpty;
                                                    boolValueOf = true;
                                                    if (!boolValueOf.booleanValue()) {
                                                    }
                                                    if (uriT == null) {
                                                    }
                                                    it = it2;
                                                    uriA = uri;
                                                    String strR22 = messagePartCoreData.R();
                                                    cgko cgkoVarB22 = cgozVar2.b(cgozVar2.b.c(null, strR22), badtVar, baeaVar7);
                                                    cggv cggvVar22 = (cggv) cgkoVarB22;
                                                    cggvVar22.c = Optional.ofNullable(uriA);
                                                    cggvVar22.b = Optional.ofNullable(strR22);
                                                    ekfwVar.h(cgkoVarB22.a());
                                                    i6 = i4;
                                                    zIsEmpty = z5;
                                                    it2 = it;
                                                }
                                            }
                                        }
                                        i3 = i6;
                                        if (!zIsEmpty) {
                                            ekfwVar.h(cgozVar2.b(charSequenceC2, badtVar, baeaVar7).a());
                                        }
                                        ekgbVarG3 = ekfwVar.g();
                                        arrayList2.addAll(ekgbVarG3);
                                        i6 = i3 + 1;
                                        size = i2;
                                    }
                                }
                            } else {
                                ekgbVarG3 = ekgb.r(cgozVar2.b(string3, badtVar, baeaVar7).a());
                            }
                            i2 = size;
                            i3 = i6;
                            arrayList2.addAll(ekgbVarG3);
                            i6 = i3 + 1;
                            size = i2;
                        }
                        cgkr cgkrVarU = cgkt.u(cgltVarD, arrayList2, cgozVar2.d(badtVar, ekgbVar), Boolean.valueOf(badtVar.Q()));
                        String strA = cgqh.a(badtVar, cgpeVar);
                        if (badtVar.Q()) {
                            cglx cglxVar = (cglx) cgpeVar;
                            charSequenceA = cgqhVar.b.a(cglxVar.a, cglxVar.b, cglxVar.d, R.string.im_notification_space_separator);
                        } else {
                            charSequenceA = (CharSequence) Objects.requireNonNullElse(((cglx) cgpeVar).b, "");
                        }
                        cggx cggxVar = (cggx) cgkrVarU;
                        cggxVar.b = Optional.of(charSequenceA);
                        cgkrVarU.d(cgqhVar.e.d(strA));
                        cggxVar.c = Optional.of(((baea) ekis.j(ekgbVar)).m());
                        cggxVar.a = IconCompat.h(context5, R.drawable.notification_icon);
                        fcsu fcsuVar3 = cgozVar2.f;
                        if (((bbdl) fcsuVar3.b()).b() == null) {
                            ((bbdl) fcsuVar3.b()).i();
                        }
                        baik baikVar = cgozVar2.e;
                        ekgb ekgbVarG4 = ((bbdl) fcsuVar3.b()).g();
                        ekfw ekfwVar2 = new ekfw();
                        int size2 = ekgbVarG4.size();
                        baco bacoVar = null;
                        int i7 = 0;
                        while (i7 < size2) {
                            axcy axcyVar = (axcy) ekgbVarG4.get(i7);
                            fcsu fcsuVar4 = fcsuVar3;
                            Context context6 = baikVar.a;
                            ejwl.a(axcyVar.h());
                            int iC = axcyVar.c();
                            String strG = axcyVar.g();
                            baik baikVar2 = baikVar;
                            int iS = axcyVar.a().s();
                            int iE = axcyVar.e();
                            SelfIdentityId selfIdentityIdF = axcyVar.f();
                            ekgb ekgbVar2 = ekgbVarG4;
                            int i8 = size2;
                            String str2 = (String) axcyVar.b().map(new Function() { // from class: bail
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo536andThen(Function function) {
                                    return Function$CC.$default$andThen(this, function);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                public final Object apply(Object obj3) {
                                    return ((alqm) obj3).F().a;
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Function compose(Function function) {
                                    return Function$CC.$default$compose(this, function);
                                }
                            }).orElse(null);
                            Locale localeF = lad.a(context6.getResources().getConfiguration()).f(0);
                            Integer numValueOf = Integer.valueOf(iC);
                            baco bacoVar2 = bacoVar;
                            Object[] objArr = new Object[i5];
                            objArr[0] = numValueOf;
                            String str3 = String.format(localeF, "%d", objArr);
                            if (TextUtils.isEmpty(strG)) {
                                strG = context6.getString(R.string.sim_slot_identifier, numValueOf);
                            }
                            String str4 = strG;
                            if (iS == 0) {
                                iA = context6.getColor(R.color.sim_icon_text_color);
                            } else {
                                context6.getClass();
                                iA = dlst.a(context6, iS);
                            }
                            baco bacoVar3 = new baco(iE, selfIdentityIdF, cpbr.B(context6, str3, false, iA), cpbr.B(context6, str3, true, iA), str4, iA, str2);
                            if (axcyVar.i()) {
                                bacoVar = bacoVar3;
                            } else {
                                ekfwVar2.h(bacoVar3);
                                bacoVar = bacoVar2;
                            }
                            i7++;
                            fcsuVar3 = fcsuVar4;
                            ekgbVarG4 = ekgbVar2;
                            baikVar = baikVar2;
                            size2 = i8;
                            i5 = 1;
                        }
                        fcsu fcsuVar5 = fcsuVar3;
                        baco bacoVar4 = bacoVar;
                        ekgb ekgbVarG5 = ekfwVar2.g();
                        if (craf.c && bacoVar4 == null && ((ekoe) ekgbVarG5).c > 1) {
                            i = 0;
                        } else {
                            i = 0;
                        }
                        ekgb ekgbVar3 = ekoe.a;
                        ekhv ekhvVar = new ekhv();
                        int size3 = ekgbVar.size();
                        while (i < size3) {
                            baea baeaVar8 = (baea) ekgbVar.get(i);
                            if (baeaVar8.Z() && (selfIdentityIdP = baeaVar8.p()) != null) {
                                baim baimVar = Math.max(((ekoe) ekgbVar3).c, ((ekoe) ekgbVarG5).c) > 1 ? (baim) Collection.EL.stream(ekgbVarG5).filter(new Predicate() { // from class: baij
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
                                    public final boolean test(Object obj3) {
                                        return ejwh.a(((baim) obj3).e(), selfIdentityIdP);
                                    }
                                }).findFirst().orElse(null) : null;
                                if (baimVar != null) {
                                    ekhvVar.c(baimVar.g());
                                }
                            }
                            i++;
                        }
                        ekhx ekhxVarG = ekhvVar.g();
                        cgkrVar = cgkrVarU;
                        if (!ekhxVarG.isEmpty()) {
                            String string4 = context5.getString(R.string.im_notification_multiple_sims);
                            if (ekhxVarG.size() == 1) {
                                string4 = (String) Collection.EL.stream(ekhxVarG).findFirst().orElseThrow();
                            }
                            cggxVar.e = Optional.of(string4);
                            cgkrVar = cgkrVarU;
                        }
                    } else {
                        cglx cglxVar2 = (cglx) cgpeVar;
                        String str5 = cglxVar2.d;
                        str5.getClass();
                        String strA2 = cgqh.a(badtVar, cgpeVar);
                        if (badtVar.Q()) {
                            str = cglxVar2.a;
                            baeaVar4 = baeaVar6;
                            charSequenceC = cgqhVar.b.c(str, str5);
                        } else {
                            baeaVar4 = baeaVar6;
                            charSequenceC = cgqhVar.b.c(null, str5);
                            str = null;
                        }
                        CharSequence charSequence3 = charSequenceC;
                        cgqm cgqmVar2 = cgqhVar.b;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        if (!TextUtils.isEmpty(str)) {
                            spannableStringBuilder.append((CharSequence) str);
                        }
                        optional5 = optional6;
                        String string5 = cgqmVar2.a.getString(R.string.im_notification_separator);
                        if (!TextUtils.isEmpty(null)) {
                            if (spannableStringBuilder.length() > 0) {
                                spannableStringBuilder.append((CharSequence) string5);
                            }
                            spannableStringBuilder.append((CharSequence) null);
                        }
                        if (!TextUtils.isEmpty(null) && !le.w(null)) {
                            if (spannableStringBuilder.length() > 0) {
                                spannableStringBuilder.append((CharSequence) string5);
                            }
                            spannableStringBuilder.append(cgqmVar2.c(null, null));
                        }
                        Uri uriM = ((baea) ekis.j(ekgbVar)).m();
                        Uri uri2 = cglxVar2.c;
                        uri2.getClass();
                        Optional optionalOf = Optional.of(spannableStringBuilder);
                        Optional optionalOfNullable2 = Optional.ofNullable(uriM);
                        cggx cggxVar2 = new cggx();
                        cggxVar2.b(cgks.BIG_PICTURE_STYLE);
                        cggxVar2.b = Optional.empty();
                        cggxVar2.c = Optional.empty();
                        cggxVar2.m = Optional.of(uri2);
                        cggxVar2.o = optionalOfNullable2;
                        cggxVar2.n = Optional.of(str5);
                        cggxVar2.p = Optional.empty();
                        cggxVar2.f = optionalOf;
                        cggxVar2.l = Optional.empty();
                        cggxVar2.i = Optional.empty();
                        cggxVar2.d = Optional.empty();
                        cggxVar2.e = Optional.empty();
                        cggxVar2.j = Optional.empty();
                        cggxVar2.h = Optional.empty();
                        cggxVar2.k = Optional.empty();
                        cggxVar2.g = Optional.empty();
                        cggxVar2.a = IconCompat.h(cgqhVar.a, R.drawable.notification_icon);
                        cggxVar2.d(cgqhVar.e.d(ejwk.b(strA2)));
                        cggxVar2.b = Optional.of(charSequence3);
                        ((ains) cgqhVar.f.b()).e("Bugle.Notification.AttachmentType.Count", le.z(str5) ? 2 : le.m(str5) ? 1 : 3);
                        cgjgVar = cgjgVarN;
                        cgobVar2 = cgobVar3;
                        conversationId = conversationId2;
                        cggnVar = cggnVar2;
                        conversationIdType2 = conversationIdType3;
                        cgkrVar = cggxVar2;
                    }
                    cgkrVar.c(cgqhVar.a.getColor(R.color.primary_brand_icon_color));
                    cgozVar = cgqhVar.c;
                    zB = cgqhVar.b(badtVar, ekgbVar, cgpeVar);
                    if (badtVar.Q()) {
                        cglx cglxVar3 = (cglx) cgpeVar;
                        charSequence2 = (CharSequence) Objects.requireNonNullElse(cglxVar3.b, "");
                        charSequenceB = ejwk.b(cglxVar3.a);
                    } else {
                        cglx cglxVar4 = (cglx) cgpeVar;
                        charSequence2 = (CharSequence) Objects.requireNonNullElse(cglxVar4.b, "");
                        charSequenceB = (CharSequence) Objects.requireNonNullElse(cglxVar4.a, badtVar.o());
                    }
                    String str6 = ((cglx) cgpeVar).d;
                    cgqmVar = cgozVar.b;
                    charSequenceB2 = cgqmVar.b(charSequenceB.toString(), charSequence2, str6);
                    if (zB) {
                        charSequenceB2 = cgqmVar.c(charSequenceB.toString(), str6);
                    }
                    baeaVar5 = (baea) ekis.j(ekgbVar);
                    if (TextUtils.isEmpty(cgozVar.c(badtVar, baeaVar5)) && baeaVar5.aj() && baeaVar5.S()) {
                        charSequenceB2 = cgqmVar.b(charSequenceB.toString(), bbhj.a(cgozVar.a, baeaVar5.J()), null);
                    }
                    long j = jB;
                    bajg bajgVar = bajgVarA;
                    ((cggx) cgkrVar).d = Optional.of(charSequenceB2);
                    cgjg cgjgVar2 = cgjgVar;
                    cgjgVar2.g(cgkrVar.a());
                    badtVar.P();
                    cgob cgobVar4 = cgobVar2;
                    avmp avmpVar2 = cgobVar4.f;
                    ConversationId conversationId3 = conversationId;
                    Intent intentO2 = avmpVar2.o(cgobVar4.b, conversationId3, bajgVar, true);
                    cgkm cgkmVarF = cgkm.f(intentO2, true, avmpVar2.a(intentO2, conversationId3), Optional.empty(), Optional.empty());
                    cggn cggnVar3 = cggnVar;
                    cggnVar3.b = cgkmVarF;
                    Bundle bundle3 = new Bundle();
                    bundle3.putString("extra_im_notification_conversation_id", conversationIdType2.toString());
                    bundle3.putLong("extra_im_notification_earliest_timestamp", j);
                    bundle3.putLong("extra_im_notification_latest_timestamp", !baeaVar4.af() ? baeaVar4.i() : baeaVar4.h());
                    bundle3.putStringArrayList("extra_im_notification_message_ids", (ArrayList) Collection.EL.stream(ekgbVar).map(new Function() { // from class: cgnp
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj3) {
                            eksp ekspVar3 = cgob.a;
                            return ((baea) obj3).r().toString();
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    }).collect(Collectors.toCollection(new Supplier() { // from class: cgnq
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Supplier
                        public final Object get() {
                            return new ArrayList();
                        }
                    })));
                    cgjgVar2.f(Optional.of(bundle3));
                    cggnVar3.a = Optional.of(cgobVar4.j.a(conversationIdType2));
                    cgjgVar2.d(optional5);
                    return cgjgVar2;
                }
                eksl ekslVar6 = (eksl) ekspVar2.h();
                ekslVar6.X(cqnc.t, conversationId2);
                ((eksl) ekslVar6.h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/IncomingMessageBlueprint", "shouldBridgeNotificationToOtherDevices", 567, "IncomingMessageBlueprint.java")).q("RBM or Penpal or ESOS notifications are not bridged to wear devices.");
                z4 = false;
                cgpeVar = cgpeVarE2;
                ekgbVar = ekgbVarG2;
                cgjgVarN.j(z4);
                cgqhVar = cgobVar3.e;
                if (cgqhVar.b(badtVar, ekgbVar, cgpeVar)) {
                }
                cgkrVar.c(cgqhVar.a.getColor(R.color.primary_brand_icon_color));
                cgozVar = cgqhVar.c;
                zB = cgqhVar.b(badtVar, ekgbVar, cgpeVar);
                if (badtVar.Q()) {
                }
                String str62 = ((cglx) cgpeVar).d;
                cgqmVar = cgozVar.b;
                charSequenceB2 = cgqmVar.b(charSequenceB.toString(), charSequence2, str62);
                if (zB) {
                }
                baeaVar5 = (baea) ekis.j(ekgbVar);
                if (TextUtils.isEmpty(cgozVar.c(badtVar, baeaVar5))) {
                    charSequenceB2 = cgqmVar.b(charSequenceB.toString(), bbhj.a(cgozVar.a, baeaVar5.J()), null);
                }
                long j2 = jB;
                bajg bajgVar2 = bajgVarA;
                ((cggx) cgkrVar).d = Optional.of(charSequenceB2);
                cgjg cgjgVar22 = cgjgVar;
                cgjgVar22.g(cgkrVar.a());
                badtVar.P();
                cgob cgobVar42 = cgobVar2;
                avmp avmpVar22 = cgobVar42.f;
                ConversationId conversationId32 = conversationId;
                Intent intentO22 = avmpVar22.o(cgobVar42.b, conversationId32, bajgVar2, true);
                cgkm cgkmVarF2 = cgkm.f(intentO22, true, avmpVar22.a(intentO22, conversationId32), Optional.empty(), Optional.empty());
                cggn cggnVar32 = cggnVar;
                cggnVar32.b = cgkmVarF2;
                Bundle bundle32 = new Bundle();
                bundle32.putString("extra_im_notification_conversation_id", conversationIdType2.toString());
                bundle32.putLong("extra_im_notification_earliest_timestamp", j2);
                bundle32.putLong("extra_im_notification_latest_timestamp", !baeaVar4.af() ? baeaVar4.i() : baeaVar4.h());
                bundle32.putStringArrayList("extra_im_notification_message_ids", (ArrayList) Collection.EL.stream(ekgbVar).map(new Function() { // from class: cgnp
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj3) {
                        eksp ekspVar3 = cgob.a;
                        return ((baea) obj3).r().toString();
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                }).collect(Collectors.toCollection(new Supplier() { // from class: cgnq
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Supplier
                    public final Object get() {
                        return new ArrayList();
                    }
                })));
                cgjgVar22.f(Optional.of(bundle32));
                cggnVar32.a = Optional.of(cgobVar42.j.a(conversationIdType2));
                cgjgVar22.d(optional5);
                return cgjgVar22;
            }
        }, cgobVar.c);
        final eiju eijuVar3 = eijuVar;
        return eijx.m(eijuVarH3, eijuVar, eijuVarA3).a(new Callable() { // from class: cgnn
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                eksp ekspVar2 = cgob.a;
                cgjg cgjgVar = (cgjg) eork.q(eijuVarH3);
                cgjgVar.e(Optional.of((java.util.List) eork.q(eijuVar3)));
                ekgb ekgbVar = (ekgb) eork.q(eijuVarA3);
                Optional.empty();
                Optional.empty();
                Optional.empty();
                cgjgVar.l(Optional.of(new cghc(Optional.of(ekgbVar), Optional.empty())));
                eksl ekslVar4 = (eksl) cgob.a.h();
                ekslVar4.X(cqnc.s, cglzVar.d());
                ((eksl) ekslVar4.h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/IncomingMessageBlueprint", "createNotificationBuilderInfoFuture", 460, "IncomingMessageBlueprint.java")).q("Notification builder info created");
                return cgjgVar.a();
            }
        }, eoqg.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgiw
    public final cgkq c() {
        return new cgoa();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgiw
    public final cglf d() {
        return cglf.NT_INCOMING_MESSAGE;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgiw
    public final eiju e() {
        return eijx.e(true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgiw
    public final Optional f() {
        return Optional.of(this.u.c());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgiw
    public final String g() {
        return "msg";
    }
}
