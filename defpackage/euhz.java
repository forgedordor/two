package defpackage;

import android.content.Context;
import java.io.Closeable;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class euhz implements Closeable {
    public final Context a;
    public final euki b;
    public eugc c;
    public boolean d = true;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public euhz(Context context, euki eukiVar) {
        this.a = context;
        this.b = eukiVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
    }
}
