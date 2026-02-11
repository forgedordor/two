package defpackage;

import com.google.android.apps.messaging.shared.datamodel.databasegen.queries.MessageWithTextIdsQuery;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bkku extends dqws<bkkq, bkks, bkku, MessageWithTextIdsQuery.BindData, bkkp> {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bkku(String[] strArr) {
        super("parts", strArr, null, null, "content_type IN ('text/plain', 'text/html', 'application/vnd.wap.xhtml+xml', 'application/vnd.gsma.rcspushlocation+xml') AND length(text) > 0", "$primary");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: b()Ldqwl; */
    @Override // defpackage.dqws
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final bkks b() {
        l();
        return new bkks(this.a.a());
    }
}
