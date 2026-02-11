package defpackage;

import android.content.Intent;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
final class qft implements Runnable {
    private final qfu a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public qft(qfu qfuVar) {
        this.a = qfuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0085 A[Catch: all -> 0x0095, TryCatch #2 {, blocks: (B:4:0x0015, B:6:0x0019, B:8:0x003d, B:9:0x0041, B:10:0x0048, B:11:0x0049, B:12:0x0051, B:16:0x005b, B:18:0x0063, B:19:0x0065, B:23:0x006f, B:25:0x007e, B:33:0x0090, B:29:0x0084, B:30:0x0085, B:32:0x008d, B:37:0x0094, B:20:0x0066, B:21:0x006c, B:13:0x0052, B:14:0x0058), top: B:45:0x0015, inners: #0, #1 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean zIsEmpty;
        boolean zIsEmpty2;
        qas qasVarC = qas.c();
        String str = qfu.a;
        qasVarC.a(str, "Checking if commands are complete.");
        qfu.e();
        qfu qfuVar = this.a;
        List list = qfuVar.g;
        synchronized (list) {
            if (qfuVar.h != null) {
                qas.c().a(str, "Removing command " + qfuVar.h);
                if (!((Intent) list.remove(0)).equals(qfuVar.h)) {
                    throw new IllegalStateException("Dequeue-d command is not the first.");
                }
                qfuVar.h = null;
            }
            qlo qloVar = qfuVar.j.a;
            qfk qfkVar = qfuVar.f;
            synchronized (qfkVar.d) {
                zIsEmpty = qfkVar.c.isEmpty();
            }
            if (zIsEmpty && qfuVar.g.isEmpty()) {
                synchronized (qloVar.b) {
                    zIsEmpty2 = qloVar.a.isEmpty();
                }
                if (zIsEmpty2) {
                    qas.c().a(qfu.a, "No more commands & intents.");
                    qfs qfsVar = qfuVar.i;
                    if (qfsVar != null) {
                        qfsVar.a();
                    }
                }
            } else if (!qfuVar.g.isEmpty()) {
                qfuVar.c();
            }
        }
    }
}
