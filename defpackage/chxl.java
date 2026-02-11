package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.car.app.model.Alert;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.datamodel.data.MessageData;
import com.google.android.apps.messaging.shared.datamodel.data.MessagePartData;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.data.message.part.MessagePartCoreData;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import com.google.android.ims.rcsservice.group.GroupInfo;
import com.google.android.ims.rcsservice.group.UserInfo;
import com.google.android.ims.util.common.RcsIntents;
import com.google.android.rcs.client.filetransfer.FileTransferService;
import com.google.android.rcs.client.profile.RcsProfileService;
import j$.net.URLDecoder;
import j$.net.URLEncoder;
import j$.util.Collection;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Stream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class chxl implements chwq {
    private static final ekrg k = ekrg.c("com/google/android/apps/messaging/shared/rcs/RcsUtilsImpl");
    private final fcsu A;
    private final fcsu B;
    private final fcsu C;
    private final fcsu D;
    private final fcsu E;
    private final fcsu F;
    private final fcsu G;
    private final fcsu H;
    private final cuur I;
    private final fcsu J;
    private final fcsu K;
    private final fcsu L;
    private final fcsu M;
    private final dzuc N;
    private final fcsu O;
    private final fcsu P;
    private final fcsu Q;
    private final fcsu R;
    private final aqnw S;
    private final apth T;
    private final area U;
    public final fcsu b;
    public final fcsu c;
    public final fcsu d;
    public final fcsu e;
    public final fcsu f;
    public final fcsu g;
    public final fcsu h;
    public final fcsu i;
    public final fcsu j;
    private final fcsu l;
    private final fcsu m;
    private final Context n;
    private final fcsu o;
    private final fcsu p;
    private final fcsu q;
    private final fcsu r;
    private final fcsu s;
    private final cqbm t;
    private final fcsu u;
    private final fcsu v;
    private final fcsu w;
    private final fcsu x;
    private final fcsu y;
    private final fcsu z;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public chxl(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, Context context, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8, fcsu fcsuVar9, fcsu fcsuVar10, cqbm cqbmVar, fcsu fcsuVar11, fcsu fcsuVar12, fcsu fcsuVar13, fcsu fcsuVar14, fcsu fcsuVar15, fcsu fcsuVar16, fcsu fcsuVar17, fcsu fcsuVar18, fcsu fcsuVar19, fcsu fcsuVar20, fcsu fcsuVar21, fcsu fcsuVar22, fcsu fcsuVar23, fcsu fcsuVar24, fcsu fcsuVar25, fcsu fcsuVar26, fcsu fcsuVar27, cuur cuurVar, fcsu fcsuVar28, fcsu fcsuVar29, dzuc dzucVar, fcsu fcsuVar30, fcsu fcsuVar31, fcsu fcsuVar32, fcsu fcsuVar33, fcsu fcsuVar34, fcsu fcsuVar35, fcsu fcsuVar36, fcsu fcsuVar37, fcsu fcsuVar38, aqnw aqnwVar, apth apthVar, area areaVar) {
        this.w = fcsuVar;
        this.x = fcsuVar2;
        this.n = context;
        this.M = fcsuVar3;
        this.l = fcsuVar4;
        this.m = fcsuVar5;
        this.o = fcsuVar6;
        this.p = fcsuVar7;
        this.q = fcsuVar8;
        this.r = fcsuVar9;
        this.s = fcsuVar10;
        this.t = cqbmVar;
        this.u = fcsuVar11;
        this.v = fcsuVar12;
        this.y = fcsuVar13;
        this.z = fcsuVar14;
        this.A = fcsuVar15;
        this.B = fcsuVar16;
        this.C = fcsuVar17;
        this.D = fcsuVar18;
        this.E = fcsuVar19;
        this.b = fcsuVar20;
        this.c = fcsuVar21;
        this.F = fcsuVar22;
        this.G = fcsuVar23;
        this.H = fcsuVar24;
        this.d = fcsuVar25;
        this.e = fcsuVar26;
        this.L = fcsuVar27;
        this.I = cuurVar;
        this.J = fcsuVar28;
        this.K = fcsuVar29;
        this.N = dzucVar;
        this.O = fcsuVar30;
        this.f = fcsuVar31;
        this.P = fcsuVar32;
        this.Q = fcsuVar33;
        this.g = fcsuVar34;
        this.h = fcsuVar35;
        this.i = fcsuVar36;
        this.j = fcsuVar37;
        this.R = fcsuVar38;
        this.S = aqnwVar;
        this.T = apthVar;
        this.U = areaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int L() {
        return ((crny) this.q.b()).k().a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int M(int i) {
        if (i != 0) {
            return i != 1 ? -1 : 1;
        }
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Uri N(MessageCoreData messageCoreData, int i, long j) {
        if (i != 0) {
            return null;
        }
        Uri uriN = ((cmqj) this.D.b()).n((bbdl) this.c.b(), messageCoreData, j);
        if (messageCoreData.cB() && messageCoreData.cl()) {
            messageCoreData.bC();
            messageCoreData.aS();
            Collection.EL.stream(messageCoreData.M()).forEach(new Consumer() { // from class: chwu
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj) {
                    ((MessagePartCoreData) obj).av(null);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
            ((baxe) this.A.b()).Q(messageCoreData, messageCoreData.M());
        }
        return uriN;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Optional O(int i) {
        String str = (String) this.I.a(i).h().orElse(null);
        if (TextUtils.isEmpty(str)) {
            if (i != -1) {
                Optional optionalI = ((crny) this.q.b()).h(i).i(false);
                R(optionalI, 5);
                return optionalI;
            }
            if (TextUtils.isEmpty(str)) {
                ekrw ekrwVarJ = k.j();
                ekrwVarJ.X(eksq.a, "BugleRcs");
                ((ekrd) ((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/shared/rcs/RcsUtilsImpl", "getMsisdnFromSubscriptionSettings", 780, "RcsUtilsImpl.java")).q("No default number, returning empty msisdn");
                return Optional.empty();
            }
        }
        ekrw ekrwVarE = k.e();
        ekrwVarE.X(eksq.a, "BugleRcs");
        ((ekrd) ((ekrd) ekrwVarE).h("com/google/android/apps/messaging/shared/rcs/RcsUtilsImpl", "getMsisdnFromSubscriptionSettings", 785, "RcsUtilsImpl.java")).r("Using subId %d for msisdn", i);
        Optional optionalOf = Optional.of(((crny) this.q.b()).h(i).h(str));
        R(optionalOf, 6);
        return optionalOf;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Type inference failed for: r1v7, types: [alqm, java.lang.Object] */
    @Deprecated
    private final Optional P() {
        Optional optionalFlatMap = ((dggz) this.f.b()).l().flatMap(new Function() { // from class: chwv
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((cqej) this.a.d.b()).a((dgiq) obj);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        if (optionalFlatMap.isEmpty() || ((alqm) optionalFlatMap.get()).e().isEmpty()) {
            ekrw ekrwVarJ = k.j();
            ekrwVarJ.X(eksq.a, "BugleRcs");
            ((ekrd) ((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/shared/rcs/RcsUtilsImpl", "getRcsMessagingIdentityFromSources", 734, "RcsUtilsImpl.java")).q("Failed to get msisdn from Bugle");
            try {
                optionalFlatMap = Optional.of(((alrj) this.e.b()).r(((RcsProfileService) this.s.b()).getMsisdn()));
                R(optionalFlatMap, 4);
            } catch (efao | NullPointerException e) {
                ekrw ekrwVarJ2 = k.j();
                ekrwVarJ2.X(eksq.a, "BugleRcs");
                ((ekrd) ((ekrd) ((ekrd) ekrwVarJ2).g(e)).h("com/google/android/apps/messaging/shared/rcs/RcsUtilsImpl", "getRcsMessagingIdentityFromSources", (char) 743, "RcsUtilsImpl.java")).q("Failed to get msisdn from RcsProfileService");
            }
        }
        if (!optionalFlatMap.isEmpty() && !((alqm) optionalFlatMap.get()).e().isEmpty()) {
            return optionalFlatMap;
        }
        Optional optionalO = O(((chvg) this.K.b()).a(chvn.q));
        return (!optionalO.isPresent() || TextUtils.isEmpty(optionalO.get().j())) ? O(-1) : optionalO;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean Q() {
        return ((Boolean) ((dggz) this.f.b()).l().map(new Function() { // from class: chwt
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Boolean.valueOf(((dgiq) obj).o().mChatRevokeTimer > 0);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).orElse(false)).booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Type inference failed for: r2v1, types: [alqm, java.lang.Object] */
    private final void R(Optional optional, int i) {
        if (optional.isPresent() && optional.get().e().isPresent()) {
            ((ains) this.m.b()).e("Bugle.Rcs.PhoneNumber.Invalid.Counts", i);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final List S(String str) {
        Uri uriWithAppendedPath = Uri.withAppendedPath(Uri.parse(str), "addr");
        ainv ainvVarB = ((aipo) this.l.b()).b("Bugle.Telephony.Query.Addr.Latency");
        Cursor cursorC = cdzz.c(this.n.getContentResolver(), uriWithAppendedPath, avbn.b(), null, null, null);
        axie.l(cursorC);
        ainvVarB.c();
        if (cursorC == null) {
            return new ArrayList();
        }
        try {
            ArrayList arrayList = new ArrayList();
            while (cursorC.moveToNext()) {
                alqm alqmVarX = ((alrj) this.e.b()).x(((cmnx) this.y.b()).a(cursorC));
                if (!arrayList.contains(alqmVarX) && !((bbdl) this.c.b()).j(alqmVarX)) {
                    arrayList.add(alqmVarX);
                }
            }
            return arrayList;
        } finally {
            cursorC.close();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chwq
    public final boolean A(ConversationIdType conversationIdType) {
        fcsu fcsuVar = this.z;
        return ((bakt) fcsuVar.b()).ah(conversationIdType) || ((bakt) fcsuVar.b()).ac(conversationIdType);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chwq
    public final boolean B() {
        enwr enwrVarD = ((chza) ((cqbm) this.C.b()).a()).d();
        cqlb cqlbVar = (cqlb) ((cqjy) this.F.b()).d.b();
        if (((Boolean) dfaq.E().c().a()).booleanValue() && ((crqv) cqlbVar.a.b()).q("bugle_allow_rcs_overrides", false) && enwrVarD != enwr.DISABLED_TERMS_AND_CONDITIONS_REJECTED) {
            return false;
        }
        int iOrdinal = enwrVarD.ordinal();
        if (iOrdinal != 10 && iOrdinal != 16 && iOrdinal != 18) {
            switch (iOrdinal) {
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                    break;
                default:
                    ekrw ekrwVarE = k.e();
                    ekrwVarE.X(eksq.a, "BugleRcs");
                    ((ekrd) ((ekrd) ekrwVarE).h("com/google/android/apps/messaging/shared/rcs/RcsUtilsImpl", "isReadyForProvisioning", 410, "RcsUtilsImpl.java")).t("isReadyForProvisioning: false, rcsAvailability is %s", enwrVarD);
                    break;
            }
            return false;
        }
        ekrw ekrwVarE2 = k.e();
        ekrwVarE2.X(eksq.a, "BugleRcs");
        ((ekrd) ((ekrd) ekrwVarE2).h("com/google/android/apps/messaging/shared/rcs/RcsUtilsImpl", "isReadyForProvisioning", 407, "RcsUtilsImpl.java")).t("isReadyForProvisioning: true, rcsAvailability is %s", enwrVarD);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chwq
    public final synchronized boolean C() {
        return ((crqv) this.p.b()).q("rcs_welcome_message_dismissed", false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chwq
    public final boolean D(int i) {
        return ((cjpo) this.H.b()).n(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v19, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0088  */
    @Override // defpackage.chwq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ConversationIdType E(long j, cnqj cnqjVar, GroupInfo groupInfo, Optional optional, int i, Optional optional2, boolean z, int i2, Optional optional3) {
        long j2;
        boolean z2;
        ekrg ekrgVar;
        ekrz ekrzVar;
        cqaz.h();
        if (j != -1) {
            j2 = j;
        } else {
            if (groupInfo == null) {
                j2 = -1;
                z2 = false;
                ejwl.a(z2);
                if (cnqjVar.c()) {
                    ekgb ekgbVarW = ((bakt) this.z.b()).w(cmmo.c, cnqjVar);
                    if (!ekgbVarW.isEmpty()) {
                        ConversationIdType conversationIdType = (ConversationIdType) ekgbVarW.get(0);
                        ekrw ekrwVarH = k.h();
                        ekrwVarH.X(eksq.a, "BugleRcs");
                        ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/rcs/RcsUtilsImpl", "getOrCreateGroupConversationId", 533, "RcsUtilsImpl.java")).I("Retrieved group conversation id %s using threadId %s, with %d matches", conversationIdType, cnqjVar, Integer.valueOf(((ekoe) ekgbVarW).c));
                        return conversationIdType;
                    }
                }
                ekrgVar = k;
                ekrw ekrwVarH2 = ekrgVar.h();
                ekrzVar = eksq.a;
                ekrwVarH2.X(ekrzVar, "BugleRcs");
                ((ekrd) ((ekrd) ekrwVarH2).h("com/google/android/apps/messaging/shared/rcs/RcsUtilsImpl", "getOrCreateGroupConversationId", 539, "RcsUtilsImpl.java")).t("Retrieved no group conversation id using threadId %s", cnqjVar);
                if (j2 != -1) {
                    ConversationIdType conversationIdTypeQ = ((bakt) this.z.b()).q(j2);
                    if (!conversationIdTypeQ.b()) {
                        ekrw ekrwVarE = ekrgVar.e();
                        ekrwVarE.X(ekrzVar, "BugleRcs");
                        ((ekrd) ((ekrd) ekrwVarE).h("com/google/android/apps/messaging/shared/rcs/RcsUtilsImpl", "getOrCreateGroupConversationId", 546, "RcsUtilsImpl.java")).s("Resolved group conversation id using chatSessionId: %s", j2);
                        return conversationIdTypeQ;
                    }
                }
                if (groupInfo != null || groupInfo.b.isEmpty()) {
                    ekrw ekrwVarJ = ekrgVar.j();
                    ekrwVarJ.X(ekrzVar, "BugleRcs");
                    ((ekrd) ((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/shared/rcs/RcsUtilsImpl", "getOrCreateGroupConversationId", 553, "RcsUtilsImpl.java")).q("GroupInfo is empty.");
                    return barn.a;
                }
                String str = groupInfo.a;
                List<UserInfo> list = groupInfo.b;
                ArrayList arrayList = new ArrayList(list.size());
                for (UserInfo userInfo : list) {
                    String str2 = userInfo.a;
                    if (!userInfo.d) {
                        arrayList.add(bbbd.b(str2));
                    }
                }
                Optional optionalOr = optional2.or(new Supplier() { // from class: chxd
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Supplier
                    public final Object get() {
                        chxl chxlVar = this.a;
                        Stream map = Collection.EL.stream(((dggw) chxlVar.h.b()).o()).map(new Function() { // from class: chwr
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj) {
                                return ((dggk) obj).a;
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        });
                        final asqx asqxVar = (asqx) chxlVar.i.b();
                        asqxVar.getClass();
                        return map.map(new Function() { // from class: chxb
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj) {
                                return asqxVar.c((String) obj);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        }).findFirst();
                    }
                });
                final baqz baqzVarZ = bara.z();
                baqzVarZ.x(cnqjVar);
                baqzVarZ.p(arrayList);
                baqzVarZ.i(optionalOr);
                baqzVarZ.m(i);
                baqzVarZ.s(j2);
                Optional optionalOfNullable = Optional.ofNullable(str);
                bake bakeVar = (bake) baqzVarZ;
                bakeVar.b = optionalOfNullable;
                baqzVarZ.k(z);
                baqzVarZ.t(i2);
                baqzVarZ.l(true);
                bakeVar.c = Optional.ofNullable(groupInfo.c);
                bakeVar.d = Optional.ofNullable(groupInfo.d);
                baqzVarZ.r(optionalOr.map(new Function() { // from class: chxe
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return ((aubq) obj).d;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                }));
                Optional map = optionalOr.map(new Function() { // from class: chxe
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return ((aubq) obj).d;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                final dggl dgglVar = (dggl) this.g.b();
                dgglVar.getClass();
                Optional map2 = map.map(new Function() { // from class: chxf
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return dgglVar.a((String) obj);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                final dghj dghjVar = (dghj) this.Q.b();
                dghjVar.getClass();
                Optional map3 = map2.flatMap(new Function() { // from class: chxg
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return dghjVar.i((dggk) obj);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                }).map(new Function() { // from class: chxh
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return Integer.valueOf(((dggr) obj).a);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                final bbdl bbdlVar = (bbdl) this.c.b();
                bbdlVar.getClass();
                baqzVarZ.u(((axcy) map3.map(new Function() { // from class: chxi
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return bbdlVar.f(((Integer) obj).intValue());
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                }).orElseGet(new Supplier() { // from class: chxj
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Supplier
                    public final Object get() {
                        return ((bbdl) this.a.c.b()).d();
                    }
                })).f());
                if (this.S.a()) {
                    optional.ifPresent(new Consumer() { // from class: chxk
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Consumer
                        /* renamed from: accept */
                        public final void z(Object obj) {
                            baqzVarZ.j((awjl) obj);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    });
                }
                if (this.U.a()) {
                    optional3.ifPresent(new Consumer() { // from class: chws
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Consumer
                        /* renamed from: accept */
                        public final void z(Object obj) {
                            ((bake) baqzVarZ).e = Optional.of((Uri) obj);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    });
                }
                return ((bakt) this.z.b()).j(baqzVarZ.y()).a();
            }
            j2 = -1;
        }
        z2 = true;
        ejwl.a(z2);
        if (cnqjVar.c()) {
        }
        ekrgVar = k;
        ekrw ekrwVarH22 = ekrgVar.h();
        ekrzVar = eksq.a;
        ekrwVarH22.X(ekrzVar, "BugleRcs");
        ((ekrd) ((ekrd) ekrwVarH22).h("com/google/android/apps/messaging/shared/rcs/RcsUtilsImpl", "getOrCreateGroupConversationId", 539, "RcsUtilsImpl.java")).t("Retrieved no group conversation id using threadId %s", cnqjVar);
        if (j2 != -1) {
        }
        if (groupInfo != null) {
        }
        ekrw ekrwVarJ2 = ekrgVar.j();
        ekrwVarJ2.X(ekrzVar, "BugleRcs");
        ((ekrd) ((ekrd) ekrwVarJ2).h("com/google/android/apps/messaging/shared/rcs/RcsUtilsImpl", "getOrCreateGroupConversationId", 553, "RcsUtilsImpl.java")).q("GroupInfo is empty.");
        return barn.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chwq
    public final void F(Bundle bundle) {
        Intent intent = new Intent(RcsIntents.ACTION_PROVISIONING_EVENT);
        intent.putExtra("com.google.android.ims.provisioning.engine.provisioning_event_code_key", 100);
        intent.putExtra("com.google.android.ims.provisioning.engine.provisioning_event_bundle_key", bundle);
        String string = bundle.toString();
        ekrw ekrwVarE = k.e();
        ekrwVarE.X(eksq.a, "BugleRcs");
        ((ekrd) ((ekrd) ekrwVarE).h("com/google/android/apps/messaging/shared/rcs/RcsUtilsImpl", "broadcastProvisioningEvent", 1502, "RcsUtilsImpl.java")).D("Sending ProvisioningEvent %s, %s", dgic.b(100), cqcv.b(string));
        Context context = this.n;
        intent.putExtra("pending_intent", PendingIntent.getBroadcast(context, 0, intent, 201326592));
        dhka.c(context, intent);
        context.sendBroadcast(intent);
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // defpackage.chwq
    public final boolean G(MessageCoreData messageCoreData, int i, int i2, long j) {
        int i3;
        Uri uri;
        eieu eieuVarK;
        final MessageCoreData messageCoreData2 = messageCoreData;
        int i4 = i != 0 ? 1 : i;
        Uri uriN = N(messageCoreData2, i4, j);
        final ArrayList arrayList = new ArrayList();
        if (messageCoreData2.ah().isEmpty()) {
            ekrw ekrwVarJ = k.j();
            ekrwVarJ.X(eksq.a, "BugleRcs");
            ekrd ekrdVar = (ekrd) ekrwVarJ;
            ekrdVar.X(cqnc.f, messageCoreData2.F());
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/rcs/RcsUtilsImpl", "prepareRcsMessageFallback", 1315, "RcsUtilsImpl.java")).q("Message fallback initiated but senderSendDestination is empty. RCS message will not be revoked.");
        }
        final String strA = cdyv.a(messageCoreData2.ac());
        if (i4 == 1 && strA != null) {
            final baxw baxwVar = (baxw) this.R.b();
            ((dqsn) baxwVar.c.b()).d("MessageCaptionOperations#performImageCaptionFallback", new Runnable() { // from class: baxu
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    baxw baxwVar2 = baxwVar;
                    fcsu fcsuVar = baxwVar2.a;
                    MessageCoreData messageCoreData3 = messageCoreData2;
                    final MessageIdType messageIdTypeC = messageCoreData3.C();
                    MessagePartData messagePartDataI = ((bahv) fcsuVar.b()).i(strA);
                    messageCoreData3.aM(messagePartDataI);
                    messagePartDataI.aO(messageIdTypeC);
                    ((bauh) baxwVar2.b.b()).b(messagePartDataI, messageCoreData3.A());
                    String[] strArr = MessagesTable.a;
                    brdu brduVar = new brdu();
                    brduVar.p(null);
                    brduVar.e(messageCoreData3.C());
                    messageCoreData3.bs(null);
                    String[] strArr2 = bqbb.a;
                    bqat bqatVar = new bqat();
                    bqatVar.f("performImageCaptionFallback");
                    bqatVar.b = new bqaz((bqba) new Function() { // from class: baxv
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            bqba bqbaVar = (bqba) obj;
                            bqbaVar.getClass();
                            bqbaVar.ap(new dqpj("message_captions.message_id", 1, Long.valueOf(bary.a(messageIdTypeC))));
                            return bqbaVar;
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    }.apply(new bqba()));
                    bqatVar.d();
                }
            });
        }
        if (i4 == 1) {
            fcsu fcsuVar = this.E;
            cmop cmopVar = ((ayqs) fcsuVar.b()).b;
            ArrayList<MessagePartCoreData> arrayList2 = ((MessageData) messageCoreData2).i;
            i3 = i4;
            long jBJ = 0;
            for (MessagePartCoreData messagePartCoreData : arrayList2) {
                fcsu fcsuVar2 = fcsuVar;
                Context context = cmopVar.d;
                jBJ += messagePartCoreData.bJ();
                fcsuVar = fcsuVar2;
            }
            fcsu fcsuVar3 = fcsuVar;
            if (new cmmm(jBJ, cmopVar.b.a(i2).b()).c()) {
                ayqs ayqsVar = (ayqs) fcsuVar3.b();
                Iterator it = arrayList2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((MessagePartCoreData) it.next()).aY()) {
                            break;
                        }
                    } else {
                        cmop cmopVar2 = ayqsVar.b;
                        Iterator it2 = arrayList2.iterator();
                        uri = uriN;
                        long jN = 0;
                        while (it2.hasNext()) {
                            jN += ((MessagePartCoreData) it2.next()).n();
                        }
                        if (!new cmmm(jN, cmopVar2.b.a(i2).b()).c()) {
                            ayqs ayqsVar2 = (ayqs) fcsuVar3.b();
                            ArrayList arrayList3 = new ArrayList();
                            for (MessagePartCoreData messagePartCoreData2 : arrayList2) {
                                if (!((Boolean) cgwx.a.e()).booleanValue() || !messagePartCoreData2.bi()) {
                                    messagePartCoreData2.aH(ayqsVar2.c.a(i2, false));
                                    messagePartCoreData2.aB(bxlf.d(null, ayqsVar2.a));
                                    arrayList3.add(messagePartCoreData2);
                                }
                            }
                            messageCoreData2 = messageCoreData;
                            ayqsVar2.e.d(messageCoreData2, messageCoreData.u(), ayqsVar2.d.f().toEpochMilli(), arrayList3);
                            ArrayList arrayList4 = new ArrayList();
                            ayqs.a(arrayList3, arrayList4);
                            arrayList.addAll(ekgb.n(arrayList4));
                        }
                    }
                }
                ekrw ekrwVarG = k.g();
                ekrwVarG.X(eksq.a, "BugleRcs");
                ((ekrd) ((ekrd) ekrwVarG).h("com/google/android/apps/messaging/shared/rcs/RcsUtilsImpl", "prepareRcsMessageFallback", 1326, "RcsUtilsImpl.java")).q("Cannot resize message for MMS fallback");
                return false;
            }
            messageCoreData2 = messageCoreData;
        } else {
            i3 = i4;
        }
        uri = uriN;
        if (arrayList.isEmpty()) {
            baxe baxeVar = (baxe) this.A.b();
            eieuVarK = eiiy.k("MessageDatabaseOperations#markMessageForResending");
            try {
                ConversationIdType conversationIdTypeA = messageCoreData2.A();
                MessageIdType messageIdTypeC = messageCoreData2.C();
                brdu brduVarC = baxe.C(messageIdTypeC, i3, j, uri);
                brduVarC.U(4);
                brduVarC.G(j);
                baxeVar.T(brduVarC.b(), conversationIdTypeA, messageIdTypeC);
                eieuVarK.close();
                return true;
            } finally {
            }
        } else {
            baxe baxeVar2 = (baxe) this.A.b();
            ConversationIdType conversationIdTypeA2 = messageCoreData2.A();
            MessageIdType messageIdTypeC2 = messageCoreData2.C();
            eieuVarK = eiiy.k("MessageDatabaseOperations#markMessageForResizeResending");
            try {
                brdu brduVarC2 = baxe.C(messageIdTypeC2, 1, j, null);
                brduVarC2.U(10);
                brduVarC2.G(j);
                baxeVar2.T(brduVarC2.b(), conversationIdTypeA2, messageIdTypeC2);
                eieuVarK.close();
                ((dqsn) this.G.b()).g(new dqsm() { // from class: chwx
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.dqsm
                    public final eieu a() {
                        return eiiy.k("RUI::attachmentsChanged::runAfterCommit");
                    }
                }, null, new Runnable() { // from class: chwy
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        chxl chxlVar = this.a;
                        ((bxna) chxlVar.b.b()).c(arrayList, ((ajsn) chxlVar.j.b()).a(messageCoreData2.A(), null, false));
                    }
                });
                return true;
            } finally {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chwq
    public final void H(MessageCoreData messageCoreData, int i, long j) {
        if (i != 0) {
            i = 1;
        }
        ejwl.a(true);
        baxe baxeVar = (baxe) this.A.b();
        Uri uriN = N(messageCoreData, i, j);
        eieu eieuVarK = eiiy.k("MessageDatabaseOperations#markMessageAsResent");
        try {
            ConversationIdType conversationIdTypeA = messageCoreData.A();
            MessageIdType messageIdTypeC = messageCoreData.C();
            brdu brduVarC = baxe.C(messageIdTypeC, i, j, uriN);
            brduVarC.U(1);
            baxeVar.T(brduVarC.b(), conversationIdTypeA, messageIdTypeC);
            eieuVarK.close();
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chwq
    public final int I() {
        ekrg ekrgVar = k;
        ekrw ekrwVarE = ekrgVar.e();
        ekrz ekrzVar = eksq.a;
        ekrwVarE.X(ekrzVar, "BugleRcs");
        ((ekrd) ((ekrd) ekrwVarE).h("com/google/android/apps/messaging/shared/rcs/RcsUtilsImpl", "getRcsMessageTransportTech", 1520, "RcsUtilsImpl.java")).q("Getting the IM tech from RcsConfigurationProvider");
        Optional optionalL = ((dggz) this.f.b()).l();
        if (optionalL.isEmpty()) {
            ekrw ekrwVarJ = ekrgVar.j();
            ekrwVarJ.X(ekrzVar, "BugleRcs");
            ((ekrd) ((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/shared/rcs/RcsUtilsImpl", "getRcsMessageTransportTech", 1524, "RcsUtilsImpl.java")).q("Unable to retrieve the RCS Config from RcsConfigurationProvider for getting the IM tech.");
        }
        if (optionalL.isEmpty()) {
            return 1;
        }
        int i = ((dgiq) optionalL.get()).o().mMessageTech;
        if (i == 0) {
            return 2;
        }
        return i == 1 ? 3 : 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final chwp J(ConversationIdType conversationIdType) {
        return !A(conversationIdType) ? chwp.NONE : chwp.MANUAL;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Type inference failed for: r4v12, types: [alqm, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v8, types: [alqm, java.lang.Object] */
    public final String K(Optional optional) {
        Optional optionalOf = Optional.of(((alrj) this.e.b()).h((alqm) optional.get(), (String) ((alqm) optional.get()).c().orElse("")));
        cczv cczvVar = alvx.a;
        return ejwk.b(((Boolean) new alvi().get()).booleanValue() ? ((aubq) optionalOf.get().e().get()).d : optionalOf.get().n());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ccyz
    public final void a() {
        r();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cfsd
    public final void c(String str) {
        ekrg ekrgVar = k;
        ekrw ekrwVarE = ekrgVar.e();
        ekrz ekrzVar = eksq.a;
        ekrwVarE.X(ekrzVar, "BugleRcs");
        ((ekrd) ((ekrd) ekrwVarE).h("com/google/android/apps/messaging/shared/rcs/RcsUtilsImpl", "onRegistrationIdReceived", 1426, "RcsUtilsImpl.java")).t("Tachyon Anonymous Device ID received: %s", str);
        ekrw ekrwVarE2 = ekrgVar.e();
        ekrwVarE2.X(ekrzVar, "BugleRcs");
        ((ekrd) ((ekrd) ekrwVarE2).h("com/google/android/apps/messaging/shared/rcs/RcsUtilsImpl", "broadcastTachyonAnonymousDeviceId", 453, "RcsUtilsImpl.java")).t("Send Tachyon Anonymous Device ID to RCS process: %s", str);
        Intent intent = new Intent(RcsIntents.ACTION_TACHYON_ANONYMOUS_DEVICE_ID);
        Context context = this.n;
        dhka.c(context, intent);
        dhff.c(context, intent);
        intent.putExtra(RcsIntents.EXTRA_TACHYON_ANONYMOUS_DEVICE_ID, str);
        context.sendBroadcast(intent);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chwq
    public final int d() {
        int iD = ((crqv) this.p.b()).d(this.n.getString(R.string.rcs_default_sharing_method_key), -1);
        int iM = M(iD);
        if (iD != -1) {
            ekrw ekrwVarE = k.e();
            ekrwVarE.X(eksq.a, "BugleRcs");
            ((ekrd) ((ekrd) ekrwVarE).h("com/google/android/apps/messaging/shared/rcs/RcsUtilsImpl", "getDefaultSharingMethod", 877, "RcsUtilsImpl.java")).r("obtained sharingMethod from buglePrefs: %d", iM);
            return iM;
        }
        if (((chza) ((cqbm) this.C.b()).a()).d() == enwr.AVAILABLE) {
            iD = ((RcsProfileService) this.s.b()).getDefaultSharingMethod();
            ekrw ekrwVarE2 = k.e();
            ekrwVarE2.X(eksq.a, "BugleRcs");
            ((ekrd) ((ekrd) ekrwVarE2).h("com/google/android/apps/messaging/shared/rcs/RcsUtilsImpl", "getDefaultSharingMethod", 885, "RcsUtilsImpl.java")).r("obtained sharingMethod from profileService: %d", iD);
        }
        return M(iD);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chwq
    public final int e(Optional optional) {
        if (optional.isEmpty()) {
            ekrw ekrwVarJ = k.j();
            ekrwVarJ.X(eksq.a, "BugleRcs");
            ((ekrd) ((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/shared/rcs/RcsUtilsImpl", "getRcsConversationParticipantLimit", 832, "RcsUtilsImpl.java")).q("#getRcsConversationParticipantLimit: selfChatEndpoint is empty");
        }
        return ((Integer) optional.map(new Function() { // from class: chww
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                chxl chxlVar = this.a;
                Optional optionalJ = ((dggz) chxlVar.f.b()).j(((dggl) chxlVar.g.b()).a(((aubq) obj).d));
                int iD = cqej.d(optionalJ);
                if (iD == 0) {
                    iD = Alert.DURATION_SHOW_INDEFINITELY;
                }
                return Integer.valueOf(iD);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).orElse(Integer.valueOf(Alert.DURATION_SHOW_INDEFINITELY))).intValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chwq
    public final ln f(MessageCoreData messageCoreData) {
        ln lnVar = new ln();
        Iterator it = messageCoreData.M().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            MessagePartCoreData messagePartCoreData = (MessagePartCoreData) it.next();
            if (messagePartCoreData.bd()) {
                lnVar.a.clear();
                lt ltVar = new lt();
                String strAb = messagePartCoreData.ab();
                String strR = messagePartCoreData.R();
                if (strAb != null) {
                    ltVar.i(strAb.getBytes(StandardCharsets.UTF_8));
                }
                if (strR != null) {
                    ltVar.h(strR.getBytes(StandardCharsets.UTF_8));
                }
                ltVar.k("attachment".getBytes(StandardCharsets.UTF_8));
                ltVar.d(106);
                lnVar.d(ltVar);
            } else {
                if (!messagePartCoreData.aX()) {
                    lt ltVar2 = new lt();
                    String strAs = messageCoreData.as();
                    ltVar2.i(strAs != null ? strAs.getBytes() : null);
                    ltVar2.h("text/plain".getBytes());
                    ltVar2.k("body".getBytes());
                    lnVar.d(ltVar2);
                } else if (messagePartCoreData.bo()) {
                    lt ltVar3 = new lt();
                    String strAA = messageCoreData.aA();
                    ltVar3.i(strAA != null ? strAA.getBytes() : null);
                    ltVar3.h("text/plain".getBytes());
                    ltVar3.k("body".getBytes());
                    lnVar.d(ltVar3);
                }
            }
        }
        if (this.T.a() && messageCoreData.cX() && messageCoreData.c() == 1 && ((MessagePartCoreData) messageCoreData.M().get(0)).bj()) {
            String strA = cdyv.a(messageCoreData.ac());
            if (!TextUtils.isEmpty(strA)) {
                lt ltVar4 = new lt();
                ltVar4.i(strA.getBytes());
                ltVar4.h("text/plain".getBytes());
                ltVar4.k("body".getBytes());
                lnVar.d(ltVar4);
            }
        }
        return lnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chwq
    public final axcy g() {
        return ((bbdl) this.c.b()).f(((aqsk) this.w.b()).a() ? L() : ((chvg) this.K.b()).a(chvn.p));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ccyz
    public final boolean gd() {
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chwq
    public final chwp h() {
        return !Q() ? chwp.NONE : chwp.MANUAL;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chwq
    public final chwp i(basd basdVar) {
        ConversationIdType conversationIdTypeA = barn.a;
        MessageCoreData messageCoreDataX = ((baxe) this.A.b()).x(basdVar);
        if (messageCoreDataX != null) {
            conversationIdTypeA = messageCoreDataX.A();
        }
        return conversationIdTypeA.b() ? !Q() ? chwp.NONE : chwp.MANUAL : J(conversationIdTypeA);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chwq
    @Deprecated
    public final cmtz j(long j, String str, String str2, Integer num) {
        return k(cnqj.b(j), str, str2, num);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chwq
    public final cmtz k(cnqj cnqjVar, String str, String str2, Integer num) {
        String strK;
        String str3;
        String strB;
        String strA;
        cqaz.h();
        if (str != null && ((chwl) this.O.b()).f(str)) {
            String strB2 = ejwk.b(((csrx) this.u.b()).c(str));
            int length = strB2.length();
            int i = length - 15;
            int i2 = length - 16;
            int iLastIndexOf = strB2.lastIndexOf(31, i2);
            int iLastIndexOf2 = strB2.lastIndexOf(31, iLastIndexOf - 1);
            if (iLastIndexOf == -1) {
                iLastIndexOf = strB2.lastIndexOf(45, i2);
                iLastIndexOf2 = strB2.lastIndexOf(45, iLastIndexOf - 1);
            }
            return cmtz.a(cnqjVar, S(str2), URLDecoder.decode(strB2.substring(0, iLastIndexOf2)), strB2.substring(iLastIndexOf2 + 1, iLastIndexOf), strB2.substring(iLastIndexOf + 1, i));
        }
        if (str != null) {
            fcsu fcsuVar = this.O;
            if (((chwl) fcsuVar.b()).e(str)) {
                List listS = S(str2);
                cmtu cmtuVarA = ((chwl) fcsuVar.b()).a(str);
                if (cmtuVarA != null) {
                    strB = cmtuVarA.b;
                    if (TextUtils.isEmpty(strB)) {
                        strB = ((chvg) this.K.b()).b();
                    }
                    strA = cmtuVarA.c;
                    if (TextUtils.isEmpty(strA)) {
                        strA = bajp.a();
                    }
                    str3 = cmtuVarA.a;
                } else {
                    String strC = ((csrx) this.u.b()).c(str);
                    cqaz.c(String.format(Locale.US, "The RBM bot thread data in Telephony is invalid: encoded = %s, decoded = %s", cqcv.b(str), cqcv.b(strC)));
                    Iterator it = listS.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            strK = null;
                            break;
                        }
                        alqm alqmVar = (alqm) it.next();
                        if (alqmVar.t()) {
                            cczv cczvVar = alvx.a;
                            strK = alqmVar.k(((Boolean) new alvr().get()).booleanValue());
                            break;
                        }
                    }
                    if (strK != null) {
                        str = strK;
                    } else if (true != TextUtils.isEmpty(strC)) {
                        str = strC;
                    }
                    str3 = str;
                    strB = ((chvg) this.K.b()).b();
                    strA = bajp.a();
                }
                cmtu cmtuVar = new cmtu(str3, strB, strA);
                str3.getClass();
                return cmtz.b(cnqjVar, Collections.singletonList(((alrj) this.e.b()).n(str3)), cmtuVar);
            }
        }
        return ((cmqj) this.D.b()).v(cnqjVar, str2, num);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chwq
    @Deprecated
    public final Optional l() {
        if (!((aqsk) this.w.b()).a()) {
            return P().filter(new Predicate() { // from class: chwz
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
                    return ((alqm) obj).e().isPresent();
                }
            }).map(new Function() { // from class: chxa
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    alqm alqmVar = (alqm) obj;
                    chxl chxlVar = this.a;
                    return ((alrj) chxlVar.e.b()).h(alqmVar, chxlVar.K(Optional.of(alqmVar)));
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
        }
        int iL = L();
        if (iL < 0) {
            return Optional.empty();
        }
        Optional optionalOfNullable = Optional.ofNullable(((chtk) this.x.b()).a(iL));
        final alrj alrjVar = (alrj) this.e.b();
        alrjVar.getClass();
        return optionalOfNullable.map(new Function() { // from class: chxc
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return alrjVar.b((aubq) obj);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chwq
    public final synchronized Optional m() {
        return Optional.ofNullable(((crqv) this.p.b()).s());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chwq
    public final String n(String str, String str2) {
        String strC = ((cejp) this.L.b()).c();
        String str3 = (str != null ? URLEncoder.encode(str) : "") + "\u001f" + strC + "\u001f" + str2 + "@rcs.google.com";
        ekrw ekrwVarG = k.g();
        ekrwVarG.X(eksq.a, "BugleRcs");
        ((ekrd) ((ekrd) ekrwVarG).h("com/google/android/apps/messaging/shared/rcs/RcsUtilsImpl", "buildGroupBackupContactNameHelper", 912, "RcsUtilsImpl.java")).t("Created group backup contact name %s", cqcv.b(str3));
        return ((csrx) this.u.b()).d(str3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0056 A[Catch: all -> 0x00b5, TryCatch #0 {all -> 0x00b5, blocks: (B:3:0x0009, B:6:0x001b, B:8:0x0021, B:9:0x0047, B:11:0x0051, B:12:0x0056, B:14:0x0062, B:15:0x006f, B:21:0x009e, B:18:0x0097), top: B:27:0x0009 }] */
    @Override // defpackage.chwq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String o(ConversationIdType conversationIdType) {
        dzub dzubVarD = this.N.d();
        try {
            cczi ccziVar = avos.a;
            String strAe = "";
            if (((Boolean) ccziVar.e()).booleanValue()) {
                bojh bojhVarB = botm.b(conversationIdType);
                if (bojhVarB == null) {
                    ekrw ekrwVarI = k.i();
                    ekrwVarI.X(eksq.a, "BugleRcs");
                    ekrd ekrdVar = (ekrd) ekrwVarI;
                    ekrdVar.X(cqnc.s, conversationIdType);
                    ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/rcs/RcsUtilsImpl", "getContributionIdFromConversationIdInternal", 948, "RcsUtilsImpl.java")).q("Conversation was not found");
                } else if (!TextUtils.isEmpty(bojhVarB.ae())) {
                    strAe = bojhVarB.ae();
                }
            } else {
                if (((Boolean) ccziVar.e()).booleanValue()) {
                    ((ains) this.m.b()).c("Bugle.RcsMigration.ContributionIdFromTelephony");
                }
                cnqj cnqjVarA = ((bxjh) this.B.b()).a(conversationIdType);
                String strI = ((bakt) this.z.b()).I(conversationIdType);
                MessageCoreData messageCoreDataO = ((baxe) this.A.b()).o(conversationIdType);
                Uri uriU = messageCoreDataO == null ? null : messageCoreDataO.u();
                if (uriU != null) {
                    strAe = k(cnqjVarA, strI, uriU.toString(), null).e;
                }
            }
            return strAe;
        } finally {
            this.N.f(dzubVarD, new dzfh("RCS.GetContributionId"), null, dzua.SUCCESS);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chwq
    public final String p() {
        return "empty";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chwq
    @Deprecated
    public final String q() {
        aubq aubqVarA;
        cqaz.h();
        if (((aqsk) this.w.b()).a()) {
            int iL = L();
            return (iL >= 0 && (aubqVarA = ((chtk) this.x.b()).a(iL)) != null) ? aubqVarA.d : "";
        }
        Optional optionalP = P();
        return (optionalP.isEmpty() || ((alqm) optionalP.get()).e().isEmpty()) ? "" : K(optionalP);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chwq
    public final void r() {
        Bundle bundle = new Bundle();
        String strF = ((crqv) this.p.b()).f(this.n.getString(R.string.rcs_acs_url_override_key), null);
        bundle.putBoolean("com.google.android.ims.provisioning.engine.bugle_default_sms_app", ((crmx) this.v.b()).G());
        bundle.putLong("com.google.android.ims.provisioning.engine.bugle_version", cswl.a(r1).b);
        bundle.putBoolean("com.google.android.ims.provisioning.engine.bugle_has_required_permission", ((crma) this.o.b()).j());
        bundle.putBoolean("com.google.android.ims.provisioning.engine.bugle_enabled_rcs_from_preference", ((cjzq) this.P.b()).o());
        if (strF != null) {
            bundle.putString("com.google.android.ims.provisioning.engine.bugle_overridden_acs_url", strF);
        }
        F(bundle);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chwq
    public final void s() {
        Intent intent = new Intent(RcsIntents.ACTION_DEBUG_OPTION_FORCE_CLIENT_TO_UNREGISTER);
        Context context = this.n;
        dhka.c(context, intent);
        dhff.c(context, intent);
        context.sendBroadcast(intent);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chwq
    public final void t() {
        Intent intent = new Intent(RcsIntents.ACTION_RCS_RECURRING_METRICS_UPLOAD);
        Context context = this.n;
        dhka.c(context, intent);
        dhff.c(context, intent);
        context.sendBroadcast(intent);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chwq
    public final void u(ewfq ewfqVar) {
        Intent intent = new Intent(RcsIntents.ACTION_RCS_SELF_SERVICE_MESSAGE);
        Context context = this.n;
        dhka.c(context, intent);
        dhff.c(context, intent);
        intent.putExtra(RcsIntents.EXTRA_RCS_SELF_SERVICE_MESSAGE, ewfqVar.toByteArray());
        if (!ewfqVar.c.isEmpty()) {
            intent.putExtra(RcsIntents.EXTRA_RCS_SELF_SERVICE_MESSAGE_ID, ewfqVar.c);
        }
        context.sendBroadcast(intent);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chwq
    public final void v(long j) {
        ekrw ekrwVarG = k.g();
        ekrwVarG.X(eksq.a, "BugleRcs");
        ((ekrd) ((ekrd) ekrwVarG).h("com/google/android/apps/messaging/shared/rcs/RcsUtilsImpl", "deleteFileTransfer", 423, "RcsUtilsImpl.java")).s("Deleting file transfer with session id: %s", j);
        cqaz.h();
        cqaz.e(j, -1L);
        try {
            ((FileTransferService) this.r.b()).deleteFileTransfer(j);
        } catch (efao e) {
            ekrw ekrwVarI = k.i();
            ekrwVarI.X(eksq.a, "BugleRcs");
            ((ekrd) ((ekrd) ((ekrd) ekrwVarI).g(e)).h("com/google/android/apps/messaging/shared/rcs/RcsUtilsImpl", "deleteFileTransfer", 432, "RcsUtilsImpl.java")).s("Exception removing file transfer with session id: %s", j);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chwq
    public final boolean w(ConversationIdType conversationIdType) {
        chwp chwpVarJ = J(conversationIdType);
        if (chwpVarJ == chwp.MANUAL) {
            return true;
        }
        ((ains) this.m.b()).e("Bugle.Fallback.Conversation.Cancelled.Reason", chwpVarJ.ordinal() != 1 ? 2 : 1);
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chwq
    public final boolean x(chwp chwpVar) {
        return chwpVar == chwp.AUTOMATIC_NOT_ROAMING || chwpVar == chwp.AUTOMATIC_ALWAYS;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chwq
    public final boolean y(Intent intent) {
        try {
            PendingIntent pendingIntent = (PendingIntent) intent.getParcelableExtra("pending_intent");
            if (pendingIntent == null) {
                ekrw ekrwVarJ = k.j();
                ekrwVarJ.X(eksq.a, "BugleRcs");
                ((ekrd) ((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/shared/rcs/RcsUtilsImpl", "isBroadcastFromAuthorizedSource", 358, "RcsUtilsImpl.java")).q("Pending intent is null. Broadcast not authorized.");
                return false;
            }
            if (((chud) this.J.b()).a(pendingIntent.getCreatorUid())) {
                return true;
            }
            ekrw ekrwVarJ2 = k.j();
            ekrwVarJ2.X(eksq.a, "BugleRcs");
            ((ekrd) ((ekrd) ekrwVarJ2).h("com/google/android/apps/messaging/shared/rcs/RcsUtilsImpl", "isBroadcastFromAuthorizedSource", 365, "RcsUtilsImpl.java")).q("Package not google signed. Broadcast not authorized.");
            return false;
        } catch (RuntimeException e) {
            ekrw ekrwVarJ3 = k.j();
            ekrwVarJ3.X(eksq.a, "BugleRcs");
            ((ekrd) ((ekrd) ((ekrd) ekrwVarJ3).g(e)).h("com/google/android/apps/messaging/shared/rcs/RcsUtilsImpl", "isBroadcastFromAuthorizedSource", (char) 352, "RcsUtilsImpl.java")).q("Unable to retrieve pending intent. Broadcast not authorized.");
            return false;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chwq
    public final boolean z() {
        return (((cqey) this.t.a()).r() || ((crny) this.q.b()).i().A()) ? false : true;
    }
}
