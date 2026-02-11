package defpackage;

import android.content.Context;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class drwk implements drwm {
    private final drwj a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public drwk(Context context) {
        drwj drwjVar = new drwj(context);
        this.a = drwjVar;
        drwjVar.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.drwm
    public final void a(drwv drwvVar) {
        drwvVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.AutoCloseable
    public final void close() {
        this.a.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ejxr
    public final /* bridge */ /* synthetic */ Object get() {
        drwj drwjVar = this.a;
        drwjVar.c();
        return drwjVar;
    }
}
