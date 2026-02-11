package defpackage;

import com.google.android.apps.aicore.aidl.ITokenizationCallback;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class snm extends ITokenizationCallback.Stub {
    final /* synthetic */ kog a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public snm(kog kogVar) {
        this.a = kogVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.apps.aicore.aidl.ITokenizationCallback
    public final void onTokenizationFailure(int i) {
        this.a.c(new smo(5, i, "Tokenization failed.", null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.apps.aicore.aidl.ITokenizationCallback
    public final void onTokenizationInfoSuccess(sme smeVar) {
        this.a.b(new smv(smeVar.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.apps.aicore.aidl.ITokenizationCallback
    public final void onTokenizationSuccess(int i) {
        this.a.c(new smo(5, 14, "GetTokenInfo should not invoke onTokenizationSuccess method.", null));
    }
}
