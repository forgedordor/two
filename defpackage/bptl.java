package defpackage;

import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bptl extends dqye {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bptl() {
        super("lighter_conversations_table");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: b()Ldqyd; */
    /* JADX DEBUG: Possible override for method dqye.a()Ldqsy; */
    @Override // defpackage.dqye
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final bptk b() {
        ah();
        return new bptk(this.c, this.a, this.b, this.d.g(), this.e.g());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(boolean z) {
        int iIntValue = bpto.c().intValue();
        int iIntValue2 = bpto.c().intValue();
        if (iIntValue2 < 58810) {
            dqru.x("is_last_message_outgoing", iIntValue2);
        }
        if (iIntValue >= 58810) {
            this.a.put("is_last_message_outgoing", Boolean.valueOf(z));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(String str) {
        dqru.v(this.a, "lighter_conversation_id_json", str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(boolean z) {
        int iIntValue = bpto.c().intValue();
        int iIntValue2 = bpto.c().intValue();
        if (iIntValue2 < 58700) {
            dqru.x("read", iIntValue2);
        }
        if (iIntValue >= 58700) {
            this.a.put("read", Boolean.valueOf(z));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(Function function) {
        String[] strArr = bpto.a;
        af(new bptm((bptn) function.apply(new bptn())));
    }
}
