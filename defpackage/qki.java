package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class qki extends pfn {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public qki(pex pexVar) {
        super(pexVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pfn
    public final String c() {
        return "UPDATE workspec SET last_enqueue_time=? WHERE id=?";
    }
}
