package defpackage;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Random;
import java.util.concurrent.Callable;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class egif {
    public static final ekrg a = ekrg.c("com/google/apps/tiktok/account/external/ExternalAccountIntents");
    public final Context b;
    public final egcd c;
    private final eosc d;
    private final eoqr e = new eoqr();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public egif(Context context, egcd egcdVar, eosc eoscVar) {
        this.b = context;
        this.c = egcdVar;
        this.d = eoscVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ListenableFuture a() {
        return this.e.a(new Callable() { // from class: egic
            /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete} */
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Removed duplicated region for block: B:22:0x005c  */
            @Override // java.util.concurrent.Callable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object call() throws IOException {
                long jNextLong;
                File file = new File(this.a.b.getFilesDir(), "install.bin");
                if (file.exists()) {
                    try {
                        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
                        try {
                            jNextLong = dataInputStream.readLong();
                            try {
                                dataInputStream.close();
                            } catch (IOException e) {
                                e = e;
                                ((ekrd) ((ekrd) ((ekrd) egif.a.i()).g(e)).h("com/google/apps/tiktok/account/external/ExternalAccountIntents", "getInstance", 187, "ExternalAccountIntents.java")).o();
                                if (jNextLong == 0) {
                                }
                                return Long.valueOf(jNextLong);
                            }
                        } finally {
                        }
                    } catch (IOException e2) {
                        e = e2;
                        jNextLong = 0;
                        ((ekrd) ((ekrd) ((ekrd) egif.a.i()).g(e)).h("com/google/apps/tiktok/account/external/ExternalAccountIntents", "getInstance", 187, "ExternalAccountIntents.java")).o();
                        if (jNextLong == 0) {
                        }
                        return Long.valueOf(jNextLong);
                    }
                } else {
                    jNextLong = 0;
                }
                if (jNextLong == 0) {
                    jNextLong = 0;
                    while (jNextLong == 0) {
                        jNextLong = new Random().nextLong();
                    }
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        DataOutputStream dataOutputStream = new DataOutputStream(fileOutputStream);
                        try {
                            dataOutputStream.writeLong(jNextLong);
                            fileOutputStream.getFD().sync();
                            dataOutputStream.close();
                            fileOutputStream.close();
                        } finally {
                        }
                    } catch (Throwable th) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
                return Long.valueOf(jNextLong);
            }
        }, this.d);
    }
}
