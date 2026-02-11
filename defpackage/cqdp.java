package defpackage;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cqdp {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final ExecutorService a(String str, int i, int i2) {
        return Executors.newFixedThreadPool(i, new cqcj(str, i2));
    }
}
