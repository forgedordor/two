package defpackage;

import android.os.Message;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class mfv {
    public Message a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a() {
        this.a = null;
        List list = mfw.a;
        synchronized (list) {
            if (list.size() < 50) {
                list.add(this);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() {
        Message message = this.a;
        mee.f(message);
        message.sendToTarget();
        a();
    }
}
