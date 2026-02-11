package defpackage;

import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class awxe extends dqye {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public awxe() {
        super("my_identities");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: b()Ldqyd; */
    /* JADX DEBUG: Possible override for method dqye.a()Ldqsy; */
    @Override // defpackage.dqye
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final awxd b() {
        ah();
        return new awxd(this.c, this.a, this.b, this.d.g(), this.e.g());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean c(axcm axcmVar) {
        String[] strArr = awxh.a;
        awxg awxgVar = new awxg();
        awxgVar.f(axcmVar);
        return aj(new awxf(awxgVar), "my_identities-buildAndUpdateForToken");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(String str) {
        dqru.v(this.a, "phone_number", str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(boolean z) {
        int iIntValue = awxh.c().intValue();
        int iIntValue2 = awxh.c().intValue();
        if (iIntValue2 < 60810) {
            dqru.x("is_verified_v2", iIntValue2);
        }
        if (iIntValue >= 60810) {
            this.a.put("is_verified_v2", Boolean.valueOf(z));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(Function function) {
        String[] strArr = awxh.a;
        af(new awxf((awxg) function.apply(new awxg())));
    }
}
