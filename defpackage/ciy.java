package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ciy {
    public final Executor a;
    public final AtomicBoolean b = new AtomicBoolean(true);
    public final chm c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ciy(chm chmVar, Executor executor) {
        this.c = chmVar;
        this.a = executor;
    }
}
