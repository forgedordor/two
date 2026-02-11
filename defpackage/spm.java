package defpackage;

import com.google.android.apps.aicore.aidl.ISmartReplyResultCallback;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class spm extends ISmartReplyResultCallback.Stub {
    final /* synthetic */ sno a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public spm(sno snoVar) {
        this.a = snoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.apps.aicore.aidl.ISmartReplyResultCallback
    public final void onSmartReplyInferenceFailure(int i) {
        this.a.a(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.apps.aicore.aidl.ISmartReplyResultCallback
    public final void onSmartReplyInferenceSuccess(ski skiVar) {
        int i = ekgb.d;
        ekfw ekfwVar = new ekfw();
        ekgb ekgbVar = skiVar.a;
        int size = ekgbVar.size();
        for (int i2 = 0; i2 < size; i2++) {
            ske skeVar = (ske) ekgbVar.get(i2);
            ekfwVar.h(new spi(skeVar.a, skeVar.c, skeVar.b));
        }
        this.a.b(spl.c(ekfwVar.g(), skiVar.b));
    }
}
