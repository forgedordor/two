package com.google.android.apps.messaging.shared.datamodel.action;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.android.vcard.VCardConstants;
import com.google.android.apps.messaging.shared.datamodel.action.common.Action;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;
import com.google.android.ims.util.common.RcsIntents;
import defpackage.avos;
import defpackage.avpc;
import defpackage.aybw;
import defpackage.aybx;
import defpackage.aymo;
import defpackage.bakt;
import defpackage.barn;
import defpackage.bary;
import defpackage.basd;
import defpackage.baxe;
import defpackage.bbca;
import defpackage.bwwe;
import defpackage.bxlc;
import defpackage.chvp;
import defpackage.cmpf;
import defpackage.cogw;
import defpackage.cqbd;
import defpackage.cqce;
import defpackage.crhj;
import defpackage.dflj;
import defpackage.eieu;
import defpackage.eiiy;
import defpackage.elgm;
import defpackage.fcsu;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ReceiveRbmSuggestionsAction extends Action<Void> implements Parcelable {
    private final fcsu b;
    private final fcsu c;
    private final fcsu d;
    private final fcsu e;
    private final fcsu f;
    private final cogw g;
    private final bxlc h;
    private final fcsu i;
    private final fcsu j;
    private static final cqce a = cqce.g("Bugle", "ReceiveRbmSuggestionsAction");
    public static final Parcelable.Creator<Action<Void>> CREATOR = new aybw();

    /* compiled from: PG */
    public interface a {
        aybx ie();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ReceiveRbmSuggestionsAction(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, cogw cogwVar, bxlc bxlcVar, fcsu fcsuVar6, fcsu fcsuVar7, Bundle bundle) {
        super(bundle, elgm.RECEIVE_CONVERSATION_SUGGESTIONS_ACTION);
        this.b = fcsuVar;
        this.c = fcsuVar2;
        this.d = fcsuVar3;
        this.e = fcsuVar4;
        this.f = fcsuVar5;
        this.g = cogwVar;
        this.h = bxlcVar;
        this.i = fcsuVar6;
        this.j = fcsuVar7;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean H(ConversationSuggestion conversationSuggestion) {
        return conversationSuggestion.getSuggestionType() == 5 && !TextUtils.isEmpty(conversationSuggestion.getPropertyValue(ConversationSuggestion.SUGGESTION_PROPERTY_DISPLAY_TEXT));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean I(ConversationSuggestion conversationSuggestion) {
        return (conversationSuggestion.getSuggestionType() != 1 || TextUtils.isEmpty(conversationSuggestion.getPropertyValue(ConversationSuggestion.SUGGESTION_PROPERTY_DISPLAY_TEXT)) || TextUtils.isEmpty(conversationSuggestion.getPropertyValue(ConversationSuggestion.SUGGESTION_PROPERTY_WEB_URI))) ? false : true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean J(ConversationSuggestion conversationSuggestion) {
        return (conversationSuggestion.getSuggestionType() != 11 || TextUtils.isEmpty(conversationSuggestion.getPropertyValue(ConversationSuggestion.SUGGESTION_PROPERTY_DISPLAY_TEXT)) || TextUtils.isEmpty(conversationSuggestion.getPropertyValue(ConversationSuggestion.SUGGESTION_PROPERTY_OPEN_URL_APPLICATION)) || TextUtils.isEmpty(conversationSuggestion.getPropertyValue(ConversationSuggestion.SUGGESTION_PROPERTY_WEB_URI))) ? false : true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x017d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void h(MessageIdType messageIdType, ConversationIdType conversationIdType) {
        ArrayList arrayList;
        boolean zN;
        boolean zN2;
        String strT;
        aymo aymoVar = this.v;
        ArrayList arrayListM = aymoVar.m(RcsIntents.EXTRA_CONVERSATION_SUGGESTIONS);
        if (arrayListM == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList();
            int size = arrayListM.size();
            for (int i = 0; i < size; i++) {
                ConversationSuggestion conversationSuggestion = (ConversationSuggestion) arrayListM.get(i);
                if (dflj.a()) {
                    switch (conversationSuggestion.getSuggestionType()) {
                        case 0:
                            zN2 = n(conversationSuggestion);
                            if (zN2) {
                                arrayList2.add(conversationSuggestion);
                                break;
                            } else {
                                cqbd cqbdVarE = a.e();
                                cqbdVarE.I("Invalid conversation suggestion:");
                                cqbdVarE.I(conversationSuggestion);
                                cqbdVarE.r();
                                break;
                            }
                        case 1:
                            zN2 = I(conversationSuggestion);
                            if (zN2) {
                            }
                            break;
                        case 2:
                            zN2 = m(conversationSuggestion);
                            if (zN2) {
                            }
                            break;
                        case 3:
                            zN2 = l(conversationSuggestion);
                            if (zN2) {
                            }
                            break;
                        case 4:
                            zN2 = j(conversationSuggestion);
                            if (zN2) {
                            }
                            break;
                        case 5:
                            zN2 = H(conversationSuggestion);
                            if (zN2) {
                            }
                            break;
                        case 8:
                            String propertyValue = conversationSuggestion.getPropertyValue(ConversationSuggestion.SUGGESTION_PROPERTY_COMPOSE_ACTION_DRAFT_TEXT);
                            zN2 = !TextUtils.isEmpty(conversationSuggestion.getPropertyValue(ConversationSuggestion.SUGGESTION_PROPERTY_PHONE_NUMBER)) && (TextUtils.isEmpty(propertyValue) || propertyValue.length() <= 100);
                            if (zN2) {
                            }
                            break;
                        case 9:
                        case 10:
                            String propertyValue2 = conversationSuggestion.getPropertyValue(ConversationSuggestion.SUGGESTION_PROPERTY_COMPOSE_ACTION_RECORDING_TYPE);
                            if (!TextUtils.isEmpty(propertyValue2) && !TextUtils.isEmpty(conversationSuggestion.getPropertyValue(ConversationSuggestion.SUGGESTION_PROPERTY_PHONE_NUMBER)) && (propertyValue2.equals("AUDIO") || propertyValue2.equals(VCardConstants.PARAM_TYPE_VIDEO))) {
                            }
                            if (zN2) {
                            }
                            break;
                        case 11:
                            zN2 = J(conversationSuggestion);
                            if (zN2) {
                            }
                            break;
                    }
                } else {
                    int suggestionType = conversationSuggestion.getSuggestionType();
                    if (suggestionType == 0) {
                        zN = n(conversationSuggestion);
                    } else if (suggestionType == 1) {
                        zN = I(conversationSuggestion);
                    } else if (suggestionType == 2) {
                        zN = m(conversationSuggestion);
                    } else if (suggestionType == 3) {
                        zN = l(conversationSuggestion);
                    } else if (suggestionType == 4) {
                        zN = j(conversationSuggestion);
                    } else if (suggestionType != 5) {
                        if (suggestionType == 11) {
                            zN = J(conversationSuggestion);
                        }
                        cqbd cqbdVarE2 = a.e();
                        cqbdVarE2.I("Invalid conversation suggestion:");
                        cqbdVarE2.I(conversationSuggestion);
                        cqbdVarE2.r();
                    } else {
                        zN = H(conversationSuggestion);
                    }
                    if (zN) {
                    }
                }
            }
            arrayList = arrayList2;
        }
        ((crhj) this.d.b()).b(arrayList, messageIdType, !conversationIdType.b() && ((bwwe) this.f.b()).f(conversationIdType), this.g.f().toEpochMilli());
        if (arrayList == null) {
            return;
        }
        if (conversationIdType.b()) {
            ParticipantsTable.BindData bindDataC = ((bbca) this.b.b()).c(aymoVar.l(RcsIntents.EXTRA_USER_ID));
            if (!((Boolean) avos.a.e()).booleanValue()) {
                conversationIdType = ((bakt) this.c.b()).n(((chvp) this.i.b()).g(cmpf.b(bindDataC)));
            } else if (bindDataC == null || (strT = bindDataC.T()) == null) {
                a.r("Existing conversation for sender participant not found. Returning empty conversation ID");
                conversationIdType = barn.a;
            } else {
                Optional map = ((avpc) this.j.b()).q(strT).map(new Function() { // from class: aybv
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return ((bojh) obj).C();
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                if (map.isPresent()) {
                    conversationIdType = (ConversationIdType) map.get();
                }
            }
        }
        if (conversationIdType.b()) {
            return;
        }
        this.h.o(conversationIdType);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean j(ConversationSuggestion conversationSuggestion) {
        return conversationSuggestion.getSuggestionType() == 4 && !TextUtils.isEmpty(conversationSuggestion.getPropertyValue(ConversationSuggestion.SUGGESTION_PROPERTY_DISPLAY_TEXT));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean l(ConversationSuggestion conversationSuggestion) {
        if (!TextUtils.isEmpty(conversationSuggestion.getPropertyValue(ConversationSuggestion.SUGGESTION_PROPERTY_DISPLAY_TEXT)) && conversationSuggestion.getSuggestionType() == 3) {
            if (!TextUtils.isEmpty(conversationSuggestion.getPropertyValue(ConversationSuggestion.SUGGESTION_PROPERTY_MAP_QUERY))) {
                return true;
            }
            if (!TextUtils.isEmpty(conversationSuggestion.getPropertyValue(ConversationSuggestion.SUGGESTION_PROPERTY_MAP_LAT)) && !TextUtils.isEmpty(conversationSuggestion.getPropertyValue(ConversationSuggestion.SUGGESTION_PROPERTY_MAP_LONG))) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean m(ConversationSuggestion conversationSuggestion) {
        return (conversationSuggestion.getSuggestionType() != 2 || TextUtils.isEmpty(conversationSuggestion.getPropertyValue(ConversationSuggestion.SUGGESTION_PROPERTY_DISPLAY_TEXT)) || TextUtils.isEmpty(conversationSuggestion.getPropertyValue(ConversationSuggestion.SUGGESTION_PROPERTY_PHONE_NUMBER))) ? false : true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean n(ConversationSuggestion conversationSuggestion) {
        return conversationSuggestion.getSuggestionType() == 0 && !TextUtils.isEmpty(conversationSuggestion.getPropertyValue(ConversationSuggestion.SUGGESTION_PROPERTY_TEXT));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.apps.messaging.shared.datamodel.action.common.Action
    public final eieu a() {
        return eiiy.k("ReceiveRbmSuggestionsAction");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.apps.messaging.shared.datamodel.action.common.Action
    public final /* synthetic */ Object b() {
        eieu eieuVarK = eiiy.k("ReceiveRbmSuggestionsAction.executeAction");
        try {
            basd basdVarB = basd.b(this.v.f(), RcsIntents.EXTRA_TARGET_RCS_MESSAGE_ID);
            if (basdVarB.i()) {
                a.r("Couldn't add RBM bot suggestions to conversation: empty RCS message ID");
            } else {
                MessageCoreData messageCoreDataY = ((baxe) this.e.b()).y(basdVarB);
                if (messageCoreDataY == null) {
                    cqbd cqbdVarE = a.e();
                    cqbdVarE.I("Adding RBM suggestion with target RCS message ID not yet found.");
                    cqbdVarE.A("targetRcsMessageId", basdVarB);
                    cqbdVarE.r();
                    h(bary.a, barn.a);
                } else {
                    h(messageCoreDataY.C(), messageCoreDataY.A());
                }
            }
            eieuVarK.close();
            return null;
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
    @Override // com.google.android.apps.messaging.shared.datamodel.action.common.Action
    public final String c() {
        return "Bugle.DataModel.Action.ReceiveConversationSuggestions.ExecuteAction.Latency";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C(parcel, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ReceiveRbmSuggestionsAction(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, cogw cogwVar, bxlc bxlcVar, fcsu fcsuVar6, fcsu fcsuVar7, Parcel parcel) {
        super(parcel, elgm.RECEIVE_CONVERSATION_SUGGESTIONS_ACTION);
        this.b = fcsuVar;
        this.c = fcsuVar2;
        this.d = fcsuVar3;
        this.e = fcsuVar4;
        this.f = fcsuVar5;
        this.g = cogwVar;
        this.h = bxlcVar;
        this.i = fcsuVar6;
        this.j = fcsuVar7;
    }
}
