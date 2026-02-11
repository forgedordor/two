package com.google.android.apps.messaging.shared.datamodel.action;

import android.app.RemoteInput;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityId;
import com.google.android.apps.messaging.shared.datamodel.action.NoConfirmationMessageSendAction;
import com.google.android.apps.messaging.shared.datamodel.action.common.Action;
import com.google.android.apps.messaging.shared.datamodel.data.common.DeviceData;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.message.part.MessagePartCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.suggestions.SmartSuggestionData;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import com.google.android.ims.rcsservice.businessinfo.BasePaymentResult;
import defpackage.ains;
import defpackage.akbs;
import defpackage.alwh;
import defpackage.aofa;
import defpackage.arak;
import defpackage.athg;
import defpackage.auvh;
import defpackage.avmp;
import defpackage.axcy;
import defpackage.axsn;
import defpackage.aylz;
import defpackage.aymo;
import defpackage.aypg;
import defpackage.aypj;
import defpackage.aypn;
import defpackage.bakt;
import defpackage.barn;
import defpackage.baxe;
import defpackage.bbdl;
import defpackage.bbfa;
import defpackage.cgbn;
import defpackage.cgfy;
import defpackage.cggb;
import defpackage.cggc;
import defpackage.cgqn;
import defpackage.cogw;
import defpackage.cqce;
import defpackage.cqdr;
import defpackage.cqnc;
import defpackage.cqtf;
import defpackage.crbi;
import defpackage.crif;
import defpackage.crny;
import defpackage.crof;
import defpackage.eieu;
import defpackage.eiiy;
import defpackage.ejxk;
import defpackage.ekcv;
import defpackage.ekgb;
import defpackage.ekoe;
import defpackage.ekrd;
import defpackage.ekrg;
import defpackage.ekrw;
import defpackage.ekrz;
import defpackage.eksl;
import defpackage.eksp;
import defpackage.eksq;
import defpackage.elgm;
import defpackage.elky;
import defpackage.elny;
import defpackage.elqn;
import defpackage.evvp;
import defpackage.evxc;
import defpackage.eyzv;
import defpackage.ezai;
import defpackage.fcsu;
import defpackage.febt;
import defpackage.fhaz;
import j$.util.Collection;
import j$.util.Optional;
import j$.util.function.Function$CC;
import j$.util.stream.Stream;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class NoConfirmationMessageSendAction extends Action<Void> implements Parcelable {
    private final fcsu A;
    private final fcsu B;
    private final fcsu C;
    private final fcsu D;
    public final fcsu a;
    private final cgbn e;
    private final aypg f;
    private final fcsu g;
    private final fcsu h;
    private final Context i;
    private final avmp j;
    private final fcsu k;
    private final ains l;
    private final cggc m;
    private final aypj n;
    private final fcsu o;
    private final fcsu p;
    private final cogw q;
    private final fcsu r;
    private final fcsu s;
    private static final eksp b = eksp.c("BugleNotifications");
    private static final cqce c = cqce.g("Bugle", "NoConfirmationMessageSendAction");
    private static final ekrg d = ekrg.c("com/google/android/apps/messaging/shared/datamodel/action/NoConfirmationMessageSendAction");
    public static final Parcelable.Creator<Action<Void>> CREATOR = new axsn();

    /* compiled from: PG */
    public interface a {
        aypn bb();
    }

    /* compiled from: PG */
    public interface b {
        aypg aV();

        aypj aX();

        cgbn bY();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public NoConfirmationMessageSendAction(Context context, fcsu fcsuVar, avmp avmpVar, fcsu fcsuVar2, ains ainsVar, fcsu fcsuVar3, fcsu fcsuVar4, cggc cggcVar, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8, fcsu fcsuVar9, cogw cogwVar, fcsu fcsuVar10, fcsu fcsuVar11, fcsu fcsuVar12) {
        super(elgm.NO_CONFIRMATION_MESSAGE_SEND_ACTION);
        this.s = fcsuVar;
        this.A = fcsuVar11;
        b bVar = (b) cqtf.a(b.class);
        this.e = bVar.bY();
        this.f = bVar.aV();
        this.r = fcsuVar8;
        this.i = context;
        this.j = avmpVar;
        this.k = fcsuVar2;
        this.l = ainsVar;
        this.g = fcsuVar3;
        this.h = fcsuVar4;
        this.m = cggcVar;
        this.a = fcsuVar5;
        this.o = fcsuVar6;
        this.p = fcsuVar7;
        this.q = cogwVar;
        this.D = fcsuVar10;
        this.n = bVar.aX();
        this.B = fcsuVar9;
        this.C = fcsuVar12;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static String h(Intent intent, String str) {
        Bundle resultsFromIntent;
        CharSequence charSequence;
        String stringExtra = intent.getStringExtra(str);
        return (stringExtra != null || (resultsFromIntent = RemoteInput.getResultsFromIntent(intent)) == null || (charSequence = resultsFromIntent.getCharSequence(str)) == null) ? stringExtra : charSequence.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void j(fhaz fhazVar, evvp evvpVar, febt febtVar) {
        ((aylz) this.o.b()).b(fhazVar, null, 10, 21, 44, Optional.of(febtVar), evvpVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.apps.messaging.shared.datamodel.action.common.Action
    public final eieu a() {
        return eiiy.k("NoConfirmationMessageSendAction");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:103:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x04bc  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0503 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x053c  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0544  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x03e7  */
    @Override // com.google.android.apps.messaging.shared.datamodel.action.common.Action
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ Object b() {
        int iE;
        SelfIdentityId selfIdentityId;
        ekgb ekgbVar;
        Intent intent;
        boolean z;
        elny elnyVar;
        fhaz fhazVar;
        evvp evvpVar;
        int i;
        Intent intent2;
        fhaz fhazVar2;
        febt febtVar;
        evvp evvpVar2;
        evvp evvpVar3;
        int i2;
        Intent intent3;
        Optional optionalEmpty;
        int iIntValue;
        aymo aymoVar = this.v;
        Intent intent4 = (Intent) aymoVar.h("notification_intent");
        fhaz fhazVarA = cqdr.a();
        evvp evvpVarC = evxc.c(this.q.f().toEpochMilli());
        febt febtVar2 = febt.BUGLE_SENDING_INTERNAL_STATUS_UNSPECIFIED;
        Bundle extras = intent4.getExtras();
        extras.getClass();
        ConversationIdType conversationIdTypeB = barn.b(intent4.getStringExtra("conversation_id"));
        SelfIdentityId selfIdentityIdC = aofa.c(intent4.getStringExtra("self_id"));
        boolean booleanExtra = intent4.getBooleanExtra("requires_mms", false);
        boolean booleanExtra2 = intent4.getBooleanExtra("has_rbm_bot_recipient", false);
        String strH = h(intent4, "android.intent.extra.TEXT");
        String strH2 = h(intent4, "android.intent.extra.SUBJECT");
        ekrg ekrgVar = d;
        ekrw ekrwVarH = ekrgVar.h();
        ekrz ekrzVar = eksq.a;
        ekrwVarH.X(ekrzVar, "Bugle");
        ekrd ekrdVar = (ekrd) ekrwVarH;
        ekrz ekrzVar2 = cqnc.w;
        ekrdVar.X(ekrzVar2, Integer.valueOf(extras.getInt("subscription")));
        ekrdVar.X(cqnc.s, conversationIdTypeB);
        ekrdVar.X(cqnc.p, intent4.getStringExtra("self_id"));
        ekrdVar.X(cqnc.aa, intent4);
        String str = strH;
        ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/datamodel/action/NoConfirmationMessageSendAction", "executeAction", BasePaymentResult.ERROR_REQUEST_FAILED, "NoConfirmationMessageSendAction.java")).q("Executing NoConfirmationMessageSendAction based on information from a NO_CONFIRMATION_MESSAGE_INTENT.");
        if (selfIdentityIdC == null) {
            iE = extras.getInt("subscription", -1);
        } else {
            axcy axcyVarC = ((bbdl) this.r.b()).c(selfIdentityIdC);
            iE = axcyVarC != null ? axcyVarC.e() : -1;
        }
        if (iE < 0) {
            ekrw ekrwVarJ = ekrgVar.j();
            ekrwVarJ.X(ekrzVar, "Bugle");
            ekrd ekrdVar2 = (ekrd) ekrwVarJ;
            ekrdVar2.X(ekrzVar2, Integer.valueOf(iE));
            ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/datamodel/action/NoConfirmationMessageSendAction", "executeAction", 213, "NoConfirmationMessageSendAction.java")).q("Replace invalid subId.");
            fcsu fcsuVar = this.s;
            final List listM = ((crny) fcsuVar.b()).m();
            if (listM.isEmpty()) {
                ekrw ekrwVarJ2 = ekrgVar.j();
                ekrwVarJ2.X(ekrzVar, "Bugle");
                ((ekrd) ((ekrd) ekrwVarJ2).h("com/google/android/apps/messaging/shared/datamodel/action/NoConfirmationMessageSendAction", "executeAction", 218, "NoConfirmationMessageSendAction.java")).q("Attempt to send a no confirmation message without any sims, aborting the message.");
                j(fhazVarA, evvpVarC, febt.BUGLE_SENDING_INTERNAL_STATUS_NOT_SENT_MISSING_SUB_ID);
            } else {
                if (listM.size() == 1) {
                    iIntValue = ((crof) listM.get(0)).a();
                    if (iIntValue < 0) {
                        ekrw ekrwVarJ3 = ekrgVar.j();
                        ekrwVarJ3.X(ekrzVar, "Bugle");
                        ((ekrd) ((ekrd) ekrwVarJ3).h("com/google/android/apps/messaging/shared/datamodel/action/NoConfirmationMessageSendAction", "executeAction", 231, "NoConfirmationMessageSendAction.java")).q("Only one subscription is active, but sub id still is invalid");
                    }
                    selfIdentityId = selfIdentityIdC;
                } else {
                    if (conversationIdTypeB.b()) {
                        ekrw ekrwVarJ4 = ekrgVar.j();
                        ekrwVarJ4.X(ekrzVar, "Bugle");
                        selfIdentityId = selfIdentityIdC;
                        ((ekrd) ((ekrd) ekrwVarJ4).h("com/google/android/apps/messaging/shared/datamodel/action/NoConfirmationMessageSendAction", "determineSelfSubIdFromConversation", 420, "NoConfirmationMessageSendAction.java")).q("Can't get sub Id from conversation, conversation id is empty.");
                        optionalEmpty = Optional.empty();
                    } else {
                        selfIdentityId = selfIdentityIdC;
                        SelfIdentityId selfIdentityIdI = ((bakt) this.B.b()).i(conversationIdTypeB);
                        axcy axcyVarC2 = selfIdentityIdI != null ? ((bbdl) this.r.b()).c(selfIdentityIdI) : null;
                        if (axcyVarC2 == null) {
                            ekrw ekrwVarJ5 = ekrgVar.j();
                            ekrwVarJ5.X(ekrzVar, "Bugle");
                            ((ekrd) ((ekrd) ekrwVarJ5).h("com/google/android/apps/messaging/shared/datamodel/action/NoConfirmationMessageSendAction", "determineSelfSubIdFromConversation", 431, "NoConfirmationMessageSendAction.java")).q("Can't get sub Id from conversation, self id is invalid.");
                            optionalEmpty = Optional.empty();
                        } else {
                            int iE2 = axcyVarC2.e();
                            if (iE2 >= 0) {
                                ekrw ekrwVarE = ekrgVar.e();
                                ekrwVarE.X(ekrzVar, "Bugle");
                                ((ekrd) ((ekrd) ekrwVarE).h("com/google/android/apps/messaging/shared/datamodel/action/NoConfirmationMessageSendAction", "determineSelfSubIdFromConversation", 436, "NoConfirmationMessageSendAction.java")).q("using subId from conversation selected identity");
                                optionalEmpty = Optional.of(Integer.valueOf(iE2));
                            } else {
                                ekrw ekrwVarJ6 = ekrgVar.j();
                                ekrwVarJ6.X(ekrzVar, "Bugle");
                                ((ekrd) ((ekrd) ekrwVarJ6).h("com/google/android/apps/messaging/shared/datamodel/action/NoConfirmationMessageSendAction", "determineSelfSubIdFromConversation", 439, "NoConfirmationMessageSendAction.java")).q("Conversation has selected identity with invalid sub id, falling back to system default.");
                                int iF = ((crny) fcsuVar.b()).f();
                                if (iF >= 0) {
                                    optionalEmpty = Optional.of(Integer.valueOf(iF));
                                } else {
                                    ekrw ekrwVarJ7 = ekrgVar.j();
                                    ekrwVarJ7.X(ekrzVar, "Bugle");
                                    ((ekrd) ((ekrd) ekrwVarJ7).h("com/google/android/apps/messaging/shared/datamodel/action/NoConfirmationMessageSendAction", "determineSelfSubIdFromConversation", 446, "NoConfirmationMessageSendAction.java")).q("System default sub id is invalid for no confirmation action.");
                                    optionalEmpty = Optional.empty();
                                }
                            }
                        }
                    }
                    iIntValue = ((Integer) optionalEmpty.orElseGet(new Supplier() { // from class: axsk
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Supplier
                        public final Object get() {
                            Parcelable.Creator<Action<Void>> creator = NoConfirmationMessageSendAction.CREATOR;
                            return Integer.valueOf(((crof) listM.get(0)).a());
                        }
                    })).intValue();
                }
                iE = iIntValue;
                if (iE < 0) {
                    ekrw ekrwVarJ8 = ekrgVar.j();
                    ekrwVarJ8.X(ekrzVar, "Bugle");
                    ekrd ekrdVar3 = (ekrd) ekrwVarJ8;
                    ekrdVar3.X(ekrzVar2, Integer.valueOf(iE));
                    ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/datamodel/action/NoConfirmationMessageSendAction", "executeAction", 244, "NoConfirmationMessageSendAction.java")).q("Couldn't determine subId, aborting the message.");
                    j(fhazVarA, evvpVarC, febt.BUGLE_SENDING_INTERNAL_STATUS_NOT_SENT_MISSING_SUB_ID);
                }
            }
            return null;
        }
        selfIdentityId = selfIdentityIdC;
        final int i3 = iE;
        ArrayList parcelableArrayList = extras.getParcelableArrayList("message_parts");
        if (((arak) this.D.b()).a() && parcelableArrayList != null) {
            int size = parcelableArrayList.size();
            for (int i4 = 0; i4 < size; i4++) {
                MessagePartCoreData messagePartCoreData = (MessagePartCoreData) parcelableArrayList.get(i4);
                if (messagePartCoreData.aX()) {
                    messagePartCoreData.aD(athg.c());
                }
            }
        }
        Uri data = intent4.getData();
        if (data == null) {
            int i5 = ekgb.d;
            ekgbVar = ekoe.a;
        } else {
            String schemeSpecificPart = data.getSchemeSpecificPart();
            int iIndexOf = schemeSpecificPart.indexOf(63);
            if (iIndexOf != -1) {
                schemeSpecificPart = schemeSpecificPart.substring(0, iIndexOf);
            }
            Stream map = Collection.EL.stream(ejxk.b(',').a().i(alwh.d(schemeSpecificPart))).map(new Function() { // from class: axsm
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return ((alrj) this.a.a.b()).u((String) obj, i3);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            int i6 = ekgb.d;
            ekgbVar = (ekgb) map.collect(ekcv.a);
        }
        if (ekgbVar.isEmpty() && conversationIdTypeB.b()) {
            ((eksl) ((eksl) b.h()).h("com/google/android/apps/messaging/shared/datamodel/action/NoConfirmationMessageSendAction", "executeAction", 270, "NoConfirmationMessageSendAction.java")).q("No conversationId or recipient, message not sent");
            j(fhazVarA, evvpVarC, febt.BUGLE_SENDING_INTERNAL_STATUS_NOT_SENT);
        } else if (((akbs) this.C.b()).g(conversationIdTypeB, !ekgbVar.isEmpty() ? ekgbVar : (ekgb) Collection.EL.stream(((bakt) this.B.b()).y(Optional.empty(), conversationIdTypeB)).map(new Function() { // from class: axsl
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((alrj) this.a.a.b()).q((ParticipantsTable.BindData) obj);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).collect(ekcv.a), true)) {
            if (extras.getBoolean("showUI", false)) {
                this.j.j(this.i);
                fhazVar2 = fhazVarA;
                evvpVar2 = evvpVarC;
                febtVar = febtVar2;
            } else if (TextUtils.isEmpty(str) && (parcelableArrayList == null || parcelableArrayList.isEmpty())) {
                ((eksl) ((eksl) b.h()).h("com/google/android/apps/messaging/shared/datamodel/action/NoConfirmationMessageSendAction", "executeAction", 305, "NoConfirmationMessageSendAction.java")).q("No message or attachments, message not sent");
                j(fhazVarA, evvpVarC, febt.BUGLE_SENDING_INTERNAL_STATUS_NOT_SENT);
            } else {
                elny elnyVarB = elny.b(aymoVar.a("bugle_message_source"));
                if (elnyVarB == elny.UNKNOWN_BUGLE_MESSAGE_SOURCE) {
                    intent = intent4;
                    if (intent.getBooleanExtra("via_wearable", false)) {
                        elnyVarB = elny.OBSOLETE_WEARABLE_REPLY;
                    } else {
                        ClipData clipData = intent.getClipData();
                        if (clipData == null) {
                            intent3 = null;
                            z = false;
                            elnyVarB = (intent3 != null && intent3.getExtras().getInt("android.remoteinput.resultsSource", z ? 1 : 0) == 1) ? elny.PHONE_SMART_REPLY : elny.PHONE_QUICK_REPLY;
                            DeviceData deviceData = intent.getBooleanExtra("via_wearable", z) ? new DeviceData(elky.WEARABLE) : null;
                            if (elnyVarB == elny.PHONE_SMART_REPLY) {
                                ((eksl) ((eksl) b.h()).h("com/google/android/apps/messaging/shared/datamodel/action/NoConfirmationMessageSendAction", "executeAction", 329, "NoConfirmationMessageSendAction.java")).q("User replying through smart reply");
                                ((ains) ((cgqn) this.A.b()).a.b()).c("Bugle.Notifications2o.IncomingMessage.SystemSmartSuggestion.Clicked.Count");
                                MessageCoreData messageCoreDataO = ((baxe) this.g.b()).o(conversationIdTypeB);
                                if (messageCoreDataO == null) {
                                    c.r("Can't match suggestion. messageData was null.");
                                    elnyVar = elnyVarB;
                                    fhazVar = fhazVarA;
                                    evvpVar = evvpVarC;
                                    i = i3;
                                    boolean booleanExtra3 = intent.getBooleanExtra("via_notification", false);
                                    aypg aypgVar = this.f;
                                    febt febtVar3 = febt.BUGLE_SENDING_INTERNAL_STATUS_INSERTING_MESSAGE_FOR_SEND;
                                    intent2 = intent;
                                    fhaz fhazVar3 = fhazVar;
                                    fhazVar2 = fhazVar3;
                                    aypgVar.b(i, ekgbVar, str, strH2, conversationIdTypeB, selfIdentityId, booleanExtra, booleanExtra2, elnyVar, deviceData, intent.getBooleanExtra("via_quickreply", false), parcelableArrayList, booleanExtra3, fhazVar3).z();
                                    if (!conversationIdTypeB.b() && booleanExtra3) {
                                        eksl ekslVar = (eksl) b.h();
                                        ekslVar.X(cqnc.r, conversationIdTypeB.toString());
                                        ((eksl) ekslVar.h("com/google/android/apps/messaging/shared/datamodel/action/NoConfirmationMessageSendAction", "executeAction", 399, "NoConfirmationMessageSendAction.java")).q("Initiating mark as read from notification quick reply");
                                        this.n.j(conversationIdTypeB);
                                        this.e.f().a(conversationIdTypeB);
                                    }
                                    if (intent2.getBooleanExtra("via_quickreply", false)) {
                                        this.l.c("Bugle.Notification.QuickReply.Count");
                                    } else {
                                        ((eksl) ((eksl) b.h()).h("com/google/android/apps/messaging/shared/datamodel/action/NoConfirmationMessageSendAction", "executeAction", 406, "NoConfirmationMessageSendAction.java")).q("Initiating notification refresh from NoConfirmationMessageSendAction");
                                        cggc cggcVar = this.m;
                                        cgfy cgfyVar = (cgfy) cggb.a.createBuilder();
                                        cgfyVar.copyOnWrite();
                                        cggb.a((cggb) cgfyVar.instance);
                                        cggcVar.d((cggb) cgfyVar.build());
                                    }
                                    febtVar = febtVar3;
                                    evvpVar2 = evvpVar;
                                } else {
                                    fcsu fcsuVar2 = this.h;
                                    List listH = ((crif) fcsuVar2.b()).h(messageCoreDataO.C());
                                    elnyVar = elnyVarB;
                                    int i7 = 0;
                                    while (i7 < ((ekoe) listH).c) {
                                        SmartSuggestionData smartSuggestionData = (SmartSuggestionData) listH.get(i7);
                                        fhaz fhazVar4 = fhazVarA;
                                        String strD = smartSuggestionData.d();
                                        if (!bbfa.c(smartSuggestionData) || strD == null) {
                                            evvpVar3 = evvpVarC;
                                        } else {
                                            evvpVar3 = evvpVarC;
                                            String str2 = str;
                                            if (strD.equals(str2)) {
                                                str = str2;
                                                ((crif) fcsuVar2.b()).n(smartSuggestionData, ezai.CLICKED);
                                                i2 = i3;
                                                auvh.h(((crbi) this.k.b()).m(smartSuggestionData, elqn.P2P_SUGGESTION_CLICK, eyzv.NOTIFICATION_VIEW));
                                                i7++;
                                                fhazVarA = fhazVar4;
                                                evvpVarC = evvpVar3;
                                                i3 = i2;
                                            } else {
                                                str = str2;
                                            }
                                        }
                                        i2 = i3;
                                        i7++;
                                        fhazVarA = fhazVar4;
                                        evvpVarC = evvpVar3;
                                        i3 = i2;
                                    }
                                    fhazVar = fhazVarA;
                                    evvpVar = evvpVarC;
                                    i = i3;
                                    c.r("No matching suggestion text found.");
                                    boolean booleanExtra32 = intent.getBooleanExtra("via_notification", false);
                                    aypg aypgVar2 = this.f;
                                    febt febtVar32 = febt.BUGLE_SENDING_INTERNAL_STATUS_INSERTING_MESSAGE_FOR_SEND;
                                    intent2 = intent;
                                    fhaz fhazVar32 = fhazVar;
                                    fhazVar2 = fhazVar32;
                                    aypgVar2.b(i, ekgbVar, str, strH2, conversationIdTypeB, selfIdentityId, booleanExtra, booleanExtra2, elnyVar, deviceData, intent.getBooleanExtra("via_quickreply", false), parcelableArrayList, booleanExtra32, fhazVar32).z();
                                    if (!conversationIdTypeB.b()) {
                                        eksl ekslVar2 = (eksl) b.h();
                                        ekslVar2.X(cqnc.r, conversationIdTypeB.toString());
                                        ((eksl) ekslVar2.h("com/google/android/apps/messaging/shared/datamodel/action/NoConfirmationMessageSendAction", "executeAction", 399, "NoConfirmationMessageSendAction.java")).q("Initiating mark as read from notification quick reply");
                                        this.n.j(conversationIdTypeB);
                                        this.e.f().a(conversationIdTypeB);
                                    }
                                    if (intent2.getBooleanExtra("via_quickreply", false)) {
                                    }
                                    febtVar = febtVar32;
                                    evvpVar2 = evvpVar;
                                }
                            } else {
                                elnyVar = elnyVarB;
                                fhazVar = fhazVarA;
                                evvpVar = evvpVarC;
                                i = i3;
                                boolean booleanExtra322 = intent.getBooleanExtra("via_notification", false);
                                aypg aypgVar22 = this.f;
                                febt febtVar322 = febt.BUGLE_SENDING_INTERNAL_STATUS_INSERTING_MESSAGE_FOR_SEND;
                                intent2 = intent;
                                fhaz fhazVar322 = fhazVar;
                                fhazVar2 = fhazVar322;
                                aypgVar22.b(i, ekgbVar, str, strH2, conversationIdTypeB, selfIdentityId, booleanExtra, booleanExtra2, elnyVar, deviceData, intent.getBooleanExtra("via_quickreply", false), parcelableArrayList, booleanExtra322, fhazVar322).z();
                                if (!conversationIdTypeB.b()) {
                                }
                                if (intent2.getBooleanExtra("via_quickreply", false)) {
                                }
                                febtVar = febtVar322;
                                evvpVar2 = evvpVar;
                            }
                        } else {
                            ClipDescription description = clipData.getDescription();
                            if (description.hasMimeType("text/vnd.android.intent") && description.getLabel().toString().equals("android.remoteinput.results")) {
                                z = false;
                                intent3 = clipData.getItemAt(0).getIntent();
                            }
                            if (intent3 != null) {
                                if (intent.getBooleanExtra("via_wearable", z)) {
                                }
                                if (elnyVarB == elny.PHONE_SMART_REPLY) {
                                }
                            }
                        }
                    }
                } else {
                    intent = intent4;
                }
                z = false;
                if (intent.getBooleanExtra("via_wearable", z)) {
                }
                if (elnyVarB == elny.PHONE_SMART_REPLY) {
                }
            }
            j(fhazVar2, evvpVar2, febtVar);
        } else {
            ((eksl) ((eksl) b.h()).h("com/google/android/apps/messaging/shared/datamodel/action/NoConfirmationMessageSendAction", "executeAction", 294, "NoConfirmationMessageSendAction.java")).t("Conversation not approved by parent. Cannot use NoConfirmationMessageSendAction to send messages. ConversationId=%s", conversationIdTypeB);
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.apps.messaging.shared.datamodel.action.common.Action
    public final String c() {
        return "Bugle.DataModel.Action.NoConfirmationMessageSend.ExecuteAction.Latency";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C(parcel, i);
    }

    public NoConfirmationMessageSendAction(Context context, fcsu fcsuVar, avmp avmpVar, fcsu fcsuVar2, ains ainsVar, fcsu fcsuVar3, fcsu fcsuVar4, cggc cggcVar, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8, fcsu fcsuVar9, fcsu fcsuVar10, fcsu fcsuVar11, cogw cogwVar, fcsu fcsuVar12, Parcel parcel) {
        super(parcel, elgm.NO_CONFIRMATION_MESSAGE_SEND_ACTION);
        this.s = fcsuVar;
        this.A = fcsuVar11;
        b bVar = (b) cqtf.a(b.class);
        this.e = bVar.bY();
        this.f = bVar.aV();
        this.r = fcsuVar8;
        this.i = context;
        this.j = avmpVar;
        this.k = fcsuVar2;
        this.l = ainsVar;
        this.g = fcsuVar3;
        this.h = fcsuVar4;
        this.m = cggcVar;
        this.a = fcsuVar5;
        this.o = fcsuVar6;
        this.p = fcsuVar7;
        this.q = cogwVar;
        this.D = fcsuVar12;
        this.n = bVar.aX();
        this.B = fcsuVar9;
        this.C = fcsuVar10;
    }
}
