package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class eago {
    private static final Logger a = Logger.getLogger(eago.class.getName());

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void a(InputStream inputStream) throws IOException {
        try {
            inputStream.close();
        } catch (IOException e) {
            a.log(Level.WARNING, "Error closing input stream (ignored)", (Throwable) e);
        }
    }
}
