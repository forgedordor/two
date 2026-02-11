package defpackage;

import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class mef {
    private static Executor a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static synchronized Executor a() {
        if (a == null) {
            a = mgb.R("ExoPlayer:BackgroundExecutor");
        }
        return a;
    }
}
