package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wjm implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wjm(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        wjl wjlVar;
        if (fcxyVar instanceof wjl) {
            wjlVar = (wjl) fcxyVar;
            int i = wjlVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                wjlVar.b = i - Integer.MIN_VALUE;
            } else {
                wjlVar = new wjl(this, fcxyVar);
            }
        }
        Object obj2 = wjlVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = wjlVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : (List) obj) {
                vvs vvsVar = (vvs) obj3;
                if (wkk.c(vvsVar)) {
                    arrayList.add(obj3);
                } else {
                    ekrw ekrwVarI = wjy.a.i();
                    ekrwVarI.X(eksq.a, "BugleComposeRow2");
                    ((ekrd) ekrwVarI.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/DraftAttachmentUiAdapterImpl$createUiData$$inlined$map$1$2", "emit", 91, "DraftAttachmentUiAdapterImpl.kt")).t("Cannot convert to AttachmentUiData: %s", vvsVar);
                }
            }
            wjlVar.b = 1;
            if (fdpmVar.fO(arrayList, wjlVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj2);
        }
        return fctx.a;
    }
}
