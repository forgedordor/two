package defpackage;

import java.util.concurrent.Callable;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eihv implements Callable {
    final /* synthetic */ eifn a;
    final /* synthetic */ Callable b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eihv(eifn eifnVar, Callable callable) {
        this.a = eifnVar;
        this.b = callable;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // java.util.concurrent.Callable
    public final Object call() {
        eifn eifnVarH = eidc.h(eidc.b(), this.a);
        try {
            return this.b.call();
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "propagating=[" + this.b + "]";
    }
}
