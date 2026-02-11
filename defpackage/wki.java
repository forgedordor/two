package defpackage;

import android.net.Uri;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wki implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ wkk b;
    final /* synthetic */ dike c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wki(fdpm fdpmVar, wkk wkkVar, dike dikeVar) {
        this.a = fdpmVar;
        this.b = wkkVar;
        this.c = dikeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        wkh wkhVar;
        Object dikuVar;
        if (fcxyVar instanceof wkh) {
            wkhVar = (wkh) fcxyVar;
            int i = wkhVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                wkhVar.b = i - Integer.MIN_VALUE;
            } else {
                wkhVar = new wkh(this, fcxyVar);
            }
        }
        Object obj2 = wkhVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = wkhVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            bxfb bxfbVar = (bxfb) obj;
            String str = bxfbVar != null ? bxfbVar.a : null;
            Uri uri = bxfbVar != null ? bxfbVar.b : null;
            if (str == null || uri == null) {
                ekrw ekrwVarE = wkk.a.e();
                ekrwVarE.X(eksq.a, "BugleComposeRow2");
                ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/DraftAttachmentUiDataConverter$convertContact$$inlined$map$1$2", "emit", 225, "DraftAttachmentUiDataConverter.kt")).D("Convert contact failed with %s, %s", str, uri);
                dikuVar = new diku("", this.c);
            } else {
                dkpf dkpfVar = new dkpf(uri, null, null, 0, null, 30);
                wkk wkkVar = this.b;
                dikuVar = new dikw(str, dkpfVar, str, null, wkkVar.e.a(), wkkVar.f.a(), this.c);
            }
            wkhVar.b = 1;
            if (fdpmVar.fO(dikuVar, wkhVar) == fcylVar) {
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
