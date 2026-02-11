package defpackage;

import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.wearable.Channel;
import com.google.android.gms.wearable.ChannelClient;
import com.google.android.gms.wearable.internal.MessageEventParcelable;

/* compiled from: PG */
/* loaded from: classes3.dex */
public class deph extends Service implements denq, deoc, deoi, deoh, deog, deng, denh, denc, denb, deod {
    public ComponentName E;
    public deot F;
    public Intent G;
    public boolean I;
    private IBinder a;
    private Looper b;
    public final Object H = new Object();
    public final depx J = new depx(new deor(this));

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public defn d(String str, String str2, byte[] bArr) {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void i(ChannelClient.Channel channel) {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void j(denu denuVar) {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void k(MessageEventParcelable messageEventParcelable) {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void l(ChannelClient.Channel channel) {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0059  */
    @Override // android.app.Service
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final IBinder onBind(Intent intent) {
        String action;
        if (intent == null || (action = intent.getAction()) == null) {
            return null;
        }
        switch (action) {
            case "com.google.android.gms.wearable.BIND_LISTENER":
            case "com.google.android.gms.wearable.DATA_CHANGED":
            case "com.google.android.gms.wearable.NODE_MIGRATED":
            case "com.google.android.gms.wearable.CHANNEL_EVENT":
            case "com.google.android.gms.wearable.REQUEST_RECEIVED":
            case "com.google.android.gms.wearable.MESSAGE_RECEIVED":
            case "com.google.android.gms.wearable.CAPABILITY_CHANGED":
                return this.a;
            default:
                if (!Log.isLoggable("WearableLS", 3)) {
                    return null;
                }
                Log.d("WearableLS", a.b(intent, "onBind: Provided bind intent (", ") is not allowed"));
                return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.E = new ComponentName(this, getClass().getName());
        if (Log.isLoggable("WearableLS", 3)) {
            Log.d("WearableLS", "onCreate: ".concat(String.valueOf(String.valueOf(this.E))));
        }
        if (this.b == null) {
            HandlerThread handlerThread = new HandlerThread("WearableListenerService");
            handlerThread.start();
            this.b = handlerThread.getLooper();
        }
        this.F = new deot(this, this.b);
        Intent intent = new Intent("com.google.android.gms.wearable.BIND_LISTENER");
        this.G = intent;
        intent.setComponent(this.E);
        this.a = new depg(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Service
    public final void onDestroy() {
        if (Log.isLoggable("WearableLS", 3)) {
            Log.d("WearableLS", "onDestroy: ".concat(String.valueOf(String.valueOf(this.E))));
        }
        synchronized (this.H) {
            this.I = true;
            deot deotVar = this.F;
            if (deotVar == null) {
                throw new IllegalStateException("onDestroy: mServiceHandler not set, did you override onCreate() but forget to call super.onCreate()? component=" + String.valueOf(this.E));
            }
            deotVar.getLooper().quit();
            deotVar.a("quit");
        }
        super.onDestroy();
    }

    @Override // defpackage.denh
    public final void m(Channel channel) {
    }

    @Override // defpackage.denh
    public final void n(Channel channel) {
    }

    @Override // defpackage.denh
    public final void o(Channel channel) {
    }

    @Override // defpackage.denh
    public final void p(Channel channel) {
    }
}
