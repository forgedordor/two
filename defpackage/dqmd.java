package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dqmd extends AbstractOwnableSynchronizer {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(Thread thread) {
        setExclusiveOwnerThread(thread);
    }
}
