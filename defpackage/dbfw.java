package defpackage;

import android.os.Bundle;
import android.util.Pair;
import com.google.android.apps.tycho.psd.api.IFiProductSpecificDataCallback;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class dbfw extends IFiProductSpecificDataCallback.Stub {
    final /* synthetic */ Consumer a;
    final /* synthetic */ Consumer b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dbfw(Consumer consumer, Consumer consumer2) {
        this.a = consumer;
        this.b = consumer2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.apps.tycho.psd.api.IFiProductSpecificDataCallback
    public final void onError(String str) {
        this.b.accept(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.apps.tycho.psd.api.IFiProductSpecificDataCallback
    public final void onSuccess(Bundle bundle) {
        ekfw ekfwVarD = ekgb.d(bundle.size());
        for (String str : bundle.keySet()) {
            ekfwVarD.h(Pair.create(str, bundle.getString(str)));
        }
        this.a.accept(ekfwVarD.g());
    }
}
