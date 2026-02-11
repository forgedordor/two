package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class afox implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public afox(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        afow afowVar;
        if (fcxyVar instanceof afow) {
            afowVar = (afow) fcxyVar;
            int i = afowVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                afowVar.b = i - Integer.MIN_VALUE;
            } else {
                afowVar = new afow(this, fcxyVar);
            }
        }
        Object obj2 = afowVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = afowVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : (List) obj) {
                vvs vvsVar = (vvs) obj3;
                if (wkk.c(vvsVar)) {
                    arrayList.add(obj3);
                } else {
                    ((ekrd) afpe.a.i().h("com/google/android/apps/messaging/multishare/editmessage/bottomcontent/composerow/attachments/DraftAttachmentUiAdapterImpl$special$$inlined$map$1$2", "emit", 57, "DraftAttachmentUiAdapterImpl.kt")).t("Cannot convert to AttachmentUiData: %s", vvsVar);
                }
            }
            afowVar.b = 1;
            if (fdpmVar.fO(arrayList, afowVar) == fcylVar) {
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
