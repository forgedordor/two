package defpackage;

import com.google.android.apps.tycho.psd.api.IFiProductSpecificBinaryDataCallback;
import com.google.android.gms.feedback.FileTeleporter;
import java.util.List;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class dbfx extends IFiProductSpecificBinaryDataCallback.Stub {
    final /* synthetic */ Consumer a;
    final /* synthetic */ Consumer b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dbfx(Consumer consumer, Consumer consumer2) {
        this.a = consumer;
        this.b = consumer2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.apps.tycho.psd.api.IFiProductSpecificBinaryDataCallback
    public final void onError(String str) {
        this.b.accept(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.apps.tycho.psd.api.IFiProductSpecificBinaryDataCallback
    public final void onSuccess(List<FileTeleporter> list) {
        this.a.accept(list);
    }
}
