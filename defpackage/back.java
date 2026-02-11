package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class back extends lzn implements bacg {
    private final String j;
    private final String k;
    private final cqiz l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public back(Context context, cqiz cqizVar, String str) {
        super(context);
        this.j = "ditto_contacts_loader";
        this.k = str;
        this.l = cqizVar;
        k();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lzp
    protected final void m() {
        if (q()) {
            f();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lzp
    protected final void n() {
        h();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: a()Ljava/lang/Object; */
    @Override // defpackage.lzn
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public final Cursor a() {
        String str = this.k;
        Cursor cursorA = TextUtils.isEmpty(str) ? this.l.e().a() : ((cqip) this.l.i(str, null)).a;
        if (cursorA == null) {
            return null;
        }
        return cqiz.a(cursorA);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bacg
    public final String t() {
        return this.j;
    }
}
