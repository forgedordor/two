package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: PG */
/* loaded from: classes.dex */
final class ble implements lvz {
    final AtomicBoolean a = new AtomicBoolean(true);
    final bll b;
    final Executor c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ble(Executor executor, bll bllVar) {
        this.c = executor;
        this.b = bllVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lvz
    public final /* bridge */ /* synthetic */ void a(Object obj) {
        final blf blfVar = (blf) obj;
        this.c.execute(new Runnable() { // from class: bld
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                ble bleVar = this.a;
                if (bleVar.a.get()) {
                    bleVar.b.b(blfVar.a);
                }
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void b() {
        this.a.set(false);
    }
}
