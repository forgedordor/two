package defpackage;

import android.content.Context;
import android.net.Uri;
import com.google.android.apps.messaging.R;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cvzo extends fcyz implements fdat {
    int a;
    final /* synthetic */ cvzp b;
    final /* synthetic */ Uri c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cvzo(cvzp cvzpVar, Uri uri, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = cvzpVar;
        this.c = uri;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cvzo) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00bb, code lost:
    
        if (r0.a(r3, r10) == r1) goto L24;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        Boolean bool = false;
        try {
            try {
            } catch (Exception e) {
                ekrw ekrwVarJ = cvzp.a.j();
                ekrwVarJ.X(eksq.a, "BugleCdp");
                ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/apps/messaging/ui/conversation/details/header/HeaderUiAdapterImpl$updateIcon$1", "invokeSuspend", 180, "HeaderUiAdapterImpl.kt")).q("Failed to update group icon");
                this.b.n.f(bool);
            }
            if (i == 0) {
                fctl.b(obj);
                cvzp cvzpVar = this.b;
                cvzpVar.n.f(true);
                eiju eijuVarE = ((ajln) cvzpVar.m.b()).E(cvzpVar.d, this.c);
                eijuVarE.getClass();
                this.a = 1;
                obj = fdxs.c(eijuVarE, this);
                if (obj == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i != 1) {
                    fctl.b(obj);
                    return fctx.a;
                }
                fctl.b(obj);
            }
            Boolean bool2 = (Boolean) obj;
            this.b.n.f(bool);
            bool = bool2;
            if (!bool.booleanValue()) {
                final cvzp cvzpVar2 = this.b;
                aaft aaftVar = (aaft) cvzpVar2.f.b();
                Context context = cvzpVar2.c;
                String string = context.getString(R.string.edit_group_info_rcs_failure_message);
                string.getClass();
                final Uri uri = this.c;
                aafw aafwVar = new aafw(string, context.getString(R.string.edit_group_info_rcs_failure_try_again_button), false, 2, new fdae() { // from class: cvzn
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        cvzpVar2.c(uri);
                        return fctx.a;
                    }
                }, 41);
                this.a = 2;
            }
            return fctx.a;
        } catch (Throwable th) {
            this.b.n.f(bool);
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cvzo(this.b, this.c, fcxyVar);
    }
}
