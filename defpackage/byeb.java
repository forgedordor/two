package defpackage;

import android.text.TextUtils;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityId;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import com.google.android.ims.rcsservice.businessinfo.BasePaymentResult;
import j$.time.Instant;
import j$.util.Collection;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class byeb implements bycz, bycx, bydc, bycw, bycv, bycy {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/datamodel/tombstones/TombstoneInserter");
    public static final long b = TimeUnit.MINUTES.toMillis(1);
    public final fcsu c;
    public final fcsu d;
    public final fcsu e;
    public final cogw f;
    public final fcsu g;
    public final axjf h;
    public final bbfn i;
    public final dqsn j;
    public final fcsu k;
    public final fcsu l;
    public final fcsu m;
    public final eosc n;
    private final fcsu o;
    private final cmuq p;
    private final ains q;
    private final bxlc r;
    private final bveg s;
    private final Optional t;
    private final fcsu u;
    private final fcsu v;
    private final fcsu w;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public byeb(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, cmuq cmuqVar, cogw cogwVar, ains ainsVar, fcsu fcsuVar5, bxlc bxlcVar, axjf axjfVar, bbfn bbfnVar, dqsn dqsnVar, bveg bvegVar, Optional optional, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8, fcsu fcsuVar9, fcsu fcsuVar10, fcsu fcsuVar11, eosc eoscVar) {
        this.c = fcsuVar;
        this.d = fcsuVar2;
        this.e = fcsuVar3;
        this.o = fcsuVar4;
        this.p = cmuqVar;
        this.f = cogwVar;
        this.q = ainsVar;
        this.g = fcsuVar5;
        this.r = bxlcVar;
        this.h = axjfVar;
        this.i = bbfnVar;
        this.j = dqsnVar;
        this.s = bvegVar;
        this.t = optional;
        this.u = fcsuVar6;
        this.k = fcsuVar7;
        this.l = fcsuVar8;
        this.m = fcsuVar9;
        this.n = eoscVar;
        this.v = fcsuVar10;
        this.w = fcsuVar11;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final MessageCoreData r(final Optional optional, final ConversationIdType conversationIdType, final axcy axcyVar, final ParticipantsTable.BindData bindData, final List list, final int i, final long j, final long j2) {
        cqaz.h();
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "Bugle");
        ekrd ekrdVar = (ekrd) ekrwVarH;
        ekrdVar.X(cqnc.s, conversationIdType);
        ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/datamodel/tombstones/TombstoneInserter", "insertTombstoneWithSelfIdentityId", 289, "TombstoneInserter.java")).r("Inserting tombstone with type: %d", i);
        return (MessageCoreData) this.j.c("TombstoneInserter#insertTombstone", new ejxr() { // from class: bydh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return this.a.m(optional, conversationIdType, axcyVar, bindData, list, i, j, j2, null);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void s(ConversationIdType conversationIdType, ParticipantsTable.BindData bindData, String str) {
        ekgb ekgbVarR;
        axcy axcyVarD = ((bbdl) this.g.b()).d();
        long jG = ((bakt) this.d.b()).g(conversationIdType);
        Optional optionalEmpty = Optional.empty();
        ParticipantsTable.BindData bindDataA = bindData != null ? bindData : axcyVarD.a();
        if (bindData != null) {
            ekgbVarR = ekgb.r(bindData);
        } else {
            int i = ekgb.d;
            ekgbVarR = ekoe.a;
        }
        l(optionalEmpty, conversationIdType, axcyVarD, bindDataA, ekgbVarR, 245, this.f.f().toEpochMilli(), jG, str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bycv
    public final eiju a(final ConversationIdType conversationIdType, final SelfIdentityId selfIdentityId) {
        return eijx.g(new Callable() { // from class: bydg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                final byeb byebVar = this.a;
                final ConversationIdType conversationIdType2 = conversationIdType;
                final SelfIdentityId selfIdentityId2 = selfIdentityId;
                return (Boolean) byebVar.j.c("TombstoneInserter#insertActiveSelfIdentityChangedTombstone", new ejxr() { // from class: bydi
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return Boolean.valueOf(byebVar.b(conversationIdType2, selfIdentityId2));
                    }
                });
            }
        }, this.n);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bycv
    public final boolean b(ConversationIdType conversationIdType, SelfIdentityId selfIdentityId) {
        MessageCoreData messageCoreDataP = ((baxe) this.e.b()).p(conversationIdType);
        if (messageCoreDataP != null && messageCoreDataP.k() == 259) {
            int iA = ((cdww) this.l.b()).a(messageCoreDataP.C());
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "Bugle");
            ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/datamodel/tombstones/TombstoneInserter", "insertActiveSelfIdentityChangedTombstoneSyncrhonously", 1464, "TombstoneInserter.java")).r("Deleted %s active self identity tombstones", iA);
        }
        axcy axcyVarE = ((bbdl) this.g.b()).e(selfIdentityId);
        if (axcyVarE == null) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "Bugle");
            ((ekrd) ((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/shared/datamodel/tombstones/TombstoneInserter", "insertActiveSelfIdentityChangedTombstoneSyncrhonously", 1488, "TombstoneInserter.java")).t("Skipped inserting self identity changed tombstone, no subscription for %s", selfIdentityId);
            return false;
        }
        Optional optionalOf = Optional.of(selfIdentityId);
        ParticipantsTable.BindData bindDataA = axcyVarE.a();
        int i = ekgb.d;
        MessageCoreData messageCoreDataR = r(optionalOf, conversationIdType, axcyVarE, bindDataA, ekoe.a, 259, this.f.f().toEpochMilli(), ((bakt) this.d.b()).g(conversationIdType));
        if (messageCoreDataR != null) {
            ekrw ekrwVarH2 = a.h();
            ekrwVarH2.X(eksq.a, "Bugle");
            ((ekrd) ((ekrd) ekrwVarH2).h("com/google/android/apps/messaging/shared/datamodel/tombstones/TombstoneInserter", "insertActiveSelfIdentityChangedTombstoneSyncrhonously", 1481, "TombstoneInserter.java")).t("Inserted active self identity tombstone %s", messageCoreDataR.C());
            return true;
        }
        ekrw ekrwVarJ2 = a.j();
        ekrwVarJ2.X(eksq.a, "Bugle");
        ((ekrd) ((ekrd) ekrwVarJ2).h("com/google/android/apps/messaging/shared/datamodel/tombstones/TombstoneInserter", "insertActiveSelfIdentityChangedTombstoneSyncrhonously", 1485, "TombstoneInserter.java")).q("Failed to insert active self identity tombstone");
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bycw
    public final void c(final ConversationIdType conversationIdType, crwi crwiVar, boolean z) {
        int i;
        final axcy axcyVarD = ((bbdl) this.g.b()).d();
        final long jG = ((bakt) this.d.b()).g(conversationIdType);
        switch (crwiVar.ordinal()) {
            case 1:
                if (true == z) {
                    i = 256;
                    break;
                } else {
                    i = 270;
                    break;
                }
            case 2:
                i = 258;
                break;
            case 3:
                if (true == z) {
                    i = 255;
                    break;
                } else {
                    i = 269;
                    break;
                }
            case 4:
                i = 257;
                break;
            case 5:
                i = 262;
                break;
            case 6:
                i = 263;
                break;
            default:
                i = 0;
                break;
        }
        final int i2 = i;
        if (i2 == 0) {
            return;
        }
        final Optional optionalEmpty = Optional.empty();
        final ParticipantsTable.BindData bindDataA = axcyVarD.a();
        final long epochMilli = this.f.f().toEpochMilli();
        ecem.b();
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "Bugle");
        ekrd ekrdVar = (ekrd) ekrwVarH;
        ekrdVar.X(cqnc.s, conversationIdType);
        ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/datamodel/tombstones/TombstoneInserter", "insertOrUpdateSubscriptionTombstoneInternal", 330, "TombstoneInserter.java")).r("Inserting tombstone with type: %d", i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bycx
    public final void d(ConversationIdType conversationIdType, ParticipantsTable.BindData bindData, String str) {
        s(conversationIdType, bindData, str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bycx
    public final void e(ConversationIdType conversationIdType, String str) {
        s(conversationIdType, null, str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bycy
    public final void f(ConversationIdType conversationIdType, boolean z, ekgb ekgbVar, Instant instant, aoer aoerVar) {
        int i = i(true, conversationIdType, z, Collection.EL.stream(ekgbVar).anyMatch(new Predicate() { // from class: bydl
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
                ekrg ekrgVar = byeb.a;
                return ((ResolvedRecipient) obj).g().z();
            }
        }), ekgbVar.size(), aoerVar != null ? aoerVar.b() : -1);
        ejwl.l(i != 0);
        p(Optional.ofNullable(aoerVar), conversationIdType, (List) Collection.EL.stream(ekgbVar).map(new Function() { // from class: bydm
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                ekrg ekrgVar = byeb.a;
                return ((anug) ((ResolvedRecipient) obj)).n();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).collect(ekcv.a), i, instant.toEpochMilli());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bycz
    public final void g(final ConversationIdType conversationIdType, final String str) {
        final axcy axcyVarD = ((bbdl) this.g.b()).d();
        this.j.d("TombstoneInserter#insertLocalGroupRenameTombstone", new Runnable() { // from class: byde
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                axcy axcyVar = axcyVarD;
                Optional optionalEmpty = Optional.empty();
                ParticipantsTable.BindData bindDataA = axcyVar.a();
                int i = ekgb.d;
                ekgb ekgbVar = ekoe.a;
                byeb byebVar = this.a;
                byebVar.l(optionalEmpty, conversationIdType, axcyVar, bindDataA, ekgbVar, 211, byebVar.f.f().toEpochMilli(), -1L, str);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bydc
    public final eiju h(final ConversationIdType conversationIdType, final SelfIdentityId selfIdentityId, final Optional optional) {
        return eijx.g(new Callable() { // from class: bydz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                final byeb byebVar = this.a;
                final ConversationIdType conversationIdType2 = conversationIdType;
                final SelfIdentityId selfIdentityId2 = selfIdentityId;
                final Optional optional2 = optional;
                byebVar.j.d("TombstoneInserter#onRbmSimChange", new Runnable() { // from class: bydj
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        byeb byebVar2 = byebVar;
                        baxe baxeVar = (baxe) byebVar2.e.b();
                        ConversationIdType conversationIdType3 = conversationIdType2;
                        MessageCoreData messageCoreDataP = baxeVar.p(conversationIdType3);
                        if (messageCoreDataP != null && messageCoreDataP.dj()) {
                            ((cdww) byebVar2.l.b()).a(messageCoreDataP.C());
                        }
                        SelfIdentityId selfIdentityId3 = selfIdentityId2;
                        fcsu fcsuVar = byebVar2.d;
                        List listK = ((bakt) fcsuVar.b()).K(conversationIdType3);
                        long jG = ((bakt) fcsuVar.b()).g(conversationIdType3);
                        axcy axcyVarC = ((bbdl) byebVar2.g.b()).c(selfIdentityId3);
                        if (axcyVarC == null) {
                            return;
                        }
                        byebVar2.l(optional2, conversationIdType3, axcyVarC, axcyVarC.a(), listK, 240, byebVar2.f.f().toEpochMilli(), jG, String.format(Locale.ENGLISH, "%d (%s) ", Integer.valueOf(axcyVarC.c()), axcyVarC.g()));
                    }
                });
                return null;
            }
        }, this.n);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a6 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int i(boolean z, ConversationIdType conversationIdType, boolean z2, boolean z3, int i, int i2) {
        int i3;
        cqaz.h();
        int i4 = 1;
        if (z) {
            if (!z2) {
                if (i > 1) {
                    return this.p.d(i2) ? 204 : 205;
                }
                return 206;
            }
            if (i > 1) {
                return BasePaymentResult.ERROR_BOT_DOMAIN_NOT_WHITELISTED;
            }
            bajf bajfVarA = ((axgh) this.c.b()).a(conversationIdType);
            if (bajfVarA == null || !bajfVarA.P()) {
                return z3 ? 242 : 207;
            }
            return 241;
        }
        if (z2 || i <= 1) {
            return 0;
        }
        boolean zD = this.p.d(i2);
        baxe baxeVar = (baxe) this.e.b();
        eieu eieuVarK = eiiy.k("MessageDatabaseOperations#getLatestOutgoingOrTombstoneMessageForConversation");
        try {
            String[] strArr = MessagesTable.a;
            brec brecVar = new brec();
            brecVar.m(conversationIdType);
            brecVar.b(new Function() { // from class: baur
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    brec brecVar2 = (brec) obj;
                    cqce cqceVar = baxe.a;
                    brecVar2.aj(1, 25);
                    brecVar2.am(avbn.d);
                    return brecVar2;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            }, new Function() { // from class: baus
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    brec brecVar2 = (brec) obj;
                    cqce cqceVar = baxe.a;
                    brecVar2.aj(BasePaymentResult.ERROR_REQUEST_FAILED, 270);
                    return brecVar2;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            MessageCoreData messageCoreDataN = baxeVar.n(new brdv(brecVar));
            eieuVarK.close();
            if (messageCoreDataN == null) {
                return !zD ? 205 : 204;
            }
            int iD = messageCoreDataN.d();
            if (iD != 1) {
                i4 = iD;
            } else {
                if (!zD) {
                    i3 = 209;
                    if (messageCoreDataN.k() != i3) {
                        return 0;
                    }
                    return i3;
                }
                zD = true;
            }
            i3 = (i4 == 0 && zD) ? 208 : 0;
            if (messageCoreDataN.k() != i3) {
            }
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
    public final MessageCoreData j(Optional optional, ConversationIdType conversationIdType, final axcy axcyVar, ParticipantsTable.BindData bindData, int i, long j, String str, boolean z, boolean z2) {
        String str2 = (String) optional.map(new Function() { // from class: byea
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((SelfIdentityId) obj).b();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).orElse(bindData.R());
        axcyVar.getClass();
        MessageCoreData messageCoreDataK = this.s.k(str2, (SelfIdentityId) optional.orElseGet(new Supplier() { // from class: bydf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Supplier
            public final Object get() {
                return axcyVar.f();
            }
        }), conversationIdType, i, j, str);
        if (z) {
            messageCoreDataK.bB(false);
        }
        if (z2) {
            messageCoreDataK.by();
        }
        ((bauh) this.u.b()).a(messageCoreDataK);
        this.q.e("Bugle.Tombstone.Generated", i);
        return messageCoreDataK;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final MessageCoreData k(Optional optional, ConversationIdType conversationIdType, axcy axcyVar, ParticipantsTable.BindData bindData, List list, int i, long j, long j2) {
        return r(optional.map(new bydk()), conversationIdType, axcyVar, bindData, list, i, j, j2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final MessageCoreData l(Optional optional, ConversationIdType conversationIdType, axcy axcyVar, ParticipantsTable.BindData bindData, List list, int i, long j, long j2, String str) {
        return m(optional.map(new bydk()), conversationIdType, axcyVar, bindData, list, i, j, j2, str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Type inference failed for r12v4. Raw type applied. Possible types: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01f8 A[PHI: r2
      0x01f8: PHI (r2v4 int) = (r2v3 int), (r2v3 int), (r2v19 int) binds: [B:132:0x01dc, B:134:0x01e0, B:138:0x01f7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0079  */
    /* JADX WARN: Type inference failed for: r26v0, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16, types: [int] */
    /* JADX WARN: Type inference failed for: r6v54 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final MessageCoreData m(Optional optional, ConversationIdType conversationIdType, axcy axcyVar, ParticipantsTable.BindData bindData, List list, int i, long j, long j2, String str) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        fcsu fcsuVar;
        boolean z5;
        final ParticipantsTable.BindData bindData2;
        final long j3;
        int i2;
        int size;
        ParticipantsTable.BindData bindData3;
        String str2;
        boolean z6;
        boolean z7;
        boolean z8;
        ekgb ekgbVarAb;
        ParticipantsTable.BindData bindData4;
        int i3 = i;
        cqaz.h();
        ejwl.b(byed.g(i3), "tombstoneMessageStatus does not represent a tombstone");
        bajf bajfVarA = ((axgh) this.c.b()).a(conversationIdType);
        if (bajfVarA == null) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "Bugle");
            ekrd ekrdVar = (ekrd) ekrwVarJ;
            ekrdVar.X(cqnc.s, conversationIdType);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/datamodel/tombstones/TombstoneInserter", "insertTombstoneForTransactionWithSelfIdentityId", 544, "TombstoneInserter.java")).q("Conversation no longer exists, skipping insertTombstoneForTransaction");
            return null;
        }
        if (!bajfVarA.Q() || !bajfVarA.D()) {
            z = false;
        } else if (i3 == 200 || i3 == 201 || i3 == 202 || i3 == 220) {
            i3 = i3 != 200 ? 225 : i3 == 201 ? 227 : i3 == 202 ? 228 : i3 == 221 ? 231 : 230;
            z = true;
        } else {
            if (i3 == 221) {
                i3 = 221;
                if (i3 != 200) {
                }
            }
            z = true;
        }
        fcsu fcsuVar2 = this.e;
        final MessageCoreData messageCoreDataO = ((baxe) fcsuVar2.b()).o(conversationIdType);
        if (((aquo) this.w.b()).a()) {
            alqm alqmVarQ = (list.isEmpty() || (bindData4 = (ParticipantsTable.BindData) list.get(0)) == null) ? null : ((alrj) this.v.b()).q(bindData4);
            if (alqmVarQ != null && alqmVarQ.b().isPresent() && messageCoreDataO == null) {
                return null;
            }
        }
        if (messageCoreDataO != null && messageCoreDataO.k() == i3) {
            if (j - messageCoreDataO.o() < b) {
                if (i3 != 204 && i3 != 203 && i3 != 202 && i3 != 201 && i3 != 200 && i3 != 207 && i3 != 213 && i3 != 206 && i3 != 214 && i3 != 215 && i3 != 216 && i3 != 219 && i3 != 221 && i3 != 222 && i3 != 223 && i3 != 224 && i3 != 225 && i3 != 226 && i3 != 227 && i3 != 228 && i3 != 229 && i3 != 230 && i3 != 231 && i3 != 233 && i3 != 234 && i3 != 235 && i3 != 236 && i3 != 237 && i3 != 238 && i3 != 252) {
                    if (i3 == 264) {
                        i3 = 264;
                    }
                    z3 = true;
                    z2 = false;
                }
                if (messageCoreDataO.k() == 203 && i3 == 200 && (ekgbVarAb = messageCoreDataO.ab()) != null) {
                    z2 = false;
                    String strR = ((ParticipantsTable.BindData) list.get(0)).R();
                    strR.getClass();
                    int size2 = ekgbVarAb.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        boolean zEquals = strR.equals(String.valueOf(((bajt) ekgbVarAb.get(i4)).a));
                        i4++;
                        if (zEquals) {
                            break;
                        }
                    }
                } else {
                    z2 = false;
                }
                ?? r6 = z2;
                while (true) {
                    if (r6 >= list.size()) {
                        z8 = true;
                        break;
                    }
                    String strR2 = ((ParticipantsTable.BindData) list.get(r6)).R();
                    strR2.getClass();
                    if (strR2.equals(bindData.R())) {
                        z8 = z2;
                        break;
                    }
                    r6++;
                }
                if ((!messageCoreDataO.dc()) == z8 && (!z8 || bindData.R().equals(messageCoreDataO.aB()))) {
                    z3 = z2;
                }
            } else {
                z3 = true;
                z2 = false;
            }
            if (z3 && i3 == 245) {
                String strR3 = bindData.R();
                messageCoreDataO.getClass();
                if (strR3.equals(messageCoreDataO.aB())) {
                    i3 = 245;
                    z4 = z2;
                } else {
                    i3 = 245;
                    z4 = true;
                }
            } else {
                z4 = z2;
            }
            if (z3) {
                fcsuVar = fcsuVar2;
                z5 = z2;
                bindData2 = bindData;
                j3 = j;
                messageCoreDataO.getClass();
            } else {
                if (messageCoreDataO == null || messageCoreDataO.cN()) {
                    bindData3 = bindData;
                    str2 = str;
                    z6 = z;
                    fcsuVar = fcsuVar2;
                    z7 = z2;
                    z5 = z7;
                } else {
                    bindData3 = bindData;
                    str2 = str;
                    z6 = z;
                    fcsuVar = fcsuVar2;
                    z5 = z2;
                    z7 = true;
                }
                j3 = j;
                bindData2 = bindData3;
                messageCoreDataO = j(optional, conversationIdType, axcyVar, bindData3, i3, j3, str2, z7, z6);
            }
            if (z4) {
                messageCoreDataO.aR(bindData2.R());
                ((baxe) fcsuVar.b()).P(messageCoreDataO);
            }
            q();
            final Set set = (Set) Collection.EL.stream(messageCoreDataO.ab()).map(new Function() { // from class: bydt
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    String str3 = ((bajt) obj).a;
                    ekrg ekrgVar = byeb.a;
                    return String.valueOf(str3);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            }).collect(ekcv.b);
            int i5 = ekgb.d;
            final ekfw ekfwVar = new ekfw();
            ekfwVar.j(messageCoreDataO.ab());
            Collection.EL.stream(list).filter(new Predicate() { // from class: bydu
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
                    ekrg ekrgVar = byeb.a;
                    return ((ParticipantsTable.BindData) obj).R() != null;
                }
            }).filter(new Predicate() { // from class: bydv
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
                    ekrg ekrgVar = byeb.a;
                    return !set.contains(((ParticipantsTable.BindData) obj).R());
                }
            }).filter(new Predicate() { // from class: bydw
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
                    ParticipantsTable.BindData bindData5 = (ParticipantsTable.BindData) obj;
                    ekrg ekrgVar = byeb.a;
                    if (messageCoreDataO.cX()) {
                        return true;
                    }
                    return !bindData5.R().equals(bindData2.R());
                }
            }).map(new Function() { // from class: bydx
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) throws NumberFormatException {
                    ParticipantsTable.BindData bindData5 = (ParticipantsTable.BindData) obj;
                    long j4 = Long.parseLong(bindData5.R());
                    byeb byebVar = this.a;
                    String strA = ((bbcc) byebVar.k.b()).a(bindData5, false);
                    int iP = bindData5.p();
                    return new bajt(j4, strA, iP == 3, byebVar.h.a(bindData5), j3);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            }).forEach(new Consumer() { // from class: bydy
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj) {
                    ekfw ekfwVar2 = ekfwVar;
                    bajt bajtVar = (bajt) obj;
                    ekrg ekrgVar = byeb.a;
                    ekfwVar2.h(bajtVar);
                    String str3 = bajtVar.a;
                    MessageIdType messageIdTypeC = messageCoreDataO.C();
                    eieu eieuVarK = eiiy.k("TombstoneInserter#addToUserReferences");
                    long j4 = j3;
                    try {
                        String[] strArr = buyx.a;
                        buxs buxsVar = new buxs();
                        buxsVar.c(messageIdTypeC);
                        buxsVar.d(Long.parseLong(str3));
                        buxsVar.e(j4);
                        final buxp buxpVarA = buxsVar.a();
                        final dqsy dqsyVarB = buyx.b();
                        Long.valueOf(dqru.b(buyx.b(), "user_references", buxpVarA, new Function() { // from class: buxn
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj2) {
                                return Long.valueOf(dqsyVarB.O("user_references", (dqst) obj2));
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        }, new Consumer() { // from class: buxm
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Consumer
                            /* renamed from: accept */
                            public final void z(Object obj2) {
                                buxpVarA.o((Long) obj2);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                return Consumer$CC.$default$andThen(this, consumer);
                            }
                        })).getClass();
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
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
            ekgb ekgbVarG = ekfwVar.g();
            i2 = ((ekoe) ekgbVarG).c;
            size = messageCoreDataO.ab().size();
            bxlc bxlcVar = this.r;
            ConversationIdType conversationIdTypeA = messageCoreDataO.A();
            MessageIdType messageIdTypeC = messageCoreDataO.C();
            String[] strArr = buyx.a;
            bxlcVar.l(conversationIdTypeA, messageIdTypeC, "user_references");
            messageCoreDataO.bX(((bbcc) this.k.b()).a(bindData2, z5), ekgbVarG);
            if (i2 == size || z3) {
                o(conversationIdType, j2, messageCoreDataO, bindData2);
                return messageCoreDataO;
            }
            String strAs = messageCoreDataO.as();
            if (!TextUtils.isEmpty(strAs)) {
                this.i.f(strAs);
            }
            return messageCoreDataO;
        }
        z2 = false;
        z3 = true;
        if (z3) {
            z4 = z2;
        }
        if (z3) {
        }
        if (z4) {
        }
        q();
        final Set set2 = (Set) Collection.EL.stream(messageCoreDataO.ab()).map(new Function() { // from class: bydt
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                String str3 = ((bajt) obj).a;
                ekrg ekrgVar = byeb.a;
                return String.valueOf(str3);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).collect(ekcv.b);
        int i52 = ekgb.d;
        final ekfw ekfwVar2 = new ekfw();
        ekfwVar2.j(messageCoreDataO.ab());
        Collection.EL.stream(list).filter(new Predicate() { // from class: bydu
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
                ekrg ekrgVar = byeb.a;
                return ((ParticipantsTable.BindData) obj).R() != null;
            }
        }).filter(new Predicate() { // from class: bydv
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
                ekrg ekrgVar = byeb.a;
                return !set2.contains(((ParticipantsTable.BindData) obj).R());
            }
        }).filter(new Predicate() { // from class: bydw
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
                ParticipantsTable.BindData bindData5 = (ParticipantsTable.BindData) obj;
                ekrg ekrgVar = byeb.a;
                if (messageCoreDataO.cX()) {
                    return true;
                }
                return !bindData5.R().equals(bindData2.R());
            }
        }).map(new Function() { // from class: bydx
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) throws NumberFormatException {
                ParticipantsTable.BindData bindData5 = (ParticipantsTable.BindData) obj;
                long j4 = Long.parseLong(bindData5.R());
                byeb byebVar = this.a;
                String strA = ((bbcc) byebVar.k.b()).a(bindData5, false);
                int iP = bindData5.p();
                return new bajt(j4, strA, iP == 3, byebVar.h.a(bindData5), j3);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).forEach(new Consumer() { // from class: bydy
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj) {
                ekfw ekfwVar22 = ekfwVar2;
                bajt bajtVar = (bajt) obj;
                ekrg ekrgVar = byeb.a;
                ekfwVar22.h(bajtVar);
                String str3 = bajtVar.a;
                MessageIdType messageIdTypeC2 = messageCoreDataO.C();
                eieu eieuVarK = eiiy.k("TombstoneInserter#addToUserReferences");
                long j4 = j3;
                try {
                    String[] strArr2 = buyx.a;
                    buxs buxsVar = new buxs();
                    buxsVar.c(messageIdTypeC2);
                    buxsVar.d(Long.parseLong(str3));
                    buxsVar.e(j4);
                    final buxp buxpVarA = buxsVar.a();
                    final dqsy dqsyVarB = buyx.b();
                    Long.valueOf(dqru.b(buyx.b(), "user_references", buxpVarA, new Function() { // from class: buxn
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj2) {
                            return Long.valueOf(dqsyVarB.O("user_references", (dqst) obj2));
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    }, new Consumer() { // from class: buxm
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Consumer
                        /* renamed from: accept */
                        public final void z(Object obj2) {
                            buxpVarA.o((Long) obj2);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    })).getClass();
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
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        ekgb ekgbVarG2 = ekfwVar2.g();
        i2 = ((ekoe) ekgbVarG2).c;
        size = messageCoreDataO.ab().size();
        bxlc bxlcVar2 = this.r;
        ConversationIdType conversationIdTypeA2 = messageCoreDataO.A();
        MessageIdType messageIdTypeC2 = messageCoreDataO.C();
        String[] strArr2 = buyx.a;
        bxlcVar2.l(conversationIdTypeA2, messageIdTypeC2, "user_references");
        messageCoreDataO.bX(((bbcc) this.k.b()).a(bindData2, z5), ekgbVarG2);
        if (i2 == size) {
        }
        o(conversationIdType, j2, messageCoreDataO, bindData2);
        return messageCoreDataO;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void n(axcy axcyVar, long j, ConversationIdType conversationIdType, long j2, int i) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(axcyVar.a());
        k(Optional.empty(), conversationIdType, axcyVar, axcyVar.a(), arrayList, i, j, j2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void o(ConversationIdType conversationIdType, long j, MessageCoreData messageCoreData, ParticipantsTable.BindData bindData) {
        bvdk bvdkVarS = ((bakt) this.d.b()).s(conversationIdType);
        if (bvdkVarS == null) {
            bvdkVarS = bvdk.UNARCHIVED;
        }
        bvdk bvdkVar = bvdkVarS;
        int iK = messageCoreData.k();
        if (!baui.d(iK) && iK != 234 && iK != 233 && iK != 252 && iK != 210 && iK != 208 && iK != 245) {
            baqi baqiVar = (baqi) this.o.b();
            MessageIdType messageIdTypeC = messageCoreData.C();
            Long lValueOf = Long.valueOf(messageCoreData.o());
            cqaz.h();
            baqiVar.h(conversationIdType, messageIdTypeC, lValueOf, bvdkVar, null, true, j, null, null);
        }
        this.i.b(conversationIdType, bindData, messageCoreData);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void p(Optional optional, ConversationIdType conversationIdType, List list, int i, long j) {
        axcy axcyVarD = ((bbdl) this.g.b()).d();
        k(optional, conversationIdType, axcyVarD, axcyVarD.a(), list, i, j, -1L);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void q() {
        this.t.ifPresent(new Consumer() { // from class: bydn
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj) {
                ekrg ekrgVar = byeb.a;
                ((byec) obj).a();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
    }
}
