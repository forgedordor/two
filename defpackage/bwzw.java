package defpackage;

import j$.util.concurrent.ConcurrentLinkedQueue;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class bwzw {
    public bwzx a;
    final /* synthetic */ bwzy b;
    private final ConcurrentLinkedQueue c = new ConcurrentLinkedQueue();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bwzw(bwzy bwzyVar) {
        this.b = bwzyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(dqsb dqsbVar, boolean z) {
        bwwo bwwoVar = new bwwo(dqsbVar, Thread.currentThread().getId(), this.b.d.f().toEpochMilli(), z);
        ConcurrentLinkedQueue concurrentLinkedQueue = this.c;
        concurrentLinkedQueue.offer(bwwoVar);
        while (concurrentLinkedQueue.size() > 50) {
            concurrentLinkedQueue.poll();
        }
    }
}
