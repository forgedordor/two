package defpackage;

import com.google.android.gms.common.data.DataHolder;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class deox implements Runnable {
    final /* synthetic */ DataHolder a;
    final /* synthetic */ depg b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public deox(depg depgVar, DataHolder dataHolder) {
        this.a = dataHolder;
        this.b = depgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        denu denuVar = new denu(this.a);
        try {
            this.b.a.j(denuVar);
        } finally {
            denuVar.b();
        }
    }
}
