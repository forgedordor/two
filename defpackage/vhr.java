package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.widget.Toast;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.MessageId;
import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vhr implements vdy {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/conversation2/actions/deletemessage/DeleteMessageActionPlugin");
    public final Context b;
    public final ConversationId c;
    public final ajmh d;
    public final fdjx e;
    public final zqm f;
    public final fdpl g;
    public final fduj h;
    public djmn i;
    public final yrn j;
    public int k;
    private final ahax l;
    private final dalj m;
    private final cssw n;
    private final appk o;
    private final arvu p;
    private final fdpl q;
    private final Set r;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vhr(Context context, ConversationId conversationId, ahax ahaxVar, dalj daljVar, ajmh ajmhVar, fdjx fdjxVar, zqm zqmVar, cssw csswVar, appk appkVar, cqdr cqdrVar, fdpl fdplVar, fduj fdujVar, arvu arvuVar, yrn yrnVar) {
        context.getClass();
        conversationId.getClass();
        ahaxVar.getClass();
        daljVar.getClass();
        ajmhVar.getClass();
        fdjxVar.getClass();
        zqmVar.getClass();
        csswVar.getClass();
        appkVar.getClass();
        cqdrVar.getClass();
        fdujVar.getClass();
        arvuVar.getClass();
        yrnVar.getClass();
        this.b = context;
        this.c = conversationId;
        this.l = ahaxVar;
        this.m = daljVar;
        this.d = ajmhVar;
        this.e = fdjxVar;
        this.f = zqmVar;
        this.n = csswVar;
        this.o = appkVar;
        this.g = fdplVar;
        this.h = fdujVar;
        this.p = arvuVar;
        this.j = yrnVar;
        this.k = 1;
        String string = context.getString(R.string.rcs_delete_message_confirmation_dialog_title);
        string.getClass();
        fcvo fcvoVar = fcvo.a;
        String string2 = context.getString(R.string.delete_message_confirmation_button);
        string2.getClass();
        dktq dktqVar = new dktq(string2, new fdae() { // from class: vgy
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return fctx.a;
            }
        });
        String string3 = context.getString(android.R.string.cancel);
        string3.getClass();
        this.i = new djmn(string, fcvoVar, null, null, null, null, dktqVar, new dktq(string3, new fdae() { // from class: vgz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return fctx.a;
            }
        }), null, 316);
        this.q = arvuVar.a() ? fdud.a(zqmVar.a(), fdujVar, fdplVar, new vhg(this, null)) : new vhq(zqmVar.a(), this);
        this.r = fcwm.d(zqx.b, zqx.c, zqx.d, zqx.e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean h(List list, wac wacVar, aoer aoerVar) {
        if (list.size() != 1) {
            return false;
        }
        wab wabVar = wacVar instanceof wab ? (wab) wacVar : null;
        if (wabVar != null && wabVar.u()) {
            return aoerVar != null && ((ajlt) fcva.X(list)).t(aoerVar);
        }
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "Bugle");
        ekrd ekrdVar = (ekrd) ekrwVarH;
        ekrdVar.X(cqnc.c, ((ajlt) fcva.X(list)).b());
        ((ekrd) ekrdVar.h("com/google/android/apps/messaging/conversation2/actions/deletemessage/DeleteMessageActionPlugin", "isEligibleForRemoteDelete", 146, "DeleteMessageActionPlugin.kt")).q("Not remotely deletable reason: conversation does not support remote delete");
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vdy
    public final Set a() {
        return this.r;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vdy
    public final fdpl b() {
        return this.q;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00c1, code lost:
    
        if (r11 != r1) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00db, code lost:
    
        if (r11 != r1) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(List list, fcxy fcxyVar) throws Throwable {
        vhj vhjVar;
        boolean zBooleanValue;
        if (fcxyVar instanceof vhj) {
            vhjVar = (vhj) fcxyVar;
            int i = vhjVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                vhjVar.c = i - Integer.MIN_VALUE;
            } else {
                vhjVar = new vhj(this, fcxyVar);
            }
        }
        Object objC = vhjVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = vhjVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            ArrayList arrayList = new ArrayList(fcva.p(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((ajlt) it.next()).b());
            }
            ArrayList arrayList2 = new ArrayList(fcva.p(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((MessageId) it2.next()).a());
            }
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "Bugle");
            ekrd ekrdVar = (ekrd) ekrwVarH.h("com/google/android/apps/messaging/conversation2/actions/deletemessage/DeleteMessageActionPlugin", "deleteMessages", 307, "DeleteMessageActionPlugin.kt");
            ajmh ajmhVar = this.d;
            ekrdVar.D("UI initiated message %s deletion in conversation %s", arrayList2, ajmhVar.g().b());
            if (this.o.a()) {
                eiju eijuVarS = ajmhVar.s(ekfv.a(arrayList), cdyt.MESSAGE_LIST_CONVO_V2_MANUAL_DELETION);
                vhjVar.c = 1;
                objC = fdxs.c(eijuVarS, vhjVar);
            } else {
                eiju eijuVarR = ajmhVar.r(ekfv.a(arrayList));
                vhjVar.c = 2;
                objC = fdxs.c(eijuVarR, vhjVar);
            }
            return fcylVar;
        }
        if (i2 == 1) {
            fctl.b(objC);
            objC.getClass();
            zBooleanValue = ((Boolean) objC).booleanValue();
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            objC.getClass();
            zBooleanValue = ((Boolean) objC).booleanValue();
        }
        if (!zBooleanValue) {
            Context context = this.b;
            Toast.makeText(context, context.getString(R.string.delete_message_failure_toast_text), 1).show();
        }
        return Boolean.valueOf(zBooleanValue);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final List d(final ahat ahatVar) {
        final int i = 2;
        djzw[] djzwVarArr = new djzw[2];
        Context context = this.b;
        String string = context.getString(R.string.delete_for_everyone);
        string.getClass();
        String string2 = context.getString(R.string.delete_for_everyone_info);
        int i2 = this.k;
        final int i3 = 1;
        djzwVarArr[0] = new djzw(string, string2, i2 == 1, new fdae() { // from class: vhc
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                vhr vhrVar = this.a;
                vhrVar.k = i3;
                djmn djmnVar = vhrVar.i;
                ahat ahatVar2 = ahatVar;
                vhrVar.i = djmn.b(djmnVar, null, vhrVar.d(ahatVar2), null, null, null, null, 509);
                ahatVar2.b(vhrVar.i);
                return fctx.a;
            }
        });
        String string3 = context.getString(R.string.delete_for_me);
        string3.getClass();
        int i4 = this.k;
        djzwVarArr[1] = new djzw(string3, null, i4 == 2, new fdae() { // from class: vhc
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                vhr vhrVar = this.a;
                vhrVar.k = i;
                djmn djmnVar = vhrVar.i;
                ahat ahatVar2 = ahatVar;
                vhrVar.i = djmn.b(djmnVar, null, vhrVar.d(ahatVar2), null, null, null, null, 509);
                ahatVar2.b(vhrVar.i);
                return fctx.a;
            }
        });
        return fcva.g(djzwVarArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(final List list, boolean z, final fdae fdaeVar) throws Resources.NotFoundException {
        list.getClass();
        cssw csswVar = this.n;
        Context context = this.b;
        if (!csswVar.b(context)) {
            this.m.a();
            return;
        }
        if (z) {
            this.l.d(true, new fdap() { // from class: vhb
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    final ahat ahatVar = (ahat) obj;
                    ahatVar.getClass();
                    final vhr vhrVar = this.a;
                    djmn djmnVar = vhrVar.i;
                    List listD = vhrVar.d(ahatVar);
                    Context context2 = vhrVar.b;
                    String string = context2.getString(R.string.delete_message_confirmation_button);
                    string.getClass();
                    final List list2 = list;
                    final fdae fdaeVar2 = fdaeVar;
                    dktq dktqVar = new dktq(string, new fdae() { // from class: vha
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            vhr vhrVar2 = vhrVar;
                            auvw.k(vhrVar2.e, null, null, new vhl(vhrVar2, list2, fdaeVar2, null), 3);
                            ahatVar.a();
                            return fctx.a;
                        }
                    });
                    String string2 = context2.getString(android.R.string.cancel);
                    string2.getClass();
                    vhrVar.i = djmn.b(djmnVar, null, listD, null, dktqVar, new dktq(string2, new fdae() { // from class: vhd
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            ahatVar.a();
                            return fctx.a;
                        }
                    }), null, 317);
                    return vhrVar.i;
                }
            });
            return;
        }
        ahax ahaxVar = this.l;
        String quantityString = context.getResources().getQuantityString(R.plurals.delete_message_confirmation_dialog_title, list.size(), Integer.valueOf(list.size()));
        String string = context.getString(R.string.delete_message_confirmation_dialog_text);
        string.getClass();
        String string2 = context.getString(R.string.delete_message_confirmation_button);
        string2.getClass();
        dktq dktqVar = new dktq(string2, new fdae() { // from class: vgw
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                vhr vhrVar = this.a;
                auvw.k(vhrVar.e, null, null, new vhn(vhrVar, list, fdaeVar, null), 3);
                return fctx.a;
            }
        });
        String string3 = context.getString(android.R.string.cancel);
        string3.getClass();
        ahaxVar.c(new djmj(string, null, null, quantityString, false, false, dktqVar, new dktq(string3, new fdae() { // from class: vgx
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return fctx.a;
            }
        }), null, 310), true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(List list, fdae fdaeVar) {
        auvw.k(this.e, null, null, new vhm(this, list, fdaeVar, null), 3);
    }
}
