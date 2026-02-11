package defpackage;

import com.google.android.gms.common.internal.BaseGmsClient;
import java.util.ArrayList;

/* compiled from: PG */
/* loaded from: classes3.dex */
public abstract class dcjv {
    public Object d;
    public boolean e = false;
    final /* synthetic */ BaseGmsClient f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dcjv(BaseGmsClient baseGmsClient, Object obj) {
        this.f = baseGmsClient;
        this.d = obj;
    }

    protected abstract void c();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d() {
        synchronized (this) {
            this.d = null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e() {
        d();
        ArrayList arrayList = this.f.j;
        synchronized (arrayList) {
            arrayList.remove(this);
        }
    }
}
