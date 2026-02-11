package defpackage;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.google.android.apps.messaging.R;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class xir implements xhr {
    public static final ekrg b = ekrg.c("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/shortcuts/files/FilesShortcutHandler");
    private static final dltl e = dltl.a;
    public final Context c;
    public final cqmr d;
    private final fdjx f;
    private final fcyh g;
    private final fcyh h;
    private final afzc i;
    private final lwn j;
    private final vth k;
    private final int l;
    private final dowz m;
    private final whw n;
    private final aaft o;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public xir(fdjx fdjxVar, fcyh fcyhVar, fcyh fcyhVar2, afzc afzcVar, whw whwVar, Context context, aaft aaftVar, cqmr cqmrVar, lwn lwnVar, vuc vucVar, vth vthVar, xhj xhjVar) {
        fdjxVar.getClass();
        fcyhVar.getClass();
        fcyhVar2.getClass();
        afzcVar.getClass();
        whwVar.getClass();
        context.getClass();
        aaftVar.getClass();
        cqmrVar.getClass();
        vucVar.getClass();
        vthVar.getClass();
        this.f = fdjxVar;
        this.g = fcyhVar;
        this.h = fcyhVar2;
        this.i = afzcVar;
        this.n = whwVar;
        this.c = context;
        this.o = aaftVar;
        this.d = cqmrVar;
        this.j = lwnVar;
        this.k = vthVar;
        auvw.k(fdjxVar, null, null, new xil(this, null), 3);
        this.l = R.string.files_shortcut_title;
        this.m = new dowz(R.drawable.quantum_gm_ic_attach_file_vd_theme_24, new dowy(xhjVar.a(R.color.files_shortcut_background), new dpxb(R.color.files_shortcut_icon_tint)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.xhr
    public final int a() {
        return this.l;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.xhr
    public final dowz b() {
        return this.m;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.xhr
    public final Object c(View view, fcxy fcxyVar) {
        return h(new agau("FilePicker", new adz(), "*/*", view != null ? xhs.a(view) : null), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0088, code lost:
    
        if (g(r10, r1, r7) == r0) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(fcxy fcxyVar) throws Throwable {
        xim ximVar;
        if (fcxyVar instanceof xim) {
            ximVar = (xim) fcxyVar;
            int i = ximVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ximVar.c = i - Integer.MIN_VALUE;
            } else {
                ximVar = new xim(this, fcxyVar);
            }
        }
        xim ximVar2 = ximVar;
        Object objA = ximVar2.a;
        Object obj = fcyl.a;
        int i2 = ximVar2.c;
        if (i2 == 0) {
            fctl.b(objA);
            lwn lwnVar = this.j;
            afzc afzcVar = this.i;
            xhm xhmVar = xhr.a;
            fdae fdaeVar = new fdae() { // from class: xik
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    ekrw ekrwVarE = xir.b.e();
                    ekrwVarE.X(eksq.a, "BugleComposeRow2");
                    ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/shortcuts/files/FilesShortcutHandler", "checkForAndHandlePendingResult$lambda$2", 182, "FilesShortcutHandler.kt")).q("File picker opened flag detected, attempting to recover result");
                    return fctx.a;
                }
            };
            ximVar2.c = 1;
            objA = xhmVar.a(lwnVar, "files_shortcut_saved_state_pending_result", afzcVar, "FilePicker", fdaeVar, ximVar2);
            if (objA != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
            return fctx.a;
        }
        fctl.b(objA);
        Uri uri = (Uri) objA;
        if (uri == null) {
            ekrw ekrwVarJ = b.j();
            ekrwVarJ.X(eksq.a, "BugleComposeRow2");
            ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/shortcuts/files/FilesShortcutHandler", "checkForAndHandlePendingResult", 185, "FilesShortcutHandler.kt")).q("Skipping file picker activity result because of null uri");
            return fctx.a;
        }
        vvl vvlVarJ = this.k.j(e, null);
        ximVar2.c = 2;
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
    /* JADX DEBUG: Multi-variable search result rejected for r5v5, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(Uri uri, vvl vvlVar, fcxy fcxyVar) throws Throwable {
        xip xipVar;
        vvl vvlVar2;
        Object obj;
        vvl vvlVarA;
        doig doigVarA;
        Uri uri2 = uri;
        if (fcxyVar instanceof xip) {
            xipVar = (xip) fcxyVar;
            int i = xipVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                xipVar.d = i - Integer.MIN_VALUE;
            } else {
                xipVar = new xip(this, fcxyVar);
            }
        }
        Object objA = xipVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = xipVar.d;
        if (i2 == 0) {
            fctl.b(objA);
            this.j.d("files_shortcut_saved_state_pending_result", false);
            fcyh fcyhVarA = eicg.a(this.g);
            xin xinVar = new xin(null, this, uri2);
            xipVar.a = uri2;
            vvlVar2 = vvlVar;
            xipVar.e = vvlVar2;
            xipVar.d = 1;
            objA = fdin.a(fcyhVarA, xinVar, xipVar);
            if (objA != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            vvlVarA = xipVar.e;
            obj = xipVar.a;
            fctl.b(objA);
            String str = (String) objA;
            doigVarA = str != null ? dohx.a(str) : null;
            if (doigVarA != null) {
                ekrw ekrwVarJ = b.j();
                ekrwVarJ.X(eksq.a, "BugleComposeRow2");
                ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/shortcuts/files/FilesShortcutHandler", "handleFileResult", 158, "FilesShortcutHandler.kt")).t("Failed to get media type for %s", ((Uri) obj).toString());
                return fctx.a;
            }
            ekrw ekrwVarE = b.e();
            ekrwVarE.X(eksq.a, "BugleComposeRow2");
            ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/shortcuts/files/FilesShortcutHandler", "handleFileResult", 162, "FilesShortcutHandler.kt")).t("Attaching selected file. fileUri %s", obj);
            whw whwVar = this.n;
            if (vvlVarA == null) {
                vvlVarA = vuc.a();
            }
            whwVar.a(new vvo(vvlVarA, doigVarA, (Uri) obj, null, e));
            return fctx.a;
        }
        vvl vvlVar3 = xipVar.e;
        Object obj2 = xipVar.a;
        fctl.b(objA);
        vvlVar2 = vvlVar3;
        uri2 = obj2;
        if (((Boolean) objA).booleanValue()) {
            ekrw ekrwVarI = b.i();
            ekrwVarI.X(eksq.a, "BugleComposeRow2");
            ((ekrd) ekrwVarI.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/shortcuts/files/FilesShortcutHandler", "handleFileResult", 148, "FilesShortcutHandler.kt")).t("Refused attached file %s", uri2);
            return fctx.a;
        }
        fcyh fcyhVarA2 = eicg.a(this.h);
        xio xioVar = new xio(null, this, uri2);
        xipVar.a = uri2;
        xipVar.e = vvlVar2;
        xipVar.d = 2;
        objA = fdin.a(fcyhVarA2, xioVar, xipVar);
        if (objA != fcylVar) {
            obj = uri2;
            vvlVarA = vvlVar2;
            String str2 = (String) objA;
            doigVarA = str2 != null ? dohx.a(str2) : null;
            if (doigVarA != null) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0094, code lost:
    
        if (g(r0, r4, r2) == r3) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(agau agauVar, fcxy fcxyVar) throws Throwable {
        xiq xiqVar;
        Object obj;
        if (fcxyVar instanceof xiq) {
            xiqVar = (xiq) fcxyVar;
            int i = xiqVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                xiqVar.d = i - Integer.MIN_VALUE;
            } else {
                xiqVar = new xiq(this, fcxyVar);
            }
        }
        Object objF = xiqVar.b;
        Object obj2 = fcyl.a;
        int i2 = xiqVar.d;
        try {
        } catch (RuntimeException e2) {
            ekrw ekrwVarI = b.i();
            ekrwVarI.X(eksq.a, "BugleComposeRow2");
            ((ekrd) ((ekrd) ekrwVarI).g(e2).h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/shortcuts/files/FilesShortcutHandler", "startActivityAndHandleFileResult", 119, "FilesShortcutHandler.kt")).q("Unable to launch file picker");
            aaft aaftVar = this.o;
            String string = this.c.getString(R.string.files_shortcut_navigation_error);
            string.getClass();
            aafw aafwVar = new aafw(string, null, true, 0, null, 117);
            xiqVar.a = e2;
            xiqVar.d = 2;
            if (aaftVar.a(aafwVar, xiqVar) != obj2) {
                obj = e2;
            }
        }
        if (i2 == 0) {
            fctl.b(objF);
            ekrw ekrwVarE = b.e();
            ekrwVarE.X(eksq.a, "BugleComposeRow2");
            ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/shortcuts/files/FilesShortcutHandler", "startActivityAndHandleFileResult", 115, "FilesShortcutHandler.kt")).q("Launching files picker.");
            this.j.d("files_shortcut_saved_state_pending_result", true);
            afzc afzcVar = this.i;
            xiqVar.d = 1;
            objF = afzcVar.f(agauVar, xiqVar);
            if (objF == obj2) {
            }
            return obj2;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                obj = xiqVar.a;
                fctl.b(objF);
                return new xhn((Exception) obj);
            }
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objF);
            return new xhp(null);
        }
        fctl.b(objF);
        Uri uri = (Uri) objF;
        if (uri != null) {
            vvl vvlVarJ = this.k.j(e, null);
            xiqVar.d = 3;
        }
        return new xhp(null);
    }
}
