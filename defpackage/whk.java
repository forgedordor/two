package defpackage;

import android.net.Uri;
import com.google.android.apps.messaging.navigation.targets.DirectSendResult;
import com.google.android.apps.messaging.navigation.targets.EditedMedia;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class whk {
    private final afzc a;
    private final ekrg b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public whk(afzc afzcVar, vuc vucVar) {
        afzcVar.getClass();
        vucVar.getClass();
        this.a = afzcVar;
        this.b = ekrg.c("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/DirectSendViewer");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final vvp b(dltn dltnVar, EditedMedia editedMedia) {
        if (editedMedia != null) {
            Uri uri = editedMedia.b;
            if (!fdbq.f(uri.toString(), dltnVar.f())) {
                doig doigVarA = dohx.a(editedMedia.a);
                if (doigVarA != null) {
                    return new vvo(vuc.a(), doigVarA, uri, null, dltnVar.fo());
                }
                throw new IllegalArgumentException("Required value was null.");
            }
        }
        return new vvn(vuc.a(), dltnVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r11v13, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(dltn dltnVar, String str, boolean z, boolean z2, fcxy fcxyVar) throws Throwable {
        whj whjVar;
        dltn dltnVar2;
        if (fcxyVar instanceof whj) {
            whjVar = (whj) fcxyVar;
            int i = whjVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                whjVar.d = i - Integer.MIN_VALUE;
            } else {
                whjVar = new whj(this, fcxyVar);
            }
        }
        Object objF = whjVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = whjVar.d;
        if (i2 == 0) {
            fctl.b(objF);
            Uri uri = Uri.parse(dltnVar.f());
            uri.getClass();
            agcn agcnVar = new agcn(uri, dltnVar.b().a(), true != z ? 2 : 1, str, z2);
            afzc afzcVar = this.a;
            whjVar.a = dltnVar;
            whjVar.d = 1;
            objF = afzcVar.f(agcnVar, whjVar);
            dltnVar2 = dltnVar;
            if (objF == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj = whjVar.a;
            fctl.b(objF);
            dltnVar2 = obj;
        }
        DirectSendResult directSendResult = (DirectSendResult) objF;
        if (directSendResult == null) {
            ((ekrd) this.b.h().h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/DirectSendViewer", "openDirectSendViewer", 58, "DirectSendViewer.kt")).q("Null Direct Send Viewer result.");
            return new whg(null);
        }
        if (directSendResult instanceof DirectSendResult.Send) {
            DirectSendResult.Send send = (DirectSendResult.Send) directSendResult;
            return new whh(b(dltnVar2, send.a), send.b);
        }
        if (directSendResult instanceof DirectSendResult.Add) {
            DirectSendResult.Add add = (DirectSendResult.Add) directSendResult;
            return new whf(b(dltnVar2, add.a), add.b);
        }
        if (directSendResult instanceof DirectSendResult.Discard) {
            return new whg(((DirectSendResult.Discard) directSendResult).a);
        }
        throw new fctg();
    }
}
