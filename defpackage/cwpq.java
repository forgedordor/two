package defpackage;

import android.content.Intent;
import android.net.Uri;
import com.android.vcard.VCardConfig;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cwpq extends fcyz implements fdat {
    final /* synthetic */ cwpt a;
    final /* synthetic */ Intent b;
    private /* synthetic */ Object c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cwpq(fcxy fcxyVar, cwpt cwptVar, Intent intent) {
        super(2, fcxyVar);
        this.a = cwptVar;
        this.b = intent;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cwpq) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0045 A[PHI: r0
      0x0045: PHI (r0v20 java.lang.String) = (r0v14 java.lang.String), (r0v21 java.lang.String) binds: [B:25:0x006b, B:16:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0047  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fctl.b(obj);
        Intent intent = this.b;
        intent.getClass();
        Uri data = intent.getData();
        String str = null;
        if (data == null) {
            data = null;
        } else if (!data.isHierarchical()) {
            String string = data.toString();
            string.getClass();
            data = Uri.parse(fdgn.r(string));
        }
        String queryParameter = data != null ? data.getQueryParameter("service_id") : null;
        cwpt cwptVar = this.a;
        if (queryParameter != null) {
            cqce cqceVar = cmvy.a;
            if (true != alwh.i(queryParameter)) {
                queryParameter = null;
            }
            if (queryParameter == null) {
                String[] strArr = (String[]) fdct.b(((cqti) cwptVar.e.b()).b(intent));
                queryParameter = strArr != null ? (String) fcur.I(strArr) : null;
                if (queryParameter != null) {
                    cqce cqceVar2 = cmvy.a;
                    if (alwh.i(queryParameter)) {
                        str = queryParameter;
                    }
                }
            }
        }
        Intent data2 = new Intent("android.intent.action.VIEW").setClassName(cwptVar.b, str != null ? "com.google.android.apps.messaging.ui.conversation.rbm.OpenRbmDeepLinkActivity" : "com.google.android.apps.messaging.ui.conversation.LaunchConversationActivity").setFlags(VCardConfig.FLAG_APPEND_TYPE_PARAM).setData(intent.getData());
        data2.getClass();
        return ehsj.b(data2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        cwpq cwpqVar = new cwpq(fcxyVar, this.a, this.b);
        cwpqVar.c = obj;
        return cwpqVar;
    }
}
