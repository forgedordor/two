package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bpre extends dqyp {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqyp
    public final /* synthetic */ dqyj a() {
        return new bprd(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(String str) {
        ap(new dqpj("generic_worker_queue._id", 1, String.valueOf(str)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(String... strArr) {
        ap(new dqpm("generic_worker_queue._id", 3, au(strArr), false));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(boolean z) {
        ap(new dqty("generic_worker_queue.in_flight", 1, Integer.valueOf(z ? 1 : 0)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e() {
        int iIntValue = bprf.c().intValue();
        if (iIntValue < 34000) {
            dqru.x("next_execute_timestamp", iIntValue);
        }
        ap(new dqty("generic_worker_queue.next_execute_timestamp", 7, 0L));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(long j) {
        int iIntValue = bprf.c().intValue();
        if (iIntValue < 34000) {
            dqru.x("next_execute_timestamp", iIntValue);
        }
        ap(new dqty("generic_worker_queue.next_execute_timestamp", 10, Long.valueOf(j)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g(int i) {
        ap(new dqty("generic_worker_queue.retry_count", 9, Integer.valueOf(i)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h(int i) {
        ap(new dqty("generic_worker_queue.retry_count", 8, Integer.valueOf(i)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i(int i) {
        ap(new dqty("generic_worker_queue.retry_count", 10, Integer.valueOf(i)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void j(int i) {
        ap(new dqty("generic_worker_queue.worker_type", 1, Integer.valueOf(i)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void k(int... iArr) {
        ap(new dqpm("generic_worker_queue.worker_type", 3, at(iArr), true));
    }
}
