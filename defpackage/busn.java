package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class busn extends dqws {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public busn(String[] strArr) {
        super("conversation_suggestions INNER JOIN messages ON (messages._id=conversation_suggestions.message_id)", strArr, null, null, null, "$primary");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: b()Ldqwl; */
    @Override // defpackage.dqws
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final busm b() {
        l();
        return new busm(this.a.a());
    }
}
