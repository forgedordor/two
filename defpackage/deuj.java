package defpackage;

import android.util.Log;
import com.google.android.gms.wearable.internal.IRpcResponseCallback;
import com.google.android.gms.wearable.internal.MessageEventParcelable;
import com.google.android.gms.wearable.internal.WearableListenerStubImpl;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class deuj implements dcia {
    final /* synthetic */ MessageEventParcelable a;
    final /* synthetic */ IRpcResponseCallback b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public deuj(MessageEventParcelable messageEventParcelable, IRpcResponseCallback iRpcResponseCallback) {
        this.a = messageEventParcelable;
        this.b = iRpcResponseCallback;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dcia
    public final /* bridge */ /* synthetic */ void a(Object obj) {
        MessageEventParcelable messageEventParcelable = this.a;
        defn defnVarD = ((deod) obj).d(messageEventParcelable.d, messageEventParcelable.b, messageEventParcelable.c);
        final IRpcResponseCallback iRpcResponseCallback = this.b;
        defnVarD.s(new defb() { // from class: deui
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.defb
            public final void a(defn defnVar) {
                IRpcResponseCallback iRpcResponseCallback2 = iRpcResponseCallback;
                if (defnVar.m()) {
                    WearableListenerStubImpl.b(iRpcResponseCallback2, true, (byte[]) defnVar.i());
                } else {
                    Log.e("WearableListenerStub", "Failed to resolve future, sending null response", defnVar.h());
                    WearableListenerStubImpl.b(iRpcResponseCallback2, false, null);
                }
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dcia
    public final void b() {
        Log.e("WearableListenerStub", "Failed to notify listener, sending null response");
        WearableListenerStubImpl.b(this.b, false, null);
    }
}
