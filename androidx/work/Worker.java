package androidx.work;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.qap;
import defpackage.qaq;
import defpackage.qbv;
import defpackage.qbw;
import defpackage.qcc;

/* compiled from: PG */
/* loaded from: classes.dex */
public abstract class Worker extends qaq {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Worker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qaq
    public final ListenableFuture a() {
        return qcc.a(h(), new qbv());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qaq
    public final ListenableFuture b() {
        return qcc.a(h(), new qbw(this));
    }

    public abstract qap c();
}
