package defpackage;

import android.content.Context;
import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class duus {
    private Executor a;
    private Context b;
    private ejxr c;
    private ejwi d;
    private ejwi e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public duus() {
        ejud ejudVar = ejud.a;
        this.d = ejudVar;
        this.e = ejudVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final duut a() {
        return new duvd(this.b, this.e, this.a, this.d, this.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(Context context) {
        this.b = context.getApplicationContext();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(Executor executor) {
        executor.getClass();
        this.a = new eoss(executor);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(duve duveVar) {
        this.d = ejwi.j(duveVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(ejxr ejxrVar) {
        this.c = ejxx.a(ejxrVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(Class cls) {
        this.e = ejwi.j(cls);
    }
}
