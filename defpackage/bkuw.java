package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bkuw extends dqws {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bkuw(String[] strArr) {
        super("rbm_business_info LEFT JOIN rbm_business_verifier_info ON (rbm_business_verifier_info.verifier_id=rbm_business_info.verifier_id)", strArr, null, null, null, "$primary");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: b()Ldqwl; */
    @Override // defpackage.dqws
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final bkuv b() {
        l();
        return new bkuv(this.a.a());
    }
}
