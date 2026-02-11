package defpackage;

import com.google.android.apps.aicore.aidl.IAICoreService;
import com.google.android.apps.aicore.aidl.IAiCoreServiceProviderCallback;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class soj extends IAiCoreServiceProviderCallback.Stub {
    final /* synthetic */ sok a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public soj(sok sokVar) {
        this.a = sokVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.apps.aicore.aidl.IAiCoreServiceProviderCallback
    public final void onServiceProviderFailure(int i, String str) {
        this.a.b(new smo(4, i != 1 ? i != 2 ? i != 3 ? 0 : 607 : 604 : 601, "AiCore service is not connected. Service error: ".concat(String.valueOf(str)), null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.apps.aicore.aidl.IAiCoreServiceProviderCallback
    public final void onServiceProviderSuccess(IAICoreService iAICoreService) {
        this.a.a(iAICoreService);
    }
}
