package defpackage;

import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cmap extends dqws {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cmap(String[] strArr) {
        super("scheduled_send INNER JOIN messages ON (messages._id=scheduled_send.message_id) LEFT JOIN parts ON (parts.message_id=messages._id) LEFT JOIN message_captions ON (message_captions.message_id=messages._id)", strArr, "messages._id", null, null, "$primary");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: b()Ldqwl; */
    @Override // defpackage.dqws
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final cman b() {
        l();
        return new cman(this.a.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(Function function) {
        String[] strArr = cmas.a;
        k(new cmaq((cmar) function.apply(new cmar())));
    }
}
