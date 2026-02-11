package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.R;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class cmdv implements fdpm {
    final /* synthetic */ cmdx a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cmdv(cmdx cmdxVar) {
        this.a = cmdxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0010  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ Object fO(Object obj, fcxy fcxyVar) {
        final cmdx cmdxVar = this.a;
        final cmdb cmdbVar = (cmdb) obj;
        cmdb cmdbVar2 = cmdxVar.e;
        cmdxVar.e = cmdbVar;
        if (cmdbVar2 != null) {
            if (cmdbVar2.a != cmdbVar.a) {
                if (!cmdbVar.a) {
                    ahat ahatVar = cmdxVar.d;
                    if (ahatVar != null) {
                        ahatVar.a();
                    }
                    cmdxVar.d = null;
                } else if (cmdxVar.d == null) {
                    ((ahax) cmdxVar.b.b()).d(false, new fdap() { // from class: cmdu
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj2) {
                            Integer num;
                            ahat ahatVar2 = (ahat) obj2;
                            ahatVar2.getClass();
                            cmdx cmdxVar2 = cmdxVar;
                            cmdxVar2.d = ahatVar2;
                            fcsu fcsuVar = cmdxVar2.a;
                            cmdf cmdfVarC = ((cmdi) fcsuVar.b()).c(cmdbVar);
                            Integer num2 = cmdfVarC.b;
                            List listB = fcvo.a;
                            if (num2 != null && (num = cmdfVarC.c) != null) {
                                listB = fcva.b(new diin(dijs.d, num2.intValue(), num.intValue(), (fdap) null, 24));
                            }
                            djrr djrrVar = djrr.dq;
                            String string = ((Context) ((cmdi) fcsuVar.b()).b.b()).getString(R.string.screen_detection_dialog_title);
                            string.getClass();
                            return new djms(djrrVar, string, cmdfVarC.a, listB, new fdae() { // from class: djmr
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    return fctx.a;
                                }
                            });
                        }
                    });
                }
            }
        }
        return fctx.a;
    }
}
