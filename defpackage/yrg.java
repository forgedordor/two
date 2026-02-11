package defpackage;

import android.content.Context;
import androidx.car.app.hardware.info.EnergyProfile;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.conversation.draft.IncomingDraft;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class yrg {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/badges/ScheduledSendEditDialog");
    public final Context b;
    public final fdjx c;
    public final ajmh d;
    public final aihi e;
    public final ahax f;
    private final wwd g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public yrg(Context context, fdjx fdjxVar, ajmh ajmhVar, aihi aihiVar, ahax ahaxVar, wwd wwdVar) {
        context.getClass();
        fdjxVar.getClass();
        ajmhVar.getClass();
        aihiVar.getClass();
        ahaxVar.getClass();
        wwdVar.getClass();
        this.b = context;
        this.c = fdjxVar;
        this.d = ajmhVar;
        this.e = aihiVar;
        this.f = ahaxVar;
        this.g = wwdVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r9v11, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0095, code lost:
    
        if (r10 != r1) goto L22;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ajmy ajmyVar, fcxy fcxyVar) throws Throwable {
        yqq yqqVar;
        ajmy ajmyVar2;
        if (fcxyVar instanceof yqq) {
            yqqVar = (yqq) fcxyVar;
            int i = yqqVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                yqqVar.d = i - Integer.MIN_VALUE;
            } else {
                yqqVar = new yqq(this, fcxyVar);
            }
        }
        Object objM = yqqVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = yqqVar.d;
        if (i2 == 0) {
            fctl.b(objM);
            yqqVar.a = ajmyVar;
            yqqVar.d = 1;
            fdiu fdiuVar = new fdiu(fcym.c(yqqVar), 1);
            fdiuVar.B();
            this.f.d(true, new yqx(fdiuVar, this));
            objM = fdiuVar.m();
            ajmyVar2 = ajmyVar;
            if (objM != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objM);
            if (!((Boolean) objM).booleanValue()) {
                ((ekrd) a.i().h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/badges/ScheduledSendEditDialog", "deleteScheduledMessage", 112, "ScheduledSendEditDialog.kt")).q("Scheduled message was not deleted");
            }
            return fctx.a;
        }
        Object obj = yqqVar.a;
        fctl.b(objM);
        ajmyVar2 = obj;
        if (!((Boolean) objM).booleanValue()) {
            ((ekrd) a.e().h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/badges/ScheduledSendEditDialog", "deleteScheduledMessage", 115, "ScheduledSendEditDialog.kt")).q("User cancelled deleting scheduled message");
            c(ajmyVar2);
            return fctx.a;
        }
        ((ekrd) a.e().h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/badges/ScheduledSendEditDialog", "deleteScheduledMessage", EnergyProfile.EVCONNECTOR_TYPE_OTHER, "ScheduledSendEditDialog.kt")).q("Confirmed deleting scheduled message");
        eiju eijuVarS = this.d.s(ekgb.r(ajmyVar2.b()), cdyt.MESSAGE_LIST_CONVO_V2_MANUAL_DELETION);
        yqqVar.a = null;
        yqqVar.d = 2;
        objM = fdxs.c(eijuVarS, yqqVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r11v12, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a1, code lost:
    
        if (r12 != r1) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(ajmy ajmyVar, fcxy fcxyVar) throws Throwable {
        yqr yqrVar;
        ajmy ajmyVar2;
        if (fcxyVar instanceof yqr) {
            yqrVar = (yqr) fcxyVar;
            int i = yqrVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                yqrVar.d = i - Integer.MIN_VALUE;
            } else {
                yqrVar = new yqr(this, fcxyVar);
            }
        }
        Object objA = yqrVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = yqrVar.d;
        if (i2 == 0) {
            fctl.b(objA);
            ((ekrd) a.e().h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/badges/ScheduledSendEditDialog", "editScheduledMessage", 73, "ScheduledSendEditDialog.kt")).t("Editing scheduled message %s", ajmyVar);
            wwd wwdVar = this.g;
            IncomingDraft incomingDraftA = avoc.a(ajmyVar);
            yqs yqsVar = new yqs(this, null);
            yqrVar.a = ajmyVar;
            yqrVar.d = 1;
            objA = wwdVar.a(incomingDraftA, yqsVar, yqrVar);
            ajmyVar2 = ajmyVar;
            if (objA != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
            if (!((Boolean) objA).booleanValue()) {
                ((ekrd) a.i().h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/badges/ScheduledSendEditDialog", "editScheduledMessage", 94, "ScheduledSendEditDialog.kt")).q("Scheduled message was not deleted");
            }
            return fctx.a;
        }
        Object obj = yqrVar.a;
        fctl.b(objA);
        ajmyVar2 = obj;
        if (!((Boolean) objA).booleanValue()) {
            ((ekrd) a.f().h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/badges/ScheduledSendEditDialog", "editScheduledMessage", 87, "ScheduledSendEditDialog.kt")).q("Did not replace draft with scheduled message");
            c(ajmyVar2);
            return fctx.a;
        }
        eiju eijuVarR = this.d.r(ekgb.r(ajmyVar2.b()));
        yqrVar.a = null;
        yqrVar.d = 2;
        objA = fdxs.c(eijuVarR, yqrVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(final ajmy ajmyVar) {
        ajmyVar.getClass();
        this.f.d(true, new fdap() { // from class: yqp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                final ahat ahatVar = (ahat) obj;
                ahatVar.getClass();
                final yrg yrgVar = this.a;
                Context context = yrgVar.b;
                String string = context.getString(R.string.edit_scheduled_message_dialog_title);
                string.getClass();
                aihi aihiVar = yrgVar.e;
                final ajmy ajmyVar2 = ajmyVar;
                String strA = aihiVar.a(ajmyVar2.E());
                String string2 = context.getString(R.string.edit_scheduled_message_dialog_update_message_option_text);
                string2.getClass();
                String string3 = context.getString(R.string.edit_scheduled_message_dialog_send_message_option_text);
                string3.getClass();
                String string4 = context.getString(R.string.edit_scheduled_message_dialog_delete_message_option_text);
                string4.getClass();
                return new djmn(string, fcva.g(new dkeg(string2, null, null, null, null, null, null, new fdae() { // from class: yqm
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        ahatVar.a();
                        yrg yrgVar2 = yrgVar;
                        auvw.k(yrgVar2.c, null, null, new yqy(yrgVar2, ajmyVar2, null), 3);
                        return fctx.a;
                    }
                }, 126), new dkeg(string3, null, null, null, null, null, null, new fdae() { // from class: yqn
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        yrg yrgVar2 = yrgVar;
                        auvw.k(yrgVar2.c, null, null, new yqz(yrgVar2, ajmyVar2, null), 3);
                        ahatVar.a();
                        return fctx.a;
                    }
                }, 126), new dkeg(string4, null, null, null, null, null, null, new fdae() { // from class: yqo
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        ahatVar.a();
                        yrg yrgVar2 = yrgVar;
                        auvw.k(yrgVar2.c, null, null, new yra(yrgVar2, ajmyVar2, null), 3);
                        return fctx.a;
                    }
                }, 126)), null, strA, null, null, null, null, null, 500);
            }
        });
    }
}
