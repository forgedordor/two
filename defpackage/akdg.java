package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.shared.api.messaging.Conversation;
import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversation;
import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.DefaultConversation;
import com.google.android.apps.messaging.shared.api.messaging.recipient.Recipient;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.Map;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class akdg implements akcz {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/api/messaging/conversation/customtheme/controller/RichThemeControllerImpl");
    public final fcyh b;
    public final fcsu c;
    public final byeq d;
    private final fdjx e;
    private final akds f;
    private final aqny g;
    private final Context h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public akdg(fdjx fdjxVar, fcyh fcyhVar, byeq byeqVar, fcsu fcsuVar, akds akdsVar, aqny aqnyVar, Context context) {
        fdjxVar.getClass();
        fcyhVar.getClass();
        byeqVar.getClass();
        fcsuVar.getClass();
        context.getClass();
        this.e = fdjxVar;
        this.b = fcyhVar;
        this.d = byeqVar;
        this.c = fcsuVar;
        this.f = akdsVar;
        this.g = aqnyVar;
        this.h = context;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final ConversationIdType e(Conversation conversation) {
        return ((DefaultConversation) conversation).a.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean f(Conversation conversation, akcy akcyVar) {
        String[] strArr = botm.a;
        bote boteVar = new bote();
        boteVar.ap("RichThemeControllerImpl#persistRichThemeInDatabase");
        cidt cidtVarG = g(akcyVar);
        int iIntValue = botm.g().intValue();
        int iIntValue2 = botm.g().intValue();
        if (iIntValue2 < 59820) {
            dqru.x("custom_theme", iIntValue2);
        }
        if (iIntValue >= 59820) {
            boteVar.a.put("custom_theme", cidtVarG.toByteArray());
        }
        return boteVar.f(e(conversation));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final cidt g(akcy akcyVar) {
        cids cidsVar = (cids) cidt.a.createBuilder();
        cidsVar.getClass();
        Integer numB = akcyVar.b();
        if (numB != null) {
            int iIntValue = numB.intValue();
            cidsVar.copyOnWrite();
            cidt cidtVar = (cidt) cidsVar.instance;
            cidtVar.b |= 1;
            cidtVar.c = iIntValue;
        }
        evvp evvpVarB = evxd.b(akcyVar.a());
        cidsVar.copyOnWrite();
        cidt cidtVar2 = (cidt) cidsVar.instance;
        cidtVar2.d = evvpVarB;
        cidtVar2.b |= 2;
        evsn evsnVarBuild = cidsVar.build();
        evsnVarBuild.getClass();
        return (cidt) evsnVarBuild;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.akcz
    public final eiju a(final Conversation conversation, final akcy akcyVar, final Recipient recipient) {
        recipient.getClass();
        eiju eijuVarA = this.d.a("RichThemeControllerImpl#incomingRichThemeUpdate", new ejxr() { // from class: akda
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                Conversation conversation2 = conversation;
                cidt cidtVar = (cidt) botm.j(akdg.e(conversation2), new Function() { // from class: akdb
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return ((bojh) obj).K();
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                akcy akcyVar2 = akcyVar;
                if (cidtVar != null) {
                    evvp evvpVar = cidtVar.d;
                    if (evvpVar == null) {
                        evvpVar = evvp.a;
                    }
                    if (evvpVar != null && evxd.d(evvpVar).isAfter(akcyVar2.a())) {
                        ((ekrd) akdg.a.h().h("com/google/android/apps/messaging/shared/api/messaging/conversation/customtheme/controller/RichThemeControllerImpl", "incomingRichThemeUpdate$lambda$0", 91, "RichThemeControllerImpl.kt")).q("Ignoring out of date theme.");
                        return false;
                    }
                }
                akdg akdgVar = this.a;
                Recipient recipient2 = recipient;
                String strD = akdgVar.d(akcyVar2);
                if (!(recipient2 instanceof anug)) {
                    throw new IllegalStateException("Check failed.");
                }
                ekrd ekrdVar = (ekrd) akdg.a.h();
                ekrdVar.X(new ekrz("custom_theme_name", String.class, false, false), strD);
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/api/messaging/conversation/customtheme/controller/RichThemeControllerImpl", "insertParticipantThemeChangeTombstone", 128, "RichThemeControllerImpl.kt")).q("Inserting theme change tombstone.");
                bycx bycxVar = (bycx) akdgVar.c.b();
                ConversationIdType conversationIdTypeE = akdg.e(conversation2);
                ParticipantsTable.BindData bindDataN = ((anug) recipient2).n();
                bindDataN.getClass();
                bycxVar.d(conversationIdTypeE, bindDataN, strD);
                return Boolean.valueOf(akdg.f(conversation2, akcyVar2));
            }
        });
        eijuVarA.getClass();
        return eijuVarA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.akcz
    public final eiju b(BugleConversation bugleConversation, akcy akcyVar) {
        return auvw.c(this.e, fcyi.a, fdjz.a, new akdd(this, bugleConversation, akcyVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v5, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(BugleConversation bugleConversation, akcy akcyVar, fcxy fcxyVar) throws Throwable {
        akdf akdfVar;
        akdv akdvVar;
        akdv akdvVar2;
        akcy akcyVar2;
        akdv akdvVar3;
        akdv akdvVar4;
        Optional optionalO;
        alqm alqmVar;
        Optional optionalE;
        if (fcxyVar instanceof akdf) {
            akdfVar = (akdf) fcxyVar;
            int i = akdfVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                akdfVar.d = i - Integer.MIN_VALUE;
            } else {
                akdfVar = new akdf(this, fcxyVar);
            }
        }
        Object objC = akdfVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = akdfVar.d;
        if (i2 == 0) {
            fctl.b(objC);
            akdt akdtVar = (akdt) akdu.a.createBuilder();
            akdtVar.getClass();
            akdvVar = new akdv(akdtVar);
            if (!this.g.a()) {
                String strB = ((DefaultConversation) bugleConversation).a.b();
                strB.getClass();
                akdt akdtVar2 = akdvVar.a;
                akdtVar2.copyOnWrite();
                ((akdu) akdtVar2.instance).c = strB;
                akdvVar2 = akdvVar;
                cidt cidtVarG = g(akcyVar);
                akdt akdtVar3 = akdvVar.a;
                akdtVar3.copyOnWrite();
                akdu akduVar = (akdu) akdtVar3.instance;
                akduVar.d = cidtVarG;
                akduVar.b |= 1;
                evsn evsnVarBuild = akdvVar2.a.build();
                evsnVarBuild.getClass();
                ((cazj) this.f.a.b()).a(cbcu.f("custom_themes_sender", (akdu) evsnVarBuild));
                return fctx.a;
            }
            eiju eijuVarB = ((DefaultConversation) bugleConversation).f.b();
            eijuVarB.getClass();
            akdfVar.a = akcyVar;
            akdfVar.e = akdvVar;
            akdfVar.f = akdvVar;
            akdfVar.d = 1;
            objC = fdxs.c(eijuVarB, akdfVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
            akcyVar2 = akcyVar;
            akdvVar3 = akdvVar;
            akdvVar4 = akdvVar3;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            akdvVar3 = akdfVar.f;
            akdvVar4 = akdfVar.e;
            Object obj = akdfVar.a;
            fctl.b(objC);
            akcyVar2 = obj;
        }
        ajts ajtsVar = (ajts) objC;
        boolean zT = ajtsVar.t();
        akdt akdtVar4 = akdvVar3.a;
        akdtVar4.copyOnWrite();
        akdu akduVar2 = (akdu) akdtVar4.instance;
        akdu akduVar3 = akdu.a;
        akduVar2.e = zT;
        awky awkyVarB = awjj.b(ajtsVar.G());
        akdtVar4.copyOnWrite();
        akdu akduVar4 = (akdu) akdtVar4.instance;
        akduVar4.g = awkyVarB;
        akduVar4.b |= 4;
        ajtsVar.getClass();
        aoer aoerVarH = ajtsVar.h();
        aubq aubqVar = null;
        if (aoerVarH != null && (optionalO = aoerVarH.o()) != null && (alqmVar = (alqm) optionalO.orElse(null)) != null && (optionalE = alqmVar.e()) != null) {
            aubqVar = (aubq) optionalE.orElse(null);
        }
        if (aubqVar == null) {
            throw new IllegalStateException("We should have an active self identity for sending.");
        }
        akdtVar4.copyOnWrite();
        akdu akduVar5 = (akdu) akdtVar4.instance;
        akduVar5.f = aubqVar;
        akduVar5.b |= 2;
        akdvVar = akdvVar3;
        akdvVar2 = akdvVar4;
        akcyVar = akcyVar2;
        cidt cidtVarG2 = g(akcyVar);
        akdt akdtVar32 = akdvVar.a;
        akdtVar32.copyOnWrite();
        akdu akduVar6 = (akdu) akdtVar32.instance;
        akduVar6.d = cidtVarG2;
        akduVar6.b |= 1;
        evsn evsnVarBuild2 = akdvVar2.a.build();
        evsnVarBuild2.getClass();
        ((cazj) this.f.a.b()).a(cbcu.f("custom_themes_sender", (akdu) evsnVarBuild2));
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String d(akcy akcyVar) {
        Map map = akdh.a;
        Integer num = (Integer) akdh.a.get(akcyVar.b());
        if (num == null) {
            return null;
        }
        Context context = this.h;
        return context.getResources().getString(num.intValue());
    }
}
