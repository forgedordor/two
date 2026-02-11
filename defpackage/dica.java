package defpackage;

import android.app.KeyguardManager$KeyguardDismissCallback;
import android.util.Log;
import com.google.android.libraries.assistant.appintegration.api.standard.callback.IAppIntegrationSessionCallbackStub;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dica extends KeyguardManager$KeyguardDismissCallback {
    final /* synthetic */ IAppIntegrationSessionCallbackStub a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dica(IAppIntegrationSessionCallbackStub iAppIntegrationSessionCallbackStub) {
        this.a = iAppIntegrationSessionCallbackStub;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void onDismissCancelled() {
        Log.v("AIClientCbStub", "KeyguardDismissCallback#onDismissCancelled()");
        IAppIntegrationSessionCallbackStub iAppIntegrationSessionCallbackStub = this.a;
        if (iAppIntegrationSessionCallbackStub.b != null) {
            iAppIntegrationSessionCallbackStub.b.a();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void onDismissError() {
        Log.v("AIClientCbStub", "KeyguardDismissCallback#onDismissError()");
        IAppIntegrationSessionCallbackStub iAppIntegrationSessionCallbackStub = this.a;
        if (iAppIntegrationSessionCallbackStub.b != null) {
            iAppIntegrationSessionCallbackStub.b.a();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void onDismissSucceeded() {
        Log.v("AIClientCbStub", "KeyguardDismissCallback#onDismissSucceeded()");
        IAppIntegrationSessionCallbackStub iAppIntegrationSessionCallbackStub = this.a;
        if (iAppIntegrationSessionCallbackStub.b != null) {
            iAppIntegrationSessionCallbackStub.b.a();
        }
    }
}
