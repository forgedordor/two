package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class hno extends hpt {
    private final hnp a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public hno(fdap fdapVar) {
        super(new fdae() { // from class: hnn
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                hmz.h("Unexpected call to default provider");
                throw new fcta();
            }
        });
        this.a = new hnp(fdapVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hng
    public final /* synthetic */ hsl a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hpt
    public final hpu c(Object obj) {
        return new hpu(this, obj, obj == null, null, true);
    }
}
