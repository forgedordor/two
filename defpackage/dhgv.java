package defpackage;

import android.content.Context;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.util.HashMap;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dhgv extends Thread {
    final /* synthetic */ Context a;
    final /* synthetic */ String b;
    final /* synthetic */ dhgy c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dhgv(dhgy dhgyVar, Context context, String str) {
        super("PersistentStorage-load");
        this.a = context;
        this.b = str;
        this.c = dhgyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b2 A[Catch: all -> 0x00c1, TryCatch #0 {, blocks: (B:4:0x002b, B:36:0x00bf, B:7:0x0031, B:9:0x0039, B:10:0x0045, B:12:0x004d, B:14:0x0055, B:15:0x0071, B:20:0x0093, B:27:0x00a4, B:29:0x00a9, B:30:0x00ac, B:31:0x00ad, B:33:0x00b2, B:35:0x00bc, B:34:0x00b5, B:26:0x009d), top: B:41:0x002b, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b5 A[Catch: all -> 0x00c1, TryCatch #0 {, blocks: (B:4:0x002b, B:36:0x00bf, B:7:0x0031, B:9:0x0039, B:10:0x0045, B:12:0x004d, B:14:0x0055, B:15:0x0071, B:20:0x0093, B:27:0x00a4, B:29:0x00a9, B:30:0x00ac, B:31:0x00ad, B:33:0x00b2, B:35:0x00bc, B:34:0x00b5, B:26:0x009d), top: B:41:0x002b, inners: #1 }] */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Throwable th;
        BufferedInputStream bufferedInputStream;
        File file = new File(this.a.getFilesDir(), this.b);
        dhgy dhgyVar = this.c;
        dhgyVar.b = file;
        dhgyVar.c = new File(String.valueOf(dhgyVar.b.getPath()).concat(".bak"));
        synchronized (dhgyVar) {
            if (!dhgyVar.f) {
                if (dhgyVar.c.exists()) {
                    dhgyVar.b.delete();
                    dhgyVar.c.renameTo(dhgyVar.b);
                }
                if (dhgyVar.b.exists() && !dhgyVar.b.canRead()) {
                    cqca.n("RcsClientLib", "Attempt to read file " + String.valueOf(dhgyVar.b) + " without permission");
                }
                Map map = null;
                if (dhgyVar.b.canRead()) {
                    try {
                        bufferedInputStream = new BufferedInputStream(new FileInputStream(dhgyVar.b), 16384);
                        try {
                            map = (Map) new ObjectInputStream(bufferedInputStream).readObject();
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                cqca.p("RcsClientLib", th, "loadFromDiskLocked");
                                dhgy.e(bufferedInputStream);
                                dhgyVar.f = true;
                                if (map == null) {
                                }
                                dhgyVar.notifyAll();
                            } finally {
                                dhgy.e(bufferedInputStream);
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedInputStream = null;
                    }
                }
                dhgyVar.f = true;
                if (map == null) {
                    dhgyVar.d = map;
                } else {
                    dhgyVar.d = new HashMap();
                }
                dhgyVar.notifyAll();
            }
        }
    }
}
