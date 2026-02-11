package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes4.dex */
public class dqpi {
    private static final AtomicInteger a = new AtomicInteger();
    public final int h;
    public final Consumer i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dqpi() {
        this.h = a.getAndIncrement();
        this.i = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Object d(dqwl dqwlVar, dqsd dqsdVar) {
        c(dqwlVar, dqsdVar);
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void e(dqwl dqwlVar, dqsd dqsdVar, Object obj) {
        b(dqwlVar, dqsdVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.h;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public dqpi(Consumer consumer) {
        this.h = a.getAndIncrement();
        this.i = consumer;
    }

    public void ga(dqwl dqwlVar) {
    }

    public void b(dqwl dqwlVar, dqsd dqsdVar) {
    }

    public void c(dqwl dqwlVar, dqsd dqsdVar) {
    }
}
