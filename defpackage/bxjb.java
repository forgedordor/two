package defpackage;

import android.database.sqlite.SQLiteConstraintException;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import j$.util.Collection;
import j$.util.Optional;
import j$.util.function.Function$CC;
import j$.util.stream.Stream;
import java.util.List;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bxjb {
    private static final cqce b = cqce.g("BugleDataModel", "ParticipantRecoveryOperation");
    public final fcsu a;
    private final fcsu c;
    private final fcsu d;
    private final fcsu e;
    private final cmqj f;
    private final fcsu g;
    private final fcsu h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bxjb(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, cmqj cmqjVar, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6) {
        this.c = fcsuVar;
        this.d = fcsuVar2;
        this.e = fcsuVar3;
        this.f = cmqjVar;
        this.a = fcsuVar4;
        this.g = fcsuVar5;
        this.h = fcsuVar6;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ekgb a(List list) {
        Stream map = Collection.EL.stream(list).map(new Function() { // from class: bxix
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((alrj) this.a.a.b()).c((String) obj, new ejxr() { // from class: bxiw
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return Optional.empty();
                    }
                });
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        int i = ekgb.d;
        return (ekgb) map.collect(ekcv.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Optional b(ConversationIdType conversationIdType, int i, int i2) {
        long j;
        ekgb ekgbVar;
        cqce cqceVar = b;
        cqbd cqbdVarE = cqceVar.e();
        cqbdVarE.I("Failed to resolve recipientsFromBugle, resorting to lookup with Telephony.");
        cqbdVarE.c(conversationIdType);
        cqbdVarE.r();
        long jB = ((cmot) this.c.b()).b(conversationIdType);
        eieu eieuVarK = eiiy.k("ParticipantRecoveryOperations#getLatestMessageWithNonNullUriForConversation");
        try {
            baxe baxeVar = (baxe) this.d.b();
            String[] strArr = MessagesTable.a;
            brec brecVar = new brec();
            brecVar.m(conversationIdType);
            brecVar.ac();
            MessageCoreData messageCoreDataN = baxeVar.n(new brdv(brecVar));
            eieuVarK.close();
            String str = (String) Optional.ofNullable(messageCoreDataN).map(new Function() { // from class: bxiy
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return ((MessageCoreData) obj).u();
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            }).map(new Function() { // from class: bxiz
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return ((Uri) obj).toString();
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            }).orElse("");
            if (jB != -1) {
                j = jB;
            } else {
                if (TextUtils.isEmpty(str)) {
                    cqbd cqbdVarE2 = cqceVar.e();
                    cqbdVarE2.I("Telephony recipient lookup doomed to failure, skipping.");
                    cqbdVarE2.c(conversationIdType);
                    cqbdVarE2.z("threadId", -1L);
                    cqbdVarE2.A("messageUri", str);
                    cqbdVarE2.r();
                    int i3 = ekgb.d;
                    ekgbVar = ekoe.a;
                    if (ekgbVar.size() != i) {
                        ((ains) this.e.b()).e("Bugle.Datamodel.Operations.EmptyRecipient.RecoveringFromTelephony", 1);
                        cqbd cqbdVarA = cqceVar.a();
                        cqbdVarA.I("Successfully resolved recipientsFromBugle from Telephony.");
                        cqbdVarA.c(conversationIdType);
                        cqbdVarA.r();
                        return Optional.of(ekgbVar);
                    }
                    if (ekgbVar.size() > i2) {
                        ((ains) this.e.b()).e("Bugle.Datamodel.Operations.EmptyRecipient.RecoveringFromTelephony", 2);
                        cqbd cqbdVarE3 = cqceVar.e();
                        cqbdVarE3.I("Resolved more recipientsFromBugle from Telephony than from Bugle (but not all).");
                        cqbdVarE3.c(conversationIdType);
                        cqbdVarE3.y("resolvedParticipantsFromBugle", i2);
                        cqbdVarE3.y("resolvedParticipantsFromTelephony", ekgbVar.size());
                        cqbdVarE3.y("expectedParticipants", i);
                        cqbdVarE3.r();
                        return Optional.of(ekgbVar);
                    }
                    ((ains) this.e.b()).e("Bugle.Datamodel.Operations.EmptyRecipient.RecoveringFromTelephony", 3);
                    cqbd cqbdVarE4 = cqceVar.e();
                    cqbdVarE4.I("Resolved no more recipientsFromBugle from Telephony than from Bugle.");
                    cqbdVarE4.c(conversationIdType);
                    cqbdVarE4.y("resolvedParticipantsFromBugle", i2);
                    cqbdVarE4.y("resolvedParticipantsFromTelephony", ekgbVar.size());
                    cqbdVarE4.y("expectedParticipants", i);
                    cqbdVarE4.r();
                    return Optional.empty();
                }
                j = -1;
            }
            if (messageCoreDataN != null) {
                messageCoreDataN.v();
            }
            Stream map = Collection.EL.stream(this.f.w(cmmo.c, j, str, null).b).map(new Function() { // from class: bxja
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    cczv cczvVar = alvx.a;
                    return ejwk.b(((alqm) obj).k(((Boolean) new alvr().get()).booleanValue()));
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            int i4 = ekgb.d;
            ekgbVar = (ekgb) map.collect(ekcv.a);
            if (ekgbVar.size() != i) {
            }
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(List list, List list2) {
        int i;
        if (list.size() != 1) {
            cqbd cqbdVarA = b.a();
            cqbdVarA.I("Skip participants restoration");
            cqbdVarA.y("participantsInConversation", list.size());
            cqbdVarA.r();
            ((ains) this.e.b()).e("Bugle.Datamodel.Operations.EmptyRecipient.RestoreDestinations", 1);
            return;
        }
        int iB = 0;
        final String strR = ((ParticipantsTable.BindData) list.get(0)).R();
        boolean z = list2.size() != 1;
        bsbs bsbsVarF = ParticipantsTable.f();
        bsbsVarF.ap("restoreDestinationsInParticipants");
        if (z) {
            bsbsVarF.N("ʼUNKNOWN_SENDER!ʼ");
            bsbsVarF.H("ʼUNKNOWN_SENDER!ʼ");
            bsbsVarF.r("ʼUNKNOWN_SENDER!ʼ");
            i = 2;
        } else {
            alqm alqmVar = (alqm) list2.get(0);
            fcsu fcsuVar = this.a;
            alqm alqmVarK = ((alrj) fcsuVar.b()).k(alqmVar);
            cczv cczvVar = alvx.a;
            boolean zA = aqbd.a();
            alqm alqmVarI = ((alrj) fcsuVar.b()).i(alqmVarK, !zA);
            bsbsVarF.N(alqmVar.n());
            bsbsVarF.H(alqmVarK.n());
            bsbsVarF.r(alqmVarI.G(zA).toString());
            i = 3;
        }
        bsbsVarF.U(new Function() { // from class: bxiv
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
                bsbxVar.k(strR);
                bsbxVar.v(-2);
                return bsbxVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        try {
            iB = ((Boolean) ((cczi) bbcb.b.get()).e()).booleanValue() ? ((bbce) this.g.b()).b(bsbsVarF, bbcx.g) : ((Boolean) ((cczi) bbcb.a.get()).e()).booleanValue() ? ((bbce) this.g.b()).a(bsbsVarF.b()) : bsbsVarF.b().e();
            if (iB == 0) {
                i = 4;
            }
        } catch (SQLiteConstraintException e) {
            i = true != z ? 5 : 6;
            cqbd cqbdVarE = b.e();
            cqbdVarE.I("Participants constraint failed");
            cqbdVarE.y("restoreCounterKey", i);
            cqbdVarE.s(e);
        }
        ((ains) this.e.b()).e("Bugle.Datamodel.Operations.EmptyRecipient.RestoreDestinations", i);
        cqbd cqbdVarA2 = b.a();
        cqbdVarA2.I("Participant restored");
        cqbdVarA2.f(strR);
        cqbdVarA2.y("updatedCount", iB);
        cqbdVarA2.y("telephonyRecipients", list2.size());
        cqbdVarA2.y("restoreCounterKey", i);
        cqbdVarA2.r();
    }
}
