package defpackage;

import org.chromium.base.ThreadUtils;
import org.chromium.base.task.TaskRunnerImpl;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ffzc extends TaskRunnerImpl implements ffyz {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ffzc(int i) {
        super(i, "UiThreadTaskRunner", 2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.chromium.base.task.TaskRunnerImpl
    protected final void c() {
        ThreadUtils.a().post(this.d);
    }
}
