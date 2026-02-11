package defpackage;

import android.content.Context;
import android.net.Uri;
import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dvwe extends dwwy {
    public final Executor a = new eoss(dvht.b().a);
    protected final dvwh b;
    protected final dvwd c;
    protected final dvtm d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dvwe(Context context, ejvr ejvrVar, dvtm dvtmVar, Uri uri, dvwh dvwhVar) {
        this.b = dvwhVar;
        this.d = dvtmVar;
        this.c = new dvwd(this, context, ejvrVar, uri);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwwy
    protected final synchronized void a() {
        final dvwd dvwdVar = this.c;
        dvwdVar.getClass();
        i(new Runnable() { // from class: dvvy
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                dvwdVar.o();
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwwy
    protected final synchronized void b() {
        final dvwd dvwdVar = this.c;
        dvwdVar.getClass();
        i(new Runnable() { // from class: dvwa
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                dvwdVar.p();
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwwy
    protected final void c(Object obj) {
        super.c(obj);
    }
}
