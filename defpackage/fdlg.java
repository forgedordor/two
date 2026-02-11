package defpackage;

import java.io.Closeable;
import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes6.dex */
public abstract class fdlg extends fdjq implements Closeable, AutoCloseable {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        new fcxt(fdjq.l, new fdap() { // from class: fdlf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                fcyf fcyfVar = (fcyf) obj;
                if (fcyfVar instanceof fdlg) {
                    return (fdlg) fcyfVar;
                }
                return null;
            }
        });
    }

    public abstract Executor g();
}
