package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.gms.auth.TokenData;
import com.google.android.gms.auth.UserRecoverableAuthException;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class agvz implements agva {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/penpal/conversation/reauthenticate/PenpalReauthenticateHandlerImpl");
    public static final Bundle b;
    public final Context c;
    public final fdjx d;
    public final ConversationId e;
    public final ains f;
    public final yir g;
    public final afzc h;
    public final fcsu i;
    public final eigp j;
    public final ahax k;
    public final fcsu l;
    public final fcsu m;
    public final fdvc n;
    private final fcyh o;
    private final addt p;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        Bundle bundle = new Bundle();
        bundle.putBoolean("handle_notification", true);
        b = bundle;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public agvz(Context context, fdjx fdjxVar, fcyh fcyhVar, ConversationId conversationId, ains ainsVar, yir yirVar, addt addtVar, afzc afzcVar, Optional optional, fcsu fcsuVar, eigp eigpVar, ahax ahaxVar, fcsu fcsuVar2, fcsu fcsuVar3) {
        fdvc fdvcVarJ;
        context.getClass();
        fdjxVar.getClass();
        fcyhVar.getClass();
        conversationId.getClass();
        ainsVar.getClass();
        yirVar.getClass();
        addtVar.getClass();
        afzcVar.getClass();
        optional.getClass();
        fcsuVar.getClass();
        eigpVar.getClass();
        ahaxVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        this.c = context;
        this.d = fdjxVar;
        this.o = fcyhVar;
        this.e = conversationId;
        this.f = ainsVar;
        this.g = yirVar;
        this.p = addtVar;
        this.h = afzcVar;
        this.i = fcsuVar;
        this.j = eigpVar;
        this.k = ahaxVar;
        this.l = fcsuVar2;
        this.m = fcsuVar3;
        if (optional.isEmpty()) {
            fdvcVarJ = fdvf.a(false);
        } else {
            cgte cgteVar = (cgte) optional.get();
            Object objB = fcsuVar.b();
            objB.getClass();
            fdvcVarJ = cgteVar.j((efwo) objB);
        }
        this.n = fdvcVarJ;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.agva
    public final void a() {
        if (((Boolean) ((cczi) crbf.ak.get()).e()).booleanValue()) {
            auvw.k(this.d, null, null, new agvy(this, null), 3);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        agvn agvnVar;
        if (fcxyVar instanceof agvn) {
            agvnVar = (agvn) fcxyVar;
            int i = agvnVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                agvnVar.c = i - Integer.MIN_VALUE;
            } else {
                agvnVar = new agvn(this, fcxyVar);
            }
        }
        Object objA = agvnVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = agvnVar.c;
        Intent intentA = null;
        try {
            if (i2 == 0) {
                fctl.b(objA);
                this.f.c("Bugle.Penpal.UI.OAuth2.Attempt");
                fcyh fcyhVarA = eicg.a(this.o);
                agvm agvmVar = new agvm(null, this);
                agvnVar.c = 1;
                objA = fdin.a(fcyhVarA, agvmVar, agvnVar);
                if (objA == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objA);
            }
            TokenData tokenData = (TokenData) objA;
            if (tokenData != null) {
                ekrw ekrwVarF = a.f();
                ekrwVarF.X(eksq.a, "BugleGemini");
                ((ekrd) ekrwVarF.h("com/google/android/apps/messaging/penpal/conversation/reauthenticate/PenpalReauthenticateHandlerImpl", "refreshInternal$third_party_java_src_android_app_bugle_phone_java_com_google_android_apps_messaging_penpal_conversation_reauthenticate_module_AUTO_DEPS_ORIGINAL", 149, "PenpalReauthenticateHandlerImpl.kt")).q("Successfully refreshed OAuth2 token on conversation entry");
                this.f.c("Bugle.Penpal.UI.OAuth2.Success");
                return new agvg(tokenData);
            }
            this.f.c("Bugle.Penpal.UI.OAuth2.Failure.Other");
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleGemini");
            ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/penpal/conversation/reauthenticate/PenpalReauthenticateHandlerImpl", "refreshInternal$third_party_java_src_android_app_bugle_phone_java_com_google_android_apps_messaging_penpal_conversation_reauthenticate_module_AUTO_DEPS_ORIGINAL", 164, "PenpalReauthenticateHandlerImpl.kt")).q("Non-recoverable auth error");
            return new agvh(null);
        } catch (Exception e) {
            Throwable cause = e;
            while (true) {
                if (cause == null) {
                    break;
                }
                Throwable thA = ehla.a(cause);
                if (thA instanceof dcet) {
                    intentA = ((dcet) thA).a();
                    break;
                }
                if (thA instanceof UserRecoverableAuthException) {
                    intentA = ((UserRecoverableAuthException) thA).a();
                    break;
                }
                cause = thA.getCause();
            }
            if (intentA != null) {
                ekrw ekrwVarE = a.e();
                ekrwVarE.X(eksq.a, "BugleGemini");
                ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/penpal/conversation/reauthenticate/PenpalReauthenticateHandlerImpl", "refreshInternal$third_party_java_src_android_app_bugle_phone_java_com_google_android_apps_messaging_penpal_conversation_reauthenticate_module_AUTO_DEPS_ORIGINAL", 155, "PenpalReauthenticateHandlerImpl.kt")).q("Found user recoverable auth error, prompting user to take action");
                this.f.c("Bugle.Penpal.UI.OAuth2.Failure.Recoverable");
                return new agvf(intentA);
            }
            ekrw ekrwVarJ2 = a.j();
            ekrwVarJ2.X(eksq.a, "BugleGemini");
            ((ekrd) ((ekrd) ekrwVarJ2).g(e).h("com/google/android/apps/messaging/penpal/conversation/reauthenticate/PenpalReauthenticateHandlerImpl", "refreshInternal$third_party_java_src_android_app_bugle_phone_java_com_google_android_apps_messaging_penpal_conversation_reauthenticate_module_AUTO_DEPS_ORIGINAL", 159, "PenpalReauthenticateHandlerImpl.kt")).q("Non-recoverable auth error");
            this.f.c("Bugle.Penpal.UI.OAuth2.Failure.Exception");
            return new agvh(e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(boolean z, boolean z2, boolean z3, fcxy fcxyVar) throws Throwable {
        agvp agvpVar;
        if (fcxyVar instanceof agvp) {
            agvpVar = (agvp) fcxyVar;
            int i = agvpVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                agvpVar.c = i - Integer.MIN_VALUE;
            } else {
                agvpVar = new agvp(this, fcxyVar);
            }
        }
        Object objC = agvpVar.a;
        Object obj = fcyl.a;
        int i2 = agvpVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            if (z && z2 && z3) {
                addt addtVar = this.p;
                agvpVar.c = 1;
                objC = addtVar.c(agvpVar);
                if (objC != obj) {
                }
            }
            return agve.a;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            return objC;
        }
        fctl.b(objC);
        if (((Boolean) objC).booleanValue()) {
            agvpVar.c = 2;
            Object objB = b(agvpVar);
            return objB == obj ? obj : objB;
        }
        return agve.a;
    }
}
