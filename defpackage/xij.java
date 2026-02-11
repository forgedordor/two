package defpackage;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.google.android.apps.messaging.R;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class xij implements xhr {
    public static final ekrg b = ekrg.c("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/shortcuts/contacts/ContactsShortcutHandler");
    public static final doig c;
    public static final dltl d;
    public final fdjx e;
    public final fcyh f;
    public final dnhq g;
    public final cywg h;
    public final cywh i;
    public final cqiz j;
    public final Context k;
    public final vth l;
    private final fcyh m;
    private final afzc n;
    private final dnih o;
    private final ahax p;
    private final lwn q;
    private final int r;
    private final dowz s;
    private final aaft t;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        doig doigVarA = dohx.a("text/x-vCard");
        if (doigVarA == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        c = doigVarA;
        d = dltl.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public xij(fdjx fdjxVar, fcyh fcyhVar, fcyh fcyhVar2, afzc afzcVar, dnih dnihVar, whw whwVar, dnhq dnhqVar, cywg cywgVar, cywh cywhVar, cqiz cqizVar, Context context, ahax ahaxVar, aaft aaftVar, lwn lwnVar, vuc vucVar, vth vthVar, xhj xhjVar) {
        fdjxVar.getClass();
        fcyhVar.getClass();
        fcyhVar2.getClass();
        afzcVar.getClass();
        dnihVar.getClass();
        whwVar.getClass();
        dnhqVar.getClass();
        cywgVar.getClass();
        cywhVar.getClass();
        cqizVar.getClass();
        context.getClass();
        ahaxVar.getClass();
        aaftVar.getClass();
        vucVar.getClass();
        vthVar.getClass();
        this.e = fdjxVar;
        this.f = fcyhVar;
        this.m = fcyhVar2;
        this.n = afzcVar;
        this.o = dnihVar;
        this.g = dnhqVar;
        this.h = cywgVar;
        this.i = cywhVar;
        this.j = cqizVar;
        this.k = context;
        this.p = ahaxVar;
        this.t = aaftVar;
        this.q = lwnVar;
        this.l = vthVar;
        auvw.k(fdjxVar, null, null, new xia(this, null), 3);
        this.r = R.string.contacts_shortcut_title;
        this.s = new dowz(R.drawable.quantum_gm_ic_person_vd_theme_24, new dowy(xhjVar.a(R.color.contacts_shortcut_background), new dpxb(R.color.contacts_shortcut_icon_tint)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void h(final Uri uri) {
        this.p.d(true, new fdap() { // from class: xhy
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                final ahat ahatVar = (ahat) obj;
                ahatVar.getClass();
                final xij xijVar = this.a;
                Context context = xijVar.k;
                String string = context.getString(R.string.shareDialogTitle);
                string.getClass();
                String string2 = context.getString(R.string.shareDialogTypeFile);
                string2.getClass();
                final Uri uri2 = uri;
                String string3 = context.getString(R.string.shareDialogTypeText);
                string3.getClass();
                return new djmn(string, fcva.g(new dkeg(string2, null, null, null, null, null, null, new fdae() { // from class: xhw
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        dltl dltlVar = xij.d;
                        doif doifVar = xij.c.b;
                        xij xijVar2 = xijVar;
                        dnhn dnhnVarK = xijVar2.l.k(dltlVar, doifVar);
                        ahatVar.a();
                        auvw.k(xijVar2.e, null, null, new xih(xijVar2, uri2, dnhnVarK, null), 3);
                        return fctx.a;
                    }
                }, 126), new dkeg(string3, null, null, null, null, null, null, new fdae() { // from class: xhx
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        ahatVar.a();
                        xij xijVar2 = xijVar;
                        auvw.k(xijVar2.e, null, null, new xii(xijVar2, uri2, null), 3);
                        return fctx.a;
                    }
                }, 126)), null, null, null, null, null, null, null, 508);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.xhr
    public final int a() {
        return this.r;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.xhr
    public final dowz b() {
        return this.s;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0088, code lost:
    
        if (r0 != r1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00f8, code lost:
    
        if (r0.a(r5, r14) == r1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0102, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.xhr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(View view, fcxy fcxyVar) throws Throwable {
        xid xidVar;
        Object obj;
        if (fcxyVar instanceof xid) {
            xidVar = (xid) fcxyVar;
            int i = xidVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                xidVar.d = i - Integer.MIN_VALUE;
            } else {
                xidVar = new xid(this, fcxyVar);
            }
        }
        xid xidVar2 = xidVar;
        Object objF = xidVar2.b;
        fcyl fcylVar = fcyl.a;
        int i2 = xidVar2.d;
        try {
        } catch (RuntimeException e) {
            RuntimeException runtimeException = e;
            ekrw ekrwVarI = b.i();
            ekrwVarI.X(eksq.a, "BugleComposeRow2");
            ((ekrd) ((ekrd) ekrwVarI).g(runtimeException).h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/shortcuts/contacts/ContactsShortcutHandler", "handleShortcutClick", 138, "ContactsShortcutHandler.kt")).q("Unable to launch contacts picker");
            aaft aaftVar = this.t;
            String string = this.k.getString(R.string.contacts_shortcut_navigation_error);
            string.getClass();
            aafw aafwVar = new aafw(string, null, true, 0, null, 117);
            xidVar2.a = runtimeException;
            xidVar2.d = 2;
            obj = runtimeException;
        }
        if (i2 == 0) {
            fctl.b(objF);
            agau agauVar = new agau("Contacts", new aec(), null, view != null ? xhs.a(view) : null);
            ekrw ekrwVarE = b.e();
            ekrwVarE.X(eksq.a, "BugleComposeRow2");
            ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/shortcuts/contacts/ContactsShortcutHandler", "handleShortcutClick", 134, "ContactsShortcutHandler.kt")).q("Launching contacts picker.");
            this.q.d("contact_shortcut_saved_state_pending_result", true);
            afzc afzcVar = this.n;
            xidVar2.d = 1;
            objF = afzcVar.f(agauVar, xidVar2);
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj2 = xidVar2.a;
                fctl.b(objF);
                obj = obj2;
                return new xhn((Exception) obj);
            }
            fctl.b(objF);
        }
        Uri uri = (Uri) objF;
        if (uri != null) {
            this.q.d("contact_shortcut_saved_state_pending_result", false);
            ekrw ekrwVarE2 = b.e();
            ekrwVarE2.X(eksq.a, "BugleComposeRow2");
            ((ekrd) ekrwVarE2.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/shortcuts/contacts/ContactsShortcutHandler", "handleShortcutClick", 151, "ContactsShortcutHandler.kt")).q("Showing dialog on whether to send contact as file or text.");
            h(uri);
        }
        return new xhp(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(fcxy fcxyVar) throws Throwable {
        xic xicVar;
        if (fcxyVar instanceof xic) {
            xicVar = (xic) fcxyVar;
            int i = xicVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                xicVar.c = i - Integer.MIN_VALUE;
            } else {
                xicVar = new xic(this, fcxyVar);
            }
        }
        xic xicVar2 = xicVar;
        Object objA = xicVar2.a;
        fcyl fcylVar = fcyl.a;
        int i2 = xicVar2.c;
        if (i2 == 0) {
            fctl.b(objA);
            lwn lwnVar = this.q;
            afzc afzcVar = this.n;
            xhm xhmVar = xhr.a;
            fdae fdaeVar = new fdae() { // from class: xhz
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    ekrw ekrwVarE = xij.b.e();
                    ekrwVarE.X(eksq.a, "BugleComposeRow2");
                    ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/shortcuts/contacts/ContactsShortcutHandler", "checkForAndHandlePendingResult$lambda$1", 165, "ContactsShortcutHandler.kt")).q("Contact picker opened flag detected, attempting to recover result");
                    return fctx.a;
                }
            };
            xicVar2.c = 1;
            objA = xhmVar.a(lwnVar, "contact_shortcut_saved_state_pending_result", afzcVar, "Contacts", fdaeVar, xicVar2);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        Uri uri = (Uri) objA;
        if (uri == null) {
            ekrw ekrwVarJ = b.j();
            ekrwVarJ.X(eksq.a, "BugleComposeRow2");
            ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/shortcuts/contacts/ContactsShortcutHandler", "checkForAndHandlePendingResult", 168, "ContactsShortcutHandler.kt")).q("Skipping contact picker activity result because of null uri");
            return fctx.a;
        }
        ekrw ekrwVarE = b.e();
        ekrwVarE.X(eksq.a, "BugleComposeRow2");
        ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/shortcuts/contacts/ContactsShortcutHandler", "checkForAndHandlePendingResult", 171, "ContactsShortcutHandler.kt")).q("Showing dialog on whether to send contact as file or text.");
        h(uri);
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.xhr
    public final /* synthetic */ List e() {
        return fcvo.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.xhr
    public final boolean f() {
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0080, code lost:
    
        if (r12 == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(Uri uri, fcxy fcxyVar) throws Throwable {
        xig xigVar;
        if (fcxyVar instanceof xig) {
            xigVar = (xig) fcxyVar;
            int i = xigVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                xigVar.c = i - Integer.MIN_VALUE;
            } else {
                xigVar = new xig(this, fcxyVar);
            }
        }
        Object objA = xigVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = xigVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            ekrw ekrwVarE = b.e();
            ekrwVarE.X(eksq.a, "BugleComposeRow2");
            ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/shortcuts/contacts/ContactsShortcutHandler", "sendContactAsText", 214, "ContactsShortcutHandler.kt")).t("Converting contact to text. contactUri %s", uri);
            fcyh fcyhVarA = eicg.a(this.f);
            xie xieVar = new xie(null, this, uri);
            xigVar.c = 1;
            objA = fdin.a(fcyhVarA, xieVar, xigVar);
            if (objA != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
            String str = (String) objA;
            ekrw ekrwVarE2 = b.e();
            ekrwVarE2.X(eksq.a, "BugleComposeRow2");
            ((ekrd) ekrwVarE2.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/shortcuts/contacts/ContactsShortcutHandler", "sendContactAsText", 226, "ContactsShortcutHandler.kt")).q("Appending selected contact in draft text.");
            dnih dnihVar = this.o;
            str.getClass();
            dnihVar.c(str);
            return fctx.a;
        }
        fctl.b(objA);
        fcyh fcyhVarA2 = eicg.a(this.m);
        xif xifVar = new xif(null, this, (cyvj) objA);
        xigVar.c = 2;
        objA = fdin.a(fcyhVarA2, xifVar, xigVar);
    }
}
