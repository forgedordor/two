package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.apps.messaging.shared.datamodel.action.DoNothingAction;
import com.google.android.apps.messaging.shared.datamodel.action.common.Action;
import com.google.android.apps.messaging.shared.datamodel.data.MessageData;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import j$.time.Instant;
import j$.util.Collection;
import j$.util.Objects;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import java.util.ArrayList;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ayrm {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/datamodel/actionhelpers/SendMessageActionQueuer");
    public final alrj b;
    private final Context c;
    private final cogw d;
    private final fcsu e;
    private final fcsu f;
    private final fcsu g;
    private final fcsu h;
    private final fcsu i;
    private final ajhd j;
    private final eygg k;
    private final Optional l;
    private final ayql m;
    private final dqsn n;
    private final cqjy o;
    private final bydb p;
    private final Optional q;
    private final ckfo r;
    private final fcsu s;
    private final fcsu t;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ayrm(Context context, cogw cogwVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, ajhd ajhdVar, eygg eyggVar, Optional optional, ayql ayqlVar, dqsn dqsnVar, cqjy cqjyVar, alrj alrjVar, bydb bydbVar, Optional optional2, ckfo ckfoVar, fcsu fcsuVar6, fcsu fcsuVar7) {
        this.c = context;
        this.d = cogwVar;
        this.e = fcsuVar;
        this.f = fcsuVar2;
        this.g = fcsuVar3;
        this.h = fcsuVar4;
        this.j = ajhdVar;
        this.k = eyggVar;
        this.l = optional;
        this.m = ayqlVar;
        this.n = dqsnVar;
        this.o = cqjyVar;
        this.b = alrjVar;
        this.p = bydbVar;
        this.q = optional2;
        this.i = fcsuVar5;
        this.r = ckfoVar;
        this.s = fcsuVar6;
        this.t = fcsuVar7;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void a(Action action, long j, Optional optional, boolean z, boolean z2) {
        aymo aymoVar = action.v;
        aymoVar.s("rcs_session_id", j);
        if (j == -1) {
            aymoVar.v("conversation_name", (String) optional.orElse(null));
        }
        aymoVar.p("is_rcs_group", z);
        aymoVar.p("is_rbm_conversation", z2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int f(MessageCoreData messageCoreData, long j, axcy axcyVar) {
        int iK = messageCoreData.k();
        if (!messageCoreData.dl()) {
            messageCoreData.bi(j);
            return iK;
        }
        this.j.Q(emxt.UMA_MESSAGE_SENDING_START, messageCoreData, axcyVar.e());
        messageCoreData.bk(j);
        return iK;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Action g(final MessageCoreData messageCoreData, final axcy axcyVar) {
        fcsu fcsuVar = this.f;
        ekgb ekgbVarN = ekgb.n(((bakt) fcsuVar.b()).K(messageCoreData.A()));
        if (messageCoreData.aq() != null) {
            ParticipantsTable.BindData bindDataB = ((bbca) this.e.b()).b(messageCoreData.aq());
            if (bindDataB == null || bindDataB.V() == null) {
                ekrw ekrwVarJ = a.j();
                ekrwVarJ.X(eksq.a, "BugleDataModel");
                ekrd ekrdVar = (ekrd) ekrwVarJ;
                ekrdVar.X(cqnc.f, messageCoreData.F());
                ekrdVar.X(cqnc.s, messageCoreData.A());
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/datamodel/actionhelpers/SendMessageActionQueuer", "createSendMessageAction", 351, "SendMessageActionQueuer.java")).t("Participant for the group private message does not exist, groupPrivateParticipant: %s", messageCoreData.aq());
                return null;
            }
            ekgbVarN = ekgb.r(bindDataB);
        }
        final Action actionA = this.m.a();
        if (messageCoreData.cX()) {
            Optional optionalOfNullable = Optional.ofNullable(((bakt) fcsuVar.b()).r(messageCoreData.A()));
            optionalOfNullable.ifPresentOrElse(new Consumer() { // from class: ayrb
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj) {
                    bojh bojhVar = (bojh) obj;
                    ayrm.a(actionA, bojhVar.v(), Optional.ofNullable(bojhVar.ai()), bvdi.d(bojhVar.k()), bojhVar.an());
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            }, new Runnable() { // from class: ayrc
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    ayrm.a(actionA, -1L, Optional.empty(), false, false);
                }
            });
            final aubq aubqVarW = messageCoreData.w();
            if (!((Boolean) optionalOfNullable.map(new Function() { // from class: ayrk
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return Boolean.valueOf(!bvdi.d(((bojh) obj).k()));
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            }).orElse(true)).booleanValue()) {
                ekgbVarN = (ekgb) Collection.EL.stream(ekgbVarN).filter(new Predicate() { // from class: ayrl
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
                        return !Objects.equals(((ParticipantsTable.BindData) obj).T(), aubqVarW.d);
                    }
                }).collect(ekcv.a);
            }
        }
        eieu eieuVarK = eiiy.k("SendMessageActionQueuer::buildMessageIdentityProtos");
        try {
            ekgb ekgbVar = (ekgb) Collection.EL.stream(ekgbVarN).map(new Function() { // from class: ayrf
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    ayrm ayrmVar = this.a;
                    ParticipantsTable.BindData bindData = (ParticipantsTable.BindData) obj;
                    return messageCoreData.cw() ? ayrmVar.b.q(bindData) : ayrmVar.b.t(bindData);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            }).map(new Function() { // from class: ayrg
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return alre.d((alqm) obj);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            }).collect(ekcv.a);
            eieuVarK.close();
            aymo aymoVar = actionA.v;
            aymoVar.t("message", messageCoreData);
            aymoVar.r("sub_id", axcyVar.e());
            aymoVar.v("sub_phone_number", (String) axcyVar.b().map(new Function() { // from class: ayrh
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return ((alqm) obj).p(((Boolean) alvx.d.e()).booleanValue());
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            }).orElse(null));
            aymoVar.u("remote_messaging_identities", new ArrayList(ekgbVar));
            if (messageCoreData.dg()) {
                if (ekgbVar.size() != 1) {
                    throw new IllegalStateException("Trying to resend a broadcast SMS - not allowed");
                }
                aymoVar.v("sms_service_center", (String) this.l.map(new Function() { // from class: ayra
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return ((cmut) obj).b(axcyVar.e(), messageCoreData.A());
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                }).orElse(null));
                aymoVar.t("remote_messaging_identity", (Parcelable) ekgbVar.get(0));
            }
            ekrw ekrwVarE = a.e();
            ekrwVarE.X(eksq.a, "BugleDataModel");
            ekrd ekrdVar2 = (ekrd) ekrwVarE;
            ekrdVar2.X(cqnc.b, messageCoreData.C());
            ekrdVar2.X(cqnc.C, MessageData.ay(messageCoreData.d()));
            ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/datamodel/actionhelpers/SendMessageActionQueuer", "populateSendMessageAction", 394, "SendMessageActionQueuer.java")).q("Queued for sending");
            return actionA;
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
    private final boolean h(final MessageCoreData messageCoreData, final Uri uri, final boolean z, final Optional optional) {
        boolean zD = d(messageCoreData, z);
        this.n.d("SendMessageActionQueuer#updateLocalDatabaseInTransaction", new Runnable() { // from class: ayqz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                this.a.b(messageCoreData, uri, z, optional);
            }
        });
        return zD;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(MessageCoreData messageCoreData, Uri uri, boolean z, Optional optional) {
        if (uri == null || messageCoreData.cw()) {
            String[] strArr = MessagesTable.a;
            brdu brduVar = new brdu();
            brduVar.ap("updateLocalDatabase");
            brduVar.X(new Function() { // from class: ayqy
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
                    brecVar.an(2, 11);
                    return brecVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            brduVar.U(messageCoreData.k());
            if (z) {
                brduVar.v(false);
            }
            if (((asbt) this.t.b()).a()) {
                brduVar.O(messageCoreData.r());
            }
            brduVar.G(messageCoreData.o());
            brduVar.B(messageCoreData.f());
            brduVar.P(messageCoreData.j());
            brduVar.Q(messageCoreData.aC());
            brduVar.E(messageCoreData.F());
            brduVar.H(messageCoreData.i());
            brduVar.V(messageCoreData.P());
            if (messageCoreData.cw() && !TextUtils.isEmpty(messageCoreData.aj())) {
                brduVar.i(messageCoreData.aj());
            }
            if (this.p.n(messageCoreData, brduVar, optional)) {
            }
            ekrw ekrwVarG = a.g();
            ekrwVarG.X(eksq.a, "BugleDataModel");
            ekrd ekrdVar = (ekrd) ekrwVarG;
            ekrdVar.X(cqnc.C, messageCoreData.ax());
            ekrdVar.X(cqnc.b, messageCoreData.C());
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/datamodel/actionhelpers/SendMessageActionQueuer", "updateMessageInLocalDatabaseAndRefreshConvMetadata", 786, "SendMessageActionQueuer.java")).s("Updated message in local db. receivedTimeStamp: %s", messageCoreData.o());
        }
        this.p.i(messageCoreData);
        ((baqi) this.g.b()).b(messageCoreData.A(), false, bvdk.UNARCHIVED);
        ekrw ekrwVarG2 = a.g();
        ekrwVarG2.X(eksq.a, "BugleDataModel");
        ekrd ekrdVar2 = (ekrd) ekrwVarG2;
        ekrdVar2.X(cqnc.C, messageCoreData.ax());
        ekrdVar2.X(cqnc.b, messageCoreData.C());
        ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/datamodel/actionhelpers/SendMessageActionQueuer", "updateMessageInLocalDatabaseAndRefreshConvMetadata", 786, "SendMessageActionQueuer.java")).s("Updated message in local db. receivedTimeStamp: %s", messageCoreData.o());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean c(MessageCoreData messageCoreData, Uri uri, boolean z, Optional optional) {
        eieu eieuVarK = eiiy.k("SendMessageActionQueuer::updateMessageAndStatusWithLogContent");
        try {
            boolean zH = h(messageCoreData, uri, z, optional);
            eieuVarK.close();
            return zH;
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:20:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(final MessageCoreData messageCoreData, boolean z) {
        boolean z2;
        Uri uriU;
        eieu eieuVarK = eiiy.k("SendMessageActionQueuer::updateTelephonyDatabase");
        try {
            int iK = messageCoreData.k();
            int i = 2;
            if (iK != 1 && iK != 2 && iK != 11) {
                if (iK != 19 && iK != 22 && iK != 24) {
                    if (iK != 14 && iK != 15) {
                        switch (iK) {
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                                break;
                            case 8:
                            case 9:
                                break;
                            default:
                                i = 0;
                                break;
                        }
                    }
                } else {
                    i = 5;
                }
            }
            int i2 = i;
            Uri uriU2 = messageCoreData.u();
            if (messageCoreData.cw()) {
                z2 = false;
            } else {
                if (uriU2 == null || (uriU = messageCoreData.u()) == null || !"MMS".equalsIgnoreCase(uriU.getAuthority())) {
                    if (uriU2 != null && messageCoreData.dg() && i != 0) {
                        if (((cmqj) this.k.b()).ab(uriU2, i, messageCoreData.o())) {
                            z2 = true;
                        } else {
                            messageCoreData.bb(messageCoreData.r());
                            z2 = false;
                        }
                        if (z) {
                            baqi baqiVar = (baqi) this.g.b();
                            eieu eieuVarK2 = eiiy.k("ConversationMetadataDatabaseOperations#showConversationIfHidden");
                            try {
                                cqaz.h();
                                cqaz.l(messageCoreData);
                                ConversationIdType conversationIdTypeA = messageCoreData.A();
                                if (((bakt) baqiVar.h.b()).h(conversationIdTypeA) == 0) {
                                    baxe baxeVar = (baxe) baqiVar.g.b();
                                    ConversationIdType conversationIdTypeA2 = messageCoreData.A();
                                    MessageIdType messageIdTypeC = messageCoreData.C();
                                    String[] strArr = MessagesTable.a;
                                    brdu brduVar = new brdu();
                                    brduVar.ap("showConversationIfHidden");
                                    brduVar.G(baqiVar.i.f().toEpochMilli());
                                    baxeVar.V(conversationIdTypeA2, messageIdTypeC, brduVar);
                                    baqiVar.b(conversationIdTypeA, false, bvdk.UNARCHIVED);
                                }
                                eieuVarK2.close();
                            } finally {
                            }
                        }
                    }
                } else if (i2 != 0 && !((cmqj) this.k.b()).Q(this.c, uriU2, i2, messageCoreData.o())) {
                    messageCoreData.bb(messageCoreData.r());
                    z2 = false;
                }
                z2 = true;
            }
            if (z2) {
                this.q.ifPresent(new Consumer() { // from class: ayre
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Consumer
                    /* renamed from: accept */
                    public final void z(Object obj) {
                        MessageCoreData messageCoreData2 = messageCoreData;
                        messageCoreData2.aI();
                        messageCoreData2.k();
                        ((cdzq) obj).b();
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
            }
            if (z2) {
                ekrw ekrwVarG = a.g();
                ekrwVarG.X(eksq.a, "BugleDataModel");
                ekrd ekrdVar = (ekrd) ekrwVarG;
                ekrdVar.X(cqnc.C, messageCoreData.ax());
                ekrdVar.X(cqnc.b, messageCoreData.C());
                ekrdVar.X(cqnc.ab, uriU2);
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/datamodel/actionhelpers/SendMessageActionQueuer", "updateTelephonyDatabase", 702, "SendMessageActionQueuer.java")).q("Updated message in telephony.");
            } else if (!messageCoreData.cw()) {
                ekrw ekrwVarJ = a.j();
                ekrwVarJ.X(eksq.a, "BugleDataModel");
                ekrd ekrdVar2 = (ekrd) ekrwVarJ;
                ekrdVar2.X(cqnc.C, messageCoreData.ax());
                ekrdVar2.X(cqnc.b, messageCoreData.C());
                ekrdVar2.X(cqnc.ab, uriU2);
                ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/datamodel/actionhelpers/SendMessageActionQueuer", "updateTelephonyDatabase", 709, "SendMessageActionQueuer.java")).q("Failed to update message in telephony.");
            }
            boolean z3 = messageCoreData.cw() || z2;
            eieuVarK.close();
            return z3;
        } finally {
        }
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0045 A[Catch: all -> 0x01f7, TRY_ENTER, TryCatch #6 {all -> 0x01f7, blocks: (B:3:0x0008, B:5:0x0019, B:9:0x0028, B:11:0x0032, B:14:0x003b, B:78:0x018e, B:80:0x01d5, B:81:0x01e0, B:16:0x0045, B:18:0x004b, B:24:0x00b7, B:26:0x00cf, B:28:0x00d6, B:48:0x014c, B:63:0x0166, B:62:0x0163, B:64:0x0167, B:66:0x0178, B:69:0x017e, B:77:0x018d, B:76:0x018a, B:21:0x0053, B:23:0x0065, B:59:0x015e, B:65:0x0170, B:73:0x0185, B:29:0x00e1, B:31:0x0107, B:33:0x0110, B:41:0x011e, B:40:0x011b, B:42:0x011f, B:44:0x0139, B:56:0x015b, B:55:0x0158), top: B:104:0x0008, inners: #2, #3, #7, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x018e A[Catch: all -> 0x01f7, TryCatch #6 {all -> 0x01f7, blocks: (B:3:0x0008, B:5:0x0019, B:9:0x0028, B:11:0x0032, B:14:0x003b, B:78:0x018e, B:80:0x01d5, B:81:0x01e0, B:16:0x0045, B:18:0x004b, B:24:0x00b7, B:26:0x00cf, B:28:0x00d6, B:48:0x014c, B:63:0x0166, B:62:0x0163, B:64:0x0167, B:66:0x0178, B:69:0x017e, B:77:0x018d, B:76:0x018a, B:21:0x0053, B:23:0x0065, B:59:0x015e, B:65:0x0170, B:73:0x0185, B:29:0x00e1, B:31:0x0107, B:33:0x0110, B:41:0x011e, B:40:0x011b, B:42:0x011f, B:44:0x0139, B:56:0x015b, B:55:0x0158), top: B:104:0x0008, inners: #2, #3, #7, #9 }] */
    /* JADX WARN: Type inference failed for: r8v5, types: [ayjm, com.google.android.apps.messaging.shared.datamodel.action.common.Action] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Action e(final MessageCoreData messageCoreData, int i) {
        eieu eieuVarK;
        eieu eieuVarK2;
        eieu eieuVarK3 = eiiy.k("SendMessageActionQueuer::prepareToQueueAction");
        try {
            final long epochMilli = this.d.f().toEpochMilli();
            if (messageCoreData.cj()) {
                if (this.o.q()) {
                    String strAs = messageCoreData.as();
                    if (!TextUtils.isEmpty(strAs) && strAs.startsWith("#fail.")) {
                        try {
                            if (Integer.parseInt(strAs.substring(6)) == 0) {
                            }
                        } catch (NumberFormatException unused) {
                        }
                    }
                } else if (!messageCoreData.cH(epochMilli)) {
                    ekrw ekrwVarJ = a.j();
                    ekrwVarJ.X(eksq.a, "BugleDataModel");
                    ekrd ekrdVar = (ekrd) ekrwVarJ;
                    ekrdVar.X(cqnc.b, messageCoreData.C());
                    ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/datamodel/actionhelpers/SendMessageActionQueuer", "markMessageAsFailed", 261, "SendMessageActionQueuer.java")).q("retry window expired, failed to send");
                    messageCoreData.bb(epochMilli);
                    c(messageCoreData, null, true, Optional.of(new ajqo(408, Optional.empty(), 1, 0, Optional.empty())));
                    if (messageCoreData.cX()) {
                        ((cggg) this.s.b()).d();
                    }
                    ((bbdl) this.h.b()).e(messageCoreData.v()).getClass();
                } else if (messageCoreData.cO() && ((bakt) this.f.b()).c(messageCoreData.A()) == 2) {
                    ekrw ekrwVarJ2 = a.j();
                    ekrwVarJ2.X(eksq.a, "BugleDataModel");
                    ekrd ekrdVar2 = (ekrd) ekrwVarJ2;
                    ekrdVar2.X(cqnc.b, messageCoreData.C());
                    ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/datamodel/actionhelpers/SendMessageActionQueuer", "failXmsMessageInRcsGroup", 247, "SendMessageActionQueuer.java")).q("Trying to send XMS message in RCS group. Failing message");
                    ajqy ajqyVarP = ajrb.p();
                    ajqyVarP.c(messageCoreData.C());
                    ajqyVarP.i(Instant.ofEpochMilli(epochMilli));
                    ajqyVarP.e(10003);
                    ajqyVarP.g(embo.XMS_MESSAGE_ON_RCS_GROUP);
                    ((ajrc) this.i.b()).d(ajqyVarP.a());
                } else {
                    axcy axcyVarE = ((bbdl) this.h.b()).e(messageCoreData.v());
                    axcyVarE.getClass();
                    if (i == 2 && messageCoreData.d() == 3) {
                        this.r.d(messageCoreData);
                        eieuVarK = eiiy.k("SendMessageActionQueuer::fastPathRcsSending");
                        try {
                            int iK = messageCoreData.k();
                            ekrw ekrwVarH = a.h();
                            ekrwVarH.X(eksq.a, "BugleDataModel");
                            ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/datamodel/actionhelpers/SendMessageActionQueuer", "fastPathRcsSending", 285, "SendMessageActionQueuer.java")).r("Fast path RCS sending. message.status=%s", iK);
                            ?? G = g(messageCoreData, axcyVarE);
                            if (G != 0) {
                                eieuVarK2 = eiiy.k("SendMessageActionQueuer::executeSendMessageAction");
                                try {
                                    G.j();
                                    eieuVarK2.close();
                                } finally {
                                }
                            }
                            final int iF = f(messageCoreData, epochMilli, axcyVarE);
                            d(messageCoreData, false);
                            eieuVarK2 = eiiy.k("SendMessageActionQueuer::updateMessageAndStatusForSendingRcs");
                            try {
                                this.n.d("SendMessageActionQueuer#uploadLocalDatabaseForSendingRcsInTransaction", new Runnable() { // from class: ayrd
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    /* JADX DEBUG: Multi-variable search result rejected for r2v4, resolved type: E */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        MessageCoreData messageCoreData2 = messageCoreData;
                                        final MessageIdType messageIdTypeC = messageCoreData2.C();
                                        brdr brdrVarD = MessagesTable.d();
                                        brdrVarD.A("readStatusAndTimestamp");
                                        brdrVarD.h(new Function() { // from class: ayri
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
                                                brecVar.p(messageIdTypeC);
                                                return brecVar;
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            public final /* synthetic */ Function compose(Function function) {
                                                return Function$CC.$default$compose(this, function);
                                            }
                                        });
                                        brdrVarD.e(new Function() { // from class: ayrj
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            /* renamed from: andThen */
                                            public final /* synthetic */ Function mo536andThen(Function function) {
                                                return Function$CC.$default$andThen(this, function);
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            public final Object apply(Object obj) {
                                                bran branVar = (bran) obj;
                                                return new brao[]{branVar.k, branVar.g, branVar.i};
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            public final /* synthetic */ Function compose(Function function) {
                                                return Function$CC.$default$compose(this, function);
                                            }
                                        });
                                        ekgb ekgbVarZ = brdrVarD.b().z();
                                        MessagesTable.BindData bindData = ekgbVarZ.isEmpty() ? null : (MessagesTable.BindData) ekgbVarZ.get(0);
                                        if (bindData == null) {
                                            ekrw ekrwVarJ3 = ayrm.a.j();
                                            ekrwVarJ3.X(eksq.a, "BugleDataModel");
                                            ((ekrd) ((ekrd) ekrwVarJ3).h("com/google/android/apps/messaging/shared/datamodel/actionhelpers/SendMessageActionQueuer", "uploadLocalDatabaseForSendingRcs", 809, "SendMessageActionQueuer.java")).q("Message was deleted while sending. Sending might have completed.");
                                            return;
                                        }
                                        int i2 = iF;
                                        if (i2 != bindData.s()) {
                                            long j = epochMilli;
                                            ekrw ekrwVarH2 = ayrm.a.h();
                                            ekrwVarH2.X(eksq.a, "BugleDataModel");
                                            ekrd ekrdVar3 = (ekrd) ekrwVarH2;
                                            ekrdVar3.X(cqnc.b, messageCoreData2.C());
                                            ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/datamodel/actionhelpers/SendMessageActionQueuer", "uploadLocalDatabaseForSendingRcs", 823, "SendMessageActionQueuer.java")).M("Fast path sending modified message status. oldStatus: %s, newStatus: %s, timestamp: %s, oldReceivedTimestamp: %s, newReceivedTimestamp: %s, oldSentTimestamp: %s, newSentTimestamp: %s", Integer.valueOf(i2), Integer.valueOf(bindData.s()), Long.valueOf(j), Long.valueOf(messageCoreData2.o()), Long.valueOf(bindData.w()), Long.valueOf(messageCoreData2.r()), Long.valueOf(bindData.z()));
                                            messageCoreData2.bU(bindData.s());
                                            messageCoreData2.bL(bindData.w());
                                            messageCoreData2.bQ(bindData.z());
                                        }
                                        this.a.b(messageCoreData2, null, false, Optional.empty());
                                    }
                                });
                                eieuVarK2.close();
                                DoNothingAction doNothingAction = new DoNothingAction();
                                doNothingAction.v.t("message", messageCoreData);
                                actionG = G != 0 ? doNothingAction : null;
                                eieuVarK.close();
                            } finally {
                            }
                        } finally {
                        }
                    } else {
                        f(messageCoreData, epochMilli, axcyVarE);
                        eieuVarK = eiiy.k("SendMessageActionQueuer::updateMessageAndStatus");
                        try {
                            boolean zH = h(messageCoreData, null, false, Optional.empty());
                            eieuVarK.close();
                            if (zH) {
                                actionG = g(messageCoreData, axcyVarE);
                            }
                        } finally {
                        }
                    }
                }
            }
            eieuVarK3.close();
            return actionG;
        } finally {
        }
    }
}
